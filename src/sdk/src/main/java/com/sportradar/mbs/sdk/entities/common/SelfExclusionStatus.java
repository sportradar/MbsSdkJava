package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum SelfExclusionStatus {
    INACTIVE("inactive"),
    ACTIVE("active"),
    EXPIRED("expired"),
    REVOKED("revoked");

    private static final Map<String, SelfExclusionStatus> VALUES = new HashMap();

    static {
        for (final SelfExclusionStatus val : EnumSet.allOf(SelfExclusionStatus.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    SelfExclusionStatus(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static SelfExclusionStatus fromValue(final String value) {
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
