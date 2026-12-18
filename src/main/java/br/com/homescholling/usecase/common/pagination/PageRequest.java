package br.com.homescholling.usecase.common.pagination;

import java.util.Objects;
import java.util.Set;

/**
 * Technology-agnostic pagination request shared by all contexts.
 * Carries page index, page size, sort field and the whitelist of allowed
 * sort fields supplied by the calling context.
 */
public record PageRequest(
    int page,
    int size,
    String sort,
    Set<String> allowedSortFields
) {

    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_SIZE = 10;
    public static final int MAX_SIZE = 100;
    public static final String DEFAULT_SORT = "id";

    public PageRequest {
        Objects.requireNonNull(allowedSortFields, "allowedSortFields is required");
        if (page < 0) {
            throw new IllegalArgumentException("page must be greater than or equal to 0");
        }
        if (size < 1 || size > MAX_SIZE) {
            throw new IllegalArgumentException("size must be between 1 and " + MAX_SIZE);
        }
        String sortField = (sort == null || sort.isBlank()) ? DEFAULT_SORT : sort.trim();
        if (!allowedSortFields.contains(sortField)) {
            throw new IllegalArgumentException("invalid sort field: " + sortField);
        }
        sort = sortField;
    }

    /**
     * Creates a request using the default page and size with the given sort field.
     */
    public static PageRequest of(String sort, Set<String> allowedSortFields) {
        return new PageRequest(DEFAULT_PAGE, DEFAULT_SIZE, sort, allowedSortFields);
    }

    /**
     * Creates a request using all defaults.
     */
    public static PageRequest defaults(Set<String> allowedSortFields) {
        return new PageRequest(DEFAULT_PAGE, DEFAULT_SIZE, DEFAULT_SORT, allowedSortFields);
    }
}