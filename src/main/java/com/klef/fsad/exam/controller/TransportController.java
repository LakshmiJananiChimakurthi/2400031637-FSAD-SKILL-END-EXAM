package com.klef.fsad.exam.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService service;

    
    @PostMapping("/add")
    public String addTransport(@RequestBody Transport t) {
        return service.addTransport(t);
    }

    
    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) {
        return service.deleteTransport(id);
    }

    
    @GetMapping("/all")
    public List<Transport> getAllTransports() {
        return service.getAllTransports();
    }

   
    @GetMapping("/{id}")
    public Optional<Transport> getTransportById(@PathVariable int id) {
        return service.getTransportById(id);
    }
}