package br.com.homescholling.usecase.pessoa.enumeration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TipoPapelEnumTest {

    @Test
    void shouldHaveThreeValues() {
        assertEquals(3, TipoPapelEnum.values().length);
    }

    @Test
    void shouldContainStudyTeacherNone() {
        assertTrue(containsValue("STUDY"));
        assertTrue(containsValue("TEACHER"));
        assertTrue(containsValue("NONE"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"STUDY", "study", "Study"})
    void shouldFindStudyCaseInsensitive(String value) {
        assertEquals(TipoPapelEnum.STUDY, TipoPapelEnum.fromValue(value));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEACHER", "teacher", "Teacher"})
    void shouldFindTeacherCaseInsensitive(String value) {
        assertEquals(TipoPapelEnum.TEACHER, TipoPapelEnum.fromValue(value));
    }

    @ParameterizedTest
    @ValueSource(strings = {"NONE", "none", "None"})
    void shouldFindNoneCaseInsensitive(String value) {
        assertEquals(TipoPapelEnum.NONE, TipoPapelEnum.fromValue(value));
    }

    @Test
    void shouldThrowForInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> TipoPapelEnum.fromValue("INVALID"));
    }

    @Test
    void shouldThrowForNullValue() {
        assertThrows(IllegalArgumentException.class, () -> TipoPapelEnum.fromValue(null));
    }

    @Test
    void shouldReturnCorrectValue() {
        assertEquals("STUDY", TipoPapelEnum.STUDY.getValue());
        assertEquals("TEACHER", TipoPapelEnum.TEACHER.getValue());
        assertEquals("NONE", TipoPapelEnum.NONE.getValue());
    }

    private boolean containsValue(String value) {
        for (TipoPapelEnum e : TipoPapelEnum.values()) {
            if (e.getValue().equals(value)) return true;
        }
        return false;
    }
}