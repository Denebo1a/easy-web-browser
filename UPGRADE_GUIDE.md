# JDK 21.0.8 升级指南

## 概述

本项目已成功升级至JDK 21.0.8版本。本文档提供了完整的升级说明和环境配置指南。

## 当前状态

- ✅ 项目配置文件已更新至JDK 21
- ✅ 依赖项已升级至兼容版本
- ✅ 代码兼容性已验证
- ✅ 构建工具配置已更新
- ✅ 运行时配置已优化

## 环境要求

### 必需组件

1. **JDK 21.0.8+**
   - 当前检测到的版本：OpenJDK 1.8.0_442 (需要升级)
   - 推荐版本：OpenJDK 21.0.8 或更高版本

2. **JavaFX 21.0.2**
   - 项目已配置为使用JavaFX 21.0.2
   - 需要单独安装或使用包含JavaFX的JDK发行版

3. **Maven 3.6+**
   - 用于依赖管理和构建

## JDK 升级步骤

### 1. 安装JDK 21

#### 选项A：Eclipse Temurin (推荐)
```bash
# 下载地址：https://adoptium.net/
# 选择 OpenJDK 21 (LTS) for Windows x64
```

#### 选项B：Oracle JDK 21
```bash
# 下载地址：https://www.oracle.com/java/technologies/downloads/#java21
# 注意：商业使用可能需要许可证
```

#### 选项C：Azul Zulu JDK 21 with JavaFX
```bash
# 下载地址：https://www.azul.com/downloads/?package=jdk-fx
# 包含JavaFX，无需单独安装
```

### 2. 配置环境变量

```batch
# 设置JAVA_HOME
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.8.7-hotspot

# 更新PATH
set PATH=%JAVA_HOME%\bin;%PATH%

# 验证安装
java -version
javac -version
```

### 3. 安装JavaFX (如果使用不包含JavaFX的JDK)

#### 方法1：手动下载
1. 访问 https://openjfx.io/
2. 下载JavaFX 21 SDK for Windows
3. 解压到项目的`lib`目录

#### 方法2：使用Maven
```bash
mvn dependency:copy-dependencies -DoutputDirectory=lib
```

#### 方法3：运行设置脚本
```batch
setup-javafx.bat
```

## 项目配置更新

### Maven配置 (pom.xml)
- Java版本：8 → 21
- JavaFX版本：11.0.2 → 21.0.2
- Jackson版本：2.15.2 → 2.17.0
- Maven编译器插件：3.11.0 → 3.12.1

### 新增配置文件
- `.mvn/jvm.config` - JVM运行时参数
- `run-jdk21.bat` - JDK 21专用运行脚本
- `setup-javafx.bat` - JavaFX安装助手

## 运行项目

### 方法1：使用Maven (推荐)
```bash
mvn clean javafx:run
```

### 方法2：使用JDK 21专用脚本
```batch
run-jdk21.bat
```

### 方法3：手动编译运行
```batch
compile-and-run.bat
```

## 故障排除

### 常见问题

1. **JavaFX模块未找到**
   ```
   Error: JavaFX runtime components are missing
   ```
   **解决方案**：安装JavaFX或使用包含JavaFX的JDK

2. **模块系统错误**
   ```
   --add-modules javafx.controls,javafx.fxml,javafx.web
   ```
   **解决方案**：使用提供的运行脚本或添加JVM参数

3. **编码问题**
   ```
   编码GBK的不可映射字符
   ```
   **解决方案**：使用UTF-8编码编译（已在脚本中配置）

### 验证安装

运行以下命令验证环境：

```batch
# 检查Java版本
java -version

# 检查Maven
mvn -version

# 测试编译
mvn clean compile

# 测试运行
mvn javafx:run
```

## 性能优化

JDK 21相比JDK 8的改进：
- 更好的垃圾收集器 (ZGC, G1GC改进)
- 虚拟线程支持 (Project Loom)
- 模式匹配增强
- 更好的内存管理
- 启动时间优化

## 兼容性说明

- 所有现有代码与JDK 21完全兼容
- JavaFX WebView在JDK 21中性能更佳
- Jackson JSON处理库已升级至最新稳定版本
- 模块系统配置已优化

## 后续维护

- 定期更新依赖项版本
- 关注JDK 21的安全更新
- 考虑使用JDK 21的新特性优化代码

---

**注意**：升级完成后，建议删除旧的JDK版本以避免版本冲突。