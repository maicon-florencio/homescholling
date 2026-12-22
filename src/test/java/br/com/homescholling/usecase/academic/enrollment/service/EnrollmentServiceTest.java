package br.com.homescholling.usecase.academic.enrollment.service;

import br.com.homescholling.usecase.academic.enrollment.event.EnrollmentCancelledEvent;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentCancelledEventPublisherOutputPort;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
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
class EnrollmentServiceTest {

    @Mock
    private EnrollmentOutputPort repository;

    @Mock
    private PersonOutputPort personOutputPort;

    @Mock
    private EnrollmentCancelledEventPublisherOutputPort publisherOutputPort;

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
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldThrowWhenEnrollmentIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.create(null));
        assertEquals("enrollment is required", exception.getMessage());
        verifyNoInteractions(repository, personOutputPort, publisherOutputPort);
    }

    @Test
    void shouldThrowWhenEnrollmentAlreadyHasId() {
        Enrollment input = new Enrollment(1L, UUID.randomUUID(), LocalDate.now(),
                java.time.LocalDateTime.now(), null, 1L);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));
        assertEquals("enrollment must not have an ID to be created", exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(personOutputPort, publisherOutputPort);
    }

    @Test
    void shouldThrowWhenPersonDoesNotExist() {
        Enrollment input = newEnrollment();
        when(personOutputPort.existsById(input.personId())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("person not found: " + input.personId(), exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(publisherOutputPort);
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
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldThrowWhenFindAllRequestIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.findAll(null));
        assertEquals("request is required", exception.getMessage());
        verify(repository, never()).findAll(any());
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldFinishWithGivenEndDate() {
        UUID aggregateUuid = UUID.randomUUID();
        Enrollment current = Enrollment.newInstance(aggregateUuid, LocalDate.of(2024, 3, 1), null, 1L);
        LocalDate endDate = LocalDate.of(2024, 12, 20);
        Enrollment finished = current.finish(endDate);

        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));
        when(repository.save(any(Enrollment.class))).thenReturn(finished);

        Enrollment result = service.finish(aggregateUuid, endDate);

        assertNotNull(result);
        assertEquals(endDate, result.endDate());
        assertEquals(aggregateUuid, result.aggregateUuid());
        verify(repository).save(any(Enrollment.class));
        verify(publisherOutputPort).publish(any(EnrollmentCancelledEvent.class));
    }

    @Test
    void shouldFinishWithTodayWhenEndDateIsNull() {
        UUID aggregateUuid = UUID.randomUUID();
        Enrollment current = Enrollment.newInstance(aggregateUuid, LocalDate.of(2020, 3, 1), null, 1L);

        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));
        when(repository.save(any(Enrollment.class))).thenAnswer(inv -> inv.getArgument(0));

        Enrollment result = service.finish(aggregateUuid, null);

        assertEquals(LocalDate.now(), result.endDate());
        verify(repository).save(any(Enrollment.class));
        verify(publisherOutputPort).publish(any(EnrollmentCancelledEvent.class));
    }

    @Test
    void shouldThrowWhenEnrollmentToFinishDoesNotExist() {
        UUID aggregateUuid = UUID.randomUUID();
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, LocalDate.now()));

        assertEquals("enrollment not found: " + aggregateUuid, exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldThrowWhenEnrollmentAlreadyFinished() {
        UUID aggregateUuid = UUID.randomUUID();
        Enrollment current = Enrollment.newInstance(aggregateUuid, LocalDate.of(2024, 3, 1),
                LocalDate.of(2024, 6, 1), 1L);
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, LocalDate.of(2024, 12, 20)));

        assertEquals("enrollment already finished", exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldThrowWhenFinishEndDateIsBeforeStartDate() {
        UUID aggregateUuid = UUID.randomUUID();
        LocalDate startDate = LocalDate.of(2024, 3, 1);
        Enrollment current = Enrollment.newInstance(aggregateUuid, startDate, null, 1L);
        when(repository.findByAggregateUuid(aggregateUuid)).thenReturn(Optional.of(current));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.finish(aggregateUuid, startDate.minusDays(1)));

        assertEquals("endDate cannot be before startDate", exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(publisherOutputPort);
    }

    @Test
    void shouldThrowWhenFinishAggregateUuidIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
            () -> service.finish(null, LocalDate.now()));
        assertEquals("aggregateUuid is required", exception.getMessage());
        verifyNoInteractions(repository, publisherOutputPort);
    }
}
