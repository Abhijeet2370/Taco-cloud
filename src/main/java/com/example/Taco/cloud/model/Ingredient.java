package com.example.Taco.cloud.model;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table
@NoArgsConstructor(access= AccessLevel.PRIVATE, force=true)
public class Ingredient {
    @Id
    private final String Id;
    private final String name;
    private final Type type;

    public enum Type{
        WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE
    }
}


