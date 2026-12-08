package br.com.homescholling.usecase.classroom.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entity representation for Classroom.
 * Currently a plain class mirroring the domain model.
 * When JPA dependency is added, annotate with:
 * <pre>
 * @Entity
 * @Table(name = "classroom")
 * </pre>
 * and add JPA annotations to fields.
 */
public class ClassroomEntity {

    private Long id;
    private UUID aggregateUuid;
    private String code;
    private String subject;
    private LocalDate startDate;
    private LocalDateTime updateDate = LocalDateTime.now();
    private LocalDate endDate;

    public ClassroomEntity() {}

    public ClassroomEntity(Long id, UUID aggregateUuid, String code, String subject, LocalDate startDate,
                           LocalDateTime updateDate, LocalDate endDate) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.code = code;
        this.subject = subject;
        this.startDate = startDate;
        this.updateDate = updateDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getAggregateUuid() { return aggregateUuid; }
    public void setAggregateUuid(UUID aggregateUuid) { this.aggregateUuid = aggregateUuid; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDateTime getUpdateDate() { return updateDate; }
    public void setUpdateDate(LocalDateTime updateDate) { this.updateDate = updateDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    // Helpers
    public void updateTimestamp() {
        this.updateDate = LocalDateTime.now();
    }
}