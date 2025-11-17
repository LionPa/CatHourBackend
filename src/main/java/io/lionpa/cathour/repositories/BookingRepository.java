package io.lionpa.cathour.repositories;

import io.lionpa.cathour.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface BookingRepository extends JpaRepository<Booking, UUID> {
}
