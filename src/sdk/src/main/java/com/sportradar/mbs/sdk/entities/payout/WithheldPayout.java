package com.sportradar.mbs.sdk.entities.payout;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.stake.StakeType;

import java.math.BigDecimal;

public class WithheldPayout extends Payout {

    @JsonProperty("traceId")
    private String traceId;
    @JsonProperty("amount")
    private BigDecimal amount;
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("source")
    private PayoutSourceType source;
    @JsonProperty("stakeOrigin")
    private StakeType stakeOrigin;

    public static Builder newBuilder() {
        return new Builder();
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String value) {
        this.traceId = value;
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

    public PayoutSourceType getSource() {
        return this.source;
    }

    public void setSource(PayoutSourceType value) {
        this.source = value;
    }

    public StakeType getStakeOrigin() {
        return this.stakeOrigin;
    }

    public void setStakeOrigin(StakeType value) {
        this.stakeOrigin = value;
    }

    public static class Builder {

        private final WithheldPayout instance = new WithheldPayout();

        private Builder() {
        }

        public WithheldPayout build() {
            return this.instance;
        }

        public Builder setTraceId(String value) {
            this.instance.setTraceId(value);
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

        public Builder setSource(PayoutSourceType value) {
            this.instance.setSource(value);
            return this;
        }

        public Builder setStakeOrigin(StakeType value) {
            this.instance.setStakeOrigin(value);
            return this;
        }
    }
}
