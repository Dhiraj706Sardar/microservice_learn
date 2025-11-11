package com.user.service.userservice.services.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.user.service.userservice.entity.Rating;

@FeignClient (name =  "RATING-SERVICE")
public interface RatingService {

    @GetMapping("/api/ratings/users/{userId}")
    ResponseEntity<Rating[]> getRatingsByUserId(@PathVariable String userId);
    
}
