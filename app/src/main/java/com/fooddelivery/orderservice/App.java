/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fooddelivery.orderservice;

/**
 *
 * @author esraa
 */

public class App {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        System.out.println("Orders:");
        for (Order o : orderService.getAllOrders()) {
            System.out.println("Order: " + o.getItemName() + " x" + o.getQuantity());
        }
    }
}
