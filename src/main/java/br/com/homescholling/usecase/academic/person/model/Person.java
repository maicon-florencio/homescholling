package br.com.homescholling.usecase.academic.person.model;

import br.com.homescholling.usecase.academic.person.enumeration.RoleTypeEnum;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Domain model for Person.
 * Pure Java representation - no framework annotations.
 * When JPA is added, a separate Entity class will be created in entity/.
 */
public record Person(
    Long id,
    UUID aggregateUuid,
    String firstName,
    String lastName,
    String document,
    String classAccessLink,
    LocalDate birthDate,
    String street,
    String neighborhood,
    String zipCode,
    String complement,
    String city,
    String state,
    List<RoleTypeEnum> roles
) {

    /**
     * Factory method for creating a new Person without ID (for persistence).
     */
    public static Person newInstance(UUID aggregateUuid, String firstName, String lastName, String document,
                                     String classAccessLink, LocalDate birthDate,
                                     String street, String neighborhood, String zipCode,
                                     String complement, String city, String state) {
        return new Person(
            null, aggregateUuid, firstName, lastName, document, classAccessLink, birthDate,
            street, neighborhood, zipCode, complement, city, state,
            List.of(RoleTypeEnum.NONE)
        );
    }

    /**
     * Factory method with all fields including roles.
     */
    public static Person newWithRoles(UUID aggregateUuid, String firstName, String lastName, String document,
                                      String classAccessLink, LocalDate birthDate,
                                      String street, String neighborhood, String zipCode,
                                      String complement, String city, String state,
                                      List<RoleTypeEnum> roles) {
        return new Person(
            null, aggregateUuid, firstName, lastName, document, classAccessLink, birthDate,
            street, neighborhood, zipCode, complement, city, state,
            roles != null ? List.copyOf(roles) : List.of(RoleTypeEnum.NONE)
        );
    }

    /**
     * Returns full name.
     */
    public String fullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns formatted address.
     */
    public String fullAddress() {
        return String.format("%s, %s - %s - %s/%s - ZIP: %s",
                street, complement, neighborhood, city, state, zipCode);
    }

    /**
     * Checks if person has a specific role.
     */
    public boolean hasRole(RoleTypeEnum role) {
        return roles != null && roles.contains(role);
    }
}