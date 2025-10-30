package com.example.moviesapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieName;
    private int releaseYear;
    private String maleLead;
    private String femaleLead;
    private String director;
    private double boxOfficeCollection;
}
