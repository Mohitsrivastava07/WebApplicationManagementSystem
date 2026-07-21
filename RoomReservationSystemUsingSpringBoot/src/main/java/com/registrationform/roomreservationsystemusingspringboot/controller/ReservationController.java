package com.registrationform.roomreservationsystemusingspringboot.controller;

import com.registrationform.roomreservationsystemusingspringboot.entity.RoomReservation;
import com.registrationform.roomreservationsystemusingspringboot.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/submitForm")
    public ResponseEntity<String> submitRoomReserveBooking(@Valid @ModelAttribute RoomReservation roomReservation) {
        boolean submit = reservationService.addRoomReserveBooking(roomReservation); {
            if (!submit) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Room reservation failed!");
            }
            return ResponseEntity.status(HttpStatus.CREATED).body("Room reservation successfully!");
        }
    }
}
