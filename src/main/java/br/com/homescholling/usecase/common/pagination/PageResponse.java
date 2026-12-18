package br.com.homescholling.usecase.common.pagination;

import java.util.List;

/**
 * Technology-agnostic paginated result shared by all contexts.
 *
 * @param <T> the type of the paginated content (usually a domain model)
 */
public record PageResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages
) {}