package br.com.homescholling.usecase.common.pagination.dto;

import br.com.homescholling.usecase.common.pagination.PageResponse;
import java.util.List;

/**
 * Generic paginated response DTO for REST endpoints across all contexts.
 *
 * @param <T> the type of the content (domain model returned by the API)
 */
public record PageResponseDto<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages
) {

    /**
     * Builds a DTO from a domain PageResponse.
     */
    public static <T> PageResponseDto<T> from(PageResponse<T> response) {
        return new PageResponseDto<>(
            response.content(),
            response.page(),
            response.size(),
            response.totalElements(),
            response.totalPages()
        );
    }
}