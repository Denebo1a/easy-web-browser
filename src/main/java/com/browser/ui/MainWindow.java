package com.browser.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import com.browser.model.BrowserTab;
import com.browser.util.BookmarkManager;

import java.util.ArrayList;
import java.util.List;

/**
 * 主窗口类 - 实现现代浏览器界面
 */
public class MainWindow {
    
    private BorderPane root;
    private ToolBar navigationBar;
    private TabPane tabPane;
    private BookmarkManager bookmarkManager;
    private List<BrowserTab> browserTabs;
    
    // 导航控件
    private Button backButton;
    private Button forwardButton;
    private Button refreshButton;
    private Button homeButton;
    private TextField addressBar;
    private Button goButton;
    private Button bookmarkButton;
    private Button newTabButton;
    
    public MainWindow() {
        browserTabs = new ArrayList<>();
        bookmarkManager = new BookmarkManager();
        initializeUI();
        setupResponsiveLayout();
        createNewTab("https://www.baidu.com");
    }
    
    private void initializeUI() {
        root = new BorderPane();
        
        // 创建导航栏
        createNavigationBar();
        
        // 创建标签页容器
        createTabPane();
        
        // 设置布局
        root.setTop(navigationBar);
        root.setCenter(tabPane);
        
        // 应用样式
        applyStyles();
    }
    
    private void createNavigationBar() {
        navigationBar = new ToolBar();
        navigationBar.setPrefHeight(50);
        
        // 创建导航按钮
        backButton = createNavigationButton("←", "后退");
        forwardButton = createNavigationButton("→", "前进");
        refreshButton = createNavigationButton("⟳", "刷新");
        homeButton = createNavigationButton("⌂", "主页");
        
        // 创建地址栏
        addressBar = new TextField();
        addressBar.setPromptText("输入网址或搜索内容...");
        addressBar.setPrefWidth(600);
        HBox.setHgrow(addressBar, Priority.ALWAYS);
        
        // 创建功能按钮
        goButton = createNavigationButton("→", "访问");
        bookmarkButton = createNavigationButton("★", "书签");
        newTabButton = createNavigationButton("+", "新标签页");
        
        // 设置按钮事件
        setupNavigationEvents();
        
        // 添加到工具栏
        navigationBar.getItems().addAll(
            backButton, forwardButton, refreshButton, homeButton,
            new Separator(),
            addressBar, goButton,
            new Separator(),
            bookmarkButton, newTabButton
        );
    }
    
    private Button createNavigationButton(String text, String tooltip) {
        Button button = new Button(text);
        button.setTooltip(new Tooltip(tooltip));
        button.setPrefSize(35, 35);
        button.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        return button;
    }
    
    private void setupNavigationEvents() {
        // 后退按钮
        backButton.setOnAction(e -> {
            BrowserTab currentTab = getCurrentTab();
            if (currentTab != null) {
                currentTab.goBack();
            }
        });
        
        // 前进按钮
        forwardButton.setOnAction(e -> {
            BrowserTab currentTab = getCurrentTab();
            if (currentTab != null) {
                currentTab.goForward();
            }
        });
        
        // 刷新按钮
        refreshButton.setOnAction(e -> {
            BrowserTab currentTab = getCurrentTab();
            if (currentTab != null) {
                currentTab.refresh();
            }
        });
        
        // 主页按钮
        homeButton.setOnAction(e -> {
            navigateToUrl("https://www.baidu.com");
        });
        
        // 地址栏回车事件
        addressBar.setOnAction(e -> navigateToUrl(addressBar.getText()));
        
        // 访问按钮
        goButton.setOnAction(e -> navigateToUrl(addressBar.getText()));
        
        // 书签按钮
        bookmarkButton.setOnAction(e -> toggleBookmark());
        
        // 新标签页按钮
        newTabButton.setOnAction(e -> createNewTab("https://www.baidu.com"));
        
        // 添加键盘快捷键支持
        setupKeyboardShortcuts();
    }
    
    private void setupKeyboardShortcuts() {
        // 设置键盘快捷键
        root.setOnKeyPressed(e -> {
            if (e.isControlDown()) {
                switch (e.getCode()) {
                    case T:
                        createNewTab("https://www.baidu.com");
                        break;
                    case W:
                        Tab currentTab = tabPane.getSelectionModel().getSelectedItem();
                        if (currentTab != null && tabPane.getTabs().size() > 1) {
                            tabPane.getTabs().remove(currentTab);
                        }
                        break;
                    case R:
                        BrowserTab browserTab = getCurrentTab();
                        if (browserTab != null) {
                            browserTab.refresh();
                        }
                        break;
                    case L:
                        addressBar.requestFocus();
                        addressBar.selectAll();
                        break;
                    case PLUS:
                    case EQUALS:
                        BrowserTab tab = getCurrentTab();
                        if (tab != null) {
                            tab.zoomIn();
                        }
                        break;
                    case MINUS:
                        BrowserTab tabOut = getCurrentTab();
                        if (tabOut != null) {
                            tabOut.zoomOut();
                        }
                        break;
                    case DIGIT0:
                        BrowserTab tabReset = getCurrentTab();
                        if (tabReset != null) {
                            tabReset.resetZoom();
                        }
                        break;
                }
            }
        });
    }
    
