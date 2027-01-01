package com.example.shareit.request;

import com.example.shareit.item.Item;
import com.example.shareit.user.User;

import java.time.LocalDateTime;
import java.util.Set;

public class Request {
    private Long id;
    private String name; // наименование предмета
    private String description; // описание
    private User user; // кто сделал запрос
    private LocalDateTime created; // дата создания запроса
    private Set<Item> items; //вещи, добавленные в ответ на запрос
}
