package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;

public interface TransportService 
{
    public String addTransport(Transport transport);
    public String deleteTransport(int id);
}