package com.ProjectOne.Fitease.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Recommendation
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String type;

    @Column(length = 2000)
    private String recommendation;

    @JdbcTypeCode(SqlTypes.JSON) // if you want to accept only the json object in the database
    @Column(columnDefinition = "json")
    private List<String> improvements;
    @JdbcTypeCode(SqlTypes.JSON) // if you want to accept only the json object in the database
    @Column(columnDefinition = "json")
    private List<String> suggestion;
    @JdbcTypeCode(SqlTypes.JSON) // if you want to accept only the json object in the database
    @Column(columnDefinition = "json")
    private List<String> safety;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "userid",nullable = false, foreignKey = @ForeignKey(name = "recommend_User"))
    @JsonBackReference("user-recommendation")
    private Users users;

    @ManyToOne
    @JoinColumn(name = "activity_id",nullable = false, foreignKey = @ForeignKey(name = "recommend_activity"))
    @JsonBackReference("activity-recommendation")
    private Activity activity;


}
