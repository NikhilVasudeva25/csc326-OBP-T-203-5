package edu.ncsu.csc326.coffee_maker.dto;

import java.util.ArrayList;
import java.util.List;

import edu.ncsu.csc326.coffee_maker.entity.Ingredient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

/**
 * Used to transfer Recipe data between the client and server. This class will
 * serve as the response in the REST API.
 */
public class RecipeDto {

    /** Recipe Id */
    private Long                   id;

    /** Recipe name */
    private String                 name;

    /** Recipe price */
    private Integer                price;
    /** List of ingredient */
    @OneToMany ( cascade = CascadeType.ALL, fetch = FetchType.EAGER )
    private final List<Ingredient> ingredients;

    /**
     * Default constructor for Recipe.
     */
    public RecipeDto () {
        ingredients = new ArrayList<Ingredient>();
    }

    /**
     * Creates recipe from field values.
     *
     * @param id
     *            recipe's id
     * @param name
     *            recipe's name
     * @param price
     *            recipe's price
     * @param coffee
     *            recipe's amount coffee
     * @param milk
     *            recipe's amount milk
     * @param sugar
     *            recipe's amount sugar
     * @param chocolate
     *            recipe's amount chocolate
     */
    public RecipeDto ( final Long id, final String name, final Integer price ) {
        super();
        this.id = id;
        this.name = name;
        this.price = price;
        ingredients = new ArrayList<Ingredient>();
    }

    /**
     * Gets the recipe id.
     *
     * @return the id
     */
    public Long getId () {
        return id;
    }

    /**
     * Recipe id to set.
     *
     * @param id
     *            the id to set
     */
    public void setId ( final Long id ) {
        this.id = id;
    }

    /**
     * Gets recipe's name
     *
     * @return the name
     */
    public String getName () {
        return name;
    }

    /**
     * Recipe name to set.
     *
     * @param name
     *            the name to set
     */
    public void setName ( final String name ) {
        this.name = name;
    }

    /**
     * Gets the recipe's price
     *
     * @return the price
     */
    public Integer getPrice () {
        return price;
    }

    /**
     * Prices value to set.
     *
     * @param price
     *            the price to set
     */
    public void setPrice ( final Integer price ) {
        this.price = price;
    }

    /**
     * Adds an ingredient to the list of ingredients
     *
     * @param ingredient
     *            Ingredient to be added
     */
    public void addIngredient ( final Ingredient ingredient ) {
        for ( final Ingredient i : ingredients ) {
            if ( i.compareTo( ingredient ) == -1 ) {
                throw new IllegalArgumentException( "Ingredient already exists in the Recipe" );
            }
        }
        if ( ingredient.getAmount() < 0 ) {
            throw new IllegalArgumentException( "Ingredient amount must be a positive integer." );
        }
        ingredients.add( ingredient );
    }

    /**
     * Returns the list of ingredients
     *
     * @return List of ingredients
     */
    public List<Ingredient> getIngredients () {
        return ingredients;
    }

    /**
     * Updates the Recipe's ingredients after ingredients have been
     * removed/added to the Recipe
     *
     * @param newIngredients
     *            List of new ingredients
     */
    public void setIngredients ( final List<Ingredient> newIngredients ) {
        if ( newIngredients.isEmpty() ) {
            throw new IllegalArgumentException( "Recipe needs at least one ingredient." );
        }
        ingredients.clear();
        for ( final Ingredient i : newIngredients ) {
            ingredients.add( i );
        }
    }
}
