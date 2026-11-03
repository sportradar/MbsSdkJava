package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum CashoutSuggestionSourceReqType {
    NONE("NONE"),
    AUTO_CASHOUT("AUTO_CASHOUT"),
    CASHOUT_BUILD_SUBSCRIPTION("CASHOUT_BUILD_SUBSCRIPTION");

    private static final Map<String, CashoutSuggestionSourceReqType> VALUES = new HashMap();

    static {
        for (final CashoutSuggestionSourceReqType val : EnumSet.allOf(CashoutSuggestionSourceReqType.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    CashoutSuggestionSourceReqType(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static CashoutSuggestionSourceReqType fromValue(final String value) {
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
