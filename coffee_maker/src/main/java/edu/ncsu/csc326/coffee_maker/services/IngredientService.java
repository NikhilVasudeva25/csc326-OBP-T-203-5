package edu.ncsu.csc326.coffee_maker.services;

import java.util.List;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;

/**
 * Interface defining the ingredient behaviors.
 */
public interface IngredientService {
    /**
     * Creates the ingredient
     *
     * @param ingredientDto
     *            IngredientDto to create
     * @return updated Ingredient after creation
     */
    IngredientDto createIngredient ( IngredientDto ingredientDto );

    /**
     * Returns ingredient with matching id
     *
     * @param ingredientId
     *            IngredientId to get Ingredient
     * @return Ingredient
     */
    IngredientDto getIngredientById ( Long ingredientId );

    /**
     * Returns a list of all ingredients
     *
     * @return List of all ingredients
     */
    List<IngredientDto> getAllIngredients ();

    /**
     * Deletes an ingredient with the given id
     *
     * @param ingredientId
     *            ingredient's id
     */
    void deleteIngredient ( Long ingredientId );

    /**
     * Deletes all ingredients
     */
    void deleteAllIngredients ();
}
