package com.hotel.service.hotelservice.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.service.hotelservice.entity.Hotel;
import com.hotel.service.hotelservice.repository.HotelRepository;
import com.hotel.service.hotelservice.service.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

Logger logger = Logger.getLogger(HotelServiceImpl.class.getName());


    @Override
    public String createHotel(Hotel hotel) {
        UUID uuid = UUID.randomUUID();
        hotel.setHotelId(uuid.toString());
        hotelRepository.save(hotel);
        return "Hotel created successfully";
    }

    @Override
    public Hotel getHotelById(String hotelId) {
        logger.info("hotel info : " + hotelRepository.findById(hotelId));
        return hotelRepository.findById(hotelId).orElse(null);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel updateHotelById(String hotelId, Hotel hotel) {
        Hotel foundHotel = hotelRepository.findById(hotelId).orElse(null);
        if (foundHotel != null) {
            foundHotel.setName(hotel.getName());
            foundHotel.setLocation(hotel.getLocation());
            foundHotel.setAbout(hotel.getAbout());
            foundHotel.setRating(hotel.getRating());
            foundHotel.setFeedback(hotel.getFeedback());
            return hotelRepository.save(foundHotel);
        } else {
            return null;

        }
    }

    @Override
    public String deleteHotelById(String hotelId) {
        hotelRepository.deleteById(hotelId);
        return "Hotel deleted successfully";
    }

}
