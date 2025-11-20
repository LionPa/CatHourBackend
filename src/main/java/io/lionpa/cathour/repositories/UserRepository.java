package io.lionpa.cathour.repositories;

import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    long countByLikesContains(CatListing likes);

    boolean existsByIdAndCats(UUID id, List<CatListing> cats);
}
