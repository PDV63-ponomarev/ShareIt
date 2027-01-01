package com.example.shareit.booking;

import com.example.shareit.item.Item;
import com.example.shareit.user.User;

import java.time.LocalDateTime;

public class Booking {
    private Long id;
    private Item item; // бронируемый предмет
    private User booker; // кто бронирует
    private BookingStatus status;  // WAITING, APPROVED, REJECTED, CANCELED
    private LocalDateTime start;   // начало бронирования
    private LocalDateTime end;     // конец бронирования
}
