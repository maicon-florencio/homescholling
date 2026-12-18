package br.com.homescholling.usecase.classroom.service;

import br.com.homescholling.usecase.classroom.model.Classroom;
import br.com.homescholling.usecase.classroom.port.in.ClassroomInputPort;
import br.com.homescholling.usecase.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the Classroom use cases.
 */
@Service
public class ClassroomService implements ClassroomInputPort {

    private final ClassroomOutputPort repository;

    public ClassroomService(ClassroomOutputPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Classroom create(Classroom classroom) {
        Objects.requireNonNull(classroom, "classroom is required");

        if (classroom.id() != null) {
            throw new IllegalArgumentException("classroom must not have an ID to be created");
        }
        if (repository.existsByCode(classroom.code())) {
            throw new IllegalArgumentException("code already registered: " + classroom.code());
        }

        return repository.save(classroom);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<Classroom> findAll(PageRequest request) {
        Objects.requireNonNull(request, "request is required");
        return repository.findAll(request);
    }
}