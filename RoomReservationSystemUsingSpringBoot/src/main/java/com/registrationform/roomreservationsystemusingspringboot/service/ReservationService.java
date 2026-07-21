package com.registrationform.roomreservationsystemusingspringboot.service;

import com.registrationform.roomreservationsystemusingspringboot.entity.RoomReservation;
import com.registrationform.roomreservationsystemusingspringboot.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    public boolean addRoomReserveBooking(RoomReservation roomReservation) {
        try {
            this.reservationRepository.save(roomReservation);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
