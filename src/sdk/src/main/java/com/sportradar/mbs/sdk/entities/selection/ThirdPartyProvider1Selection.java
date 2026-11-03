package com.sportradar.mbs.sdk.entities.selection;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportradar.mbs.sdk.entities.odds.Odds;

public class ThirdPartyProvider1Selection extends Selection {

    @JsonProperty("sequenceNo")
    private String sequenceNo;
    @JsonProperty("selectionId")
    private String selectionId;
    @JsonProperty("fixtureId")
    private String fixtureId;
    @JsonProperty("odds")
    private Odds odds;
    @JsonProperty("inPlay")
    private boolean inPlay;
    @JsonProperty("marketId")
    private String marketId;

    public String getSequenceNo() {
        return this.sequenceNo;
    }

    public void setSequenceNo(String value) {
        this.sequenceNo = value;
    }

    public String getSelectionId() {
        return this.selectionId;
    }

    public void setSelectionId(String value) {
        this.selectionId = value;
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

        private final ThirdPartyProvider1Selection instance = new ThirdPartyProvider1Selection();

        private Builder() {
        }

        public ThirdPartyProvider1Selection build() {
            return this.instance;
        }

        public Builder setSequenceNo(String value) {
            this.instance.setSequenceNo(value);
            return this;
        }

        public Builder setSelectionId(String value) {
            this.instance.setSelectionId(value);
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

        public Builder setMarketId(String value) {
            this.instance.setMarketId(value);
            return this;
        }
    }
}