    private void setupResponsiveLayout() {
        // 监听窗口大小变化，实现响应式布局
        root.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double width = newWidth.doubleValue();
            
            // 根据窗口宽度调整地址栏宽度
            if (width < 800) {
                addressBar.setPrefWidth(width * 0.4);
            } else if (width < 1200) {
                addressBar.setPrefWidth(width * 0.5);
            } else {
                addressBar.setPrefWidth(width * 0.6);
            }
            
            // 小屏幕时隐藏部分按钮文本
            if (width < 600) {
                backButton.setText("←");
                forwardButton.setText("→");
                refreshButton.setText("⟳");
                homeButton.setText("⌂");
            }
        });
        
        // 监听窗口高度变化
        root.heightProperty().addListener((obs, oldHeight, newHeight) -> {
            double height = newHeight.doubleValue();
            
            // 确保最小高度
            if (height < 400) {
                navigationBar.setPrefHeight(40);
            } else {
                navigationBar.setPrefHeight(50);
            }
        });
    }
    
    private void createTabPane() {
        tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.ALL_TABS);
        
        // 标签页选择事件
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            if (newTab != null) {
                BrowserTab browserTab = getBrowserTabByTab((Tab) newTab);
                if (browserTab != null) {
                    updateAddressBar(browserTab.getCurrentUrl());
                }
            }
        });
    }
    
    public void createNewTab(String url) {
        BrowserTab browserTab = new BrowserTab(url);
        browserTabs.add(browserTab);
        
        Tab tab = new Tab();
        tab.setText("新标签页");
        tab.setContent(browserTab.getWebView());
        
        // 标签页关闭事件
        tab.setOnClosed(e -> {
            browserTabs.remove(browserTab);
            if (browserTabs.isEmpty()) {
                createNewTab("https://www.baidu.com");
            }
        });
        
        // 监听页面标题变化
        browserTab.getWebEngine().titleProperty().addListener((obs, oldTitle, newTitle) -> {
            if (newTitle != null && !newTitle.isEmpty()) {
                tab.setText(newTitle.length() > 20 ? newTitle.substring(0, 20) + "..." : newTitle);
            }
        });
        
        // 监听URL变化
        browserTab.getWebEngine().locationProperty().addListener((obs, oldUrl, newUrl) -> {
            if (getCurrentTab() == browserTab) {
                updateAddressBar(newUrl);
            }
        });
        
        tabPane.getTabs().add(tab);
        tabPane.getSelectionModel().select(tab);
    }
    
    private void navigateToUrl(String url) {
        BrowserTab currentTab = getCurrentTab();
        if (currentTab != null) {
            // 简单的URL处理
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                if (url.contains(".")) {
                    url = "https://" + url;
                } else {
                    url = "https://www.baidu.com/s?wd=" + url;
                }
            }
            currentTab.navigate(url);
        }
    }
    
    private void toggleBookmark() {
        BrowserTab currentTab = getCurrentTab();
        if (currentTab != null) {
            String url = currentTab.getCurrentUrl();
            String title = currentTab.getWebEngine().getTitle();
            
            if (bookmarkManager.isBookmarked(url)) {
                bookmarkManager.removeBookmark(url);
                bookmarkButton.setStyle("-fx-text-fill: black;");
            } else {
                bookmarkManager.addBookmark(title != null ? title : url, url);
                bookmarkButton.setStyle("-fx-text-fill: gold;");
            }
        }
    }
    
    private void updateAddressBar(String url) {
        if (url != null) {
            addressBar.setText(url);
            
            // 更新书签按钮状态
            if (bookmarkManager.isBookmarked(url)) {
                bookmarkButton.setStyle("-fx-text-fill: gold;");
            } else {
                bookmarkButton.setStyle("-fx-text-fill: black;");
            }
        }
    }
    
    private BrowserTab getCurrentTab() {
        Tab selectedTab = tabPane.getSelectionModel().getSelectedItem();
        return getBrowserTabByTab(selectedTab);
    }
    
    private BrowserTab getBrowserTabByTab(Tab tab) {
        if (tab == null) return null;
        
        for (BrowserTab browserTab : browserTabs) {
            if (browserTab.getWebView() == tab.getContent()) {
                return browserTab;
            }
        }
        return null;
    }
    
    private void applyStyles() {
        // 设置整体样式
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // 导航栏样式
        navigationBar.setStyle(
            "-fx-background-color: #ffffff; " +
            "-fx-border-color: #e0e0e0; " +
            "-fx-border-width: 0 0 1 0; " +
            "-fx-padding: 5;"
        );
        
        // 地址栏样式
        addressBar.setStyle(
            "-fx-background-color: #ffffff; " +
            "-fx-border-color: #cccccc; " +
            "-fx-border-radius: 4; " +
            "-fx-background-radius: 4; " +
            "-fx-padding: 8; " +
            "-fx-font-size: 14px;"
        );
        
        // 标签页样式
        tabPane.setStyle(
            "-fx-background-color: #f5f5f5; " +
            "-fx-tab-min-width: 150; " +
            "-fx-tab-max-width: 200;"
        );
    }
    
    public BorderPane getRoot() {
        return root;
    }
}