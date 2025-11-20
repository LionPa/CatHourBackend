package io.lionpa.cathour.dto;

import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.Review;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record ReviewDTO(
        UUID uuid,
        UUID author,
        int rating,
        String text,
        List<String> photoUrls,
        List<String> videoUrls,
        Instant createdAt
) {
    public ReviewDTO(Review review) {
        this(
                review.uuid,
                review.author.id,
                review.rating,
                review.text,
                review.photoUrls,
                review.videoUrls,
                review.createdAt
        );
    }
}
