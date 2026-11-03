package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ManualReviewRequest extends ContentRequest {

    @JsonProperty("signature")
    private String signature;
    @JsonProperty("ticketId")
    private String ticketId;

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String value) {
        this.signature = value;
    }

    public String getTicketId() {
        return this.ticketId;
    }

    public void setTicketId(String value) {
        this.ticketId = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final ManualReviewRequest instance = new ManualReviewRequest();

        private Builder() {
        }

        public ManualReviewRequest build() {
            return this.instance;
        }

        public Builder setSignature(String value) {
            this.instance.setSignature(value);
            return this;
        }

        public Builder setTicketId(String value) {
            this.instance.setTicketId(value);
            return this;
        }
    }
}
