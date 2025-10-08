package com.browser.model;

import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

/**
 * 浏览器标签页模型类
 */
public class BrowserTab {
    
    private WebView webView;
    private WebEngine webEngine;
    private String currentUrl;
    
    public BrowserTab(String initialUrl) {
        initializeWebView();
        navigate(initialUrl);
    }
    
    private void initializeWebView() {
        webView = new WebView();
        webEngine = webView.getEngine();
        
        // 启用JavaScript
        webEngine.setJavaScriptEnabled(true);
        
        // 监听URL变化
        webEngine.locationProperty().addListener((obs, oldUrl, newUrl) -> {
            currentUrl = newUrl;
        });
        
        // 设置用户代理
        webEngine.setUserAgent(
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
            "(KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36"
        );
        
        // 处理页面加载错误
        webEngine.getLoadWorker().exceptionProperty().addListener((obs, oldException, newException) -> {
            if (newException != null) {
                System.err.println("页面加载错误: " + newException.getMessage());
            }
        });
    }
    
    public void navigate(String url) {
        if (url != null && !url.trim().isEmpty()) {
            currentUrl = url;
            webEngine.load(url);
        }
    }
    
    public void goBack() {
        try {
            webEngine.getHistory().go(-1);
        } catch (IndexOutOfBoundsException e) {
            // 没有历史记录可以后退
        }
    }
    
    public void goForward() {
        try {
            webEngine.getHistory().go(1);
        } catch (IndexOutOfBoundsException e) {
            // 没有历史记录可以前进
        }
    }
    
    public void refresh() {
        webEngine.reload();
    }
    
    public void zoomIn() {
        webView.setZoom(webView.getZoom() * 1.1);
    }
    
    public void zoomOut() {
        webView.setZoom(webView.getZoom() * 0.9);
    }
    
    public void resetZoom() {
        webView.setZoom(1.0);
    }
    
    public WebView getWebView() {
        return webView;
    }
    
    public WebEngine getWebEngine() {
        return webEngine;
    }
    
    public String getCurrentUrl() {
        return currentUrl;
    }
    
    public boolean canGoBack() {
        return webEngine.getHistory().getCurrentIndex() > 0;
    }
    
    public boolean canGoForward() {
        return webEngine.getHistory().getCurrentIndex() < 
               webEngine.getHistory().getEntries().size() - 1;
    }
}