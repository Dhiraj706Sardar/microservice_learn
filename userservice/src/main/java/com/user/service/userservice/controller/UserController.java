package com.user.service.userservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.service.userservice.entity.User;
import com.user.service.userservice.services.UserService;

import ch.qos.logback.classic.Logger;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/users")
public class UserController {

    private Logger logger = (Logger) org.slf4j.LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAllUsers();
    }

    int retryCount = 1;
    @GetMapping("/{userId}")
    // @CircuitBreaker(name = "ratingHotelServiceBreaker", fallbackMethod = "ratingHotelServiceFallbackMethod")
    @Retry(name = "ratingHotelServiceRetry", fallbackMethod = "ratingHotelServiceFallbackMethod")
    public User getMethodName(@PathVariable String userId) {
        logger.info("Retry count: " + retryCount);
        retryCount++;
        return userService.getUserById(userId);
    }

    public User  ratingHotelServiceFallbackMethod(String userId, Exception ex) {
        logger.info("Fallback is executed because some service is down: " + ex.getMessage());
        User user = User.builder()
                .userId("12345")
                .name("Dummy User")
                .email("dummy@gmail.com")
                .about("This user is created because some service is down")
                .build();
        return user;
    }

    @PostMapping
    public User createUser(@RequestBody User entity) {
        userService.saveUser(entity);

        return entity;
    }

}
