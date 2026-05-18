package com.example.Taco.cloud.repository;

import com.example.Taco.cloud.model.TacoOrder;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends CrudRepository<TacoOrder, UUID> {

}
