package io.lionpa.cathour.services;

import io.lionpa.cathour.dto.CatListingDTO;
import io.lionpa.cathour.dto.CatListingPreviewDTO;
import io.lionpa.cathour.dto.CreateCatListingDTO;
import io.lionpa.cathour.dto.MyCatListingPreviewDTO;
import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.User;
import io.lionpa.cathour.repositories.CatListingRepository;
import io.lionpa.cathour.repositories.UserRepository;
import io.lionpa.cathour.util.Response;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.*;

import static io.lionpa.cathour.util.Response.*;
import static io.lionpa.cathour.util.StringUtil.isBlank;

@Service
public class CatListingService {

    private final CatListingRepository repository;
    private final UserRepository userRepository;

    @Autowired
    public CatListingService(CatListingRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    private final int MAX_PAGE_SIZE = 100;

    public Response<List<CatListingPreviewDTO>> getPreviews(
            int page,
            int pageSize,
            String sortBy,
            String city
    ) {
        if (page < 0) return badRequest("Page cannot be < 0");
        if (pageSize <= 0) return badRequest("Page size cannot be <= 0");
        if (pageSize > MAX_PAGE_SIZE) return badRequest("Page size cannot be > " + MAX_PAGE_SIZE);

        if (isBlank(sortBy)) sortBy = "averageRating";
        if (isInvalidSortBy(sortBy)) return badRequest("Cannot sort by: " + sortBy);

        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortBy).ascending());

        Page<CatListing> data =
                isBlank(city)
                        ? repository.findAll(pageable)
                        : repository.findByLocation(pageable, city);

        return ok(
                data.stream().map(CatListingPreviewDTO::new).toList()
        );
    }
    private static final Set<String> ALLOWED_SORT_BY = Set.of("averageRating", "pricePerHour");
    private boolean isInvalidSortBy(String sortBy){
        return !ALLOWED_SORT_BY.contains(sortBy);
    }

    public Response<List<MyCatListingPreviewDTO>> getMyCatListingPreview(Authentication authentication) {
        if (authentication == null) return unauthorized();

        User user = ((User) authentication.getPrincipal());

        user = userRepository.findById(user.id)
                .orElseThrow();

        return ok(user.cats
                .stream()
                .map(MyCatListingPreviewDTO::new)
                .toList()
        );
    }

    @Transactional
    public Response<?> create(
            CreateCatListingDTO createCatListing,
            Authentication authentication
    ) {
        if (authentication == null) return unauthorized();

        User user = ((User) authentication.getPrincipal());

        user = userRepository.findById(user.id)
                .orElseThrow();

        CatListing unsaved = createCatListing.createCatListing(user);
        repository.save(unsaved);

        return created();
    }


    private final int SYNC_DIVISION = 4;
    private int syncOffset = 0;

    @Scheduled(initialDelay = 1000, fixedRate = 1000 * 60 * 30)
    @Transactional
    public void syncLikeCount() {
        List<CatListing> list = repository.findAll();
        int size = list.size();

        List<CatListing> toUpdate = new ArrayList<>();
        for (int i = syncOffset; i < size; i += SYNC_DIVISION) {
            CatListing listing = list.get(i);
            listing.likeCount = Math.toIntExact(userRepository.countByLikesContains(listing));
            toUpdate.add(listing);
        }

        repository.saveAll(toUpdate);

        syncOffset++;
        if (syncOffset >= SYNC_DIVISION) syncOffset = 0;
    }

    @Transactional
    public Response<CatListingDTO> getCatListing(
            Authentication authentication,
            UUID uuid
    ) {
        boolean showLikes = false;
        if (authentication != null) {

            User user = ((User) authentication.getPrincipal());

            user = userRepository.findById(user.id)
                    .orElseThrow();

            if (repository.existsByUuidAndOwner(uuid, user)) {
                showLikes = true;
            }
        }

        Optional<CatListing> catListing = repository.findById(uuid);

        if (catListing.isEmpty()) return badRequest("Объявление не найдено");

        return ok(new CatListingDTO(catListing.get(), showLikes));


    }
}
