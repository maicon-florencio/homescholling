package br.com.homescholling.usecase.academic.person.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for creating a Person.
 * External representation, kept separate from the domain model.
 */
public record PersonCreateRequest(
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
    String state
) {}