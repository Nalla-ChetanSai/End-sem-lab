package com.klef.fsad.exam.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repo;

    // POST - Add Hotel
    public Hotel addHotel(Hotel hotel) {
        return repo.save(hotel);
    }

    // PUT - Update Hotel
    public Hotel updateHotel(int id, Hotel hotel) {
        Optional<Hotel> existing = repo.findById(id);

        if (existing.isPresent()) {
            Hotel h = existing.get();
            h.setName(hotel.getName());
            h.setDate(hotel.getDate());
            h.setStatus(hotel.getStatus());
            return repo.save(h);
        } else {
            return null;
        }
    }
}