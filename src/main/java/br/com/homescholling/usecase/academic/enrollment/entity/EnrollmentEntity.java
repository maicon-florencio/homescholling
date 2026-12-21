package br.com.homescholling.usecase.academic.enrollment.entity;

import br.com.homescholling.usecase.academic.person.entity.PersonEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "enrollment")
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_uuid", nullable = false, unique = true)
    private UUID aggregateUuid;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "update_date")

    private LocalDateTime updateDate = LocalDateTime.now();

    @Column(name = "end_date")
    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "person_id", nullable = false)
    private PersonEntity person;

    public EnrollmentEntity() {}

    public EnrollmentEntity(Long id, UUID aggregateUuid, LocalDate startDate,
                            LocalDateTime updateDate, LocalDate endDate,
                            PersonEntity person) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.startDate = startDate;
        this.updateDate = updateDate;
        this.endDate = endDate;
        this.person = person;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getAggregateUuid() { return aggregateUuid; }
    public void setAggregateUuid(UUID aggregateUuid) { this.aggregateUuid = aggregateUuid; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDateTime getUpdateDate() { return updateDate; }
    public void setUpdateDate(LocalDateTime updateDate) { this.updateDate = updateDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public PersonEntity getPerson() { return person; }
    public void setPerson(PersonEntity person) { this.person = person; }

    // Helper
    public void updateTimestamp() {
        this.updateDate = LocalDateTime.now();
    }
}
