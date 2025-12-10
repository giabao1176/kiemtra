package com.example.model;

import javax.persistence.*;

@Entity
@Table(name = "Videos")
@NamedQueries({
    @NamedQuery(name = "Video_23110101.findAll", query = "SELECT v FROM Video_23110101 v"),
    @NamedQuery(name = "Video_23110101.count", query = "SELECT COUNT(v) FROM Video_23110101 v")
})
public class Video_23110101 {

    @Id
    @Column(name = "VideoId") // Tên cột trong Database là VideoId (chữ I in hoa)
    private String videoId;   // Tên biến Java chuẩn: videoId (chữ I in hoa)

    @Column(name = "Title")
    private String title;

    @Column(name = "Poster")
    private String poster;

    @Column(name = "Views")
    private Integer views;

    @Column(name = "Description")
    private String description;

    @Column(name = "Active")
    private Boolean active;

    // Quan hệ Many-To-One thay vì chỉ lưu ID
    @ManyToOne 
    @JoinColumn(name = "CategoryId") 
    private Category_23110101 category;

    // --- GETTERS & SETTERS (Tự động sinh theo chuẩn JavaBean) ---

    // Getter chuẩn: getVideoId (chữ I) - Khớp với Servlet
    public String getVideoId() { 
        return videoId; 
    }
    
    public void setVideoId(String videoId) { 
        this.videoId = videoId; 
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }

    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public Category_23110101 getCategory() { return category; }
    public void setCategory(Category_23110101 category) { this.category = category; }
}