package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SelfExclusion {

    @JsonProperty("timestampUtc")
    private Long timestampUtc;
    @JsonProperty("status")
    private SelfExclusionStatus status;

    public Long getTimestampUtc() {
        return this.timestampUtc;
    }

    public void setTimestampUtc(Long value) {
        this.timestampUtc = value;
    }

    public SelfExclusionStatus getStatus() {
        return this.status;
    }

    public void setStatus(SelfExclusionStatus value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final SelfExclusion instance = new SelfExclusion();

        private Builder() {
        }

        public SelfExclusion build() {
            return this.instance;
        }

        public Builder setTimestampUtc(Long value) {
            this.instance.setTimestampUtc(value);
            return this;
        }

        public Builder setStatus(SelfExclusionStatus value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
