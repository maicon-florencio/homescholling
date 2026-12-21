package br.com.homescholling.usecase.academic.person.entity;

import br.com.homescholling.usecase.academic.person.enumeration.RoleTypeEnum;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "person")
public class PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_uuid", nullable = false, unique = true)
    private UUID aggregateUuid;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String document;

    @Column(name = "class_access_link")
    private String classAccessLink;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    private String street;

    private String neighborhood;

    @Column(name = "zip_code")
    private String zipCode;

    private String complement;

    private String city;

    private String state;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "person_roles", joinColumns = @JoinColumn(name = "person_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private List<RoleTypeEnum> roles = new ArrayList<>(List.of(RoleTypeEnum.NONE));

    public PersonEntity() {}

    public PersonEntity(Long id, UUID aggregateUuid, String firstName, String lastName, String document,
                        String classAccessLink, LocalDate birthDate,
                        String street, String neighborhood, String zipCode,
                        String complement, String city, String state,
                        List<RoleTypeEnum> roles) {
        this.id = id;
        this.aggregateUuid = aggregateUuid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.document = document;
        this.classAccessLink = classAccessLink;
        this.birthDate = birthDate;
        this.street = street;
        this.neighborhood = neighborhood;
        this.zipCode = zipCode;
        this.complement = complement;
        this.city = city;
        this.state = state;
        this.roles = roles != null ? roles : new ArrayList<>(List.of(RoleTypeEnum.NONE));
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getAggregateUuid() { return aggregateUuid; }
    public void setAggregateUuid(UUID aggregateUuid) { this.aggregateUuid = aggregateUuid; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }

    public String getClassAccessLink() { return classAccessLink; }
    public void setClassAccessLink(String classAccessLink) { this.classAccessLink = classAccessLink; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getNeighborhood() { return neighborhood; }
    public void setNeighborhood(String neighborhood) { this.neighborhood = neighborhood; }

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public String getComplement() { return complement; }
    public void setComplement(String complement) { this.complement = complement; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public List<RoleTypeEnum> getRoles() { return roles; }
    public void setRoles(List<RoleTypeEnum> roles) { this.roles = roles; }

    // Helper
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFullAddress() {
        return String.format("%s, %s - %s - %s/%s - ZIP: %s",
                street, complement, neighborhood, city, state, zipCode);
    }
}