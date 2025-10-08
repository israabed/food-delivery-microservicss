/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fooddelivery.itemservice;

/**
 *
 * @author esraa
 */

import java.util.ArrayList;
import java.util.List;

public class ItemService {

    private List<Item> items = new ArrayList<>();

    public ItemService() {
        items.add(new Item(1L, "Pizza", 25.0));
        items.add(new Item(2L, "Burger", 15.0));
        items.add(new Item(3L, "Shawarma", 12.5));
    }

    public List<Item> getAllItems() {
        return items;
    }

    public Item getItemById(Long id) {
        for (Item item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null; // لو ما لقى إشي
    }
}


