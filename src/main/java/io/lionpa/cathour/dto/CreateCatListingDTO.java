package io.lionpa.cathour.dto;

import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.User;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record CreateCatListingDTO(
        // TODO Photos
        @NotNull(message = "Нужно указать название объявления")
        String title,
        String description,
        Integer pricePerHour,
        String location,
        String catName,
        String breed,
        String color,
        Integer weight,
        LocalDate bornAt,
        Boolean sex,
        List<CatListing.DiscountByHour> discountByHour,
        List<CatListing.CatProperty> catProperties
) {
    public CatListing createCatListing(User owner) {
        CatListing catListing = new CatListing();

        catListing.owner = owner;
        catListing.title = title;
        catListing.description = description;
        catListing.pricePerHour = pricePerHour;
        catListing.location = location;
        catListing.catName = catName;
        catListing.breed = breed;
        catListing.color = color;
        catListing.weight = weight;
        catListing.bornAt = bornAt;
        catListing.sex = sex;
        catListing.createdAt = Instant.now();

        if (discountByHour != null) catListing.discountByHours.addAll(discountByHour);
        if (catProperties != null) catListing.catProperties.addAll(catProperties);

        return catListing;
    }
}
