package com.sportradar.mbs.sdk.entities.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.common.CampaignMetadata;

public class CampaignOptoutResponse extends ContentResponse {

    @JsonProperty("code")
    private int code;
    @JsonProperty("signature")
    private String signature;
    @JsonProperty("campaignMetadata")
    private CampaignMetadata campaignMetadata;
    @JsonProperty("message")
    private String message;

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

    public CampaignMetadata getCampaignMetadata() {
        return this.campaignMetadata;
    }

    public void setCampaignMetadata(CampaignMetadata value) {
        this.campaignMetadata = value;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String value) {
        this.message = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final CampaignOptoutResponse instance = new CampaignOptoutResponse();

        private Builder() {
        }

        public CampaignOptoutResponse build() {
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

        public Builder setCampaignMetadata(CampaignMetadata value) {
            this.instance.setCampaignMetadata(value);
            return this;
        }

        public Builder setMessage(String value) {
            this.instance.setMessage(value);
            return this;
        }
    }
}
