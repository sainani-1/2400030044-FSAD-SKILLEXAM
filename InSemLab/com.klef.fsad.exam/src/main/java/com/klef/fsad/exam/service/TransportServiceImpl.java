package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{

    @Autowired
    private TransportRepository repository;

    @Override
    public String addTransport(Transport transport) 
    {
        repository.save(transport);
        return "Transport Added Successfully";
    }

    @Override
    public String deleteTransport(int id) 
    {
        repository.deleteById(id);
        return "Transport Deleted Successfully";
    }
}