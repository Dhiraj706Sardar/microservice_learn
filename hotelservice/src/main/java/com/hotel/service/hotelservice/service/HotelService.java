package com.hotel.service.hotelservice.service;

import java.util.List;

import com.hotel.service.hotelservice.entity.Hotel;

public interface HotelService {
     public String createHotel(Hotel hotel);
        public Hotel getHotelById(String hotelId);
        public List<Hotel> getAllHotels();
        public Hotel updateHotelById(String hotelId  , Hotel hotel); ;
        public String deleteHotelById(String hotelId);
    
}
