package com.ProjectOne.Fitease.models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.SQLType;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data // it is the combination of getter and setter
@Entity
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Enumerated(EnumType.STRING)
    private ActivityType activityType;
    @JdbcTypeCode(SqlTypes.JSON) // if you want to accept only the json object in the database
    @Column(columnDefinition = "json")
    private Map<String,Object> addtionalMetrics;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(
            name = "Userid",nullable = false, foreignKey = @ForeignKey(name = "fk_activity_user")
    )
    @JsonBackReference
    private Users users;

    @OneToMany(
            mappedBy = "activity",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference("activity-recommendation")
    private List<Recommendation> recommendations;
}
