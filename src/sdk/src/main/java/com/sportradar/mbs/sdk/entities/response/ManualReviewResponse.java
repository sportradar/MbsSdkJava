package com.sportradar.mbs.sdk.entities.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.common.ManualReviewStatus;
import com.sportradar.mbs.sdk.entities.common.RejectedWithAltStake;

public class ManualReviewResponse extends ContentResponse {

    @JsonProperty("code")
    private int code;
    @JsonProperty("signature")
    private String signature;
    @JsonProperty("rejected-with-alt-stake")
    private RejectedWithAltStake rejectedWithAltStake;
    @JsonProperty("message")
    private String message;
    @JsonProperty("status")
    private ManualReviewStatus status;

    public int getCode() {
        return this.code;
    }

    public void setCode(int value) {
        this.code = value;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String value) {
        this.signature = value;
    }

    public RejectedWithAltStake getRejectedWithAltStake() {
        return this.rejectedWithAltStake;
    }

    public void setRejectedWithAltStake(RejectedWithAltStake value) {
        this.rejectedWithAltStake = value;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String value) {
        this.message = value;
    }

    public ManualReviewStatus getStatus() {
        return this.status;
    }

    public void setStatus(ManualReviewStatus value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final ManualReviewResponse instance = new ManualReviewResponse();

        private Builder() {
        }

        public ManualReviewResponse build() {
            return this.instance;
        }

        public Builder setCode(int value) {
            this.instance.setCode(value);
            return this;
        }

        public Builder setSignature(String value) {
            this.instance.setSignature(value);
            return this;
        }

        public Builder setRejectedWithAltStake(RejectedWithAltStake value) {
            this.instance.setRejectedWithAltStake(value);
            return this;
        }

        public Builder setMessage(String value) {
            this.instance.setMessage(value);
            return this;
        }

        public Builder setStatus(ManualReviewStatus value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
