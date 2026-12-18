package br.com.homescholling.usecase.classroom.service;

import br.com.homescholling.usecase.classroom.model.Classroom;
import br.com.homescholling.usecase.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import java.time.LocalDate;
import java.util.List;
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
        verify(repository).save(input);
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
}