package com.example.service;

import com.example.dao.VideoDao_23110101;
import com.example.model.Video_23110101;
import java.util.List;

public class VideoService_23110101 {
    private VideoDao_23110101 dao = new VideoDao_23110101();

    public List<Video_23110101> findAllWithPagination(int page) {
        return dao.findAllWithPagination(page, 6);
    }

    public long count() {
        return dao.count();
    }

    // FIX: Sửa tên phương thức từ findByVideold -> findByVideoId
    // Giả định dao.findById() chấp nhận videoId là khóa chính
    public Video_23110101 findByVideoId(String videoId) {
        return dao.findById(videoId); 
    }

    public void create(Video_23110101 video) {
        dao.create(video);
    }

    public void update(Video_23110101 video) {
        dao.update(video);
    }

    // FIX: Sửa tham số từ videold -> videoId
    public void delete(String videoId) {
        dao.delete(videoId);
    }

    public List<Video_23110101> findByCategoryId(Integer categoryId) {
        return dao.findByCategoryId(categoryId);
    }

    public long countByCategoryId(Integer categoryId) {
        return dao.countByCategoryId(categoryId);
    }
}