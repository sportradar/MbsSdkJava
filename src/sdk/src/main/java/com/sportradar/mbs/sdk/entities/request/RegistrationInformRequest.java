package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.channel.Channel;
import com.sportradar.mbs.sdk.entities.common.AccountDetails;
import com.sportradar.mbs.sdk.entities.common.EndCustomer;

public class RegistrationInformRequest extends ContentRequest {

    @JsonProperty("channel")
    private Channel channel;
    @JsonProperty("endCustomer")
    private EndCustomer endCustomer;
    @JsonProperty("account")
    private AccountDetails account;
    @JsonProperty("registrationTimestampUtc")
    private long registrationTimestampUtc;

    public Channel getChannel() {
        return this.channel;
    }

    public void setChannel(Channel value) {
        this.channel = value;
    }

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

    public long getRegistrationTimestampUtc() {
        return this.registrationTimestampUtc;
    }

    public void setRegistrationTimestampUtc(long value) {
        this.registrationTimestampUtc = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final RegistrationInformRequest instance = new RegistrationInformRequest();

        private Builder() {
        }

        public RegistrationInformRequest build() {
            return this.instance;
        }

        public Builder setChannel(Channel value) {
            this.instance.setChannel(value);
            return this;
        }

        public Builder setEndCustomer(EndCustomer value) {
            this.instance.setEndCustomer(value);
            return this;
        }

        public Builder setAccount(AccountDetails value) {
            this.instance.setAccount(value);
            return this;
        }

        public Builder setRegistrationTimestampUtc(long value) {
            this.instance.setRegistrationTimestampUtc(value);
            return this;
        }
    }
}
