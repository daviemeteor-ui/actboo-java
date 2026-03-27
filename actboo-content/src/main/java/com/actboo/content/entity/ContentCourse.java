package com.actboo.content.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("content_course")
public class ContentCourse {
    @TableId(type=IdType.AUTO) private Long id;
    private String title; private String description; private String cover;
    private BigDecimal price; private String category; private Integer status;
    private Long learnCount; private Integer requiredLevel;
    private Long authorId; private LocalDateTime publishedAt;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getCover(){return cover;} public void setCover(String v){cover=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public Long getLearnCount(){return learnCount;} public void setLearnCount(Long v){learnCount=v;}
    public Integer getRequiredLevel(){return requiredLevel;} public void setRequiredLevel(Integer v){requiredLevel=v;}
    public Long getAuthorId(){return authorId;} public void setAuthorId(Long v){authorId=v;}
    public LocalDateTime getPublishedAt(){return publishedAt;} public void setPublishedAt(LocalDateTime v){publishedAt=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
