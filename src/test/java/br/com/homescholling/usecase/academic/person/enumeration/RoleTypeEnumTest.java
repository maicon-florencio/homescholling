package br.com.homescholling.usecase.academic.person.enumeration;

import br.com.homescholling.usecase.academic.person.enumeration.RoleTypeEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTypeEnumTest {

    @Test
    void shouldHaveExpectedValues() {
        assertArrayEquals(
            new RoleTypeEnum[]{RoleTypeEnum.STUDY, RoleTypeEnum.TEACHER, RoleTypeEnum.NONE},
            RoleTypeEnum.values()
        );
    }

    @Test
    void shouldReturnValue() {
        assertEquals("STUDY", RoleTypeEnum.STUDY.getValue());
        assertEquals("TEACHER", RoleTypeEnum.TEACHER.getValue());
        assertEquals("NONE", RoleTypeEnum.NONE.getValue());
    }

    @Test
    void shouldFromValueIgnoreCase() {
        assertEquals(RoleTypeEnum.STUDY, RoleTypeEnum.fromValue("study"));
        assertEquals(RoleTypeEnum.TEACHER, RoleTypeEnum.fromValue("TEACHER"));
        assertEquals(RoleTypeEnum.NONE, RoleTypeEnum.fromValue("None"));
    }

    @Test
    void shouldThrowForUnknownValue() {
        assertThrows(IllegalArgumentException.class, () -> RoleTypeEnum.fromValue("UNKNOWN"));
    }

    @Test
    void shouldThrowForNullValue() {
        assertThrows(IllegalArgumentException.class, () -> RoleTypeEnum.fromValue(null));
    }
}