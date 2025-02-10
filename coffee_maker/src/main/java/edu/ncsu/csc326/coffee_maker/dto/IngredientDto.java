package edu.ncsu.csc326.coffee_maker.dto;

import edu.ncsu.csc326.coffee_maker.entity.Ingredient;

/**
 * Used to transfer Ingredient data between the client and server. This class
 * will serve as the response in the REST API.
 */
public class IngredientDto {

    /** id for ingredient entry */
    long   id;
    /** ingredient name */
    String name;
    /** the amount of the ingredient used in a recipe */
    int    amount;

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
    public IngredientDto ( final String name, final int amount ) {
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
     * Gets the ingredient name
     *
     * @return ingredient name
     */
    public String getName () {
        return name;
    }

    /**
     * Sets the ingredient name
     *
     * @param name
     *            Name of ingredient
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
