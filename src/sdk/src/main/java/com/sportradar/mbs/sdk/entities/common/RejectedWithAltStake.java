package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class RejectedWithAltStake {

    @JsonProperty("serialVersionUID")
    private long serialVersionUID;
    @JsonProperty("amount")
    private BigDecimal amount;
    @JsonProperty("currency")
    private String currency;

    public long getSerialVersionUID() {
        return this.serialVersionUID;
    }

    public void setSerialVersionUID(long value) {
        this.serialVersionUID = value;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setAmount(BigDecimal value) {
        this.amount = value;
    }

    public String getCurrency() {
        return this.currency;
    }

    public void setCurrency(String value) {
        this.currency = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final RejectedWithAltStake instance = new RejectedWithAltStake();

        private Builder() {
        }

        public RejectedWithAltStake build() {
            return this.instance;
        }

        public Builder setSerialVersionUID(long value) {
            this.instance.setSerialVersionUID(value);
            return this;
        }

        public Builder setAmount(BigDecimal value) {
            this.instance.setAmount(value);
            return this;
        }

        public Builder setCurrency(String value) {
            this.instance.setCurrency(value);
            return this;
        }
    }
}
