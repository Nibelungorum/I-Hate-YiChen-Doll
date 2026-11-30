# The Doll of God Blessed · Forge 1.20.1

此分支适用于 Minecraft 1.20.1、Forge 47.4.20 和 Java 17。NeoForge 1.21.1 版本在 `main`。

- 在 Curios 的功能头槽或玩偶槽佩戴 `m_xm_`，死亡时按开启 `keepInventory` 处理，不更改服务器的游戏规则。Curios 自身的饰品掉落规则仍然有效。
- Forge 版的 `howxu` 创造飞行和 `qingjiao` 耐久保护不需要充电。ME 网络绑定、属性加成及从 Applied Flux 扣除网络 FE 的治疗逻辑不变。
- Curios、AE2、Applied Flux、Jade 和 AE2 Lightning Tech 为可选集成；不使用时无需安装。AE2 Lightning Tech 的兼容目标是 2.1.3。

## 构建与验证

```sh
./gradlew check build
python -B -m unittest discover -s tests
./gradlew -I tests/keep-inventory.gradle runGameTestServer
./gradlew -I tests/forge-client-smoke.gradle runClient
```

GameTest 验证死亡保留、无电飞行与耐久保护、无线接入点绑定；最后一条命令需要图形环境，完成着色器检查后客户端会退出。发布用 Jar 在 `build/libs/`。如修改了配方、方块状态或掉落表，运行 `./gradlew runData` 更新 `src/generated/forge1201/`。

Mapping Names:
============
By default, the MDK is configured to use the official mapping names from Mojang for methods and fields 
in the Minecraft codebase. These names are covered by a specific license. All modders should be aware of this
license. For the latest license text, refer to the mapping file itself, or the reference copy here:
https://github.com/NeoForged/NeoForm/blob/main/Mojang.md
