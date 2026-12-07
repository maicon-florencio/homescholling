package br.com.homescholling.usecase.pessoa.enumeration;

import java.util.Arrays;
import java.util.Objects;

public enum TipoPapelEnum {
    STUDY("STUDY"),
    TEACHER("TEACHER"),
    NONE("NONE");

    private final String value;

    TipoPapelEnum(String value) {
        this.value = value;
    }

    public String getValue() { return value; }

    public static TipoPapelEnum fromValue(String val) {
        return Arrays.stream(values())
            .filter(tp -> Objects.nonNull(val) && tp.value.equalsIgnoreCase(val))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No tipo papel with value: " + val));
    }
}