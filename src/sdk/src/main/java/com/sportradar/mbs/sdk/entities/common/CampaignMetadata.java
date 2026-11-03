package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CampaignMetadata {

    @JsonProperty("campaignId")
    private String campaignId;
    @JsonProperty("triggeringType")
    private String triggeringType;
    @JsonProperty("name")
    private String name;
    @JsonProperty("type")
    private String type;
    @JsonProperty("status")
    private String status;

    public String getCampaignId() {
        return this.campaignId;
    }

    public void setCampaignId(String value) {
        this.campaignId = value;
    }

    public String getTriggeringType() {
        return this.triggeringType;
    }

    public void setTriggeringType(String value) {
        this.triggeringType = value;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String value) {
        this.name = value;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String value) {
        this.type = value;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String value) {
        this.status = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final CampaignMetadata instance = new CampaignMetadata();

        private Builder() {
        }

        public CampaignMetadata build() {
            return this.instance;
        }

        public Builder setCampaignId(String value) {
            this.instance.setCampaignId(value);
            return this;
        }

        public Builder setTriggeringType(String value) {
            this.instance.setTriggeringType(value);
            return this;
        }

        public Builder setName(String value) {
            this.instance.setName(value);
            return this;
        }

        public Builder setType(String value) {
            this.instance.setType(value);
            return this;
        }

        public Builder setStatus(String value) {
            this.instance.setStatus(value);
            return this;
        }
    }
}
