package com.sportradar.mbs.sdk.entities.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum VipStatus {
    NOT_VIP("not-vip"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    REVOKED("revoked");

    private static final Map<String, VipStatus> VALUES = new HashMap();

    static {
        for (final VipStatus val : EnumSet.allOf(VipStatus.class)) {
            VALUES.put(val.jsonVal, val);
        }
    }

    private final String jsonVal;

    VipStatus(final String jsonVal) {
        this.jsonVal = jsonVal;
    }

    @JsonCreator
    public static VipStatus fromValue(final String value) {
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
