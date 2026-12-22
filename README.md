# FanNoHarmPet

Fabric 服务端模组，默认保护已驯服的狼、猫和鹦鹉。它会阻止其他玩家直接攻击受保护的宠物，也会阻止这些宠物主动攻击玩家。主人仍可以攻击自己的宠物。远程伤害、爆炸和环境伤害不在直接攻击保护范围内。

## 安装

同一个 [FanNoHarmPet-1.0.0.jar](https://github.com/fanlepian1/FanNoHarmPet/releases/download/v1.0.0/FanNoHarmPet-1.0.0.jar) 支持 Minecraft Java 版 26.1、26.1.1、26.1.2、26.2、26.3、26.4 和 26.4.1。

1. 在独立服务器上安装 Java 25 和 Fabric Loader。测试使用 Loader 0.20.1。
2. 将模组 JAR 和与游戏版本匹配的 Fabric API 放入服务器的 `mods` 目录。
3. 重启服务器。客户端无需安装此模组。

## 游戏规则

每种宠物的保护都可单独开关，默认值均为 `true`。

| 宠物 | 开启保护的命令 |
| --- | --- |
| 狼 | `/gamerule fannoharmpet:protect_wolf true` |
| 猫 | `/gamerule fannoharmpet:protect_cat true` |
| 鹦鹉 | `/gamerule fannoharmpet:protect_parrot true` |

将命令末尾的 `true` 改成 `false` 即可关闭对应保护。

## 构建

使用 JDK 25 运行 `./gradlew build`，Windows 使用 `gradlew.bat build`。产物位于 `build/libs/FanNoHarmPet-1.0.0.jar`。

## License

[MIT](LICENSE.txt)
