"""Port the two Butchery 4.9 structure templates without requiring the builder's other mods."""
from pathlib import Path
from io import BytesIO
import gzip
import struct

GAME = Path(__file__).resolve().parents[1]
REFERENCE = GAME / "reference-resources/data/butchery/structure"
TARGET = GAME / "src/main/resources/data/butchery/structure"

# Use neutral props where the original build's decorative mods supplied the block.
PROPS = {
    "bakery:oat_crate": "minecraft:hay_block",
    "bakery:iron_chair": "minecraft:polished_andesite_stairs",
    "bakery:iron_table": "minecraft:smooth_stone",
    "vinery:fermentation_barrel": "minecraft:barrel",
    "bakery:tray": "minecraft:heavy_weighted_pressure_plate",
    "herbalbrews:coffee_block": "minecraft:flower_pot",
    "handcrafted:wood_crockery_combo": "minecraft:flower_pot",
    "brewery:beer_barley": "minecraft:flower_pot",
    "bakery:breadbox": "minecraft:barrel",
    "brewery:beer_hops": "minecraft:flower_pot",
    "bakery:cake_stand": "minecraft:cake",
    "supplementaries:globe": "minecraft:lantern",
    "farmersdelight:skillet": "minecraft:heavy_weighted_pressure_plate",
    "farmersdelight:cooking_pot": "minecraft:cauldron",
}
STACKS = {
    "bakery:bread": "minecraft:bread",
    "brewery:beer_barley": "minecraft:wheat",
    "brewery:beer_hops": "minecraft:wheat_seeds",
    "farmersdelight:cabbage_seeds": "minecraft:wheat_seeds",
    "farmersdelight:skillet": "minecraft:iron_ingot",
    "farmersdelight:cooking_pot": "minecraft:cauldron",
    "vinery:fermentation_barrel": "minecraft:barrel",
    "handcrafted:wood_crockery_combo": "minecraft:flower_pot",
    "supplementaries:globe": "minecraft:lantern",
}
FORMATS = {1: "b", 2: "h", 3: "i", 4: "q", 5: "f", 6: "d"}
ARRAY_SIZE = {7: 1, 11: 4, 12: 8}


def read_num(stream, fmt):
    return struct.unpack(">" + fmt, stream.read(struct.calcsize(">" + fmt)))[0]


def read_payload(stream, kind):
    if kind in FORMATS:
        return read_num(stream, FORMATS[kind])
    if kind == 8:
        return stream.read(read_num(stream, "H")).decode("utf-8")
    if kind == 9:
        item_type = read_num(stream, "B")
        return item_type, [read_payload(stream, item_type) for _ in range(read_num(stream, "i"))]
    if kind == 10:
        compound = {}
        while child_type := read_num(stream, "B"):
            key = read_payload(stream, 8)
            compound[key] = child_type, read_payload(stream, child_type)
        return compound
    return stream.read(read_num(stream, "i") * ARRAY_SIZE[kind])


def encode(kind, value):
    if kind in FORMATS:
        return struct.pack(">" + FORMATS[kind], value)
    if kind == 8:
        raw = value.encode()
        return struct.pack(">H", len(raw)) + raw
    if kind == 9:
        item_type, entries = value
        return struct.pack(">Bi", item_type, len(entries)) + b"".join(encode(item_type, entry) for entry in entries)
    if kind == 10:
        return b"".join(bytes([child]) + encode(8, key) + encode(child, item)
                        for key, (child, item) in value.items()) + b"\0"
    return struct.pack(">i", len(value) // ARRAY_SIZE[kind]) + value


def value(tag, key):
    return tag[key][1]


def replace_stacks(kind, data):
    if kind == 9:
        item_type, items = data
        for item in items:
            replace_stacks(item_type, item)
    if kind != 10:
        return
    if "id" in data and "Count" in data and value(data, "id") in STACKS:
        data["id"] = 8, STACKS[value(data, "id")]
    for child_type, child in data.values():
        replace_stacks(child_type, child)


def port(source):
    stream = BytesIO(gzip.decompress(source.read_bytes()))
    assert read_num(stream, "B") == 10
    name = read_payload(stream, 8)
    root = read_payload(stream, 10)
    assert stream.read() == b""
    palette = value(root, "palette")[1]
    replacements = {}
    for index, state in enumerate(palette):
        previous = value(state, "Name")
        if previous not in PROPS:
            continue
        block = PROPS[previous]
        replacements[index] = block
        props = value(state, "Properties") if "Properties" in state else {}
        state.clear()
        state["Name"] = 8, block
        if block in {"minecraft:barrel", "minecraft:polished_andesite_stairs"}:
            state["Properties"] = 10, {"facing": props.get("facing", (8, "north"))}
    replace_stacks(10, root)
    for block in value(root, "blocks")[1]:
        if "nbt" not in block:
            continue
        nbt = value(block, "nbt")
        replacement = replacements.get(value(block, "state"))
        if replacement is not None:
            if replacement == "minecraft:barrel" and "Items" in nbt:
                block["nbt"] = 10, {"id": (8, "minecraft:barrel"), "Items": nbt["Items"]}
            else:
                block.pop("nbt")
            continue
        if value(nbt, "id") == "butchery:drained_villager":
            nbt["id"] = 8, "butchery:wildlife_drained_carcass"
        if value(nbt, "id") == "butchery:freezer":
            # Vanilla's DataFixer does not know Butchery's freezer item stacks.
            for stack in value(nbt, "Items")[1]:
                stack["count"] = 3, stack.pop("Count")[1]
    for entity in value(root, "entities")[1]:
        nbt = value(entity, "nbt")
        for key in ("CanUpdate", "brewery.drunkenness", "brewery.immunity"):
            nbt.pop(key, None)
        if "Attributes" in nbt:
            attributes = value(nbt, "Attributes")[1]
            attributes[:] = [a for a in attributes if not value(a, "Name").startswith("forge:")]
        if "Offers" in nbt:
            for trade in value(value(nbt, "Offers"), "Recipes")[1]:
                if "buyB" in trade and value(value(trade, "buyB"), "id") == "minecraft:air":
                    trade.pop("buyB")
    # Keep the original DataVersion so Minecraft upgrades the vanilla block and entity data.
    TARGET.mkdir(parents=True, exist_ok=True)
    (TARGET / source.name).write_bytes(gzip.compress(b"\x0a" + encode(8, name) + encode(10, root), mtime=0))


for template in sorted(REFERENCE.glob("*.nbt")):
    port(template)
