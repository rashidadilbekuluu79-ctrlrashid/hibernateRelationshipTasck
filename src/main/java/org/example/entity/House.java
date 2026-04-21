package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "houses")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "capital_gen")
    @SequenceGenerator(name = "capital_gen",sequenceName = "capital_seq",allocationSize = 1)
    Long id;
    String address;
    int area;

}
