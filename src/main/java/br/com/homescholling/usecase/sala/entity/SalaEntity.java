package br.com.homescholling.usecase.sala.entity;

import br.com.homescholling.usecase.pessoa.entity.PessoaEntity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representation for Sala.
 * Currently a plain class mirroring the domain model.
 * When JPA dependency is added, annotate with:
 * <pre>
 * @Entity
 * @Table(name = "sala")
 * </pre>
 * and add JPA annotations to fields.
 */
public class SalaEntity {

    private Long id;
    private String codigo;
    private String materia;
    private LocalDate dtInicio;
    private LocalDateTime dtUpdate = LocalDateTime.now();
    private LocalDate dtFim;
    private PessoaEntity responsavel;
    private List<PessoaEntity> participantes = new ArrayList<>();

    public SalaEntity() {}

    public SalaEntity(Long id, String codigo, String materia, LocalDate dtInicio,
                      LocalDateTime dtUpdate, LocalDate dtFim,
                      PessoaEntity responsavel, List<PessoaEntity> participantes) {
        this.id = id;
        this.codigo = codigo;
        this.materia = materia;
        this.dtInicio = dtInicio;
        this.dtUpdate = dtUpdate;
        this.dtFim = dtFim;
        this.responsavel = responsavel;
        this.participantes = participantes != null ? participantes : new ArrayList<>();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public LocalDate getDtInicio() { return dtInicio; }
    public void setDtInicio(LocalDate dtInicio) { this.dtInicio = dtInicio; }

    public LocalDateTime getDtUpdate() { return dtUpdate; }
    public void setDtUpdate(LocalDateTime dtUpdate) { this.dtUpdate = dtUpdate; }

    public LocalDate getDtFim() { return dtFim; }
    public void setDtFim(LocalDate dtFim) { this.dtFim = dtFim; }

    public PessoaEntity getResponsavel() { return responsavel; }
    public void setResponsavel(PessoaEntity responsavel) { this.responsavel = responsavel; }

    public List<PessoaEntity> getParticipantes() { return participantes; }
    public void setParticipantes(List<PessoaEntity> participantes) { this.participantes = participantes; }

    // Helpers
    public void addParticipante(PessoaEntity pessoa) {
        if (pessoa != null) this.participantes.add(pessoa);
    }

    public void removeParticipante(PessoaEntity pessoa) {
        this.participantes.remove(pessoa);
    }

    public void atualizarTimestamp() {
        this.dtUpdate = LocalDateTime.now();
    }
}