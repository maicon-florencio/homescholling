package br.com.homescholling.usecase.academic.classroom.service;

import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import br.com.homescholling.usecase.academic.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.academic.classroom.service.ClassroomService;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClassroomServiceTest {

    @Mock
    private ClassroomOutputPort repository;

    @InjectMocks
    private ClassroomService service;

    private Classroom newClassroom() {
        return Classroom.newInstance(
            UUID.randomUUID(), "CLASS001", "Math",
            LocalDate.of(2024, 3, 1), LocalDate.of(2024, 12, 20)
        );
    }

    @Test
    void shouldCreateClassroom() {
        Classroom input = newClassroom();
        Classroom saved = new Classroom(1L, input.aggregateUuid(), input.code(), input.subject(),
                input.startDate(), input.updateDate(), input.endDate());

        when(repository.existsByCode(input.code())).thenReturn(false);
        when(repository.save(any(Classroom.class))).thenReturn(saved);

        Classroom result = service.create(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(input.code(), result.code());
        verify(repository).save(any());
    }

    @Test
    void shouldThrowWhenClassroomIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.create(null));
        assertEquals("classroom is required", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowWhenClassroomAlreadyHasId() {
        Classroom input = new Classroom(1L, UUID.randomUUID(), "CLASS001", "Math",
                LocalDate.now(), java.time.LocalDateTime.now(), LocalDate.now().plusMonths(1));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));
        assertEquals("classroom must not have an ID to be created", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenCodeAlreadyRegistered() {
        Classroom input = newClassroom();
        when(repository.existsByCode(input.code())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("code already registered: " + input.code(), exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldFindAllPaginated() {
        PageRequest request = PageRequest.of("code", Set.of("id", "code"));
        PageResponse<Classroom> expected = new PageResponse<>(List.of(newClassroom()), 0, 10, 1, 1);
        when(repository.findAll(request)).thenReturn(expected);

        PageResponse<Classroom> result = service.findAll(request);

        assertNotNull(result);
        assertEquals(1, result.content().size());
        assertEquals(0, result.page());
        assertEquals(10, result.size());
        assertEquals(1L, result.totalElements());
        assertEquals(1, result.totalPages());
        verify(repository).findAll(request);
    }

    @Test
    void shouldThrowWhenFindAllRequestIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.findAll(null));
        assertEquals("request is required", exception.getMessage());
        verify(repository, never()).findAll(any());
    }

    @Test
    void shouldUpdateClassroom() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), java.time.LocalDateTime.now(), LocalDate.of(2024, 12, 20));
        Classroom input = Classroom.update(1L, aggregateUuid, "CLASS002", "Physics",
                LocalDate.of(2024, 4, 1), LocalDate.of(2024, 11, 30));

        when(repository.findById(1L)).thenReturn(Optional.of(current));
        when(repository.existsByCode("CLASS002")).thenReturn(false);
        when(repository.save(any(Classroom.class))).thenReturn(input);

        Classroom result = service.update(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(aggregateUuid, result.aggregateUuid());
        assertEquals("CLASS002", result.code());
        assertEquals("Physics", result.subject());
        verify(repository).save(any());
    }

    @Test
    void shouldThrowWhenUpdateClassroomIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.update(null));
        assertEquals("classroom is required", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowWhenUpdateIdIsNull() {
        Classroom input = Classroom.update(null, UUID.randomUUID(), "CLASS001", "Math",
                LocalDate.now(), null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.update(input));
        assertEquals("classroom id is required to update", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowWhenClassroomToUpdateDoesNotExist() {
        Classroom input = Classroom.update(99L, UUID.randomUUID(), "CLASS001", "Math",
                LocalDate.now(), null);
        when(repository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.update(input));

        assertEquals("classroom not found: 99", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenNewCodeAlreadyRegistered() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.now(), java.time.LocalDateTime.now(), null);
        Classroom input = Classroom.update(1L, aggregateUuid, "CLASS002", "Physics", LocalDate.now(), null);

        when(repository.findById(1L)).thenReturn(Optional.of(current));
        when(repository.existsByCode("CLASS002")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.update(input));

        assertEquals("code already registered: CLASS002", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldAllowUpdateWhenCodeIsUnchanged() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.now(), java.time.LocalDateTime.now(), null);
        Classroom input = Classroom.update(1L, aggregateUuid, "CLASS001", "Physics", LocalDate.now(), null);

        when(repository.findById(1L)).thenReturn(Optional.of(current));
        when(repository.save(any(Classroom.class))).thenReturn(input);

        Classroom result = service.update(input);

        assertEquals("CLASS001", result.code());
        verify(repository, never()).existsByCode(any());
        verify(repository).save(any());
    }

    @Test
    void shouldNotSaveWhenDataIsUnchanged() {
        UUID aggregateUuid = UUID.randomUUID();
        java.time.LocalDateTime originalUpdate = java.time.LocalDateTime.of(2024, 3, 1, 10, 0);
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), originalUpdate, LocalDate.of(2024, 12, 20));
        Classroom input = Classroom.update(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), LocalDate.of(2024, 12, 20));

        when(repository.findById(1L)).thenReturn(Optional.of(current));

        Classroom result = service.update(input);

        assertSame(current, result);
        assertEquals(originalUpdate, result.updateDate());
        verify(repository, never()).existsByCode(any());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldFinishWithGivenEndDate() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), java.time.LocalDateTime.now(), null);
        LocalDate endDate = LocalDate.of(2024, 12, 20);
        Classroom finished = current.finish(endDate);

        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));
        when(repository.save(any(Classroom.class))).thenReturn(finished);

        Classroom result = service.finish(aggregateUuid, endDate);

        assertNotNull(result);
        assertEquals(endDate, result.endDate());
        assertEquals(aggregateUuid, result.aggregateUuid());
        verify(repository).save(any(Classroom.class));
    }

    @Test
    void shouldFinishWithTodayWhenEndDateIsNull() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2020, 3, 1), java.time.LocalDateTime.now(), null);

        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));
        when(repository.save(any(Classroom.class))).thenAnswer(inv -> inv.getArgument(0));

        Classroom result = service.finish(aggregateUuid, null);

        assertEquals(LocalDate.now(), result.endDate());
        verify(repository).save(any(Classroom.class));
    }

    @Test
    void shouldThrowWhenClassroomToFinishDoesNotExist() {
        UUID aggregateUuid = UUID.randomUUID();
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, LocalDate.now()));

        assertEquals("classroom not found: " + aggregateUuid, exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenClassroomAlreadyFinished() {
        UUID aggregateUuid = UUID.randomUUID();
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                LocalDate.of(2024, 3, 1), java.time.LocalDateTime.now(), LocalDate.of(2024, 6, 1));
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, LocalDate.of(2024, 12, 20)));

        assertEquals("classroom already finished", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenFinishEndDateIsBeforeStartDate() {
        UUID aggregateUuid = UUID.randomUUID();
        LocalDate startDate = LocalDate.of(2024, 3, 1);
        Classroom current = new Classroom(1L, aggregateUuid, "CLASS001", "Math",
                startDate, java.time.LocalDateTime.now(), null);
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, startDate.minusDays(1)));

        assertEquals("endDate cannot be before startDate", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenFinishAggregateUuidIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
            () -> service.finish(null, LocalDate.now()));
        assertEquals("aggregateUuid is required", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldFindById() {
        Classroom classroom = newClassroom();
        when(repository.findById(1L)).thenReturn(Optional.of(classroom));

        Optional<Classroom> result = service.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(classroom, result.get());
        verify(repository).findById(1L);
    }
}