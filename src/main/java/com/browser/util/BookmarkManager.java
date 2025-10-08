package com.browser.util;

import com.browser.model.Bookmark;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 书签管理器
 */
public class BookmarkManager {
    
    private static final String BOOKMARKS_FILE = "bookmarks.json";
    private List<Bookmark> bookmarks;
    private ObjectMapper objectMapper;
    
    public BookmarkManager() {
        this.bookmarks = new ArrayList<>();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        loadBookmarks();
    }
    
    public void addBookmark(String title, String url) {
        Bookmark bookmark = new Bookmark(title, url);
        if (!bookmarks.contains(bookmark)) {
            bookmarks.add(bookmark);
            saveBookmarks();
        }
    }
    
    public void removeBookmark(String url) {
        bookmarks.removeIf(bookmark -> url.equals(bookmark.getUrl()));
        saveBookmarks();
    }
    
    public boolean isBookmarked(String url) {
        return bookmarks.stream().anyMatch(bookmark -> url.equals(bookmark.getUrl()));
    }
    
    public List<Bookmark> getAllBookmarks() {
        return new ArrayList<>(bookmarks);
    }
    
    public List<Bookmark> searchBookmarks(String query) {
        String lowerQuery = query.toLowerCase();
        return bookmarks.stream()
                .filter(bookmark -> 
                    bookmark.getTitle().toLowerCase().contains(lowerQuery) ||
                    bookmark.getUrl().toLowerCase().contains(lowerQuery))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    private void loadBookmarks() {
        File file = new File(BOOKMARKS_FILE);
        if (file.exists()) {
            try {
                TypeReference<List<Bookmark>> typeRef = new TypeReference<List<Bookmark>>() {};
                bookmarks = objectMapper.readValue(file, typeRef);
            } catch (IOException e) {
                System.err.println("加载书签失败: " + e.getMessage());
                bookmarks = new ArrayList<>();
            }
        }
    }
    
    private void saveBookmarks() {
        try {
            objectMapper.writeValue(new File(BOOKMARKS_FILE), bookmarks);
        } catch (IOException e) {
            System.err.println("保存书签失败: " + e.getMessage());
        }
    }
}