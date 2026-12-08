package com.fundforward.model;

import java.math.BigDecimal;

public class Campaign {
    private final int id;
    private final String title, description, creatorName, status;
    private final BigDecimal targetAmount, raisedAmount;

    public Campaign(int id, String title, String description, String creatorName,
                    BigDecimal targetAmount, BigDecimal raisedAmount, String status) {
        this.id=id; this.title=title; this.description=description; this.creatorName=creatorName;
        this.targetAmount=targetAmount; this.raisedAmount=raisedAmount; this.status=status;
    }
    public int getId(){return id;}
    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public String getCreatorName(){return creatorName;}
    public BigDecimal getTargetAmount(){return targetAmount;}
    public BigDecimal getRaisedAmount(){return raisedAmount;}
    public String getStatus(){return status;}
    public int getProgress(){
        if (targetAmount == null || targetAmount.signum() <= 0) return 0;
        int p = raisedAmount.multiply(BigDecimal.valueOf(100))
                .divide(targetAmount, 0, java.math.RoundingMode.DOWN).intValue();
        return Math.min(100, Math.max(0, p));
    }
}
