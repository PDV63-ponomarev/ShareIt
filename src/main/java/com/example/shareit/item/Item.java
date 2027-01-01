package com.example.shareit.item;

import com.example.shareit.booking.Booking;
import com.example.shareit.user.User;

public class Item {
    private Long id;
    private String name;
    private String description;
    private User owner; // владелец
    private boolean available; // статус арендован или нет
}
