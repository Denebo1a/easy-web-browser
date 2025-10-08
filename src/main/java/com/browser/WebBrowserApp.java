package com.browser;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.browser.ui.MainWindow;

/**
 * JavaFX Web Browser Application
 * 现代化的网页浏览器应用程序
 */
public class WebBrowserApp extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        try {
            MainWindow mainWindow = new MainWindow();
            Scene scene = new Scene(mainWindow.getRoot(), 1200, 800);
            
            // 设置窗口属性
            primaryStage.setTitle("JavaFX Web Browser");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            
            // 显示窗口
            primaryStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}