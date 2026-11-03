package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AccountDetails {

    @JsonProperty("kyc")
    private KycDetails kyc;
    @JsonProperty("countryCode")
    private String countryCode;
    @JsonProperty("loyalty")
    private LoyaltyDetails loyalty;
    @JsonProperty("selfExclusion")
    private SelfExclusion selfExclusion;
    @JsonProperty("vip")
    private VipDetails vip;
    @JsonProperty("currencyCode")
    private String currencyCode;

    public KycDetails getKyc() {
        return this.kyc;
    }

    public void setKyc(KycDetails value) {
        this.kyc = value;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String value) {
        this.countryCode = value;
    }

    public LoyaltyDetails getLoyalty() {
        return this.loyalty;
    }

    public void setLoyalty(LoyaltyDetails value) {
        this.loyalty = value;
    }

    public SelfExclusion getSelfExclusion() {
        return this.selfExclusion;
    }

    public void setSelfExclusion(SelfExclusion value) {
        this.selfExclusion = value;
    }

    public VipDetails getVip() {
        return this.vip;
    }

    public void setVip(VipDetails value) {
        this.vip = value;
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public void setCurrencyCode(String value) {
        this.currencyCode = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final AccountDetails instance = new AccountDetails();

        private Builder() {
        }

        public AccountDetails build() {
            return this.instance;
        }

        public Builder setKyc(KycDetails value) {
            this.instance.setKyc(value);
            return this;
        }

        public Builder setCountryCode(String value) {
            this.instance.setCountryCode(value);
            return this;
        }

        public Builder setLoyalty(LoyaltyDetails value) {
            this.instance.setLoyalty(value);
            return this;
        }

        public Builder setSelfExclusion(SelfExclusion value) {
            this.instance.setSelfExclusion(value);
            return this;
        }

        public Builder setVip(VipDetails value) {
            this.instance.setVip(value);
            return this;
        }

        public Builder setCurrencyCode(String value) {
            this.instance.setCurrencyCode(value);
            return this;
        }
    }
}
