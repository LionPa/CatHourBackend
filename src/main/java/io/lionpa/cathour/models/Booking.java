package io.lionpa.cathour.models;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID uuid;

    @OneToOne
    public CatListing catListing;

    @OneToOne
    public User renter;

    @OneToOne
    public User owner;

    public Instant startDate;

    public Instant endDate;

    public Integer totalPrice;

    @Enumerated(value = EnumType.STRING)
    public Status status;

    @ElementCollection(fetch = FetchType.EAGER)
    public List<StatusChange> statusChanges = new ArrayList<>();

    public Instant createdAt;

    public enum Status{
        PENDING,
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }

    @Embeddable
    public static class StatusChange{
        public Instant date;
        @Enumerated(value = EnumType.STRING)
        public Status status;
    }
}
