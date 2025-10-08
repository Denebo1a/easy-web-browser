# JavaFX Web Browser 故障排除指南

## 当前状态

✅ **编译成功** - 项目已成功升级到JDK 21.0.8并能正常编译  
❌ **运行时错误** - 遇到JavaFX图形管道初始化问题

## 问题诊断

### 1. 编译问题 (已解决)
- **问题**: JavaFX和Jackson库找不到
- **解决方案**: 
  - 下载了Jackson库到 `lib/` 目录
  - 更新了 `compile-and-run.bat` 脚本的classpath配置
  - 修复了Maven JVM配置

### 2. 运行时图形问题 (当前问题)
**错误信息**:
```
Graphics Device initialization failed for: d3d, sw
Error initializing QuantumRenderer: no suitable pipeline found
java.lang.RuntimeException: No toolkit found
```

**原因分析**:
- JavaFX无法初始化图形渲染管道
- 可能是显卡驱动或系统图形环境问题
- Windows环境下的JavaFX图形支持问题

## 解决方案

### 方案1: 使用软件渲染 (推荐)
运行 `run-with-software-rendering.bat`:
```batch
java -Dprism.order=sw -Dprism.allowhidpi=false ...
```

### 方案2: 使用Maven运行
```bash
mvn clean compile
mvn javafx:run
```

### 方案3: 检查系统环境
1. 更新显卡驱动
2. 确保Windows图形服务正常运行
3. 检查是否在虚拟机或远程桌面环境中

### 方案4: 使用无头模式测试
运行 `run-headless.bat` 进行应用逻辑测试

## 可用的运行脚本

1. **compile-and-run.bat** - 标准编译运行
2. **run-with-software-rendering.bat** - 软件渲染模式
3. **run-headless.bat** - 无头模式测试
4. **run-jdk21.bat** - JDK 21专用运行脚本
5. **download-jackson.bat** - 下载Jackson依赖

## 环境要求

- ✅ JDK 21.0.8+ (已安装)
- ✅ JavaFX 21 库 (已配置)
- ✅ Jackson 2.17.0 (已下载)
- ❌ 图形环境支持 (需要解决)

## 下一步建议

1. 尝试使用软件渲染模式运行
2. 如果仍有问题，考虑使用包含JavaFX的JDK发行版 (如Liberica JDK)
3. 检查系统图形环境和驱动程序
4. 考虑在不同的运行环境中测试

## 技术细节

- **编译器**: Maven 3.12.1 with Java 21
- **JavaFX版本**: 21.0.8
- **Jackson版本**: 2.17.0
- **模块配置**: 已正确设置module-path和exports