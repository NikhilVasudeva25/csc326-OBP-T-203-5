package edu.ncsu.csc326.coffee_maker.entity;

import jakarta.persistence.Entity;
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
    long   id;
    /** ingredient type */
    String name;
    /** amount of ingredient */
    int    amount;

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

    public Ingredient ( final String name, final int amount ) {
        super();
        setName( name );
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
    public String getName () {
        return name;
    }

    /**
     * Sets the ingredient type
     *
     * @param ingredientType
     *            Type of ingredient
     */
    public void setName ( final String name ) {
        this.name = name;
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

    /**
     * Method that compares to ingredients for the same name. Returns -1 if the
     * two ingredients have the same name and 1 if the names are different.
     *
     * @param ingredient
     *            Ingredient to be compared against
     * @return 1 if the ingredients names are different, -1 otherwise.
     */
    public int compareTo ( final Ingredient ingredient ) {
        if ( this.name.equalsIgnoreCase( ingredient.getName() ) ) {
            return -1;
        }
        return 1;
    }

}
