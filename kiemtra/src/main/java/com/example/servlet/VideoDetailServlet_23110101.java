package com.example.servlet;

import com.example.model.Category_23110101;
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

@WebServlet("/video/detail")
public class VideoDetailServlet_23110101 extends HttpServlet {
    private VideoService_23110101 videoService = new VideoService_23110101();
    private CategoryService_23110101 categoryService = new CategoryService_23110101();
    private ShareService_23110101 shareService = new ShareService_23110101();
    private FavoriteService_23110101 favoriteService = new FavoriteService_23110101();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // FIX: Sửa tên tham số từ videold -> videoId
        String videoId = req.getParameter("videoId"); 
        
        // FIX: Sửa findByVideold -> findByVideoId
        Video_23110101 video = videoService.findByVideoId(videoId); 
        
        // FIX LỖI ÁNH XẠ: Sửa video.getCategoryId() -> video.getCategory().getCategoryId()
        Category_23110101 category = categoryService.findById(video.getCategory().getCategoryId());
        
        // FIX: Sửa countByVideold -> countByVideoId (giả định Service)
        long shares = shareService.countByVideoId(videoId); 
        long likes = favoriteService.countByVideoId(videoId);

        req.setAttribute("video", video);
        req.setAttribute("categoryName", category.getCategoryname());
        req.setAttribute("shares", shares);
        req.setAttribute("likes", likes);
        req.getRequestDispatcher("/views/user/video-detail.jsp").forward(req, resp);
    }
}