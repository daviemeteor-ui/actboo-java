package com.actboo.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("user_optimizer")
public class UserOptimizer {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private String realName;
    private Integer level; private Integer experience;
    private BigDecimal walletBalance; private BigDecimal totalIncome;
    private String intro;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public String getRealName(){return realName;} public void setRealName(String v){realName=v;}
    public Integer getLevel(){return level;} public void setLevel(Integer v){level=v;}
    public Integer getExperience(){return experience;} public void setExperience(Integer v){experience=v;}
    public BigDecimal getWalletBalance(){return walletBalance;} public void setWalletBalance(BigDecimal v){walletBalance=v;}
    public BigDecimal getTotalIncome(){return totalIncome;} public void setTotalIncome(BigDecimal v){totalIncome=v;}
    public String getIntro(){return intro;} public void setIntro(String v){intro=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
