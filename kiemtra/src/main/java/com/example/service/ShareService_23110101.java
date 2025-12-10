package com.example.service;

import com.example.dao.ShareDao_23110101;

public class ShareService_23110101 {
    private ShareDao_23110101 dao = new ShareDao_23110101();

    // FIX: Sửa tên phương thức và tham số từ countByVideold -> countByVideoId
    public long countByVideoId(String videoId) {
        // Giả định ShareDao có phương thức countByVideoId
        return dao.countByVideoId(videoId); 
    }
}