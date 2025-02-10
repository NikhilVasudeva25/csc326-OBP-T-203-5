package edu.ncsu.csc326.coffee_maker.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Recipe for the coffee maker. Recipe is a Data Access Object (DAO) is tied to
 * the database using Hibernate libraries. RecipeRepository provides the methods
 * for database CRUD operations.
 */
@Entity
@Table ( name = "recipes" )
public class Recipe {

    /** Recipe id */
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private Long                   id;

    /** Recipe name */
    private String                 name;

    /** Recipe price */
    private Integer                price;
    /** List of ingredient */
    @OneToMany ( cascade = CascadeType.ALL, fetch = FetchType.EAGER )
    private final List<Ingredient> ingredients;

    /**
     * Creates a default recipe for the coffee maker.
     */
    public Recipe () {
        this.name = "";
        ingredients = new ArrayList<Ingredient>();
    }

    /**
     * Creates a recipe from all the fields
     */
    public Recipe ( final Long id, final String name, final Integer price ) {
        setId( id );
        setName( name );
        setPrice( price );
        ingredients = new ArrayList<Ingredient>();
    }

    /**
     * Get the ID of the Recipe
     *
     * @return the ID
     */
    public Long getId () {
        return id;
    }

    /**
     * Set the ID of the Recipe (Used by Hibernate)
     *
     * @param id
     *            the ID
     */
    @SuppressWarnings ( "unused" )
    private void setId ( final Long id ) {
        this.id = id;
    }

    /**
     * Returns name of the recipe.
     *
     * @return Returns the name.
     */
    public String getName () {
        return name;
    }

    /**
     * Sets the recipe name.
     *
     * @param name
     *            The name to set.
     */
    public void setName ( final String name ) {
        this.name = name;
    }

    /**
     * Returns the price of the recipe.
     *
     * @return Returns the price.
     */
    public Integer getPrice () {
        return price;
    }

    /**
     * Sets the recipe price.
     *
     * @param price
     *            The price to set.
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
