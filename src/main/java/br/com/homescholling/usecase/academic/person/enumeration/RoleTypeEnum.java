package br.com.homescholling.usecase.academic.person.enumeration;

import java.util.Arrays;
import java.util.Objects;

public enum RoleTypeEnum {
    STUDY("STUDY"),
    TEACHER("TEACHER"),
    NONE("NONE");

    private final String value;

    RoleTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() { return value; }

    public static RoleTypeEnum fromValue(String val) {
        return Arrays.stream(values())
            .filter(tp -> Objects.nonNull(val) && tp.value.equalsIgnoreCase(val))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No role type with value: " + val));
    }
}