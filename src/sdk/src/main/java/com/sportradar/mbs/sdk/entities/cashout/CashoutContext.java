package com.sportradar.mbs.sdk.entities.cashout;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CashoutContext {

    @JsonProperty("autoAcceptChange")
    private AutoAcceptChange autoAcceptChange;

    public AutoAcceptChange getAutoAcceptChange() {
        return this.autoAcceptChange;
    }

    public void setAutoAcceptChange(AutoAcceptChange value) {
        this.autoAcceptChange = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final CashoutContext instance = new CashoutContext();

        private Builder() {
        }

        public CashoutContext build() {
            return this.instance;
        }

        public Builder setAutoAcceptChange(AutoAcceptChange value) {
            this.instance.setAutoAcceptChange(value);
            return this;
        }
    }
}
