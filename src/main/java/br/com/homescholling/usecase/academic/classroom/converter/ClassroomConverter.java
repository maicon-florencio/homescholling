package br.com.homescholling.usecase.academic.classroom.converter;

import br.com.homescholling.usecase.academic.classroom.entity.ClassroomEntity;
import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import org.springframework.stereotype.Component;

/**
 * Manual converter between Classroom domain model and ClassroomEntity.
 */
@Component
public class ClassroomConverter {

    public ClassroomEntity toEntity(Classroom model) {
        if (model == null) {
            return null;
        }
        return new ClassroomEntity(
            model.id(),
            model.aggregateUuid(),
            model.code(),
            model.subject(),
            model.startDate(),
            model.updateDate(),
            model.endDate()
        );
    }

    public Classroom toModel(ClassroomEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Classroom(
            entity.getId(),
            entity.getAggregateUuid(),
            entity.getCode(),
            entity.getSubject(),
            entity.getStartDate(),
            entity.getUpdateDate(),
            entity.getEndDate()
        );
    }
}