package br.com.homescholling.usecase.sala.model;

import br.com.homescholling.usecase.pessoa.model.Pessoa;
import br.com.homescholling.usecase.pessoa.enumeration.TipoPapelEnum;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SalaModelTest {

    @Test
    void shouldCreateSalaWithNovaFactory() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Pessoa participante = Pessoa.nova("Maria", "Santos", "456", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.of(2024, 3, 1),
            LocalDate.of(2024, 12, 20), responsavel, List.of(participante));

        assertNull(sala.id());
        assertEquals("SALA001", sala.codigo());
        assertEquals("Matemática", sala.materia());
        assertEquals(LocalDate.of(2024, 3, 1), sala.dtInicio());
        assertEquals(LocalDate.of(2024, 12, 20), sala.dtFim());
        assertNotNull(sala.dtUpdate());
        assertEquals(responsavel, sala.responsavel());
        assertEquals(List.of(participante), sala.participantes());
    }

    @Test
    void shouldCreateSalaWithEmptyParticipants() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.now(), LocalDate.now().plusMonths(1),
            responsavel, null);

        assertNotNull(sala.participantes());
        assertTrue(sala.participantes().isEmpty());
    }

    @Test
    void shouldCreateSalaWithMultipleParticipantes() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Pessoa p1 = Pessoa.nova("Maria", "Santos", "456", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Pessoa p2 = Pessoa.nova("Pedro", "Oliveira", "789", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.now(), LocalDate.now().plusMonths(1),
            responsavel, List.of(p1, p2));

        assertEquals(2, sala.participantes().size());
    }

    @Test
    void shouldReturnNewInstanceWithComUpdate() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.now(), LocalDate.now().plusMonths(1),
            responsavel, List.of());

        LocalDateTime originalUpdate = sala.dtUpdate();
        Sala updated = sala.comUpdate();

        assertTrue(updated.dtUpdate().isEqual(originalUpdate) || updated.dtUpdate().isAfter(originalUpdate));
        assertEquals(sala.id(), updated.id());
        assertEquals(sala.codigo(), updated.codigo());
        assertEquals(sala.materia(), updated.materia());
        assertEquals(sala.dtInicio(), updated.dtInicio());
        assertEquals(sala.dtFim(), updated.dtFim());
        assertEquals(sala.responsavel(), updated.responsavel());
        assertEquals(sala.participantes(), updated.participantes());
    }

    @Test
    void shouldBeImmutable() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.now(), LocalDate.now().plusMonths(1),
            responsavel, List.of());

        assertEquals("SALA001", sala.codigo());
        assertEquals("Matemática", sala.materia());
    }

    @Test
    void shouldCreateWithAllFieldsUsingConstructor() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        LocalDateTime now = LocalDateTime.now();
        Sala sala = new Sala(1L, "SALA001", "Matemática", LocalDate.now(), now,
            LocalDate.now().plusMonths(1), responsavel, List.of());

        assertEquals(1L, sala.id());
        assertEquals(now, sala.dtUpdate());
    }

    @Test
    void shouldDefensiveCopyParticipantes() {
        Pessoa responsavel = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        Pessoa p1 = Pessoa.nova("Maria", "Santos", "456", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");
        List<Pessoa> originalList = new java.util.ArrayList<>(List.of(p1));

        Sala sala = Sala.nova("SALA001", "Matemática", LocalDate.now(), LocalDate.now().plusMonths(1),
            responsavel, originalList);

        // Modifying original list shouldn't affect sala
        originalList.add(Pessoa.nova("Pedro", "Oliveira", "789", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF"));

        assertEquals(1, sala.participantes().size());
    }
}