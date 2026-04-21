package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "passports")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "passport_gen")
    @SequenceGenerator(name = "passport_gen",sequenceName = "passport_seq",allocationSize = 1)
    Long id;
    Long inn;
    @OneToOne(mappedBy = "passport")
    Owner owner;

    public Passport(Long inn, Owner owner) {
        this.inn = inn;
        this.owner = owner;
    }

    public Passport(Long inn) {
        this.inn = inn;
    }
}
