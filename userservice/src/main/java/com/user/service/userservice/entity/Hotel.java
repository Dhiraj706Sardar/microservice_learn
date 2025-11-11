package com.user.service.userservice.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Hotel {
    
    private String hotelId;
    private String name;
    private String location;
    private String about;
    private int rating;
    private String feedback;


}
