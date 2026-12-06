package com.xetsuke.ticketing;

import java.util.ArrayList;
import java.util.List;

public class Concert {
    private final String title;
    private final String description;
    private final List<TicketType> ticketTypes;

    public Concert(String title, String description, List<TicketType> ticketTypes){

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Concert title is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Concert description is required");
        }

        if (ticketTypes == null) {
            throw new IllegalArgumentException("Concert ticket types are required");
        }

        this.title = title;
        this.description = description;
        this.ticketTypes = new ArrayList<>(ticketTypes);
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<TicketType> getTicketTypes() {
        return List.copyOf(ticketTypes);
    }

    public void addTicketType(TicketType ticketType) {
        if (ticketType == null) {
            throw new IllegalArgumentException("Ticket type is required");
        }

        ticketTypes.add(ticketType);
    }

}
