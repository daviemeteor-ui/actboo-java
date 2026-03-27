package com.actboo.saas.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
@TableName("ad_material")
public class AdMaterial {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private Long orgId; private String name;
    private Integer type; private String url; private String thumbUrl; private String tags;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public Long getOrgId(){return orgId;} public void setOrgId(Long v){orgId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public Integer getType(){return type;} public void setType(Integer v){type=v;}
    public String getUrl(){return url;} public void setUrl(String v){url=v;}
    public String getThumbUrl(){return thumbUrl;} public void setThumbUrl(String v){thumbUrl=v;}
    public String getTags(){return tags;} public void setTags(String v){tags=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
