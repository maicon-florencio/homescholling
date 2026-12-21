package br.com.homescholling.usecase.academic.enrollmentassignment.entity;

import br.com.homescholling.usecase.academic.classroom.entity.ClassroomEntity;
import br.com.homescholling.usecase.academic.enrollment.entity.EnrollmentEntity;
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
@Table(name = "enrollment_assignment")
public class EnrollmentAssignmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_uuid", nullable = false, unique = true)
    private UUID aggregateUuid;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "classroom_id", nullable = false)
    private ClassroomEntity classroom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enrollment_id", nullable = false)
    private EnrollmentEntity enrollment;

    @Column(name = "create_date", nullable = false)

    private LocalDate createDate;

    @Column(name = "update_date")

    private LocalDateTime updateDate = LocalDateTime.now();

    @Column(name = "end_date")
    private LocalDate endDate;

    public EnrollmentAssignmentEntity() {}

    public EnrollmentAssignmentEntity(Long id, UUID aggregateUuid, ClassroomEntity classroom,
                                      EnrollmentEntity enrollment, LocalDate createDate,
                                      LocalDateTime updateDate, LocalDate endDate) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.classroom = classroom;
        this.enrollment = enrollment;
        this.createDate = createDate;
        this.updateDate = updateDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getAggregateUuid() { return aggregateUuid; }
    public void setAggregateUuid(UUID aggregateUuid) { this.aggregateUuid = aggregateUuid; }

    public ClassroomEntity getClassroom() { return classroom; }
    public void setClassroom(ClassroomEntity classroom) { this.classroom = classroom; }

    public EnrollmentEntity getEnrollment() { return enrollment; }
    public void setEnrollment(EnrollmentEntity enrollment) { this.enrollment = enrollment; }

    public LocalDate getCreateDate() { return createDate; }
    public void setCreateDate(LocalDate createDate) { this.createDate = createDate; }

    public LocalDateTime getUpdateDate() { return updateDate; }
    public void setUpdateDate(LocalDateTime updateDate) { this.updateDate = updateDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    // Helper
    public void updateTimestamp() {
        this.updateDate = LocalDateTime.now();
    }
}
