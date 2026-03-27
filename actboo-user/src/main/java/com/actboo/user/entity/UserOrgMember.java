package com.actboo.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
@TableName("user_org_member")
public class UserOrgMember {
    @TableId(type=IdType.AUTO) private Long id;
    private Long orgId; private Long userId;
    private Integer role; private Integer status;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime joinedAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getOrgId(){return orgId;} public void setOrgId(Long v){orgId=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public Integer getRole(){return role;} public void setRole(Integer v){role=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getJoinedAt(){return joinedAt;} public void setJoinedAt(LocalDateTime v){joinedAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
