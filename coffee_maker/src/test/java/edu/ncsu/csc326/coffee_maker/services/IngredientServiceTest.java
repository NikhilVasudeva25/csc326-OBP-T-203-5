package edu.ncsu.csc326.coffee_maker.services;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.entity.enums.IngredientType;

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

        final IngredientDto ingredient1 = new IngredientDto( IngredientType.COFFEE, 5 );

        final IngredientDto createdIngredient1 = ingredientService.createIngredient( ingredient1 );
        assertAll( "Ingredient contents",
                () -> assertEquals( IngredientType.COFFEE, createdIngredient1.getIngredientType() ),
                () -> assertEquals( 5, createdIngredient1.getAmount() ) );

        final IngredientDto ingredient2 = new IngredientDto( IngredientType.PUMPKIN_SPICE, 10 );
        final IngredientDto createdIngredient2 = ingredientService.createIngredient( ingredient2 );
        assertAll( "Ingredient contents",
                () -> assertEquals( IngredientType.PUMPKIN_SPICE, createdIngredient2.getIngredientType() ),
                () -> assertEquals( 10, createdIngredient2.getAmount() ) );
    }

    @Test
    @Transactional
    public void testGetIngredientById () {

        final IngredientDto ingredient1 = new IngredientDto( IngredientType.COFFEE, 5 );

        final IngredientDto createdIngredient1 = ingredientService.createIngredient( ingredient1 );
        final IngredientDto fetchedIngredient1 = ingredientService.getIngredientById( createdIngredient1.getId() );
        assertAll( "Ingredient contents",
                () -> assertEquals( IngredientType.COFFEE, fetchedIngredient1.getIngredientType() ),
                () -> assertEquals( 5, fetchedIngredient1.getAmount() ) );

        final IngredientDto ingredient2 = new IngredientDto( IngredientType.PUMPKIN_SPICE, 10 );
        final IngredientDto createdIngredient2 = ingredientService.createIngredient( ingredient2 );
        final IngredientDto fetchedIngredient2 = ingredientService.getIngredientById( createdIngredient2.getId() );
        assertAll( "Ingredient contents",
                () -> assertEquals( IngredientType.PUMPKIN_SPICE, fetchedIngredient2.getIngredientType() ),
                () -> assertEquals( 10, fetchedIngredient2.getAmount() ) );
    }

}
