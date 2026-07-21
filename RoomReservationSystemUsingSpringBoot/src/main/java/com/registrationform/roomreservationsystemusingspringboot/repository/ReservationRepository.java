package com.registrationform.roomreservationsystemusingspringboot.repository;

import com.registrationform.roomreservationsystemusingspringboot.entity.RoomReservation;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends CrudRepository<RoomReservation, Integer> {
}
