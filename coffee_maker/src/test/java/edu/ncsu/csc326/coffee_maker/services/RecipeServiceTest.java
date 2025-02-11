/**
 *
 */
package edu.ncsu.csc326.coffee_maker.services;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.dto.RecipeDto;
import edu.ncsu.csc326.coffee_maker.entity.Ingredient;
import edu.ncsu.csc326.coffee_maker.exception.ResourceNotFoundException;
import edu.ncsu.csc326.coffee_maker.repositories.RecipeRepository;

/**
 *
 */
@SpringBootTest
public class RecipeServiceTest {

    @Autowired
    private RecipeService    recipeService;

    /** Reference to recipe repository */
    @Autowired
    private RecipeRepository recipeRepository;

    /**
     * Sets up the test case.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        recipeRepository.deleteAll();
    }

    /**
     * Test method for
     * {@link edu.ncsu.csc326.coffee_maker.services.RecipeService#createRecipe(edu.ncsu.csc326.coffee_maker.dto.RecipeDto)}.
     */
    @Test
    @Transactional
    void testCreateRecipe () {
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe.getId() > 1L ),
                () -> assertEquals( "Coffee", savedRecipe.getName() ), () -> assertEquals( 50, savedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        final RecipeDto retrievedRecipe = recipeService.getRecipeById( savedRecipe.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe.getId(), retrievedRecipe.getId() ),
                () -> assertEquals( "Coffee", retrievedRecipe.getName() ),
                () -> assertEquals( 50, retrievedRecipe.getPrice() ) );
    }

    // /**
    // * Test method for
    // * {@link
    // edu.ncsu.csc326.coffee_maker.services.RecipeService#getRecipeById(java.lang.Long)}.
    // */
    // @Test
    // void testGetRecipeById () {
    // fail( "Not yet implemented" );
    // }
    //
    // /**
    // * Test method for
    // * {@link
    // edu.ncsu.csc326.coffee_maker.services.RecipeService#getRecipeByName(java.lang.String)}.
    // */
    // @Test
    // void testGetRecipeByName () {
    // fail( "Not yet implemented" );
    // }
    //
    /**
     * Test method for
     * {@link edu.ncsu.csc326.coffee_maker.services.RecipeService#isDuplicateName(java.lang.String)}.
     */
    @Test
    void testIsDuplicateName () {
        // Make 1 recipe called Coffee
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );

        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe.getId() > 1L ),
                () -> assertEquals( "Coffee", savedRecipe.getName() ), () -> assertEquals( 50, savedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        final RecipeDto retrievedRecipe = recipeService.getRecipeById( savedRecipe.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe.getId(), retrievedRecipe.getId() ),
                () -> assertEquals( "Coffee", retrievedRecipe.getName() ),
                () -> assertEquals( 50, retrievedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        assertTrue( recipeService.isDuplicateName( recipeDto.getName() ) );

    }

    /**
     * Test method for
     * {@link edu.ncsu.csc326.coffee_maker.services.RecipeService#getAllRecipes()}.
     */
    @Test
    void testGetAllRecipes () {
        // Coffee
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe.getId() > 1L ),
                () -> assertEquals( "Coffee", savedRecipe.getName() ), () -> assertEquals( 50, savedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        final RecipeDto retrievedRecipe = recipeService.getRecipeById( savedRecipe.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe.getId(), retrievedRecipe.getId() ),
                () -> assertEquals( "Coffee", retrievedRecipe.getName() ),
                () -> assertEquals( 50, retrievedRecipe.getPrice() ),
                () -> assertEquals( 2, retrievedRecipe.getIngredients().size() ) );
        // Tea
        final RecipeDto recipeDto2 = new RecipeDto( 2L, "Tea", 50 );
        recipeDto2.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto2.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe2 = recipeService.createRecipe( recipeDto2 );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe2.getId() > 1L ),
                () -> assertEquals( "Tea", savedRecipe2.getName() ), () -> assertEquals( 50, savedRecipe2.getPrice() ),
                () -> assertEquals( 2, savedRecipe2.getIngredients().size() ) );

        final RecipeDto retrievedRecipe2 = recipeService.getRecipeById( savedRecipe2.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe2.getId(), retrievedRecipe2.getId() ),
                () -> assertEquals( "Tea", retrievedRecipe2.getName() ),
                () -> assertEquals( 50, retrievedRecipe2.getPrice() ),
                () -> assertEquals( 2, retrievedRecipe2.getIngredients().size() ) );

        assertEquals( recipeService.getAllRecipes().getFirst().getName(), recipeDto.getName() );
        assertEquals( recipeService.getAllRecipes().getLast().getName(), recipeDto2.getName() );

    }

    /**
     * Test method for
     * {@link edu.ncsu.csc326.coffee_maker.services.RecipeService#updateRecipe(java.lang.Long, edu.ncsu.csc326.coffee_maker.dto.RecipeDto)}.
     */
    @Test
    void testUpdateRecipe () {
        // Coffee
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe.getId() > 1L ),
                () -> assertEquals( "Coffee", savedRecipe.getName() ), () -> assertEquals( 50, savedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        final RecipeDto newRecipeDto = new RecipeDto( 0L, "CoffeeUpdate", 53 );
        newRecipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        newRecipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );
        newRecipeDto.addIngredient( new Ingredient( "Chocolate", 5 ) );
        newRecipeDto.addIngredient( new Ingredient( "Milk", 6 ) );

        final RecipeDto updatedRecipeDto = recipeService.updateRecipe( savedRecipe.getId(), newRecipeDto );
        assertAll( "Recipe contents", () -> assertTrue( updatedRecipeDto.getId() > 1L ),
                () -> assertEquals( "CoffeeUpdate", updatedRecipeDto.getName() ),
                () -> assertEquals( 53, updatedRecipeDto.getPrice() ),
                () -> assertEquals( 4, updatedRecipeDto.getIngredients().size() ) );

        final RecipeDto retrievedRecipe = recipeService.getRecipeById( savedRecipe.getId() );
        assertEquals( savedRecipe.getId(), retrievedRecipe.getId() );
        assertEquals( "CoffeeUpdate", updatedRecipeDto.getName() );
    }

    /**
     * Test method for
     * {@link edu.ncsu.csc326.coffee_maker.services.RecipeService#deleteRecipe(java.lang.Long)}.
     */
    @Test
    void testDeleteRecipe () {
        // Coffee
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe.getId() > 1L ),
                () -> assertEquals( "Coffee", savedRecipe.getName() ), () -> assertEquals( 50, savedRecipe.getPrice() ),
                () -> assertEquals( 2, savedRecipe.getIngredients().size() ) );

        final RecipeDto retrievedRecipe = recipeService.getRecipeById( savedRecipe.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe.getId(), retrievedRecipe.getId() ),
                () -> assertEquals( "Coffee", retrievedRecipe.getName() ),
                () -> assertEquals( 50, retrievedRecipe.getPrice() ),
                () -> assertEquals( 2, retrievedRecipe.getIngredients().size() ) );
        // Tea
        final RecipeDto recipeDto2 = new RecipeDto( 2L, "Tea", 50 );
        recipeDto2.addIngredient( new Ingredient( "Coffee", 0 ) );
        recipeDto2.addIngredient( new Ingredient( "Caramel", 0 ) );
        recipeDto2.addIngredient( new Ingredient( "Tea", 0 ) );

        final RecipeDto savedRecipe2 = recipeService.createRecipe( recipeDto2 );
        assertAll( "Recipe contents", () -> assertTrue( savedRecipe2.getId() > 1L ),
                () -> assertEquals( "Tea", savedRecipe2.getName() ), () -> assertEquals( 50, savedRecipe2.getPrice() ),
                () -> assertEquals( 3, savedRecipe2.getIngredients().size() ) );

        final RecipeDto retrievedRecipe2 = recipeService.getRecipeById( savedRecipe2.getId() );
        assertAll( "Recipe contents", () -> assertEquals( savedRecipe2.getId(), retrievedRecipe2.getId() ),
                () -> assertEquals( "Tea", retrievedRecipe2.getName() ),
                () -> assertEquals( 50, retrievedRecipe2.getPrice() ),
                () -> assertEquals( 3, retrievedRecipe2.getIngredients().size() ) );

        assertEquals( recipeService.getAllRecipes().getFirst().getName(), recipeDto.getName() );
        assertEquals( recipeService.getAllRecipes().getLast().getName(), recipeDto2.getName() );

        // Delete recipe
        recipeService.deleteRecipe( savedRecipe2.getId() );
        // Try to get the deleted 'Tea' recipe
        final Exception e1 = assertThrows( ResourceNotFoundException.class,
                () -> recipeService.getRecipeByName( "Tea" ) );
        assertEquals( "Recipe does not exist with name Tea", e1.getMessage(), "Incorrect exception thrown." );
    }

    @Test
    public void testAddIngredient () {
        final IngredientDto ingredient1 = new IngredientDto( "Chocolate", 5 );
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );

        final RecipeDto newRecipe1 = recipeService.addIngredient( savedRecipe.getId(), ingredient1 );

        assertEquals( 3, newRecipe1.getIngredients().size() );
    }

    @Test
    public void testRemoveIngredient () {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );

        final RecipeDto newRecipe = recipeService.removeIngredient( savedRecipe.getId(), "Coffee" );

        assertEquals( "Caramel", newRecipe.getIngredients().getFirst().getName() );
    }

    @Test
    public void testEditIngredient () {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        final RecipeDto recipeDto = new RecipeDto( 0L, "Coffee", 50 );
        recipeDto.addIngredient( new Ingredient( "Coffee", 10 ) );
        recipeDto.addIngredient( new Ingredient( "Caramel", 6 ) );

        final RecipeDto savedRecipe = recipeService.createRecipe( recipeDto );

        final RecipeDto newRecipe = recipeService.editIngredient( savedRecipe.getId(), ingredient1 );

        assertEquals( 5, newRecipe.getIngredients().getFirst().getAmount() );
    }

}
