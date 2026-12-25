# Butchery 4.9 · Fabric 1.21.4

简体中文 · [English](README.en.md)

我用 Fabric 玩 Minecraft 1.21.4，想在自己的存档里体验 [Jmods 的 Butchery](https://www.curseforge.com/minecraft/mc-mods/butchery)。这个项目记录了把 Butchery 4.9 从 NeoForge 移植到 Fabric 的过程。原模组由 **Jmods** 创作，本项目为非官方移植。

## 从一头牛开始

在新建的测试世界里，用普通剑和铁制剁刀分别击杀一头成年牛。使用默认配置时，剁刀会触发整具胴体掉落。把胴体挂起来，将准星对准它，就能根据当前阶段的工具提示继续处理。拆解过程中的掉落由服务端处理，客户端负责显示提示和模型。

想试试联机交互，可以戴上唤魔者、掠夺者或卫道士面具，按 **C** 模仿叫声。按键可在「控制 → 按键绑定 → 杂项」中更改。

## 运行环境

| 组件 | 版本 |
| --- | --- |
| Minecraft Java 版 | 1.21.4 |
| Java | 21 |
| Fabric Loader | 0.19.3 或更新 |
| Fabric API | 构建使用 0.119.4+1.21.4 |
| 本次移植 | `4.9-fabric-final.2` |

使用独立的 Fabric 实例测试。将 Fabric API 和一份 Fabric 版 Butchery 放入实例的 `mods` 目录。不同构建共用模组 ID `butchery`，同一实例只保留一份。先备份已有存档。

## 配置

首次运行会生成 `config/butchery.properties`。修改后重启对应的客户端或服务端。

| 设置 | 默认值 | 作用 |
| --- | --- | --- |
| `show_hints` | `true` | 在准星附近显示下一步所需工具 |
| `specific_tools` | `true` | 玩家通常需要剁刀或带「屠夫之触」附魔的物品才能获得胴体 |
| `weighted_carcasses` | `true` | 携带有重量标记的胴体时施加减速效果 |
| `farmers_delight` | `false` | 安装兼容的 Farmer’s Delight 后可启用鸡肉、鱼片和碎牛肉联动 |

## 移植中处理的三个问题

**掉落判定和实际生成相隔几十个游戏刻，怎样避免丢失状态？** [末影龙 Mixin](src/main/java/net/mcreator/butchery/mixin/EnderDragonCarcassMixin.java) 在致命一击时记录判定结果，随实体保存这个标记，在死亡动画结束前放置胴体并清除标记。

**玩家怎样知道下一步该用什么工具？** [工具提示](src/client/java/net/mcreator/butchery/client/particle/ButcheryHintOverlay.java) 会读取准星指向的方块状态。[大型生物渲染器](src/client/java/net/mcreator/butchery/client/renderer/block/LargeCarcassRenderer.java) 根据分割阶段切换模型姿态和动画。

**多人游戏里谁决定播放哪种面具音效？** [客户端按键](src/client/java/net/mcreator/butchery/client/particle/MaskSoundKey.java) 只发请求。[服务端](src/main/java/net/mcreator/butchery/network/MaskSoundRequest.java) 读取头部装备，检查冷却，选取对应音效，并设置 5 个游戏刻的冷却时间。

## 从源码构建

在包含 `settings.gradle` 的目录使用 JDK 21 和随附的 Gradle Wrapper。首次构建需要获取依赖。

| 系统 | 命令 |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat build` |
| macOS / Linux | `./gradlew build` |

产物位于 `build/libs/butchery-fabric-4.9-fabric-final.2.jar`。请保留 `reference-resources`，构建脚本会从中选取贴图、音效、英文语言文件和仍被引用的物品模型。常规构建无需另行运行模型和结构生成脚本。

## 署名与授权

[原模组](https://www.curseforge.com/minecraft/mc-mods/butchery) · [上游源码](https://github.com/MC-jmods/Butchery) · [4.9 版本页面](https://modrinth.com/mod/butchery/version/BE8YmOlb)

原作者为 Jmods。原模组标注 **All Rights Reserved**。本项目不额外授予复制、修改或再分发原代码及素材的许可。请在发布前确认授权范围。
