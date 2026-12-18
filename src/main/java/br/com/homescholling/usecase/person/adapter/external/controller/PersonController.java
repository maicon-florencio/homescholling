package br.com.homescholling.usecase.person.adapter.external.controller;

import br.com.homescholling.usecase.person.adapter.external.dto.PersonCreateRequest;
import br.com.homescholling.usecase.person.model.Person;
import br.com.homescholling.usecase.person.port.in.PersonInputPort;
import java.net.URI;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST input adapter for Person operations.
 * Thin controller: maps the request DTO to the domain model and delegates
 * to the input port. No business logic here.
 */
@RestController
@RequestMapping("/${api.version}/api/person")
public class PersonController {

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
}