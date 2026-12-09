package com.xetsuke.ticketing;

import com.xetsuke.ticketing.domain.TicketType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketTypeTest {

    @Test
    void acceptsFreeTicketType() {
        assertDoesNotThrow(
                () -> new TicketType("General", "Main floor access", 100, 0)
        );
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TicketType("General", "Main floor access", 100, -1)
        );
    }

    @Test
    void rejectsZeroCapacity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TicketType("Hikari", "Second-floor balcony access", 0, 8500)
        );
    }
}