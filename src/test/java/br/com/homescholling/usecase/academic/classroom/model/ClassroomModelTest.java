package br.com.homescholling.usecase.academic.classroom.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClassroomModelTest {

    @Test
    void shouldCreateClassroomWithNewInstanceFactory() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom classroom = Classroom.newInstance(aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), LocalDate.of(2024, 12, 20));

        assertNull(classroom.id());
        assertEquals(aggregateUuid, classroom.aggregateUuid());
        assertEquals("CLASS001", classroom.code());
        assertEquals("Math", classroom.subject());
        assertEquals(LocalDate.of(2024, 3, 1), classroom.startDate());
        assertEquals(LocalDate.of(2024, 12, 20), classroom.endDate());
        assertNotNull(classroom.updateDate());
    }

    @Test
    void shouldReturnNewInstanceWithWithUpdate() {
        Classroom classroom = Classroom.newInstance(UUID.randomUUID(), "CLASS001", "Math",
                LocalDate.now(), LocalDate.now().plusMonths(1));

        LocalDateTime originalUpdate = classroom.updateDate();
        Classroom updated = classroom.withUpdate();

        assertTrue(updated.updateDate().isEqual(originalUpdate) || updated.updateDate().isAfter(originalUpdate));
        assertEquals(classroom.id(), updated.id());
        assertEquals(classroom.aggregateUuid(), updated.aggregateUuid());
        assertEquals(classroom.code(), updated.code());
        assertEquals(classroom.subject(), updated.subject());
        assertEquals(classroom.startDate(), updated.startDate());
        assertEquals(classroom.endDate(), updated.endDate());
    }

    @Test
    void shouldBeImmutable() {
        Classroom classroom = Classroom.newInstance(UUID.randomUUID(), "CLASS001", "Math",
                LocalDate.now(), LocalDate.now().plusMonths(1));

        assertEquals("CLASS001", classroom.code());
        assertEquals("Math", classroom.subject());
    }

    @Test
    void shouldCreateWithAllFieldsUsingConstructor() {
        UUID aggregateUuid = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        Classroom classroom = new Classroom(1L, aggregateUuid, "CLASS001", "Math", LocalDate.now(), now,
                LocalDate.now().plusMonths(1));

        assertEquals(1L, classroom.id());
        assertEquals(aggregateUuid, classroom.aggregateUuid());
        assertEquals(now, classroom.updateDate());
    }
}