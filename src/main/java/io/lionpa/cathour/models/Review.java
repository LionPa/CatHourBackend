package io.lionpa.cathour.models;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID uuid;

    @OneToOne
    public Booking booking;

    @OneToOne
    public User author;

    public int rating;

    public String text;

    public Instant createdAt;
}
