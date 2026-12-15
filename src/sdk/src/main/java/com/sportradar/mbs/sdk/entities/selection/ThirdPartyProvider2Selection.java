package com.sportradar.mbs.sdk.entities.selection;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.odds.Odds;

public class ThirdPartyProvider2Selection extends Selection {

    @JsonProperty("partitionId")
    private int partitionId;
    @JsonProperty("fixtureId")
    private String fixtureId;
    @JsonProperty("odds")
    private Odds odds;
    @JsonProperty("inPlay")
    private boolean inPlay;
    @JsonProperty("optionId")
    private String optionId;
    @JsonProperty("label")
    private String label;
    @JsonProperty("marketId")
    private String marketId;

    public int getPartitionId() {
        return this.partitionId;
    }

    public void setPartitionId(int value) {
        this.partitionId = value;
    }

    public String getFixtureId() {
        return this.fixtureId;
    }

    public void setFixtureId(String value) {
        this.fixtureId = value;
    }

    public Odds getOdds() {
        return this.odds;
    }

    public void setOdds(Odds value) {
        this.odds = value;
    }

    public boolean getInPlay() {
        return this.inPlay;
    }

    public void setInPlay(boolean value) {
        this.inPlay = value;
    }

    public String getOptionId() {
        return this.optionId;
    }

    public void setOptionId(String value) {
        this.optionId = value;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String value) {
        this.label = value;
    }

    public String getMarketId() {
        return this.marketId;
    }

    public void setMarketId(String value) {
        this.marketId = value;
    }


    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {

        private final ThirdPartyProvider2Selection instance = new ThirdPartyProvider2Selection();

        private Builder() {
        }

        public ThirdPartyProvider2Selection build() {
            return this.instance;
        }

        public Builder setPartitionId(int value) {
            this.instance.setPartitionId(value);
            return this;
        }

        public Builder setFixtureId(String value) {
            this.instance.setFixtureId(value);
            return this;
        }

        public Builder setOdds(Odds value) {
            this.instance.setOdds(value);
            return this;
        }

        public Builder setInPlay(boolean value) {
            this.instance.setInPlay(value);
            return this;
        }

        public Builder setOptionId(String value) {
            this.instance.setOptionId(value);
            return this;
        }

        public Builder setLabel(String value) {
            this.instance.setLabel(value);
            return this;
        }

        public Builder setMarketId(String value) {
            this.instance.setMarketId(value);
            return this;
        }
    }
}
