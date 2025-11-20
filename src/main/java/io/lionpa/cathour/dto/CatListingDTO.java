package io.lionpa.cathour.dto;

import io.lionpa.cathour.models.Booking;
import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.Review;
import io.lionpa.cathour.models.User;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record CatListingDTO(
    UUID uuid,
    UUID owner,
    String title,
    String description,
    List<CatListing.CatProperty> catProperties,
    List<String> photoUrls,
    Integer pricePerHour,
    List<CatListing.DiscountByHour> discountByHours,
    String location,
    List<ReviewDTO> reviews,
    String catName,
    String breed,
    String color,
    Integer weight,
    LocalDate bornAt,
    Boolean sex,
    float averageRating,
    Integer likeCount,
    Instant createdAt
) {
    public CatListingDTO(CatListing catListing, boolean showLikes){
        this(
                catListing.uuid,
                catListing.owner.id,
                catListing.title,
                catListing.description,
                catListing.catProperties,
                catListing.photoUrls,
                catListing.pricePerHour,
                catListing.discountByHours,
                catListing.location,
                catListing.getReviews().stream().map(ReviewDTO::new).toList(),
                catListing.catName,
                catListing.breed,
                catListing.color,
                catListing.weight,
                catListing.bornAt,
                catListing.sex,
                catListing.averageRating,
                showLikes ? catListing.likeCount : 0,
                catListing.createdAt
        );
    }
}
