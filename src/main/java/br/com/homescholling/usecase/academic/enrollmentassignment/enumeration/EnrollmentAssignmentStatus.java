package br.com.homescholling.usecase.academic.enrollmentassignment.enumeration;

import java.util.Arrays;
import java.util.Objects;

public enum EnrollmentAssignmentStatus {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    PENDING("PENDING"),
    BLOCKED("BLOCKED");

    private final String value;

    EnrollmentAssignmentStatus(String value) {
        this.value = value;
    }

    public String getValue() { return value; }

    public static EnrollmentAssignmentStatus fromValue(String val) {
        return Arrays.stream(values())
            .filter(tp -> Objects.nonNull(val) && tp.value.equalsIgnoreCase(val))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No enrollment assignment status with value: " + val));
    }
}
