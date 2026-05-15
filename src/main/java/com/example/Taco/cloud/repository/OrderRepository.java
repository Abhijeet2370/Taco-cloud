package com.example.Taco.cloud.repository;

import com.example.Taco.cloud.model.TacoOrder;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface OrderRepository extends CrudRepository<TacoOrder,Long> {
    List<TacoOrder> findByDeliveryZip(String deliveryZip);
}
