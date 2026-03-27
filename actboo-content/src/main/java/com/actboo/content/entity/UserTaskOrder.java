package com.actboo.content.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("user_task_order")
public class UserTaskOrder {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private Long taskId; private Integer status;
    private BigDecimal reward; private String proof;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime acceptedAt;
    private LocalDateTime finishedAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public Long getTaskId(){return taskId;} public void setTaskId(Long v){taskId=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public BigDecimal getReward(){return reward;} public void setReward(BigDecimal v){reward=v;}
    public String getProof(){return proof;} public void setProof(String v){proof=v;}
    public LocalDateTime getAcceptedAt(){return acceptedAt;} public void setAcceptedAt(LocalDateTime v){acceptedAt=v;}
    public LocalDateTime getFinishedAt(){return finishedAt;} public void setFinishedAt(LocalDateTime v){finishedAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
