package com.hotel.service.hotelservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.service.hotelservice.entity.Hotel;
import com.hotel.service.hotelservice.service.HotelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RequestMapping("/api/v1/hotels")

@RestController
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @PostMapping()
    public String createHotel(@RequestBody Hotel hotel) {
        return hotelService.createHotel(hotel);

    }

    @GetMapping()
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();

    }

    @GetMapping("/{hotelId}")
    public Hotel getHotelById(@PathVariable String hotelId) {
        return hotelService.getHotelById(hotelId);
    }

}
