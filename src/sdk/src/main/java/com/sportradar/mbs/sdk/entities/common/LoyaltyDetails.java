package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoyaltyDetails {

    @JsonProperty("tier")
    private Integer tier;
    @JsonProperty("status")
    private LoyaltyStatus status;

    public Integer getTier() {
        return this.tier;
    }

    public void setTier(Integer value) {
        this.tier = value;
    }

    public LoyaltyStatus getStatus() {
        return this.status;
    }

    public void setStatus(LoyaltyStatus value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final LoyaltyDetails instance = new LoyaltyDetails();

        private Builder() {
        }

        public LoyaltyDetails build() {
            return this.instance;
        }

        public Builder setTier(Integer value) {
            this.instance.setTier(value);
            return this;
        }

        public Builder setStatus(LoyaltyStatus value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
