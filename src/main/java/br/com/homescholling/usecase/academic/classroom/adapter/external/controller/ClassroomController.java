package br.com.homescholling.usecase.academic.classroom.adapter.external.controller;

import br.com.homescholling.usecase.academic.classroom.adapter.external.dto.ClassroomCreateRequest;
import br.com.homescholling.usecase.academic.classroom.adapter.external.dto.ClassroomFinishRequest;
import br.com.homescholling.usecase.academic.classroom.adapter.external.dto.ClassroomUpdateRequest;
import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import br.com.homescholling.usecase.academic.classroom.port.in.ClassroomInputPort;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.dto.PageResponseDto;
import java.net.URI;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST input adapter for Classroom operations.
 */
@RestController
@RequestMapping("/v1/api/classroom")
public class ClassroomController {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
        "id", "code", "subject", "startDate", "endDate"
    );

    private final ClassroomInputPort classroomInputPort;

    public ClassroomController(ClassroomInputPort classroomInputPort) {
        this.classroomInputPort = classroomInputPort;
    }

    @PostMapping
    public ResponseEntity<Classroom> create(@RequestBody ClassroomCreateRequest request) {
        Classroom classroom = Classroom.newInstance(
            UUID.randomUUID(),
            request.code(),
            request.subject(),
            request.startDate(),
            request.endDate()
        );

        Classroom created = classroomInputPort.create(classroom);

        return ResponseEntity
            .created(URI.create("/v1/api/classroom/" + created.id()))
            .body(created);
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<Classroom>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {

        PageRequest request = new PageRequest(page, size, sort, ALLOWED_SORT_FIELDS);
        PageResponseDto<Classroom> response = PageResponseDto.from(classroomInputPort.findAll(request));

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @RequestBody ClassroomUpdateRequest request) {

        Classroom current = classroomInputPort.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("classroom not found: " + id));

        Classroom toUpdate = Classroom.update(
            current.id(),
            current.aggregateUuid(),
            request.code(),
            request.subject(),
            request.startDate(),
            request.endDate()
        );

        classroomInputPort.update(toUpdate);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{aggregateUuid}/finish")
    public ResponseEntity<Void> finish(
            @PathVariable UUID aggregateUuid,
            @RequestBody(required = false) ClassroomFinishRequest request) {

        LocalDate endDate = request != null ? request.endDate() : null;
        classroomInputPort.finish(aggregateUuid, endDate);

        return ResponseEntity.noContent().build();
    }
}