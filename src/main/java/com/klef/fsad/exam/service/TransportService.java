package com.klef.fsad.exam.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService {

    @Autowired
    private TransportRepository repo;

    
    public String addTransport(Transport t) {
        if (repo.existsById(t.getTransportId())) {
            return "Error: Transport ID already exists!";
        }
        repo.save(t);
        return "Transport Added Successfully";
    }

 
    public String deleteTransport(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Deleted Successfully";
        }
        return "Error: Transport Not Found";
    }

 
    public List<Transport> getAllTransports() {
        return repo.findAll();
    }

    
    public Optional<Transport> getTransportById(int id) {
        return repo.findById(id);
    }
}
