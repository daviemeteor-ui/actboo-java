package com.actboo.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
@TableName("user_organization")
public class UserOrganization {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private String orgName;
    private String contact; private String contactPhone;
    private Long branchId; private Integer status;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public String getOrgName(){return orgName;} public void setOrgName(String v){orgName=v;}
    public String getContact(){return contact;} public void setContact(String v){contact=v;}
    public String getContactPhone(){return contactPhone;} public void setContactPhone(String v){contactPhone=v;}
    public Long getBranchId(){return branchId;} public void setBranchId(Long v){branchId=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
