package com.xetsuke.ticketing;

import com.xetsuke.ticketing.domain.Concert;
import com.xetsuke.ticketing.domain.Ticket;
import com.xetsuke.ticketing.domain.TicketType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class TicketTest {

    @Test
    void createsTicketWithRegisteredTicketType() {
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of());
        TicketType general = new TicketType(
                "General Admission", "Standing ticket", 100, 6500
        );
        concert.addTicketType(general);

        Ticket ticket = new Ticket("EXW-001", concert, general);

        assertEquals("EXW-001", ticket.getCode());
        assertSame(concert, ticket.getConcert());
        assertSame(general, ticket.getTicketType());
    }

    @Test
    void rejectsTicketWithUnregisteredTicketType() {
        TicketType general = new TicketType(
                "General Admission", "Standing ticket", 100, 6500
        );
        TicketType reservedSeat = new TicketType(
                "Second Floor", "Reserved seat", 50, 9000
        );
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of(general));

        assertThrows(IllegalArgumentException.class,
                () -> new Ticket("EXW-001", concert, reservedSeat));
    }

    @Test
    void rejectsSecondCheckIn() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 1, 6_500);
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of(hikari));
        concert.publish();
        Ticket ticket = concert.issueTicket("EXW-001", hikari);

        assertFalse(ticket.isUsed());

        ticket.checkIn();

        assertTrue(ticket.isUsed());
        assertThrows(IllegalStateException.class, ticket::checkIn);
    }


}