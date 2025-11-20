package io.lionpa.cathour.models;

import jakarta.persistence.*;
import jakarta.validation.executable.ValidateOnExecution;
import org.hibernate.annotations.JdbcTypeCode;
import org.springframework.validation.annotation.Validated;

import java.sql.Types;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class CatListing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID uuid;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    public User owner;

    public String title;

    public String description;

    @ElementCollection(fetch = FetchType.EAGER)
    public List<CatProperty> catProperties = new ArrayList<>();

    @JdbcTypeCode(Types.ARRAY)
    @Column(length = Short.MAX_VALUE * 2)
    public List<String> photoUrls = new ArrayList<>();

    public Integer pricePerHour;

    @ElementCollection(fetch = FetchType.EAGER)
    public List<DiscountByHour> discountByHours = new ArrayList<>();

    public String location;

    @OneToMany
    public List<Booking> bookings = new ArrayList<>();

    @OneToMany
    private List<Review> reviews = new ArrayList<>();

    public String catName;

    public String breed;

    public String color;

    public Integer weight;

    public LocalDate bornAt;

    public Boolean sex;

    public float averageRating;

    public int likeCount;

    public Instant createdAt;

    public void addReview(Review review){
        reviews.add(review);
        recalculateAverageRating();
    }

    public void removeReview(Review review){
        reviews.remove(review);
        recalculateAverageRating();
    }

    private void recalculateAverageRating(){
        averageRating = -1;

        if (reviews.isEmpty()) {
            return;
        }

        int sum = 0;
        for (Review review : reviews){
            sum += review.rating;
        }
        averageRating = ((float) sum) / reviews.size();
    }

    public List<Review> getReviews(){
        return reviews;
    }

    @Embeddable
    public record DiscountByHour(int hourAbove, int discount){ }

    @Embeddable
    public record CatProperty(String title, String value){ }
}
