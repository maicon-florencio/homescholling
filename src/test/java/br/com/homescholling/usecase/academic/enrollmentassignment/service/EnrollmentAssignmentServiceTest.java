package br.com.homescholling.usecase.academic.enrollmentassignment.service;

import br.com.homescholling.usecase.academic.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;
import br.com.homescholling.usecase.academic.enrollmentassignment.port.out.EnrollmentAssignmentOutputPort;
import java.time.LocalDate;
import java.util.UUID;

import br.com.homescholling.usecase.academic.enrollmentassignment.service.EnrollmentAssignmentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentAssignmentServiceTest {

    @Mock
    private EnrollmentAssignmentOutputPort repository;

    @Mock
    private ClassroomOutputPort classroomOutputPort;

    @Mock
    private EnrollmentOutputPort enrollmentOutputPort;

    @InjectMocks
    private EnrollmentAssignmentService service;

    private EnrollmentAssignment newAssignment() {
        return EnrollmentAssignment.newInstance(UUID.randomUUID(), 1L, 2L,
                LocalDate.now().plusYears(1L));
    }

    @Test
    void shouldCreateAssignment() {
        EnrollmentAssignment input = newAssignment();
        EnrollmentAssignment saved = new EnrollmentAssignment(1L, input.aggregateUuid(), input.classroomId(),
                input.enrollmentId(), input.createDate(), input.updateDate(), input.endDate());

        when(classroomOutputPort.existsById(input.classroomId())).thenReturn(true);
        when(enrollmentOutputPort.existsById(input.enrollmentId())).thenReturn(true);
        when(repository.save(any(EnrollmentAssignment.class))).thenReturn(saved);

        EnrollmentAssignment result = service.create(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(input.classroomId(), result.classroomId());
        assertEquals(input.enrollmentId(), result.enrollmentId());
        verify(repository).save(any());
    }

    @Test
    void shouldThrowWhenAssignmentIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.create(null));
        assertEquals("assignment is required", exception.getMessage());
        verifyNoInteractions(repository, classroomOutputPort, enrollmentOutputPort);
    }

    @Test
    void shouldThrowWhenAssignmentAlreadyHasId() {
        EnrollmentAssignment input = new EnrollmentAssignment(1L, UUID.randomUUID(), 1L, 2L,
                LocalDate.now(), java.time.LocalDateTime.now(), null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));
        assertEquals("assignment must not have an ID to be created", exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(classroomOutputPort, enrollmentOutputPort);
    }

    @Test
    void shouldThrowWhenClassroomDoesNotExist() {
        EnrollmentAssignment input = newAssignment();
        when(classroomOutputPort.existsById(input.classroomId())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("classroom not found: " + input.classroomId(), exception.getMessage());
        verify(repository, never()).save(any());
        verifyNoInteractions(enrollmentOutputPort);
    }

    @Test
    void shouldThrowWhenEnrollmentDoesNotExist() {
        EnrollmentAssignment input = newAssignment();
        when(classroomOutputPort.existsById(input.classroomId())).thenReturn(true);
        when(enrollmentOutputPort.existsById(input.enrollmentId())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("enrollment not found: " + input.enrollmentId(), exception.getMessage());
        verify(repository, never()).save(any());
    }
}