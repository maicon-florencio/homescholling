package br.com.homescholling.usecase.enrollment.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entity representation for Enrollment.
 * Currently a plain class mirroring the domain model.
 * When JPA dependency is added, annotate with:
 * <pre>
 * @Entity
 * @Table(name = "enrollment")
 * </pre>
 * and add JPA annotations to fields.
 */
public class EnrollmentEntity {

    private Long id;
    private UUID aggregateUuid;
    private LocalDate startDate;
    private LocalDateTime updateDate = LocalDateTime.now();
    private LocalDate endDate;
    private UUID personAggregateUuid;

    public EnrollmentEntity() {}

    public EnrollmentEntity(Long id, UUID aggregateUuid, LocalDate startDate,
                            LocalDateTime updateDate, LocalDate endDate,
                            UUID personAggregateUuid) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.startDate = startDate;
        this.updateDate = updateDate;
        this.endDate = endDate;
        this.personAggregateUuid = personAggregateUuid;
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

    public UUID getPersonAggregateUuid() { return personAggregateUuid; }
    public void setPersonAggregateUuid(UUID personAggregateUuid) { this.personAggregateUuid = personAggregateUuid; }

    // Helper
    public void updateTimestamp() {
        this.updateDate = LocalDateTime.now();
    }
}