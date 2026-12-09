package com.xetsuke.ticketing.repository;

import com.xetsuke.ticketing.domain.Concert;

import java.util.List;

public interface ConcertRepository {
    List<Concert> findAll();
    void save(Concert concert);

}

