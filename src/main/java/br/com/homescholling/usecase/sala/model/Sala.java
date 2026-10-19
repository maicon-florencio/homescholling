package br.com.homescholling.usecase.sala.model;

import br.com.homescholling.usecase.pessoa.model.Pessoa;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Domain model for Sala.
 * Pure Java representation - no framework annotations.
 */
public record Sala(
    Long id,
    String codigo,
    String materia,
    LocalDate dtInicio,
    LocalDateTime dtUpdate,
    LocalDate dtFim,
    Pessoa responsavel,
    List<Pessoa> participantes
) {

    /**
     * Factory method for creating a new Sala without ID (for persistence).
     */
    public static Sala nova(String codigo, String materia, LocalDate dtInicio,
                            LocalDate dtFim, Pessoa responsavel,
                            List<Pessoa> participantes) {
        return new Sala(
            null,
            codigo,
            materia,
            dtInicio,
            LocalDateTime.now(),
            dtFim,
            responsavel,
            participantes != null ? List.copyOf(participantes) : List.of()
        );
    }

    /**
     * Returns a new Sala with updated timestamp.
     */
    public Sala comUpdate() {
        return new Sala(id, codigo, materia, dtInicio, LocalDateTime.now(), dtFim, responsavel, participantes);
    }
}