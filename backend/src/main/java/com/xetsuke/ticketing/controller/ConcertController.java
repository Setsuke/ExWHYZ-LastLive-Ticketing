package com.xetsuke.ticketing.controller;

import com.xetsuke.ticketing.domain.Concert;
import com.xetsuke.ticketing.service.ConcertService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class ConcertController {
    private final ConcertService concertService;

    public ConcertController(ConcertService concertService) {
        this.concertService = concertService;
    }

    @GetMapping("/api/concerts")
    public List<ConcertResponse> getConcerts() {
        return concertService.findPublishedConcerts()
                .stream()
                .map(this::toConcertResponse)
                .toList();
    }

    @PostMapping("/api/concerts")
    @ResponseStatus(HttpStatus.CREATED)
    public ConcertResponse createConcert(@RequestBody CreateConcertRequest request) {
        Concert concert = concertService.createConcert(request.title(), request.description());
        return toConcertResponse(concert);
    }

    public record CreateConcertRequest(String title, String description) {}

    private ConcertResponse toConcertResponse(Concert concert) {
        List<TicketTypeResponse> ticketTypes = concert.getTicketTypes()
                .stream()
                .map(type -> new TicketTypeResponse(
                        type.getName(),
                        type.getDescription(),
                        type.getCapacity(),
                        type.getPriceInYen()
                ))
                .toList();

        return new ConcertResponse(concert.getId(),
                concert.getTitle(),
                concert.getDescription(),
                ticketTypes
        );
    }

    public record ConcertResponse(
            UUID id,
            String title,
            String description,
            List<TicketTypeResponse> ticketTypes
    ) {}

    public record TicketTypeResponse(
            String name,
            String description,
            int capacity,
            int priceInYen
    ) {}


}
