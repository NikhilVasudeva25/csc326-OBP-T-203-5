package edu.ncsu.csc326.coffee_maker.services;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.entity.Ingredient;

/**
 * Tests IngredientServiceImpl.
 */
@SpringBootTest
public class IngredientServiceTest {

    /** Reference to IngredientService (and IngredientServiceImpl). */
    @Autowired
    private IngredientService ingredientService;

    /**
     * Sets up the test case.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        ingredientService.deleteAllIngredients();
    }

    @Test
    @Transactional
    public void testCreateIngredient () {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        Ingredient test1 = new Ingredient("coffee",5);
        //Ingredient test2 = new Ingredient("Coffee",5);
        Ingredient test3 = new Ingredient("Milkdsad",5);
        assertEquals(ingredient1.compareTo(test1),-1);
        assertEquals(ingredient1.compareTo(test3), 1);
        final IngredientDto createdIngredient1 = ingredientService.createIngredient( ingredient1 );
        assertAll( "Ingredient contents", () -> assertEquals( "Coffee", createdIngredient1.getName() ),
                () -> assertEquals( 5, createdIngredient1.getAmount() ) );

        final IngredientDto ingredient2 = new IngredientDto( "Pumpkin Spice", 10 );
        final IngredientDto createdIngredient2 = ingredientService.createIngredient( ingredient2 );
        assertAll( "Ingredient contents", () -> assertEquals( "Pumpkin Spice", createdIngredient2.getName() ),
                () -> assertEquals( 10, createdIngredient2.getAmount() ) );
    }

    @Test
    @Transactional
    public void testGetIngredientById () {

        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );

        final IngredientDto createdIngredient1 = ingredientService.createIngredient( ingredient1 );
        final IngredientDto fetchedIngredient1 = ingredientService.getIngredientById( createdIngredient1.getId() );
        assertAll( "Ingredient contents", () -> assertEquals( "Coffee", fetchedIngredient1.getName() ),
                () -> assertEquals( 5, fetchedIngredient1.getAmount() ) );

        final IngredientDto ingredient2 = new IngredientDto( "Pumpkin Spice", 10 );
        final IngredientDto createdIngredient2 = ingredientService.createIngredient( ingredient2 );
        final IngredientDto fetchedIngredient2 = ingredientService.getIngredientById( createdIngredient2.getId() );
        assertAll( "Ingredient contents", () -> assertEquals( "Pumpkin Spice", fetchedIngredient2.getName() ),
                () -> assertEquals( 10, fetchedIngredient2.getAmount() ) );
    }

    // @Test
    // @Transactional
    // public void testGetAllIngredients () {
    // final RecipeDto recipeDto = new RecipeDto( 0L, "Pumpkin Coffee", 50 );
    // recipeDto.addIngredient( new Ingredient( "Coffee", 5 ) );
    // recipeDto.addIngredient( new Ingredient( "Pumpkin Spice", 5 ) );
    // recipeDto.addIngredient( new Ingredient( "Milk", 5 ) );
    //
    // final IngredientDto createdIngredient1 =
    // ingredientService.createIngredient( ingredient1 );
    // final IngredientDto createdIngredient2 =
    // ingredientService.createIngredient( ingredient2 );
    // final IngredientDto createdIngredient3 =
    // ingredientService.createIngredient( ingredient3 );
    //
    // final List<IngredientDto> ingredients =
    // ingredientService.getAllIngredients();
    // }

    @Test
    @Transactional
    public void testDeleteIngredient () {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );

        final IngredientDto createdIngredient1 = ingredientService.createIngredient( ingredient1 );
        final IngredientDto fetchedIngredient1 = ingredientService.getIngredientById( createdIngredient1.getId() );
        assertAll( "Ingredient contents", () -> assertEquals( "Coffee", fetchedIngredient1.getName() ),
                () -> assertEquals( 5, fetchedIngredient1.getAmount() ) );

        ingredientService.deleteIngredient( fetchedIngredient1.getId() );

    }

}
