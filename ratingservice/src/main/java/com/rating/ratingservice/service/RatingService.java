package com.rating.ratingservice.service;

import java.util.List;

import com.rating.ratingservice.entity.Rating;

public interface RatingService {
    // create
    public Rating create(Rating rating);

    // get all hotels
    List<Rating> getAllHotel();

    // get ratings by userId
    List<Rating> getRatingByUserId(String userId);

    // get ratings by hotelId

    List<Rating> getRatingByHotelId(String hotelId);

}
