package com.example.Taco.cloud.repository;

import com.example.Taco.cloud.model.Ingredient;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IngredientRepository extends CrudRepository<Ingredient, String>{


}
