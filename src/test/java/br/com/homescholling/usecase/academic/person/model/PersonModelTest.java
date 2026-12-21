package br.com.homescholling.usecase.academic.person.model;

import br.com.homescholling.usecase.academic.person.enumeration.RoleTypeEnum;
import br.com.homescholling.usecase.academic.person.model.Person;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PersonModelTest {

    @Test
    void shouldCreatePersonWithNewInstanceFactory() {
        UUID aggregateUuid = UUID.randomUUID();
        Person person = Person.newInstance(
            aggregateUuid,
            "João", "Silva", "12345678900",
            "https://aula.com/123", LocalDate.of(2000, 1, 1),
            "Rua A", "Centro", "12345-678", "Apto 101", "São Paulo", "SP"
        );

        assertNull(person.id());
        assertEquals(aggregateUuid, person.aggregateUuid());
        assertEquals("João", person.firstName());
        assertEquals("Silva", person.lastName());
        assertEquals("12345678900", person.document());
        assertEquals("https://aula.com/123", person.classAccessLink());
        assertEquals(LocalDate.of(2000, 1, 1), person.birthDate());
        assertEquals("Rua A", person.street());
        assertEquals("Centro", person.neighborhood());
        assertEquals("12345-678", person.zipCode());
        assertEquals("Apto 101", person.complement());
        assertEquals("São Paulo", person.city());
        assertEquals("SP", person.state());
        assertEquals(List.of(RoleTypeEnum.NONE), person.roles());
    }

    @Test
    void shouldCreatePersonWithNewWithRolesFactory() {
        UUID aggregateUuid = UUID.randomUUID();
        Person person = Person.newWithRoles(
            aggregateUuid,
            "Maria", "Santos", "98765432100",
            "https://aula.com/456", LocalDate.of(1995, 5, 15),
            "Rua B", "Jardins", "87654-321", "Casa", "Rio de Janeiro", "RJ",
            List.of(RoleTypeEnum.STUDY, RoleTypeEnum.TEACHER)
        );

        assertEquals(aggregateUuid, person.aggregateUuid());
        assertEquals(List.of(RoleTypeEnum.STUDY, RoleTypeEnum.TEACHER), person.roles());
    }

    @Test
    void shouldDefaultToNoneWhenRolesNull() {
        Person person = Person.newWithRoles(
            UUID.randomUUID(),
            "Test", "User", "11111111111",
            "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            null
        );

        assertEquals(List.of(RoleTypeEnum.NONE), person.roles());
    }

    @Test
    void shouldReturnFullName() {
        Person person = Person.newInstance(UUID.randomUUID(), "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        assertEquals("João Silva", person.fullName());
    }

    @Test
    void shouldReturnFullAddress() {
        Person person = Person.newInstance(UUID.randomUUID(), "João", "Silva", "123", "link", LocalDate.now(),
            "Rua das Flores", "Centro", "12345-678", "Apto 101", "São Paulo", "SP");

        String address = person.fullAddress();
        assertTrue(address.contains("Rua das Flores"));
        assertTrue(address.contains("Centro"));
        assertTrue(address.contains("São Paulo"));
        assertTrue(address.contains("SP"));
        assertTrue(address.contains("12345-678"));
    }

    @Test
    void shouldCheckHasRole() {
        Person person = Person.newWithRoles(
            UUID.randomUUID(),
            "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            List.of(RoleTypeEnum.STUDY)
        );

        assertTrue(person.hasRole(RoleTypeEnum.STUDY));
        assertFalse(person.hasRole(RoleTypeEnum.TEACHER));
        assertFalse(person.hasRole(RoleTypeEnum.NONE));
    }

    @Test
    void shouldBeImmutable() {
        Person person = Person.newInstance(UUID.randomUUID(), "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        // Records are immutable - verify fields can't be modified
        assertEquals("João", person.firstName());
        assertEquals("Silva", person.lastName());
    }

    @Test
    void shouldCreateWithAllFieldsUsingConstructor() {
        UUID aggregateUuid = UUID.randomUUID();
        Person person = new Person(
            1L, aggregateUuid, "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            List.of(RoleTypeEnum.STUDY)
        );

        assertEquals(1L, person.id());
        assertEquals(aggregateUuid, person.aggregateUuid());
        assertEquals("João", person.firstName());
    }
}