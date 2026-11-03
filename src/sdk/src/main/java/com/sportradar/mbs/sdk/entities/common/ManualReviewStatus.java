package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum ManualReviewStatus {
    PENDING("pending"),
    REJECTED("rejected"),
    REJECTED_ALT("rejected-with-alt-stake"),
    ACCEPTED("accepted");

    private static final Map<String, ManualReviewStatus> VALUES = new HashMap();

    static {
        for (final ManualReviewStatus val : EnumSet.allOf(ManualReviewStatus.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    ManualReviewStatus(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static ManualReviewStatus fromValue(final String value) {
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
