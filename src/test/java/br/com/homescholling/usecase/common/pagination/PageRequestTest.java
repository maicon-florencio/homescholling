package br.com.homescholling.usecase.common.pagination;

import br.com.homescholling.common.pagination.PageRequest;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PageRequestTest {

    private static final Set<String> ALLOWED = Set.of("id", "firstName", "document");

    @Test
    void shouldCreateWithDefaults() {
        PageRequest request = PageRequest.defaults(ALLOWED);

        assertEquals(0, request.page());
        assertEquals(10, request.size());
        assertEquals("id", request.sort());
    }

    @Test
    void shouldCreateWithGivenValues() {
        PageRequest request = new PageRequest(2, 25, "firstName", ALLOWED);

        assertEquals(2, request.page());
        assertEquals(25, request.size());
        assertEquals("firstName", request.sort());
    }

    @Test
    void shouldUseDefaultSortWhenBlank() {
        PageRequest request = new PageRequest(0, 10, "  ", ALLOWED);

        assertEquals("id", request.sort());
    }

    @Test
    void shouldThrowWhenPageIsNegative() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new PageRequest(-1, 10, "id", ALLOWED)
        );

        assertEquals("page must be greater than or equal to 0", exception.getMessage());
    }

    @Test
    void shouldThrowWhenSizeIsZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new PageRequest(0, 0, "id", ALLOWED)
        );

        assertEquals("size must be between 1 and 100", exception.getMessage());
    }

    @Test
    void shouldThrowWhenSizeExceedsMax() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new PageRequest(0, 101, "id", ALLOWED)
        );

        assertEquals("size must be between 1 and 100", exception.getMessage());
    }

    @Test
    void shouldAllowMaxSize() {
        PageRequest request = new PageRequest(0, 100, "id", ALLOWED);

        assertEquals(100, request.size());
    }

    @Test
    void shouldThrowWhenSortIsNotAllowed() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new PageRequest(0, 10, "birthDate", ALLOWED)
        );

        assertEquals("invalid sort field: birthDate", exception.getMessage());
    }

    @Test
    void shouldThrowWhenAllowedSortFieldsIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class, () ->
            new PageRequest(0, 10, "id", null)
        );

        assertEquals("allowedSortFields is required", exception.getMessage());
    }

    @Test
    void shouldCreateWithOfFactory() {
        PageRequest request = PageRequest.of("document", ALLOWED);

        assertEquals(0, request.page());
        assertEquals(10, request.size());
        assertEquals("document", request.sort());
    }
}