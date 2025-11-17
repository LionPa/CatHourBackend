package io.lionpa.cathour.models;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    public String name;

    @Column(nullable = false)
    public String passwordHash;

    @Column(unique = true, nullable = false)
    public String email;

    public String phoneNumber;

    public String avatarUrl;

    public Instant createdAt;

    @Enumerated(EnumType.STRING)
    public Role role;

    @OneToMany(mappedBy = "owner")
    public List<CatListing> cats = new ArrayList<>();

    @OneToMany
    public List<Booking> bookings = new ArrayList<>();

    @OneToMany
    public List<Review> reviews = new ArrayList<>();

    @OneToMany
    public List<CatListing> likes = new ArrayList<>();

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public String getUsername() {
        return email;
    }

    public enum Role {
        USER,
        ADMIN
    }
}
