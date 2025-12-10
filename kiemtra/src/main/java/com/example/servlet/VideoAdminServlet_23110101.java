package com.example.servlet;

import com.example.model.Video_23110101;
import com.example.model.Category_23110101; // CẦN THIẾT CHO VIỆC ÁNH XẠ CATEGORY
import com.example.service.VideoService_23110101;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/videos")
public class VideoAdminServlet_23110101 extends HttpServlet {
    private VideoService_23110101 service = new VideoService_23110101();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String videoId = req.getParameter("videoId"); // FIX: Sửa videold -> videoId
        int page = req.getParameter("page") != null ? Integer.parseInt(req.getParameter("page")) : 1;

        if ("edit".equals(action)) {
            // FIX: Sửa findByVideold -> findByVideoId
            Video_23110101 video = service.findByVideoId(videoId); 
            req.setAttribute("video", video);
            req.getRequestDispatcher("/views/admin/video-form.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            service.delete(videoId); // FIX: Sửa videold -> videoId
            // Sửa lỗi chuyển hướng nếu dùng Tomcat trên Linux/Mac
            resp.sendRedirect(req.getContextPath() + "/admin/videos"); 
        } else {
            List<Video_23110101> videos = service.findAllWithPagination(page);
            // Sửa lỗi phân trang: 6 video/trang
            long totalPages = (service.count() + 5) / 6; 
            req.setAttribute("videos", videos);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.getRequestDispatcher("/views/admin/videos.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Video_23110101 video = new Video_23110101();
        
        // FIX: Sửa setVideold -> setVideoId
        String videoId = req.getParameter("videoId");
        video.setVideoId(videoId);
        
        video.setTitle(req.getParameter("title"));
        video.setPoster(req.getParameter("poster"));
        // Thêm xử lý lỗi NumberFormatException
        try {
            video.setViews(Integer.parseInt(req.getParameter("views")));
        } catch (NumberFormatException e) {
            video.setViews(0); // Mặc định views = 0 nếu nhập sai
        }
        
        video.setDescription(req.getParameter("description"));
        // Thêm xử lý lỗi NullPointerException khi parse boolean
        video.setActive(Boolean.parseBoolean(req.getParameter("active"))); 
        
        // FIX LỖI ÁNH XẠ CATEGORY: Thay vì set Integer, ta set đối tượng Category
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        Category_23110101 category = new Category_23110101();
        // Giả định Category_23110101 có setter cho ID
        category.setCategoryId(categoryId); 
        video.setCategory(category); // Thiết lập đối tượng Category cho Video

        // FIX: Sửa findByVideold -> findByVideoId và getVideold -> getVideoId
        if (service.findByVideoId(video.getVideoId()) == null) { 
            service.create(video);
        } else {
            service.update(video);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/videos");
    }
}