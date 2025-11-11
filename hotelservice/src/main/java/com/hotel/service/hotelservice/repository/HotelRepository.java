package com.hotel.service.hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.service.hotelservice.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
