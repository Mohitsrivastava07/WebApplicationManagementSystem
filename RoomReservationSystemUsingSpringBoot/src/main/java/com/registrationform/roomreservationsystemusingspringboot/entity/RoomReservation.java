package com.registrationform.roomreservationsystemusingspringboot.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.time.Month;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "room_reservation")
public class RoomReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "person_id")
    private Integer personId;

    @Column(name = "person_name", nullable = false)
    @NotBlank(message = "Person name is required")
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Person name must be contain only alphabets"
    )
    private String personName;

    @Column(name = "room_number", nullable = false)
    @Positive(message = "Room Number is required")
    private int roomNumber;

    @Column(name = "room_categories", nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomCategories roomCategories;

    @Column(name = "room_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Column(name = "room_price", nullable = false)
    private double roomPrice;

    @Column(name = "email_id", nullable = false, unique = true)
    @Email(message = "Email Id is required")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$",
            message = "Email id must end with '@gmail.com'"
    )
    private String emailId;

    @Column(name = "mobile_number", nullable = false)
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Please enter the 10-digit mobile number"
    )
    private String mobileNumber;

    @Column(name = "aadhar_number", nullable = false, unique = true)
    @NotBlank(message = "Aadhar number is required")
    @Pattern(
            regexp = "^[1-9]\\d{11}$",
            message = "Please enter the 12-digits unique aadhaar number"
    )
    private String aadharNumber;

    @Column(name = "why_reserve_room", nullable = false)
    private String whyReserveRoom;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "start_room_book_date", nullable = false)
    @Temporal(TemporalType.DATE)
    @NotNull(message = "Start room booking date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startRoomBookDate;

    @Column(name = "end_room_book_date", nullable = false)
    @Temporal(TemporalType.DATE)
    @NotNull(message = "End room booking date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endRoomBookDate;

    @Column(name = "which_month", nullable = false)
    private Month whichMonth;

    @Column(name = "payment_methods", nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentMethods paymentMethods;

    @Column(name = "payment_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Column(name = "reservation_date", nullable = false, updatable = false)
    @Temporal(TemporalType.DATE)
    private Date reservationDate;

    @PrePersist
    public void onCreate() {
        this.reservationDate = new Date();
    }
}
