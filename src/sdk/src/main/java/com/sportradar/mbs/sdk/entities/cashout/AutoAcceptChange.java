package com.sportradar.mbs.sdk.entities.cashout;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum AutoAcceptChange {
    NOT_SET("not-set"),
    ANY("any"),
    HIGHER("higher"),
    NONE("none");

    private static final Map<String, AutoAcceptChange> VALUES = new HashMap();

    static {
        for (final AutoAcceptChange val : EnumSet.allOf(AutoAcceptChange.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    AutoAcceptChange(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static AutoAcceptChange fromValue(final String value) {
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
