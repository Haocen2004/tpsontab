# tpsontab

一个纯服务端 Forge 1.20.1 Mod：
- 统计服务器 TPS 和 MSPT
- 通过玩家 Tab 列表 footer 实时发送
- 文本格式兼容 Carpet 风格：`TPS: x.x MSPT: y.y`

英文文档请见：`README.md`。

## 功能特性

- 纯服务端可用（客户端无需安装）
- 每 20 tick（约 1 秒）更新一次
- 玩家进入服务器后立即收到当前 TPS/MSPT
- 根据 MSPT 自动着色显示数值

## 环境要求

- Minecraft: 1.20.1
- Forge: 47.4.17（或同大版本兼容）
- Java: 17

## 显示格式

Tab footer 文本格式：

`TPS: %.1f MSPT: %.1f`

示例：

`TPS: 20.0 MSPT: 12.3`

兼容匹配规则：

```java
Pattern.compile("TPS: (?<tps>[0-9]+[\\.,][0-9]) MSPT: (?<mspt>[0-9]+[\\.,][0-9])")
```

## 颜色规则

数值颜色按 MSPT 分段：

- MSPT >= 45: `RED`
- MSPT >= 35: `YELLOW`
- MSPT >= 20: `GREEN`
- MSPT >= 0: `DARK_GREEN`

标签 `TPS:` 与 `MSPT:` 使用灰色。

## 构建

Windows PowerShell:

```powershell
./gradlew build
```

仅编译源码：

```powershell
./gradlew compileJava
```

## 运行开发服务器

```powershell
./gradlew runServer
```

首次运行会自动下载依赖，耗时较长。

## 安装到服务端

1. 执行 `./gradlew build`
2. 将生成的 jar 放入服务器 `mods` 目录
3. 启动 Forge 服务端

## 已知限制

- 本 Mod 会发送 Tab header/footer 数据包。若其他 Mod 同时修改 Tab header/footer，可能出现覆盖（取决于发送顺序）。

## 许可证

MIT
