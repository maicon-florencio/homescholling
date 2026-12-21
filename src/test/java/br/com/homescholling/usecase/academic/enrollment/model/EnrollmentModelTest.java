package br.com.homescholling.usecase.academic.enrollment.model;

import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentModelTest {

    @Test
    void shouldCreateEnrollmentWithNewInstanceFactory() {
        UUID aggregateUuid = UUID.randomUUID();
        Long personId = 1L;
        LocalDate startDate = LocalDate.of(2024, 3, 1);
        LocalDate endDate = LocalDate.of(2024, 12, 20);

        Enrollment enrollment = Enrollment.newInstance(aggregateUuid, startDate, endDate, personId);

        assertNull(enrollment.id());
        assertEquals(aggregateUuid, enrollment.aggregateUuid());
        assertEquals(startDate, enrollment.startDate());
        assertEquals(endDate, enrollment.endDate());
        assertEquals(personId, enrollment.personId());
        assertNotNull(enrollment.updateDate());
    }

    @Test
    void shouldAllowNullEndDate() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now(), null, 1L);

        assertNull(enrollment.endDate());
    }

    @Test
    void shouldThrowWhenStartDateIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () ->
            new Enrollment(null, UUID.randomUUID(), null, LocalDateTime.now(), null, 1L)
        );

        assertEquals("startDate is required", exception.getMessage());
    }

    @Test
    void shouldThrowWhenPersonIdIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () ->
            new Enrollment(null, UUID.randomUUID(), LocalDate.now(), LocalDateTime.now(), null, null)
        );

        assertEquals("personId is required", exception.getMessage());
    }

    @Test
    void shouldThrowWhenEndDateIsBeforeStartDate() {
        LocalDate startDate = LocalDate.of(2024, 3, 1);
        LocalDate endDate = startDate.minusDays(1);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new Enrollment(null, UUID.randomUUID(), startDate, LocalDateTime.now(), endDate, 1L)
        );

        assertEquals("endDate cannot be before startDate", exception.getMessage());
    }

    @Test
    void shouldAllowEndDateEqualToStartDate() {
        LocalDate date = LocalDate.of(2024, 3, 1);

        Enrollment enrollment = new Enrollment(null, UUID.randomUUID(), date, LocalDateTime.now(), date, 1L);

        assertEquals(date, enrollment.endDate());
    }

    @Test
    void shouldThrowFactoryWhenEndDateIsBeforeStartDate() {
        LocalDate startDate = LocalDate.of(2024, 3, 1);

        assertThrows(IllegalArgumentException.class, () ->
            Enrollment.newInstance(UUID.randomUUID(), startDate, startDate.minusDays(1), 1L)
        );
    }

    @Test
    void shouldReturnNewInstanceWithWithUpdate() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now(),
                LocalDate.now().plusMonths(1), 1L);

        LocalDateTime originalUpdate = enrollment.updateDate();
        Enrollment updated = enrollment.withUpdate();

        assertTrue(updated.updateDate().isEqual(originalUpdate) || updated.updateDate().isAfter(originalUpdate));
        assertEquals(enrollment.id(), updated.id());
        assertEquals(enrollment.aggregateUuid(), updated.aggregateUuid());
        assertEquals(enrollment.startDate(), updated.startDate());
        assertEquals(enrollment.endDate(), updated.endDate());
        assertEquals(enrollment.personId(), updated.personId());
    }

    @Test
    void shouldReturnNewInstanceWithFinishPreservingIdentity() {
        Enrollment enrollment = new Enrollment(10L, UUID.randomUUID(), LocalDate.of(2024, 3, 1),
                LocalDateTime.of(2024, 3, 1, 10, 0), null, 1L);
        LocalDate endDate = LocalDate.of(2024, 12, 20);

        Enrollment finished = enrollment.finish(endDate);

        assertEquals(10L, finished.id());
        assertEquals(enrollment.aggregateUuid(), finished.aggregateUuid());
        assertEquals(enrollment.startDate(), finished.startDate());
        assertEquals(enrollment.personId(), finished.personId());
        assertEquals(endDate, finished.endDate());
        assertTrue(finished.updateDate().isAfter(enrollment.updateDate()));
        assertNull(enrollment.endDate());
    }

    @Test
    void shouldBeActiveWhenEndDateIsNull() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now(), null, 1L);

        assertTrue(enrollment.isActive());
        assertFalse(enrollment.isFinished());
    }

    @Test
    void shouldBeActiveWhenEndDateIsInFuture() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now().minusDays(1),
                LocalDate.now().plusDays(1), 1L);

        assertTrue(enrollment.isActive());
        assertFalse(enrollment.isFinished());
    }

    @Test
    void shouldBeFinishedWhenEndDateIsInPast() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now().minusMonths(2),
                LocalDate.now().minusDays(1), 1L);

        assertFalse(enrollment.isActive());
        assertTrue(enrollment.isFinished());
    }

    @Test
    void shouldNotBeActiveNorFinishedWhenEndDateIsToday() {
        Enrollment enrollment = Enrollment.newInstance(UUID.randomUUID(), LocalDate.now().minusDays(1),
                LocalDate.now(), 1L);

        assertFalse(enrollment.isActive());
        assertFalse(enrollment.isFinished());
    }

    @Test
    void shouldBeImmutable() {
        UUID aggregateUuid = UUID.randomUUID();
        LocalDate startDate = LocalDate.of(2024, 3, 1);
        Enrollment enrollment = Enrollment.newInstance(aggregateUuid, startDate, null, 1L);

        assertEquals(aggregateUuid, enrollment.aggregateUuid());
        assertEquals(startDate, enrollment.startDate());
    }
}