package com.example.dao;

import com.example.model.Favorite_23110101;
import javax.persistence.TypedQuery;

public class FavoriteDao_23110101 extends AbstractDao_23110101<Favorite_23110101> {
    public FavoriteDao_23110101() {
        super(Favorite_23110101.class);
    }

    // FIX: Sửa tên phương thức từ countByVideold -> countByVideoId
    public long countByVideoId(String videoId) {
        // FIX: Sửa tên thuộc tính trong JQL và tham số từ videold -> videoId
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(f) FROM Favorite_23110101 f WHERE f.videoId = :videoId", Long.class);
        query.setParameter("videoId", videoId);
        return query.getSingleResult();
    }
}