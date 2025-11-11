package com.user.service.userservice.services.external;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.user.service.userservice.entity.Hotel;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelService {

    @GetMapping("/api/v1/hotels/{hotelId}")
    ResponseEntity<Hotel> getHotelById(@PathVariable String hotelId);

    @PostMapping("/api/v1/hotels")
    ResponseEntity<String> createHotel(Hotel hotel);

    @GetMapping("/api/v1/hotels")
    ResponseEntity<List<Hotel>> getAllHotels();




    
}
