package io.lionpa.cathour.controllers;

import io.lionpa.cathour.models.Booking;
import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.models.Review;
import io.lionpa.cathour.models.User;
import io.lionpa.cathour.repositories.BookingRepository;
import io.lionpa.cathour.repositories.CatListingRepository;
import io.lionpa.cathour.repositories.ReviewRepository;
import io.lionpa.cathour.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@RestController
@RequestMapping("/api/mock")
public class MockDataController {

    private final UserRepository userRepository;
    private final CatListingRepository catListingRepository;
    private final BookingRepository bookingRepository;
    private final ReviewRepository reviewRepository;
    private final PasswordEncoder passwordEncoder;

    public MockDataController(UserRepository userRepository, CatListingRepository catListingRepository, BookingRepository bookingRepository, ReviewRepository reviewRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.catListingRepository = catListingRepository;
        this.bookingRepository = bookingRepository;
        this.reviewRepository = reviewRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/create")
    public void createMockData(){
        User user1 = new User();
        user1.name = "Алексей";
        user1.role = User.Role.USER;
        user1.email = "aleshall@mail.com";
        user1.avatarUrl = "https://avatars.mds.yandex.net/i?id=55c469f2d2e204a595e53106aa3625f6_sr-5889045-images-thumbs&n=13";
        user1.passwordHash = passwordEncoder.encode("easyPassword");

        user1 = userRepository.save(user1);

        User user2 = new User();
        user2.name = "Вовачка";
        user2.role = User.Role.ADMIN;
        user2.email = "putinww@mail.ru";
        user2.avatarUrl = "https://avatars.mds.yandex.net/i?id=95a34b3fb442b2f4c16016c72244922b_sr-9103996-images-thumbs&n=13";
        user2.passwordHash = passwordEncoder.encode("hardPassword");

        user2 = userRepository.save(user2);

        CatListing catListing1 = new CatListing();
        catListing1.owner = user1;
        catListing1.title = "Рыжий кот в модных сапожках, умеет стоять на хвосте и орать как конченый";
        catListing1.photoUrls.add("https://media.discordapp.net/attachments/1029045467180441672/1441114811596537866/25f7fe57e45ec6e88f612dc80b1bf78af483a2cc.png?ex=69209e41&is=691f4cc1&hm=44da06ba7f15c4910c6183ea6d91795bc3c733af0073a9d4eeb4e6473a1c0655&=&format=webp&quality=lossless&width=883&height=497");
        catListing1.pricePerHour = 1950;
        catListing1.location = "г. Под мостом";
        catListing1.catName = "Барсик";
        catListing1.breed = "Итальянский вонючий хлебожуй";
        catListing1.color = "Рыжий, усы - белый";
        catListing1.weight = 42;
        catListing1.sex = false;

        catListing1 = catListingRepository.save(catListing1);

        Booking booking1 = new Booking();
        booking1.catListing = catListing1;
        booking1.startDate = Instant.now().minus(10, ChronoUnit.DAYS);
        booking1.endDate = Instant.now().minus(9, ChronoUnit.DAYS);
        booking1.renter = user2;
        booking1.status = Booking.Status.COMPLETED;
        booking1.totalPrice = 1950 * 24;
        Booking.StatusChange statusChange1 = new Booking.StatusChange();
        statusChange1.status = Booking.Status.PENDING;
        statusChange1.date = Instant.now().minus(11, ChronoUnit.DAYS);
        Booking.StatusChange statusChange2 = new Booking.StatusChange();
        statusChange2.status = Booking.Status.CONFIRMED;
        statusChange2.date = Instant.now().minus(11, ChronoUnit.DAYS).plus(1, ChronoUnit.HOURS);
        Booking.StatusChange statusChange3 = new Booking.StatusChange();
        statusChange3.status = Booking.Status.COMPLETED;
        statusChange3.date = Instant.now().minus(9, ChronoUnit.DAYS);
        booking1.statusChanges.add(statusChange1);
        booking1.statusChanges.add(statusChange2);
        booking1.statusChanges.add(statusChange3);

        bookingRepository.save(booking1);

        Review review1 = new Review();
        review1.author = user2;
        review1.booking = booking1;
        review1.rating = 1;
        review1.text = "Ужасный кот! Насрал мне на кровать!";

        reviewRepository.save(review1);

        catListing1.addReview(review1);

        catListing1 = catListingRepository.save(catListing1);
    }
}
