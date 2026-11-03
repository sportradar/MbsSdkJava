package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.common.CashoutSuggestionSourceReqType;

public class CashoutSuggestionRequest extends ContentRequest {

    @JsonProperty("sourceReqSignature")
    private String sourceReqSignature;
    @JsonProperty("sourceReqType")
    private CashoutSuggestionSourceReqType sourceReqType;
    @JsonProperty("cashout")
    private CashoutRequest cashout;

    public String getSourceReqSignature() {
        return this.sourceReqSignature;
    }

    public void setSourceReqSignature(String value) {
        this.sourceReqSignature = value;
    }

    public CashoutSuggestionSourceReqType getSourceReqType() {
        return this.sourceReqType;
    }

    public void setSourceReqType(CashoutSuggestionSourceReqType value) {
        this.sourceReqType = value;
    }

    public CashoutRequest getCashout() {
        return this.cashout;
    }

    public void setCashout(CashoutRequest value) {
        this.cashout = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final CashoutSuggestionRequest instance = new CashoutSuggestionRequest();

        private Builder() {
        }

        public CashoutSuggestionRequest build() {
            return this.instance;
        }

        public Builder setSourceReqSignature(String value) {
            this.instance.setSourceReqSignature(value);
            return this;
        }

        public Builder setSourceReqType(CashoutSuggestionSourceReqType value) {
            this.instance.setSourceReqType(value);
            return this;
        }

        public Builder setCashout(CashoutRequest value) {
            this.instance.setCashout(value);
            return this;
        }
    }
}
