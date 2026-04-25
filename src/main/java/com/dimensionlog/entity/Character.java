package com.dimensionlog.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "characters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Character {

    @Id
    private Integer id;

    private String name;
    private String status;
    private String species;
    private String type;
    private String gender;

    @Column(name = "origin_name")
    private String originName;

    @Column(name = "location_name")
    private String locationName;

    private String image;
    private String url;
    private String created;

    @ElementCollection
    @CollectionTable(name = "character_episodes", joinColumns = @JoinColumn(name = "character_id"))
    @Column(name = "episode_url")
    private List<String> episode;
}
