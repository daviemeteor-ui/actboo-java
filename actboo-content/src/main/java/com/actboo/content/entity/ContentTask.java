package com.actboo.content.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDate; import java.time.LocalDateTime;
@TableName("content_task")
public class ContentTask {
    @TableId(type=IdType.AUTO) private Long id;
    private String title; private String description; private String advertiser;
    private BigDecimal reward; private Integer requiredLevel;
    private Integer quota; private Integer acceptedCount; private Integer status;
    private LocalDate deadline; private LocalDateTime publishedAt;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getAdvertiser(){return advertiser;} public void setAdvertiser(String v){advertiser=v;}
    public BigDecimal getReward(){return reward;} public void setReward(BigDecimal v){reward=v;}
    public Integer getRequiredLevel(){return requiredLevel;} public void setRequiredLevel(Integer v){requiredLevel=v;}
    public Integer getQuota(){return quota;} public void setQuota(Integer v){quota=v;}
    public Integer getAcceptedCount(){return acceptedCount;} public void setAcceptedCount(Integer v){acceptedCount=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDate getDeadline(){return deadline;} public void setDeadline(LocalDate v){deadline=v;}
    public LocalDateTime getPublishedAt(){return publishedAt;} public void setPublishedAt(LocalDateTime v){publishedAt=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
