package com.xetsuke.ticketing.service;


import com.xetsuke.ticketing.domain.Concert;
import com.xetsuke.ticketing.repository.ConcertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConcertService {
    private final ConcertRepository concertRepository;

    public ConcertService(ConcertRepository concertRepository) {
        this.concertRepository = concertRepository;
    }

    public List<Concert> findPublishedConcerts() {
        return concertRepository.findAll()
                .stream()
                .filter(Concert::isPublished)
                .toList();
    }

    public Concert createConcert(String title, String description) {
        Concert concert = new Concert(title, description, List.of());
        concertRepository.save(concert);
        return concert;
    }
}