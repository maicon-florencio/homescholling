package br.com.homescholling.usecase.classroom.adapter.driven;

import br.com.homescholling.usecase.classroom.converter.ClassroomConverter;
import br.com.homescholling.usecase.classroom.model.Classroom;
import br.com.homescholling.usecase.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

/**
 * Driven adapter implementing the ClassroomOutputPort with JPA persistence.
 */
@Component
public class ClassroomPersistenceAdapter implements ClassroomOutputPort {

    private final ClassroomJpaRepository jpaRepository;
    private final ClassroomConverter converter;

    public ClassroomPersistenceAdapter(ClassroomJpaRepository jpaRepository, ClassroomConverter converter) {
        this.jpaRepository = jpaRepository;
        this.converter = converter;
    }

    @Override
    public Classroom save(Classroom classroom) {
        var entity = jpaRepository.save(converter.toEntity(classroom));
        return converter.toModel(entity);
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaRepository.existsByCode(code);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public PageResponse<Classroom> findAll(PageRequest request) {
        org.springframework.data.domain.PageRequest pageable =
            org.springframework.data.domain.PageRequest.of(request.page(), request.size(), Sort.by(request.sort()));
        Page<Classroom> page = jpaRepository.findAll(pageable).map(converter::toModel);

        return new PageResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages()
        );
    }
}