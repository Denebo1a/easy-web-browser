# JavaFX Web Browser

一个基于JavaFX开发的现代化网页浏览器应用程序，具备完整的浏览器功能和现代化的用户界面。

## 功能特性

### 🌐 核心浏览功能
- **网页浏览**: 支持加载和显示网页内容
- **JavaScript执行**: 完整支持JavaScript运行
- **地址栏**: 智能地址栏，支持URL和搜索关键词
- **导航控制**: 前进、后退、刷新、主页按钮

### 📑 标签页管理
- **多标签页**: 支持同时打开多个网页标签
- **标签页关闭**: 可关闭单个标签页
- **动态标题**: 标签页标题自动更新为网页标题

### ⭐ 书签功能
- **添加书签**: 一键收藏当前网页
- **书签管理**: 自动保存和加载书签
- **书签状态**: 实时显示当前页面书签状态

### 🎨 现代化界面
- **响应式布局**: 自适应不同窗口尺寸
- **现代化设计**: 简洁美观的用户界面
- **工具栏**: 集成所有常用功能按钮

### ⌨️ 键盘快捷键
- `Ctrl + T`: 新建标签页
- `Ctrl + W`: 关闭当前标签页
- `Ctrl + R`: 刷新页面
- `Ctrl + L`: 聚焦地址栏
- `Ctrl + +`: 放大页面
- `Ctrl + -`: 缩小页面
- `Ctrl + 0`: 重置缩放

### 🔍 页面缩放
- **放大缩小**: 支持页面内容缩放
- **缩放重置**: 一键恢复默认缩放比例
- **快捷键支持**: 键盘快捷键控制缩放

## 技术架构

### 开发环境
- **Java版本**: Java 21.0.8+
- **GUI框架**: JavaFX 21.0.2
- **构建工具**: Maven
- **JSON处理**: Jackson 2.17.0

### 项目结构
```
src/main/java/
├── com/browser/
│   ├── WebBrowserApp.java          # 主应用程序类
│   ├── ui/
│   │   └── MainWindow.java         # 主窗口界面
│   ├── model/
│   │   ├── BrowserTab.java         # 浏览器标签页模型
│   │   └── Bookmark.java           # 书签模型
│   └── util/
│       └── BookmarkManager.java    # 书签管理器
└── module-info.java                # 模块信息
```

## 安装与运行

### 前置要求

1. **Java 21.0.8+**: 确保安装了JDK 21或更高版本
2. **JavaFX 21**: 需要JavaFX运行时库
3. **Maven 3.6+**: 用于依赖管理和构建

### 快速开始

#### 方法一：使用Maven运行（推荐）

```bash
# 克隆项目
git clone <repository-url>
cd web-browser

# 使用Maven编译并运行
mvn clean javafx:run
```

#### 方法二：手动编译运行

1. **设置JavaFX环境**
   ```bash
   # Windows
   setup-javafx.bat
   
   # 或手动下载JavaFX 21 SDK并解压到lib目录
   ```

2. **编译并运行**
   ```bash
   # Windows
   compile-and-run.bat
   
   # Linux/Mac
   chmod +x run.sh
   ./run.sh
   ```

### JavaFX安装指南

如果遇到JavaFX相关错误，请选择以下方案之一：

1. **下载JavaFX SDK**
   - 访问 [OpenJFX官网](https://openjfx.io/)
   - 下载JavaFX 21 SDK
   - 解压并将lib目录下的JAR文件复制到项目的lib文件夹

2. **使用包含JavaFX的JDK**
   - Azul Zulu JDK with JavaFX
   - BellSoft Liberica JDK Full
   - Oracle JDK (商业版)

3. **Maven依赖下载**
   ```bash
   mvn dependency:copy-dependencies -DoutputDirectory=lib
   ```

### 打包应用
```bash
mvn clean package
```

## 使用说明

### 基本操作
1. **启动应用**: 运行程序后会自动打开主窗口
2. **浏览网页**: 在地址栏输入网址或搜索关键词，按回车访问
3. **新建标签**: 点击"+"按钮或使用Ctrl+T快捷键
4. **添加书签**: 点击"★"按钮收藏当前页面
5. **页面缩放**: 使用Ctrl+加号/减号调整页面大小

### 高级功能
- **智能搜索**: 地址栏支持直接搜索，会自动跳转到百度搜索
- **历史记录**: 支持前进后退浏览历史
- **响应式界面**: 窗口大小改变时界面自动适配

## 开发说明

### 核心组件
- **MainWindow**: 主窗口类，负责界面布局和事件处理
- **BrowserTab**: 标签页模型，封装WebView和相关操作
- **BookmarkManager**: 书签管理，支持持久化存储

### 扩展开发
项目采用模块化设计，可以轻松扩展新功能：
- 添加新的UI组件到`ui`包
- 扩展数据模型到`model`包
- 添加工具类到`util`包

## 许可证

本项目采用MIT许可证，详见LICENSE文件。

## 贡献

欢迎提交Issue和Pull Request来改进这个项目。

---

**注意**: 本浏览器基于JavaFX WebView组件，继承了其所有功能和限制。建议在支持JavaFX的环境中运行。