package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VipDetails {

    @JsonProperty("tier")
    private Integer tier;
    @JsonProperty("status")
    private VipStatus status;

    public Integer getTier() {
        return this.tier;
    }

    public void setTier(Integer value) {
        this.tier = value;
    }

    public VipStatus getStatus() {
        return this.status;
    }

    public void setStatus(VipStatus value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final VipDetails instance = new VipDetails();

        private Builder() {
        }

        public VipDetails build() {
            return this.instance;
        }

        public Builder setTier(Integer value) {
            this.instance.setTier(value);
            return this;
        }

        public Builder setStatus(VipStatus value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
