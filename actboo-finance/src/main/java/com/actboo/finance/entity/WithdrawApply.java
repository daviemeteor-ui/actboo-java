package com.actboo.finance.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("withdraw_apply")
public class WithdrawApply {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private BigDecimal amount;
    private String method; private String account; private String realName;
    private Integer status; private String rejectReason; private Long operatorId;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime appliedAt;
    private LocalDateTime settledAt;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public String getMethod(){return method;} public void setMethod(String v){method=v;}
    public String getAccount(){return account;} public void setAccount(String v){account=v;}
    public String getRealName(){return realName;} public void setRealName(String v){realName=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public String getRejectReason(){return rejectReason;} public void setRejectReason(String v){rejectReason=v;}
    public Long getOperatorId(){return operatorId;} public void setOperatorId(Long v){operatorId=v;}
    public LocalDateTime getAppliedAt(){return appliedAt;} public void setAppliedAt(LocalDateTime v){appliedAt=v;}
    public LocalDateTime getSettledAt(){return settledAt;} public void setSettledAt(LocalDateTime v){settledAt=v;}
}
