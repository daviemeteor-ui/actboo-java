package com.actboo.finance.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("wallet_txn")
public class WalletTxn {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private String type;
    private BigDecimal amount; private BigDecimal balanceAfter;
    private Long refId; private String refType; private String remark; private Integer status;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public String getType(){return type;} public void setType(String v){type=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public BigDecimal getBalanceAfter(){return balanceAfter;} public void setBalanceAfter(BigDecimal v){balanceAfter=v;}
    public Long getRefId(){return refId;} public void setRefId(Long v){refId=v;}
    public String getRefType(){return refType;} public void setRefType(String v){refType=v;}
    public String getRemark(){return remark;} public void setRemark(String v){remark=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
