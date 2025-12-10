package com.example.servlet;

import com.example.model.Video_23110101;
import com.example.service.CategoryService_23110101;
import com.example.service.FavoriteService_23110101;
import com.example.service.ShareService_23110101;
import com.example.service.VideoService_23110101;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/videos/by-category")
public class VideosByCategoryServlet_23110101 extends HttpServlet {
    private VideoService_23110101 videoService = new VideoService_23110101();
    private CategoryService_23110101 categoryService = new CategoryService_23110101();
    private ShareService_23110101 shareService = new ShareService_23110101(); 
    private FavoriteService_23110101 favoriteService = new FavoriteService_23110101(); 

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        // FIX LỖI: Kiểm tra null và NumberFormatException trước khi parse
        String categoryIdStr = req.getParameter("categoryId");
        Integer categoryId = null;

        if (categoryIdStr != null && !categoryIdStr.trim().isEmpty()) {
            try {
                categoryId = Integer.parseInt(categoryIdStr);
            } catch (NumberFormatException e) {
                // Nếu không phải là số hợp lệ, categoryId sẽ vẫn là null
            }
        }

        // Xử lý khi categoryId không tồn tại hoặc không hợp lệ
        if (categoryId == null) {
            // Chuyển hướng về trang chủ hoặc trang danh sách (tùy chọn)
            resp.sendRedirect(req.getContextPath() + "/home"); 
            return;
        }

        // Logic chính
        List<Video_23110101> videos = videoService.findByCategoryId(categoryId);
        String categoryName = categoryService.findById(categoryId).getCategoryname();
        long videoCount = videoService.countByCategoryId(categoryId);

        for (Video_23110101 video : videos) {
            req.setAttribute("shares_" + video.getVideoId(), shareService.countByVideoId(video.getVideoId()));
            req.setAttribute("likes_" + video.getVideoId(), favoriteService.countByVideoId(video.getVideoId()));
        }

        req.setAttribute("videos", videos);
        req.setAttribute("categoryName", categoryName);
        req.setAttribute("videoCount", videoCount);
        req.getRequestDispatcher("/views/user/videos-by-category.jsp").forward(req, resp);
    }
}