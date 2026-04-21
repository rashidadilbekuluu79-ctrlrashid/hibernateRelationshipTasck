package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "owners")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "owner_gen")
    @SequenceGenerator(name = "owner_gen",sequenceName = "owner_seq",allocationSize = 1)
    Long id;
    @Column(name = "first_name")
    String firstName;
    @Column(name = "last_name")
    String LastName;
    int age;
    @OneToMany(mappedBy = "owner")
    List<Gadget> gadgets;
    @OneToOne
    Passport passport;
    @OneToMany
    List<House> houses;
    @ManyToOne
    Country country;
    @ManyToMany(mappedBy = "programmers")
    List<WorkingDraft> workingDrafts;

    public Owner(String lastName, String firstName, int age) {
        LastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }

    public Owner(String firstName, String lastName, int age, List<Gadget> gadgets, Passport passport, List<House> houses, Country country) {
        this.firstName = firstName;
        LastName = lastName;
        this.age = age;
        this.gadgets = gadgets;
        this.passport = passport;
        this.houses = houses;
        this.country = country;
    }
}
