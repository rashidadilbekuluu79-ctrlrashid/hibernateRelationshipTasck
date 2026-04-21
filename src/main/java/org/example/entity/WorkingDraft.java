package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "workin_projects")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WorkingDraft {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "workin_draft_gen")
    @SequenceGenerator(name = "workin_draft_gen",sequenceName = "workin_draft_seq",allocationSize = 1)
    Long id;
    LocalDate deadlines;
    String descriptions;
    @ManyToMany
    List<Owner> programmers;

    public WorkingDraft(LocalDate deadlines, String descriptions) {
        this.deadlines = deadlines;
        this.descriptions = descriptions;
    }
}
