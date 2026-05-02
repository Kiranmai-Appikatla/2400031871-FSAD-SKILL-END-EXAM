package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repository;

   
    public Delivery addDelivery(Delivery delivery) 
    {
        if (delivery.getDeliveryId() == null) {
            throw new RuntimeException("Delivery ID must not be null");
        }
        return repository.save(delivery);
    }

   
    public String deleteDelivery(Integer id) 
    {
        repository.deleteById(id);
        return "Delivery Deleted Successfully";
    }
}