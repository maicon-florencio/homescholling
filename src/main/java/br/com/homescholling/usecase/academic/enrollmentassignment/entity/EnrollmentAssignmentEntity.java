package br.com.homescholling.usecase.academic.enrollmentassignment.entity;

import br.com.homescholling.usecase.academic.classroom.entity.ClassroomEntity;
import br.com.homescholling.usecase.academic.enrollment.entity.EnrollmentEntity;
import br.com.homescholling.usecase.academic.enrollmentassignment.enumeration.EnrollmentAssignmentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EnrollmentAssignmentStatus status = EnrollmentAssignmentStatus.PENDING;

    public EnrollmentAssignmentEntity() {}

    public EnrollmentAssignmentEntity(Long id, UUID aggregateUuid, ClassroomEntity classroom,
                                      EnrollmentEntity enrollment, LocalDate createDate,
                                      LocalDateTime updateDate, LocalDate endDate) {
        this(id, aggregateUuid, classroom, enrollment, createDate, updateDate, endDate,
             EnrollmentAssignmentStatus.PENDING);
    }

    public EnrollmentAssignmentEntity(Long id, UUID aggregateUuid, ClassroomEntity classroom,
                                      EnrollmentEntity enrollment, LocalDate createDate,
                                      LocalDateTime updateDate, LocalDate endDate,
                                      EnrollmentAssignmentStatus status) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.classroom = classroom;
        this.enrollment = enrollment;
        this.createDate = createDate;
        this.updateDate = updateDate;
        this.endDate = endDate;
        this.status = status != null ? status : EnrollmentAssignmentStatus.PENDING;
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

    public EnrollmentAssignmentStatus getStatus() { return status; }
    public void setStatus(EnrollmentAssignmentStatus status) { this.status = status; }

    // Helper
    public void updateTimestamp() {
        this.updateDate = LocalDateTime.now();
    }
}
