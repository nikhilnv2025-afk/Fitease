package com.ProjectOne.Fitease.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)  // it tells to automatically generate the unviersally unique identifier for entity primary key
    private String id;
    private String firstName;
    private String lastName;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;

    @OneToMany(
            mappedBy = "users", // with whome the other entity is mapped
            cascade = CascadeType.ALL, orphanRemoval = true
    )
//    @JsonIgnore // spring boot will convert the data automatically to json to avoid that we use this
    private List<Activity> activities = new ArrayList<>();

    @OneToMany(
            mappedBy = "users", // with whome the other entity is mapped
            cascade = CascadeType.ALL, orphanRemoval = true
    )
    @JsonIgnore // spring boot will convert the data automatically to json to avoid that we use this
    private List<Recommendation> recommendations = new ArrayList<>();

}
