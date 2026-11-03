package com.sportradar.mbs.sdk.entities.stake;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum StakeType {
    CASH("cash"),
    BONUS("bonus"),
    FREE("free"),
    FREE_CASH("free-cash"),
    FREE_ROLLOVER("free-rollover");

    private static final Map<String, StakeType> VALUES = new HashMap();

    static {
        for (final StakeType val : EnumSet.allOf(StakeType.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    StakeType(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static StakeType fromValue(final String value) {
        return value == null ? null : VALUES.get(value);
    }

    @JsonValue
    public String getJsonValue() {
        return this.jsonVal;
    }

    public String toString() {
        return this.jsonVal;
    }

}
