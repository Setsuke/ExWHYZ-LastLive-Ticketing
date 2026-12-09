package com.xetsuke.ticketing.repository;

import com.xetsuke.ticketing.domain.Concert;
import com.xetsuke.ticketing.domain.TicketType;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class InMemoryConcertRepository implements ConcertRepository {
    private final List<Concert> concerts;

    public InMemoryConcertRepository() {
        TicketType hikari = new TicketType(
                "Hikari", "Standing ticket", 500, 6500
        );

        Concert lastLive = new Concert(
                "ExWHYZ Last Live", "Final concert", List.of(hikari)
        );
        TicketType general = new TicketType("General", "Main floor access", 100, 5000);
        Concert draft = new Concert("Another Concert", "Draft event", List.of(general));

        lastLive.publish();
        draft.publish();
        concerts = new ArrayList<>(List.of(lastLive, draft));
    }

    @Override
    public void save(Concert concert) {
        concerts.add(concert);
    }

    @Override
    public List<Concert> findAll() {
        return List.copyOf(concerts);
    }
}
