package com.xetsuke.ticketing.domain;

public class Ticket {
    private final String code;
    private final Concert concert;
    private final TicketType ticketType;
    private boolean used = false;

    public Ticket(String code, Concert concert, TicketType ticketType) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Ticket code is required");
        }

        if (concert == null) {
            throw new IllegalArgumentException("Concert is required");
        }

        if (ticketType == null) {
            throw new IllegalArgumentException("Ticket type is required");
        }

        if (!concert.getTicketTypes().contains(ticketType)) {
            throw new IllegalArgumentException(
                    "Ticket type must be registered with the concert"
            );
        }

        this.code = code;
        this.concert = concert;
        this.ticketType = ticketType;
    }

    public String getCode() {
        return code;
    }

    public Concert getConcert() {
        return concert;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    public void checkIn() {
        if (used) {
            throw new IllegalStateException("Ticket has already been used");
        }

        used = true;
    }

    public boolean isUsed(){
        return used;
    }

}
