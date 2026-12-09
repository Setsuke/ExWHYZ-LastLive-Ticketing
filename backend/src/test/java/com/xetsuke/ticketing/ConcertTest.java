package com.xetsuke.ticketing;


import com.xetsuke.ticketing.domain.Concert;
import com.xetsuke.ticketing.domain.Ticket;
import com.xetsuke.ticketing.domain.TicketType;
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
                "General Admission", "Standing ticket", 100, 6500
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
                "General Admission", "Standing ticket", 100, 6500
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
                "General Admission", "Standing ticket", 100, 6500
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
                "General Admission", "Standing ticket", 100, 6500
        );

        concert.addTicketType(general);

        assertEquals(List.of(general), concert.getTicketTypes());
    }

    @Test
    void rejectsIssuingMoreTicketsThanCapacity() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 1, 6500);
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of(hikari));
        concert.publish();

        Ticket firstTicket = concert.issueTicket("EXW-001", hikari);

        assertSame(hikari, firstTicket.getTicketType());
        assertThrows(
                IllegalStateException.class,
                () -> concert.issueTicket("EXW-002", hikari)
        );
    }

    @Test
    void issuesGeneralTicketWhenHikariIsSoldOut() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 1, 6500);
        TicketType general = new TicketType("General", "Main floor access", 1, 5000);
        Concert concert = new Concert(
                "ExWHYZ Last Live", "Final concert", List.of(hikari, general)
        );
        concert.publish();

        concert.issueTicket("EXW-001", hikari);
        Ticket generalTicket = concert.issueTicket("EXW-002", general);

        assertSame(general, generalTicket.getTicketType());
    }

    @Test
    void checksInTicketByCodeAndRejectsSecondScan() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 1, 6500);
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of(hikari));
        concert.publish();
        Ticket ticket = concert.issueTicket("EXW-001", hikari);

        concert.checkInTicket("EXW-001");

        assertTrue(ticket.isUsed());
        assertThrows(IllegalStateException.class, () -> concert.checkInTicket("EXW-001"));
    }

    @Test
    void rejectsDuplicateTicketCodeEvenWhenCapacityRemains() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 2, 6500);
        Concert concert = new Concert("ExWHYZ Last Live", "Final concert", List.of(hikari));
        concert.publish();
        concert.issueTicket("EXW-001", hikari);

        assertThrows(
                IllegalArgumentException.class,
                () -> concert.issueTicket("EXW-001", hikari)
        );

        concert.issueTicket("EXW-002", hikari);
    }

    @Test
    void rejectsCheckInForTicketFromAnotherConcert() {
        TicketType hikari = new TicketType("Hikari", "Standing ticket", 1, 6_500);
        Concert lastLive = new Concert(
                "ExWHYZ Last Live", "Final concert", List.of(hikari)
        );
        lastLive.publish();
        Ticket ticket = lastLive.issueTicket("EXW-001", hikari);

        TicketType general = new TicketType("General", "Main floor access", 1, 5_000);
        Concert anotherConcert = new Concert(
                "Another Concert", "Another event", List.of(general)
        );
        anotherConcert.publish();

        assertThrows(
                IllegalArgumentException.class,
                () -> anotherConcert.checkInTicket("EXW-001")
        );
        assertFalse(ticket.isUsed());
    }
}
