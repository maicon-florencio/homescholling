package br.com.homescholling.usecase.academic.enrollment.adapter.external.controller;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.dto.PageResponseDto;
import br.com.homescholling.usecase.academic.enrollment.adapter.external.dto.EnrollmentCreateRequest;
import br.com.homescholling.usecase.academic.enrollment.adapter.external.dto.EnrollmentFinishRequest;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.in.EnrollmentInputPort;
import java.net.URI;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST input adapter for Enrollment operations.
 */
@RestController
@RequestMapping("/v1/api/enrollment")
public class EnrollmentController {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
        "id", "startDate", "updateDate", "endDate", "personId"
    );

    private final EnrollmentInputPort enrollmentInputPort;

    public EnrollmentController(EnrollmentInputPort enrollmentInputPort) {
        this.enrollmentInputPort = enrollmentInputPort;
    }

    @PostMapping
    public ResponseEntity<Enrollment> create(@RequestBody EnrollmentCreateRequest request) {
        Enrollment enrollment = Enrollment.newInstance(
            UUID.randomUUID(),
            request.startDate(),
            request.endDate(),
            request.personId()
        );

        Enrollment created = enrollmentInputPort.create(enrollment);

        return ResponseEntity
            .created(URI.create("/v1/api/enrollment/" + created.id()))
            .body(created);
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<Enrollment>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {

        PageRequest request = new PageRequest(page, size, sort, ALLOWED_SORT_FIELDS);
        PageResponseDto<Enrollment> response = PageResponseDto.from(enrollmentInputPort.findAll(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{aggregateUuid}/finish")
    public ResponseEntity<Void> finish(
            @PathVariable UUID aggregateUuid,
            @RequestBody(required = false) EnrollmentFinishRequest request) {

        LocalDate endDate = request != null ? request.endDate() : null;
        enrollmentInputPort.finish(aggregateUuid, endDate);

        return ResponseEntity.noContent().build();
    }
}