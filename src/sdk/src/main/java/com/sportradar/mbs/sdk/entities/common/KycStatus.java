package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum KycStatus {
    NOT_STARTED("not-started"),
    PENDING("pending"),
    VERIFIED("verified"),
    FAILED("failed"),
    EXPIRED("expired");

    private static final Map<String, KycStatus> VALUES = new HashMap();

    static {
        for (final KycStatus val : EnumSet.allOf(KycStatus.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    KycStatus(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static KycStatus fromValue(final String value) {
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
