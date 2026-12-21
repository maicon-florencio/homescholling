package br.com.homescholling.usecase.academic.enrollment.service;

import br.com.homescholling.usecase.academic.enrollment.service.EnrollmentService;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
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
class EnrollmentServiceTest {

    @Mock
    private EnrollmentOutputPort repository;

    @Mock
    private PersonOutputPort personOutputPort;

    @InjectMocks
    private EnrollmentService service;

    private Enrollment newEnrollment() {
        return Enrollment.newInstance(UUID.randomUUID(), LocalDate.of(2024, 3, 1),
                LocalDate.of(2024, 12, 20), 1L);
    }

    @Test
    void shouldCreateEnrollment() {
        Enrollment input = newEnrollment();
        Enrollment saved = new Enrollment(1L, input.aggregateUuid(), input.startDate(),
                input.updateDate(), input.endDate(), input.personId());

        when(personOutputPort.existsById(input.personId())).thenReturn(true);
        when(repository.save(any(Enrollment.class))).thenReturn(saved);

        Enrollment result = service.create(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(input.personId(), result.personId());
        verify(repository).save(any());
    }

    @Test
    void shouldThrowWhenEnrollmentIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.create(null));
        assertEquals("enrollment is required", exception.getMessage());
        verifyNoInteractions(repository, personOutputPort);
    }

    @Test
    void shouldThrowWhenEnrollmentAlreadyHasId() {
        Enrollment input = new Enrollment(1L, UUID.randomUUID(), LocalDate.now(),
                java.time.LocalDateTime.now(), null, 1L);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));
        assertEquals("enrollment must not have an ID to be created", exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(personOutputPort);
    }

    @Test
    void shouldThrowWhenPersonDoesNotExist() {
        Enrollment input = newEnrollment();
        when(personOutputPort.existsById(input.personId())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("person not found: " + input.personId(), exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldFindAllPaginated() {
        PageRequest request = PageRequest.of("startDate", Set.of("id", "startDate"));
        PageResponse<Enrollment> expected = new PageResponse<>(List.of(newEnrollment()), 0, 10, 1, 1);
        when(repository.findAll(request)).thenReturn(expected);

        PageResponse<Enrollment> result = service.findAll(request);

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