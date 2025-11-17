package io.lionpa.cathour.dto;

import io.lionpa.cathour.models.CatListing;

import java.util.UUID;

public record CatListingPreviewDTO(
        UUID uuid,
        String title,
        String photoUrl,
        Integer pricePerHour,
        float averageRating
) {

    public CatListingPreviewDTO(CatListing catListing) {
        this(
                catListing.uuid,
                catListing.title,
                catListing.photoUrls.isEmpty() ? "" : catListing.photoUrls.getFirst(),
                catListing.pricePerHour,
                catListing.averageRating
        );
    }
}
