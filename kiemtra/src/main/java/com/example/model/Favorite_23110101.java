package com.example.model;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "Favorites")
public class Favorite_23110101 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FavoriteId")
    private Integer favoriteId;

    @Column(name = "LikedDate")
    private Date likedDate;

    // FIX TYPO: Sửa từ Videold (l) thành VideoId (I)
    @Column(name = "VideoId")
    private String videoId; // Sửa tên biến: videold -> videoId

    @Column(name = "Username")
    private String username;

    public Integer getFavoriteId() { return favoriteId; }
    public void setFavoriteId(Integer favoriteId) { this.favoriteId = favoriteId; }
    public Date getLikedDate() { return likedDate; }
    public void setLikedDate(Date likedDate) { this.likedDate = likedDate; }
    
    // FIX TYPO: Sửa Getter/Setter
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}