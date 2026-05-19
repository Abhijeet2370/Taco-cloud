//package com.example.Taco.cloud.model;
//
//public class TacoUDRUtils {
//
//    public static IngredientUDT toIngredientUDT(Ingredient ingredient) {
//        IngredientUDT udt = IngredientUDT.builder()
//                .name(ingredient.getName())
//                .type(ingredient.getType())
//                .build();
//        return udt;
//    }
//
//    public static TacoUDT toTacoUDT(Taco taco) {
//        return new TacoUDT(
//                taco.getName(),
//                taco.getIngredients()
//        );
//    }
//}
