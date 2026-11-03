package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.channel.Channel;
import com.sportradar.mbs.sdk.entities.common.EndCustomer;

public class LoginInformRequest extends ContentRequest {

    @JsonProperty("channel")
    private Channel channel;
    @JsonProperty("endCustomer")
    private EndCustomer endCustomer;
    @JsonProperty("sessionId")
    private String sessionId;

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

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String value) {
        this.sessionId = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final LoginInformRequest instance = new LoginInformRequest();

        private Builder() {
        }

        public LoginInformRequest build() {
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

        public Builder setSessionId(String value) {
            this.instance.setSessionId(value);
            return this;
        }
    }
}
