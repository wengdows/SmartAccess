# Smart Access System / 智能门禁卡系统

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-green.svg)](https://minecraft.net)
[![Fabric](https://img.shields.io/badge/Fabric-Loader%200.16.7+-blue.svg)](https://fabricmc.net)
[![Java](https://img.shields.io/badge/Java-21+-orange.svg)](https://adoptium.net)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

一个为 Minecraft 1.21.11 Fabric 打造的智能门禁安全系统模组。

---

## 这是什么模组？

**Smart Access System（智能门禁卡系统）** 为 Minecraft 引入了一套完整的门禁安全机制：

- 使用可编程的**门禁卡**与**识别器方块**
- 通过**卡密验证**确认身份
- 验证通过后，识别器输出**10 级红石信号**持续 **2 秒**
- 可驱动活塞门、陷阱门、机关等各类红石装置

适合用于建造基地大门、密室入口、红石密码门等需要访问控制的场景。

---

## 功能特性

| 特性 | 说明 |
|------|------|
| 门禁卡物品 | 可自定义卡密，手持右键打开 GUI 设置 |
| 识别器方块 | 放置后右键设置唯一密码，用于验证门禁卡 |
| 卡密验证 | 卡密匹配时识别器激活，不匹配则无反应 |
| 红石联动 | 验证通过后输出 10 级红石信号，持续 2 秒 |
| 合成配方 | 门禁卡与识别器均可在生存模式下合成 |

---

## 使用方法

### 1. 制作门禁卡
通过合成配方获得门禁卡，手持门禁卡右键打开设置界面，输入你想要设置的卡密。

### 2. 放置识别器
将识别器方块放置在你需要控制的位置（例如门边）。右键识别器打开设置界面，设置与门禁卡相同的卡密。

### 3. 验证开门
手持已设置卡密的门禁卡，右键识别器方块。如果卡密匹配，识别器会输出 10 级红石信号，持续 2 秒。

### 4. 连接红石装置
用红石线将识别器连接到活塞门、发射器、陷阱门等装置，即可实现刷卡开门。

---

## 合成配方

### 门禁卡
```
 R
 R
 I
```
- `R` = 红石粉
- `I` = 铁锭

### 识别器
```
 B R I
```
- `B` = 石头按钮
- `R` = 红石粉
- `I` = 铁锭

---

## 安装说明

### 依赖
- Minecraft **1.21.11**
- Fabric Loader **>= 0.16.7**
- Fabric API（对应 1.21.11 版本）
- Java **21 或更高版本**

### 安装步骤
1. 安装 Fabric Loader 1.21.11
2. 将 `smartaccess-1.0.0.jar` 放入 `.minecraft/mods/` 文件夹
3. 确保已安装 Fabric API
4. 启动游戏即可

---

## 下载

预编译的模组文件见 [`release/`](release/) 目录：

- [smartaccess-1.0.0.jar](release/smartaccess-1.0.0.jar) — 模组主文件
- [smartaccess-1.0.0-sources.jar](release/smartaccess-1.0.0-sources.jar) — 源码文件

---

## 技术信息

- 开发语言：Java 21
- 构建工具：Gradle 9.2.1
- 映射：Yarn 1.21.11+build.1
- Fabric Loom：1.15.5

---

## 开源协议

本项目基于 [MIT License](LICENSE) 开源。

---

## 作者

- **wengdows**
- 主页：http://www.github.com/wengdows
- 项目源码：https://github.com/wengdows/SmartAccess
