package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> 
{
}