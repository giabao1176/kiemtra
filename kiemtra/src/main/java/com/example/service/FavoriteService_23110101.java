package com.example.service;

import com.example.dao.FavoriteDao_23110101;

public class FavoriteService_23110101 {
    private FavoriteDao_23110101 dao = new FavoriteDao_23110101();

    // FIX: Sửa tên phương thức và tham số từ countByVideold -> countByVideoId
    public long countByVideoId(String videoId) {
        // Giả định FavoriteDao có phương thức countByVideoId
        return dao.countByVideoId(videoId); 
    }
}