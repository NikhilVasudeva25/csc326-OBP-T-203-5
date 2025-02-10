package edu.ncsu.csc326.coffee_maker.entity;

import edu.ncsu.csc326.coffee_maker.entity.enums.IngredientType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Ingredient for the coffee maker. Ingredient is a Data Access Object (DAO) is
 * tied to the database using Hibernate libraries. IngredientRepository provides
 * the methods for database CRUD operations.
 */
@Entity
public class Ingredient {

    /** id for ingredient entry */
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    long           id;
    /** ingredient type */
    @Enumerated ( EnumType.STRING )
    IngredientType ingredientType;
    /** amount of ingredient */
    int            amount;

    /**
     * Empty constructor for Hibernate
     */
    public Ingredient () {
        // Intentionally empty so that Hibernate can instantiate
        // Inventory object.
    }

    /**
     * Creates an Ingredient with all fields
     *
     * @param ingredientType
     *            Ingredient type
     * @param amount
     *            Amount of ingredient
     */
    public Ingredient ( final IngredientType ingredient, final int amount ) {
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
    public void setIngredientType ( final IngredientType ingredient ) {
        this.ingredientType = ingredient;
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
