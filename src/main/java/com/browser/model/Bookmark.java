package com.browser.model;

import java.time.LocalDateTime;

/**
 * 书签模型类
 */
public class Bookmark {
    
    private String title;
    private String url;
    private LocalDateTime createdTime;
    
    public Bookmark() {
        this.createdTime = LocalDateTime.now();
    }
    
    public Bookmark(String title, String url) {
        this.title = title;
        this.url = url;
        this.createdTime = LocalDateTime.now();
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getUrl() {
        return url;
    }
    
    public void setUrl(String url) {
        this.url = url;
    }
    
    public LocalDateTime getCreatedTime() {
        return createdTime;
    }
    
    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Bookmark bookmark = (Bookmark) obj;
        return url != null ? url.equals(bookmark.url) : bookmark.url == null;
    }
    
    @Override
    public int hashCode() {
        return url != null ? url.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return title != null ? title : url;
    }
}