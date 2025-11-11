package com.user.service.userservice.services.impl;

import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.service.userservice.entity.Hotel;
import com.user.service.userservice.entity.Rating;
import com.user.service.userservice.entity.User;
import com.user.service.userservice.repository.UserRepo;
import com.user.service.userservice.services.UserService;
import com.user.service.userservice.services.external.HotelService;
import com.user.service.userservice.services.external.RatingService;

@Service
public class UserServiceImpl implements UserService {

    private static final String RATING_SERVICE_URL = "http://RATING-SERVICE/api/ratings/users/";
    private static final String HOTEL_SERVICE_URL = "http://HOTEL-SERVICE/api/v1/hotels/";

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService ;

    @Autowired
     private RatingService ratingService ;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public List<User> getAllUsers() {

        List<User> users = userRepo.findAll();
        users.stream().forEach(user -> {
            // ResponseEntity<Rating[]> ratingsResponse = restTemplate.getForEntity(
            //         RATING_SERVICE_URL + user.getUserId(),
            //         Rating[].class);

            ResponseEntity <Rating []> ratingsResponse = ratingService.getRatingsByUserId(user.getUserId());
            if (ratingsResponse.getStatusCode().is2xxSuccessful() && ratingsResponse.getBody() != null) {
                List<Rating> ratings = List.of(ratingsResponse.getBody());
                ratings = ratings.stream().map(rating -> {
                    // ResponseEntity<Hotel> hotelResponse = restTemplate
                    //         .getForEntity(HOTEL_SERVICE_URL + rating.getHotelId(), Hotel.class);
                    ResponseEntity<Hotel> hotelResponse = hotelService.getHotelById(rating.getHotelId());
                    if (hotelResponse.getStatusCode().is2xxSuccessful()) {
                        rating.setHotel(hotelResponse.getBody());
                    }
                    return rating;
                }).toList();
                user.setRatings(ratings);
            } else {
                user.setRatings(Collections.emptyList());
            }
        });
        return users;
    }

    @Override
    public User getUserById(String userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with given id not found on server !! " + userId));

        // ResponseEntity<Rating[]> ratingsResponse = restTemplate.getForEntity(
        //         RATING_SERVICE_URL + userId,
        //         Rating[].class);

        ResponseEntity<Rating[]> ratingsResponse = ratingService.getRatingsByUserId(userId);
        logger.info("user returned from database :" + user);

        if (ratingsResponse.getStatusCode().is2xxSuccessful() && ratingsResponse.getBody() != null) {
            List<Rating> ratings = List.of(ratingsResponse.getBody());
            ratings = ratings.stream().map(rating -> {
                // ResponseEntity<Hotel> hotelResponse = restTemplate
                //         .getForEntity(HOTEL_SERVICE_URL + rating.getHotelId(), Hotel.class);
                ResponseEntity<Hotel> hotelResponse = hotelService.getHotelById(rating.getHotelId());
                if (hotelResponse.getStatusCode().is2xxSuccessful()) {
                    rating.setHotel(hotelResponse.getBody());
                }
                return rating;
            }).toList();
            user.setRatings(ratings);
        } else {
            user.setRatings(Collections.emptyList());
        }
        return user;
    }

    @Override
    public User saveUser(User user) {
        String userId = java.util.UUID.randomUUID().toString();
        user.setUserId(userId);
        return userRepo.save(user);
    }

    @Override
    public Void deleteUser(String userId) {
        userRepo.deleteById(userId);
        return null;

    }

    @Override
    public User updateUser(User user, String userId) {
        User existingUser = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with given id not found on server !! " + userId));
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setAbout(user.getAbout());
        return userRepo.save(existingUser);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User with given email not found on server" + email));
    }

}
