# noclip

## English

English | [中文](#中文)

A client-side Fabric mod for Minecraft: Java Edition that removes your player's client-side collisions, so you can move through blocks, fluids, the world border, cobwebs, and entities.

Only your own player is affected. Other players, mobs, and vehicles keep their collisions.

## Multiplayer warning

**This mod is disabled in multiplayer by default.**

In custom mode, it stays off on every server until you allow servers in the multiplayer settings on its configuration screen. In OneConfig mode, noclip is off until you turn it on in OneConfig, and then it applies on every server you join.

This mod changes player movement. Servers that run anti-cheat systems may detect it, which can get your movement set back, get you kicked, or get you banned, and using it may break a server's rules. This mod does not try to bypass any anti-cheat. Check each server's rules before enabling it there, and use it in multiplayer at your own risk.

## Servers check your movement

This mod only changes your client. The server you play on, including the one built into the game that runs your singleplayer worlds, still checks every move you make:

- **Blocks and entities:** a vanilla server sets you back when you move into blocks or into solid entities such as boats and shulkers. You see your player enter the obstacle and jump back right away, in singleplayer as well.
- **World border, fluids, slowing blocks, and pushing:** vanilla servers do not check these directly, so they work in singleplayer and on servers that allow the mod. In survival mode, moving through the world border or slowing blocks much faster than walking speed can still get you set back.

### Recommended: nomovementcheck

To really pass through blocks and entities, use this mod together with [nomovementcheck](https://github.com/urntt/nomovementcheck). It is a server-side mod that makes the server trust the movement of the players you choose, so it no longer sets them back.

- For singleplayer and for LAN worlds you host, put nomovementcheck into your own `mods` folder next to this mod. Then turn it on with `/nomovementcheck enabled true`, which needs cheats (commands) to be allowed in the world.
- For a server, the server's owner installs it on the server and decides which players it trusts.

nomovementcheck only lifts the movement checks. Everything else stays vanilla: for example, you still take suffocation damage while your head is inside a block in survival mode.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Download the jar from this repository's [Releases](https://github.com/urntt/noclip/releases) page. Each release supports a single Minecraft version, shown after the `+` in its version number. For example, `1.0.0+26.3` is for Minecraft 26.3.
3. Put the jar into your `.minecraft/mods` folder.

[Mod Menu](https://modrinth.com/mod/modmenu) is optional. When installed, it opens the mod's configuration screen from its mod list.

[OneConfig](https://modrinth.com/mod/oneconfig) is optional. When installed, it can manage the mod's settings; see [Configuration modes](#configuration-modes).

## Usage

Noclip is off until you turn it on. In custom mode, it stays off on multiplayer servers until you allow them in the multiplayer settings.

The mod adds these key bindings in **Options → Controls → Key Binds**, all unbound by default:

- **Toggle Noclip** turns noclip on or off and shows the new state on the action bar. On a server that the multiplayer settings rule out, it only shows that noclip is disabled there.
- One toggle key for every axis, collision type, and option below, for example **Toggle Pass Through Blocks**. Each shows the new state on the action bar.
- **Open noclip Settings** opens the configuration screen. With Mod Menu installed, you can also open it from the mod list, and with OneConfig installed, from the **Original menu** link on the mod's OneConfig page.

The toggle keys change the settings of the current configuration mode: the mod's own settings in custom mode, and OneConfig's in OneConfig mode. In disabled mode they change nothing and only show that noclip is disabled in its settings.

### Configuration modes

The first button on the configuration screen chooses where the settings come from:

| Mode | Meaning |
| --- | --- |
| Disabled | Noclip is never active, and the toggle keys change nothing. |
| Custom | The settings on the mod's own configuration screen apply. |
| OneConfig | The settings in OneConfig apply: the toggle on the mod's card, which is off by default, turns noclip on and off, and the axes, collision types, and options below have the same defaults as in custom mode. OneConfig has no defaults, reset rules, or multiplayer settings: once you turn noclip on there, it applies in singleplayer and on every server you join. To use different settings on some servers, use OneConfig profiles. The mod's own screen then shows the values OneConfig applies without letting you change them, and its **Open in OneConfig** button opens the mod's OneConfig page. This mode is only offered when OneConfig is installed. |

Until you choose a mode, OneConfig mode applies when OneConfig is installed, and custom mode otherwise. Your choice is saved, and if you choose OneConfig mode and later remove OneConfig, the custom settings apply until you install it again or choose another mode.

### Settings

The mod's own settings are saved to `config/noclip.json` as soon as you change them. In OneConfig mode, OneConfig saves its settings itself.

| Setting | Default | Meaning |
| --- | --- | --- |
| Noclip | Off | The current state, the same one the toggle key switches. |
| Noclip on X Axis | On | Blocks, the world border, and entities that noclip passes through do not stop movement east and west. |
| Noclip on Y Axis | Off | The same for movement up and down. Unless you fly, you fall through the ground. |
| Noclip on Z Axis | On | The same for movement north and south. |
| Jump to Pass Up | Off | While you hold the jump key, blocks, the world border, and entities that noclip passes through do not stop you from moving up, even with the Y axis off. |
| Sneak to Pass Down | Off | While you hold the sneak key, they do not stop you from moving down, even with the Y axis off. Unless you fly, you fall through the ground. |
| Pass Through Blocks | On | Move through blocks along the noclip axes, without being pushed out of them or forced to crouch or crawl inside them. |
| Pass Through Fluids | On | Move through water and lava as if they were air: no drag, currents, buoyancy, swimming, or bubble columns. |
| Pass Through World Border | On | Move through the world border along the noclip axes. |
| Pass Through Slowing Blocks | On | Cobwebs, sweet berry bushes, and powder snow no longer slow you down. Their damage and freezing still apply. |
| Pass Through Entities | On | Move through solid entities such as boats, minecarts, and shulkers along the noclip axes, and stop pushing nearby entities and being pushed by them. |
| Only While Flying | Off | Noclip is only active while you are flying. |
| Clear View Inside Blocks | On | While your head is inside a block, hide the block texture that covers the screen and keep the world around you visible, as in spectator mode. |
| Singleplayer Default | Off | The state of Noclip a reset restores in singleplayer worlds, including worlds you open to LAN. |
| Server Default | Off | The state of Noclip a reset restores on servers that the multiplayer mode allows. |
| Reset on World Exit | Off | Every world starts from its default state instead of keeping the last state. |
| Reset on Game Exit | Off | After restarting the game, the first world where the mod is allowed starts from its default state. |
| Multiplayer mode | Disabled | **Disabled**: never active on servers. **Whitelist**: active only on servers in the server list. **Blacklist**: active on all servers except those in the server list. |
| Server List | Empty | The addresses the whitelist and blacklist modes use. |

The last six settings, from Singleplayer Default to Server List, only exist in custom mode.

The axes, and passing up or down with the jump and sneak keys, only apply to blocks, the world border, and entities. Fluids and slowing blocks are passed through as a whole. The jump and sneak keys are the ones set in the game's controls.

The multiplayer mode is a hard limit: on a server it rules out, noclip stays off whatever the current state is. Joining another player's LAN world or a Realm counts as multiplayer.

Server list entries are compared with the address you connect to, ignoring upper and lower case. An entry without a port, such as `mc.example.com`, matches the server on any port, while an entry with a port, such as `mc.example.com:25566`, matches only that port. The server list screen marks invalid addresses in red and does not save until they are fixed or removed.

### Compatibility

The mod changes how the game collects the colliders of your movement. It works with [Lithium](https://modrinth.com/mod/lithium), which replaces the game's entity collision code: the client game tests also run with Lithium installed. Other mods that rewrite entity collisions may still conflict with it.

## Development

Building requires the JDK version set by `java_version` in `gradle.properties`.

Build the mod:

```bash
./gradlew build
```

The jar is written to `build/libs/`.

Run the client game tests, which start Minecraft and check every collision type, the axes and options, the key bindings, the configuration modes and settings screens, that every tooltip fits on the screen, the reset rules, the multiplayer modes on a local dedicated server, and the saved configuration:

```bash
./gradlew runClientGameTest
```

Run them again with Lithium loaded in the development client, the version set by `lithium_version` in `gradle.properties`:

```bash
./gradlew runClientGameTest -PwithLithium
```

Run them again with OneConfig and its dependencies (Fabric Language Kotlin and PolyCompose) loaded in the development client, which also checks OneConfig mode, OneConfig's file, and that the mod's card and page in OneConfig follow the toggle keys. Their Modrinth version ids are set next to `oneconfig_version` in `gradle.properties`:

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

The game tests need a display. On a headless Linux machine, run them under Xvfb. Xvfb offers no sRGB-capable OpenGL visuals, so the game has to render with Vulkan: install Mesa's Vulkan driver (`mesa-vulkan-drivers` on Ubuntu). Its lavapipe device runs on the CPU, which the game only accepts with the system property `renderpearl.vulkan.allowcpudevice`; `build.gradle` sets it for the client game test run:

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

Screenshots taken by the tests are saved to `build/run/clientGameTest/screenshots/`.

The multiplayer tests start a local dedicated server, so the test setup in `build.gradle` accepts the [Minecraft EULA](https://aka.ms/MinecraftEULA) for that test server.

## License

[MIT](LICENSE)

## 中文

[English](#english) | 中文

一个移除玩家客户端碰撞的 Fabric 客户端模组，适用于 Minecraft: Java Edition。装上后，你可以穿过方块、液体、世界边界、蜘蛛网和实体。

该模组只对你自己的玩家有效。其他玩家、生物和载具仍然保留碰撞。

## 多人游戏警告

**该模组在多人游戏下默认禁用。**

在自定义模式下，它会在所有服务器上保持关闭，但是可以在配置界面的多人游戏设置中针对相关服务器手动开启。在 OneConfig 模式下，穿透默认关闭，但是可以在 OneConfig 的界面中手动开启，并在每个服务器上生效。

该模组会影响玩家的移动，使用它也可能违反服务器规则。运行反作弊系统的服务器可能会检测到它，从而导致你的移动被拉回、踢出或封禁。此模组不会尝试绕过任何反作弊系统。请在多人游戏使用前查看各服务器的规则，并自行承担使用风险。

## 服务器会检查你的移动

该模组只修改你的客户端。你所在的服务器，包括游戏内置的、运行单人世界的服务器，仍然会检查你的每一次移动：

- **方块和实体**：当你移动进方块，或移动进船、潜影贝等固体实体时，原版服务器会把你拉回。你会看到自己的玩家进入障碍物后立刻弹回，单人游戏中也是如此。
- **世界边界、液体、减速方块和推挤**：原版服务器不会直接检查这些，所以它们在单人游戏和允许该模组的服务器上都能正常使用。在生存模式下，如果以远快于行走的速度穿过世界边界或减速方块，仍然可能被拉回。

### 推荐：nomovementcheck

要真正穿过方块和实体，请将此模组与 [nomovementcheck](https://github.com/urntt/nomovementcheck) 一起使用。它是一个服务端模组，可以让服务器信任你所选玩家的移动，从而不再把他们拉回。

- 在单人游戏和你开放的局域网世界中，将 nomovementcheck 和此模组一起放进你自己的 `mods` 文件夹，然后用 `/nomovementcheck enabled true` 开启它。这需要世界允许作弊（使用命令）。
- 在服务器上，由服务器所有者将它安装到服务器上，并决定信任哪些玩家。

nomovementcheck 只会解除移动检查，其他一切都保持原版：例如在生存模式下，头部位于方块内时你仍然会受到窒息伤害。

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)。
2. 从仓库的[发布页](https://github.com/urntt/noclip/releases)下载模组。每个模组版本都支持一个特定的 Minecraft 版本（模组版本号中加号后面那部分就对应这个版本的模组支持的 Minecraft 版本，比如模组版本 `1.0.0+26.3` 对应 Minecraft 26.3）。
3. 将下载的模组 jar 放进 `.minecraft/mods` 文件夹。

可选安装 [Mod Menu](https://modrinth.com/mod/modmenu)。安装后，该模组的配置界面可以从它的模组列表中打开。

可选安装 [OneConfig](https://modrinth.com/mod/oneconfig)。安装后，可以通过它管理该模组的设置，详见下方[配置模式](#配置模式)。

## 使用

穿透默认关闭，需要手动开启。在自定义模式下，在多人游戏中使用需要额外在多人游戏设置中允许相关服务器。

该模组在**选项 → 按键控制 → 按键绑定**中添加了以下可绑定项，默认均未绑定：

- **切换穿透**会开启或关闭穿透并在动作栏中显示新的状态。在被多人游戏设置排除的服务器中使用则只会提示穿透在该服务器上已禁用。
- 下方的每个穿透轴、碰撞类型和选项都有一个切换快捷键，例如**切换穿过方块**。每个快捷键都会在动作栏中显示新的状态。
- **打开 noclip 设置**会打开配置界面。若安装了 Mod Menu，可以从模组列表打开配置界面；若安装了 OneConfig，可以从该模组的 OneConfig 界面上的 **Original menu** 链接打开配置界面。

切换快捷键会根据当前配置模式修改对应设置：在自定义模式下会修改模组自己的设置，在 OneConfig 模式下则会修改 OneConfig 中的设置。在禁用模式下它们不会修改任何设置，只会提示穿透已在配置中禁用。

### 配置模式

配置界面的第一个按钮用于选择模组设置的来源。

| 模式 | 说明 |
| --- | --- |
| 禁用 | 穿透始终不生效，切换快捷键也不会改变任何设置。 |
| 自定义 | 使用模组自身配置界面中的设置。 |
| OneConfig | 使用 OneConfig 中的设置：模组卡片上的开关控制穿透的开启和关闭，默认关闭；下方的穿透轴、碰撞类型和选项的默认值与自定义模式相同。OneConfig 不提供默认值、恢复默认规则或多人游戏设置：在 OneConfig 中开启穿透后，它会在单人游戏和加入的所有服务器上生效。如需按服务器区分设置，请使用 OneConfig profile。该模式下，模组自身的配置界面会显示 OneConfig 当前生效的值，但不能在这里修改，界面上的**在 OneConfig 中打开**按钮会打开该模组的 OneConfig 页面。只有安装了 OneConfig 后才能选择此模式。 |

在手动选择配置模式之前，如果已经安装了 OneConfig，默认会使用 OneConfig 模式。如果没有安装 OneConfig，则默认使用自定义模式。选择的配置模式会被保存。如果选择了 OneConfig 模式，但随后卸载了 OneConfig，那么模组会暂时使用自定义设置，直到重新安装 OneConfig 或选择其他模式。

### 设置

模组自身的设置保存在 `config/noclip.json`。每次修改设置时，配置文件都会立即保存。在 OneConfig 模式下，设置由 OneConfig 自行保存。

| 设置 | 默认值 | 说明 |
| --- | --- | --- |
| 穿透 | 关闭 | 当前状态，和切换快捷键控制的是同一个设置。 |
| X 轴穿透 | 开启 | 可穿过的方块、世界边界和实体不会阻挡东西方向的移动。 |
| Y 轴穿透 | 关闭 | 同上，作用于上下方向的移动。不飞行时会穿过地面掉下去。 |
| Z 轴穿透 | 开启 | 同上，作用于南北方向的移动。 |
| 按住跳跃向上穿透 | 关闭 | 按住跳跃键时，即使 Y 轴穿透关闭，可穿过的方块、世界边界和实体也不会阻挡你向上移动。 |
| 按住潜行向下穿透 | 关闭 | 按住潜行键时，即使 Y 轴穿透关闭，它们也不会阻挡你向下移动。不飞行时会穿过地面掉下去。 |
| 穿过方块 | 开启 | 沿穿透轴穿过方块，在方块里也不会被挤出或被迫蹲下、爬行。 |
| 穿过液体 | 开启 | 像在空气中一样穿过水和岩浆：没有阻力、水流、浮力、游泳和气泡柱。 |
| 穿过世界边界 | 开启 | 沿穿透轴穿过世界边界。 |
| 穿过减速方块 | 开启 | 蜘蛛网、甜浆果丛和细雪不再让你减速。它们造成的伤害和冰冻照旧。 |
| 穿过实体 | 开启 | 沿穿透轴穿过船、矿车、潜影贝等固体实体，也不再和周围的实体互相推挤。 |
| 仅飞行时生效 | 关闭 | 只在飞行时启用穿透。 |
| 方块内清晰视野 | 开启 | 头在方块里时，不显示遮住屏幕的方块贴图，并像旁观模式一样保持周围世界可见。 |
| 单人模式默认启用 | 关闭 | 需要恢复默认时，单人世界里穿透恢复成的状态，包括开放至局域网的世界。 |
| 服务器默认启用 | 关闭 | 需要恢复默认时，在多人模式允许的服务器上穿透恢复成的状态。 |
| 退出世界时恢复默认 | 关闭 | 每个世界都从默认状态开始，而不是沿用上次的状态。 |
| 退出游戏时恢复默认 | 关闭 | 重启游戏后，第一个允许生效的世界从默认状态开始。 |
| 多人模式 | 全部禁用 | **全部禁用**：在所有多人服务器上都不允许生效。**白名单**：只在服务器列表中的服务器上允许生效。**黑名单**：在服务器列表以外的服务器上允许生效。 |
| 服务器列表 | 空 | 白名单和黑名单模式使用的服务器地址。 |

最后六项设置，即从单人模式默认启用到服务器列表，只存在于自定义模式中。

穿透轴以及按住跳跃键、潜行键向上或向下穿透，只作用于方块、世界边界和实体。液体和减速方块则是整体穿过的。跳跃键和潜行键是游戏按键控制中设置的按键。

多人模式限制是一个强限制。如果当前服务器被多人模式排除，那么无论当前开关状态如何，穿透都不会生效。加入其他玩家开放的局域网世界或 Realm 也视为多人游戏。

服务器列表中的条目会与实际连接的服务器地址进行比较，不区分大小写。不带端口的条目（例如 `mc.example.com`）会匹配该服务器的所有端口，而带端口的条目（例如 `mc.example.com:25566`）只会匹配指定端口。服务器列表界面会以红色标记无效地址，在修正或删除这些地址之前无法保存。

### 兼容性

该模组会修改游戏收集玩家移动所用碰撞箱的方式。它兼容会替换游戏实体碰撞代码的 [Lithium](https://modrinth.com/mod/lithium)：客户端游戏测试也会在安装了 Lithium 的情况下运行。其他重写实体碰撞的模组仍可能与它冲突。

## 开发

构建模组需要使用 `gradle.properties` 中 `java_version` 指定的 JDK 版本。

构建模组：

```bash
./gradlew build
```

生成的 jar 文件位于 `build/libs/`。

运行会启动 Minecraft，检查每种碰撞类型、穿透轴和选项、快捷键绑定、配置模式和设置界面、每个提示框是否都能完整显示在屏幕内、恢复默认规则、本地专用服务器上的多人模式以及配置文件的保存情况的客户端游戏测试：

```bash
./gradlew runClientGameTest
```

在开发客户端中加载 Lithium 再次运行测试，所用版本由 `gradle.properties` 中的 `lithium_version` 指定：

```bash
./gradlew runClientGameTest -PwithLithium
```

在开发客户端中同时加载 OneConfig 及其依赖（Fabric Language Kotlin 和 PolyCompose），再次运行测试，以检查 OneConfig 模式、OneConfig 的配置文件，以及该模组在 OneConfig 中的卡片和页面是否会跟随切换快捷键变化。这些依赖的 Modrinth 版本 ID 在 `gradle.properties` 中与 `oneconfig_version` 一起配置：

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

游戏测试需要图形显示环境。在无图形界面的 Linux 机器上，需要通过 Xvfb 运行测试。由于 Xvfb 不提供支持 sRGB 的 OpenGL 图形配置，游戏必须使用 Vulkan 渲染，因此需要安装 Mesa 的 Vulkan 驱动（Ubuntu 上的软件包为 `mesa-vulkan-drivers`）。它的 lavapipe 设备使用 CPU 运行，而游戏只有在设置了系统属性 `renderpearl.vulkan.allowcpudevice` 时才会接受这类设备，`build.gradle` 会为客户端游戏测试设置该属性：

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

测试生成的截图保存在 `build/run/clientGameTest/screenshots/`。

多人游戏测试会启动本地专用服务器，因此 `build.gradle` 中的测试配置会为该测试服务器接受 [Minecraft EULA](https://aka.ms/MinecraftEULA)。

## 许可证

[MIT](LICENSE)
