package com.example.shareit.user;

import com.example.shareit.item.Item;

import java.util.Set;

public class User {
    private Long  id;
    private String name; // имя
    private Set<Item> items; // список предметов принадлежащих пользователю
}
