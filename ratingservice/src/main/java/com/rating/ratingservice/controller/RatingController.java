package com.rating.ratingservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rating.ratingservice.entity.Rating;
import com.rating.ratingservice.service.RatingService;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {
    @Autowired
    private RatingService ratingService;

    // create the rating
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Rating rating) {
        ratingService.create(rating);
        return new ResponseEntity<>(rating, HttpStatus.CREATED);

    }

    // get all ratings
    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(ratingService.getAllHotel(), HttpStatus.OK);
    }

    // get all ratings by userId
    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getRatingByUserId(@PathVariable String userId) {
        return new ResponseEntity<>(ratingService.getRatingByUserId(userId), HttpStatus.OK);
    }

    // get all ratings by hotelId
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<?> getRatingByHotelId(@PathVariable String hotelId) {
        return new ResponseEntity<>(ratingService.getRatingByHotelId(hotelId), HttpStatus.OK);
    }
}
