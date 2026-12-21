package br.com.homescholling.usecase.academic.person.adapter.external.controller;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.dto.PageResponseDto;
import br.com.homescholling.usecase.academic.person.adapter.external.dto.PersonCreateRequest;
import br.com.homescholling.usecase.academic.person.model.Person;
import br.com.homescholling.usecase.academic.person.port.in.PersonInputPort;
import java.net.URI;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST input adapter for Person operations.
 * Thin controller: maps requests to the domain model and delegates
 * to the input port. No business logic here.
 */
@RestController
@RequestMapping("/v1/api/person")
public class PersonController {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
        "id", "firstName", "lastName", "document", "birthDate", "city", "state"
    );

    private final PersonInputPort personInputPort;

    public PersonController(PersonInputPort personInputPort) {
        this.personInputPort = personInputPort;
    }

    @PostMapping
    public ResponseEntity<Person> create(@RequestBody PersonCreateRequest request) {
        Person person = Person.newInstance(
            UUID.randomUUID(),
            request.firstName(),
            request.lastName(),
            request.document(),
            request.classAccessLink(),
            request.birthDate(),
            request.street(),
            request.neighborhood(),
            request.zipCode(),
            request.complement(),
            request.city(),
            request.state()
        );

        Person created = personInputPort.create(person);

        return ResponseEntity
            .created(URI.create("/v1/api/person/" + created.id()))
            .body(created);
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<Person>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {

        PageRequest request = new PageRequest(page, size, sort, ALLOWED_SORT_FIELDS);
        PageResponseDto<Person> response = PageResponseDto.from(personInputPort.findAll(request));

        return ResponseEntity.ok(response);
    }
}