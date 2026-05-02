package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService service;

    // POST API
    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return service.addHotel(hotel);
    }

    // PUT API
    @PutMapping("/update/{id}")
    public String updateHotel(@PathVariable int id, @RequestBody Hotel hotel) {
        Hotel updated = service.updateHotel(id, hotel);

        if (updated != null)
            return "Hotel Updated Successfully";
        else
            return "Hotel Not Found";
    }
}