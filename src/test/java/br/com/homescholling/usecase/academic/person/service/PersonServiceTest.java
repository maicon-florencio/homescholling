package br.com.homescholling.usecase.academic.person.service;

import br.com.homescholling.usecase.academic.person.service.PersonService;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.person.model.Person;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
import java.time.LocalDate;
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
class PersonServiceTest {

    @Mock
    private PersonOutputPort repository;

    @InjectMocks
    private PersonService service;

    private Person newPerson() {
        return Person.newInstance(
            UUID.randomUUID(),
            "João", "Silva", "12345678900", "link", LocalDate.of(2000, 1, 1),
            "Rua", "Bairro", "12345-678", "Comp", "Cidade", "SP"
        );
    }

    @Test
    void shouldCreatePerson() {
        Person input = newPerson();
        Person saved = new Person(1L, input.aggregateUuid(), input.firstName(), input.lastName(),
                input.document(), input.classAccessLink(), input.birthDate(), input.street(),
                input.neighborhood(), input.zipCode(), input.complement(), input.city(), input.state(),
                input.roles());

        when(repository.existsByDocument(input.document())).thenReturn(false);
        when(repository.save(any(Person.class))).thenReturn(saved);

        Person result = service.create(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(input.document(), result.document());
        verify(repository).save(input);
    }

    @Test
    void shouldThrowWhenPersonIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.create(null));
        assertEquals("person is required", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowWhenPersonAlreadyHasId() {
        Person input = new Person(1L, UUID.randomUUID(), "João", "Silva", "123", "link", LocalDate.now(),
                "Rua", "Bairro", "CEP", "Comp", "Cidade", "SP", java.util.List.of());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));
        assertEquals("person must not have an ID to be created", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenDocumentAlreadyRegistered() {
        Person input = newPerson();
        when(repository.existsByDocument(input.document())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> service.create(input));

        assertEquals("document already registered: " + input.document(), exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldFindAllPaginated() {
        PageRequest request = PageRequest.of("id", Set.of("id", "firstName"));
        PageResponse<Person> expected = new PageResponse<>(
            java.util.List.of(newPerson()), 0, 10, 1, 1
        );
        when(repository.findAll(request)).thenReturn(expected);

        PageResponse<Person> result = service.findAll(request);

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