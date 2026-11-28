package com.klef.soa.sdp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieId;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    private String genre;

    private String language;

    private String duration;

    private LocalDate releaseDate;

    private String director;

    @Column(name = "movie_cast")
    private String cast;

    private Double rating;

    @Enumerated(EnumType.STRING)
    private MovieStatus status;
}