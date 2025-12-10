package com.example.dao;

import com.example.model.Share_23110101;
import javax.persistence.TypedQuery;

public class ShareDao_23110101 extends AbstractDao_23110101<Share_23110101> {
    public ShareDao_23110101() {
        super(Share_23110101.class);
    }

    // FIX: Sửa tên phương thức từ countByVideold -> countByVideoId
    public long countByVideoId(String videoId) {
        // FIX: Sửa tên thuộc tính trong JQL và tham số từ videold -> videoId
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(s) FROM Share_23110101 s WHERE s.videoId = :videoId", Long.class);
        query.setParameter("videoId", videoId);
        return query.getSingleResult();
    }
}