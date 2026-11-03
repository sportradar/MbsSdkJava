package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class KycDetails {

    @JsonProperty("timestampUtc")
    private Long timestampUtc;
    @JsonProperty("status")
    private KycStatus status;

    public Long getTimestampUtc() {
        return this.timestampUtc;
    }

    public void setTimestampUtc(Long value) {
        this.timestampUtc = value;
    }

    public KycStatus getStatus() {
        return this.status;
    }

    public void setStatus(KycStatus value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final KycDetails instance = new KycDetails();

        private Builder() {
        }

        public KycDetails build() {
            return this.instance;
        }

        public Builder setTimestampUtc(Long value) {
            this.instance.setTimestampUtc(value);
            return this;
        }

        public Builder setStatus(KycStatus value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
