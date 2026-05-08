package com.longmao.league.web.api;

import com.longmao.league.application.VenueService;
import com.longmao.league.domain.VenueBookingRecord;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/venues")
public class VenueController {
    private final VenueService service;

    public VenueController(VenueService service) {
        this.service = service;
    }

    @PostMapping("/bookings")
    public VenueBookingRecord register(@RequestBody BookingRequest request) {
        return service.register(request.venueCode(), request.startAt(), request.endAt(), request.actor());
    }

    public record BookingRequest(String venueCode, Instant startAt, Instant endAt, String actor) {
    }
}
