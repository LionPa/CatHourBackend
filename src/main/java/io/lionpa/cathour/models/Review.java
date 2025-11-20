package io.lionpa.cathour.models;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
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

    @JdbcTypeCode(Types.ARRAY)
    public List<String> photoUrls = new ArrayList<>();

    @JdbcTypeCode(Types.ARRAY)
    public List<String> videoUrls = new ArrayList<>();

    public Instant createdAt;
}
