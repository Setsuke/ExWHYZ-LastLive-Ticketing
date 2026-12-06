package com.xetsuke.ticketing;


import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConcertTest {

    @Test
    void acceptsConcertWithThreeTicketTypes() {
        TicketType vip = new TicketType("You are my light (Standing)", "VIP Standing Ticket", 100, 15000);
        TicketType general = new TicketType("Hikari (Standing)", "General Standing Ticket", 500,6500);
        TicketType reservedSeat = new TicketType("Second floor (Reserved Seat)", "2nd Floor Ticket", 200,8000);

        assertDoesNotThrow(() -> new Concert(
                "ExWHYZ Last Live ‘Hikari’",
                "ExWHYZ’s final concert at Zepp Haneda.",
                List.of(vip, general, reservedSeat)
        ));
    }

    @Test
    void rejectsConcertWithNullTicketTypes() {
        assertThrows(IllegalArgumentException.class, () -> new Concert(
                "ExWHYZ Last Live ‘Hikari’",
                "ExWHYZ’s final concert at Zepp Haneda.",
                null
        ));
    }

    @Test
    void rejectsConcertWithoutTitle() {
        TicketType ticketType = new TicketType(
                "General Admission", "Standing ticket", 100, 6_500
        );

        assertThrows(IllegalArgumentException.class, () -> new Concert(
                null,
                "ExWHYZ’s final concert at Zepp Haneda.",
                List.of(ticketType)
        ));
    }

    @Test
    void rejectsConcertWithoutDescription() {
        TicketType ticketType = new TicketType(
                "General Admission", "Standing ticket", 100, 6_500
        );

        assertThrows(IllegalArgumentException.class, () -> new Concert(
                "ExWHYZ Last Live ‘Hikari’",
                null,
                List.of(ticketType)
        ));
    }

    @Test
    void acceptsConcertWithOneTicketType() {
        TicketType ticketType = new TicketType(
                "General Admission", "Standing ticket", 100, 6_500
        );

        assertDoesNotThrow(() -> new Concert(
                "ExWHYZ Last Live ‘Hikari’",
                "ExWHYZ’s final concert at Zepp Haneda.",
                List.of(ticketType)
        ));
    }

    @Test
    void createsConcertWithEmptyTicketTypes() {
        Concert concert = new Concert(
                "ExWHYZ Last Live ‘Hikari’",
                "ExWHYZ’s final concert at Zepp Haneda.",
                List.of()
        );

        assertTrue(concert.getTicketTypes().isEmpty());
    }

    @Test
    void addsTicketTypeToConcert() {
        Concert concert = new Concert("ExWHYZ Last Live ‘Hikari’", "Final concert", List.of());
        TicketType general = new TicketType(
                "General Admission", "Standing ticket", 100, 6_500
        );

        concert.addTicketType(general);

        assertEquals(List.of(general), concert.getTicketTypes());
    }
}
