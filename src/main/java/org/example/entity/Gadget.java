package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "gadgets")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Gadget {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gadget_gen")
    @SequenceGenerator(name = "gadget_gen",sequenceName = "gadget_seq",allocationSize = 1)
    Long id;
    String name;
    String model;
    @ManyToOne
    Owner owner;

}
