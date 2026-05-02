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

    @PostMapping
    public Hotel add(@RequestBody Hotel h) {
        return service.addHotel(h);
    }

    @PutMapping("/{id}")
    public Hotel update(@PathVariable Integer id, @RequestBody Hotel h) {
        return service.updateHotel(id, h);
    }
}