package com.actboo.content.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
@TableName("content_article")
public class ContentArticle {
    @TableId(type=IdType.AUTO) private Long id;
    private String title; private String content; private String cover;
    private Integer type; private String videoUrl; private String category;
    private Integer status; private Long viewCount; private Long likeCount;
    private Long authorId; private LocalDateTime publishedAt;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getContent(){return content;} public void setContent(String v){content=v;}
    public String getCover(){return cover;} public void setCover(String v){cover=v;}
    public Integer getType(){return type;} public void setType(Integer v){type=v;}
    public String getVideoUrl(){return videoUrl;} public void setVideoUrl(String v){videoUrl=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public Long getViewCount(){return viewCount;} public void setViewCount(Long v){viewCount=v;}
    public Long getLikeCount(){return likeCount;} public void setLikeCount(Long v){likeCount=v;}
    public Long getAuthorId(){return authorId;} public void setAuthorId(Long v){authorId=v;}
    public LocalDateTime getPublishedAt(){return publishedAt;} public void setPublishedAt(LocalDateTime v){publishedAt=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
