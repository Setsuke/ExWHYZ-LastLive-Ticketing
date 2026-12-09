package com.xetsuke.ticketing.domain;

public class TicketType {
    private final String name;
    private final int capacity;
    private final String description;
    private final int priceInYen;

    public TicketType(String name, String description, int capacity, int priceInYen) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ticket type name is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Ticket type description is required");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }

        if (priceInYen < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        this.name = name;
        this.description = description;
        this.capacity = capacity;
        this.priceInYen = priceInYen;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public int getPriceInYen(){
        return priceInYen;
    }
}
