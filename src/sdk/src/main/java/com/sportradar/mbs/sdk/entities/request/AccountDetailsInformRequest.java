package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.common.AccountDetails;
import com.sportradar.mbs.sdk.entities.common.EndCustomer;

public class AccountDetailsInformRequest extends ContentRequest {

    @JsonProperty("endCustomer")
    private EndCustomer endCustomer;
    @JsonProperty("account")
    private AccountDetails account;

    public EndCustomer getEndCustomer() {
        return this.endCustomer;
    }

    public void setEndCustomer(EndCustomer value) {
        this.endCustomer = value;
    }

    public AccountDetails getAccount() {
        return this.account;
    }

    public void setAccount(AccountDetails value) {
        this.account = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final AccountDetailsInformRequest instance = new AccountDetailsInformRequest();

        private Builder() {
        }

        public AccountDetailsInformRequest build() {
            return this.instance;
        }

        public Builder setEndCustomer(EndCustomer value) {
            this.instance.setEndCustomer(value);
            return this;
        }

        public Builder setAccount(AccountDetails value) {
            this.instance.setAccount(value);
            return this;
        }
    }
}
