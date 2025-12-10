package com.example.model;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "Shares")
public class Share_23110101 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ShareId")
    private Integer shareId;

    @Column(name = "Emails")
    private String emails;

    @Column(name = "SharedDate")
    private Date sharedDate;

    @Column(name = "Username")
    private String username;

    // FIX TYPO: Sửa từ Videold (l) thành VideoId (I)
    @Column(name = "VideoId") 
    private String videoId; // Sửa tên biến: videold -> videoId

    public Integer getShareId() { return shareId; }
    public void setShareId(Integer shareId) { this.shareId = shareId; }
    public String getEmails() { return emails; }
    public void setEmails(String emails) { this.emails = emails; }
    public Date getSharedDate() { return sharedDate; }
    public void setSharedDate(Date sharedDate) { this.sharedDate = sharedDate; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    // FIX TYPO: Sửa Getter/Setter
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }
}