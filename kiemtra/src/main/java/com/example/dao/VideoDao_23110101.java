package com.example.dao;

import com.example.model.Video_23110101;
import javax.persistence.TypedQuery;
import java.util.List;

public class VideoDao_23110101 extends AbstractDao_23110101<Video_23110101> {
    public VideoDao_23110101() {
        super(Video_23110101.class);
    }

    public List<Video_23110101> findByCategoryId(Integer categoryId) {
        // FIX: Sửa lỗi ánh xạ. Truy cập ID thông qua quan hệ v.category.categoryId
        TypedQuery<Video_23110101> query = em.createQuery("FROM Video_23110101 v WHERE v.category.categoryId = :categoryId", Video_23110101.class);
        query.setParameter("categoryId", categoryId);
        return query.getResultList();
    }

    public long countByCategoryId(Integer categoryId) {
        // FIX: Sửa lỗi ánh xạ. Truy cập ID thông qua quan hệ v.category.categoryId
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(v) FROM Video_23110101 v WHERE v.category.categoryId = :categoryId", Long.class);
        query.setParameter("categoryId", categoryId);
        return query.getSingleResult();
    }
    
    // Lưu ý: Phương thức findById(String id) được gọi bởi Service.findByVideoId 
    // phải được kế thừa từ AbstractDao_23110101 hoặc được định nghĩa ở đây.
}