package com.example.Taco.cloud.repository;

import com.example.Taco.cloud.model.TacoOrder;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<TacoOrder, String> {

}
