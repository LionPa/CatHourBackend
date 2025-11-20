package io.lionpa.cathour.repositories;

import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CatListingRepository extends JpaRepository<CatListing, UUID> {

    Page<CatListing> findByLocation(Pageable pageable, String city);

    boolean existsByUuidAndOwner(UUID id, User owner);
}
