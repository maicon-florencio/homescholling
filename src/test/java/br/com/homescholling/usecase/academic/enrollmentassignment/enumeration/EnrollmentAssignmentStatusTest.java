package br.com.homescholling.usecase.academic.enrollmentassignment.enumeration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentAssignmentStatusTest {

    @Test
    void shouldHaveExpectedValues() {
        assertArrayEquals(
            new EnrollmentAssignmentStatus[]{
                EnrollmentAssignmentStatus.ACTIVE,
                EnrollmentAssignmentStatus.INACTIVE,
                EnrollmentAssignmentStatus.PENDING,
                EnrollmentAssignmentStatus.BLOCKED
            },
            EnrollmentAssignmentStatus.values()
        );
    }

    @Test
    void shouldReturnValue() {
        assertEquals("ACTIVE", EnrollmentAssignmentStatus.ACTIVE.getValue());
        assertEquals("INACTIVE", EnrollmentAssignmentStatus.INACTIVE.getValue());
        assertEquals("PENDING", EnrollmentAssignmentStatus.PENDING.getValue());
        assertEquals("BLOCKED", EnrollmentAssignmentStatus.BLOCKED.getValue());
    }

    @Test
    void shouldFromValueIgnoreCase() {
        assertEquals(EnrollmentAssignmentStatus.ACTIVE, EnrollmentAssignmentStatus.fromValue("active"));
        assertEquals(EnrollmentAssignmentStatus.INACTIVE, EnrollmentAssignmentStatus.fromValue("INACTIVE"));
        assertEquals(EnrollmentAssignmentStatus.PENDING, EnrollmentAssignmentStatus.fromValue("Pending"));
        assertEquals(EnrollmentAssignmentStatus.BLOCKED, EnrollmentAssignmentStatus.fromValue("Blocked"));
    }

    @Test
    void shouldThrowForUnknownValue() {
        assertThrows(IllegalArgumentException.class, () -> EnrollmentAssignmentStatus.fromValue("UNKNOWN"));
    }

    @Test
    void shouldThrowForNullValue() {
        assertThrows(IllegalArgumentException.class, () -> EnrollmentAssignmentStatus.fromValue(null));
    }
}
