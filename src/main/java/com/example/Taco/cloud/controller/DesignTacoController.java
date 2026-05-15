package com.example.Taco.cloud.controller;


import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import com.example.Taco.cloud.model.TacoOrder;
import com.example.Taco.cloud.repository.IngredientRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import lombok.extern.slf4j.Slf4j;
import com.example.Taco.cloud.model.Ingredient;
import com.example.Taco.cloud.model.Ingredient.Type;
import com.example.Taco.cloud.model.Taco;

@Slf4j
@Controller
@RequestMapping("/design")
@SessionAttributes("tacoOrder")
public class DesignTacoController {

    private final IngredientRepository ingredientRepository;

    @Autowired
    public DesignTacoController(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    @ModelAttribute
    public void addIngredientsToModel(Model model) {

        Iterable<Ingredient> ingredients = ingredientRepository.findAll();

        Type[] types = Ingredient.Type.values();

        for (Type type : types) {
            model.addAttribute(type.toString().toLowerCase(), filterByType(ingredients, type));
        }
    }

        @ModelAttribute(name = "tacoOrder")
        public TacoOrder order()
        {
            return new TacoOrder();
        }

        @ModelAttribute(name = "taco")
        public Taco taco()
        {
            return new Taco();
        }

        @GetMapping
        public String showDesignForm()
        {
            return "design";
        }

        private Iterable<Ingredient> filterByType(Iterable<Ingredient> ingredients,Type type)
        {
            List<Ingredient> filtered = new ArrayList<>();

            for (Ingredient ingredient : ingredients) {
                if (ingredient.getType().equals(type)) {
                    filtered.add(ingredient);
                }
            }

            return filtered;


    }

    @PostMapping
    public String processTaco(@Valid Taco taco, @ModelAttribute TacoOrder tacoorder, Errors errors)
    {

        if (errors.hasErrors()) {
            return "design";
        }

        tacoorder.addTaco(taco);
        log.info("Processing taco :- {}", taco);
        return "redirect:/orders/current";

    }
}
