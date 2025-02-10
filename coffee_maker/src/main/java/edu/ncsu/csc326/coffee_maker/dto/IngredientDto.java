package edu.ncsu.csc326.coffee_maker.dto;

import edu.ncsu.csc326.coffee_maker.entity.enums.IngredientType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

/**
 * Used to transfer Ingredient data between the client and server. This class
 * will serve as the response in the REST API.
 */
public class IngredientDto {

    /** id for ingredient entry */
    long           id;
    /** ingredient type */
    @Enumerated ( EnumType.STRING )
    IngredientType ingredientType;
    /** the amount of the ingredient used in a recipe */
    int            amount;

    /**
     * Default IngredientDto constructor.
     */
    public IngredientDto () {
        // Intentionally empty so that Hibernate can instantiate
        // Inventory object.
    }

    /**
     * Constructs and IngredientDto object from field values
     *
     * @param ingredient
     *            The type of ingredient
     * @param amount
     *            Amount of ingredient used when making a recipe
     */
    public IngredientDto ( final IngredientType ingredient, final int amount ) {
        super();
        setIngredientType( ingredient );
        setAmount( amount );
    }

    /**
     * Gets the ingredient id
     *
     * @return ingredient id
     */
    public long getId () {
        return id;
    }

    /**
     * Sets the ingredient id
     *
     * @param id
     *            Id of the ingredient
     */
    public void setId ( final long id ) {
        this.id = id;
    }

    /**
     * Gets the ingredient type
     *
     * @return ingredient type
     */
    public IngredientType getIngredientType () {
        return ingredientType;
    }

    /**
     * Sets the ingredient type
     *
     * @param ingredientType
     *            Type of ingredient
     */
    public void setIngredientType ( final IngredientType ingredientType ) {
        this.ingredientType = ingredientType;
    }

    /**
     * Gets the amount of the ingredient
     *
     * @return Amount of ingredient
     */
    public int getAmount () {
        return amount;
    }

    /**
     * Sets the amount of ingredient used in a recipe.
     *
     * @param amount
     *            Amount of ingredient in a recipe
     */
    public void setAmount ( final int amount ) {
        this.amount = amount;
    }

}
