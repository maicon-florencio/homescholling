package br.com.homescholling.usecase.academic.classroom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "classroom")
public class ClassroomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_uuid", nullable = false, unique = true)
    private UUID aggregateUuid;

    @Column(nullable = false, unique = true)
    private String code;

    private String subject;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "update_date")

    private LocalDateTime updateDate = LocalDateTime.now();

    @Column(name = "end_date")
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
