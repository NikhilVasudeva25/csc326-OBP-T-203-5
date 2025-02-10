package edu.ncsu.csc326.coffee_maker.repositories;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import edu.ncsu.csc326.coffee_maker.entity.Ingredient;
import edu.ncsu.csc326.coffee_maker.entity.enums.IngredientType;
import jakarta.transaction.Transactional;

/**
 * Tests Ingredient repository
 */
@DataJpaTest
@AutoConfigureTestDatabase ( replace = Replace.NONE )
class IngredientRepositoryTest {

    /** Reference to ingredient repository */
    @Autowired
    private IngredientRepository ingredientRepository;

    private Long                 ingredient1Id;
    private Long                 ingredient2Id;

    /**
     * Sets up the test case.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        ingredientRepository.deleteAll();

        final Ingredient ingredient1 = new Ingredient( IngredientType.COFFEE, 5 );
        final Ingredient ingredient2 = new Ingredient( IngredientType.PUMPKIN_SPICE, 10 );

        ingredient1Id = ingredientRepository.save( ingredient1 ).getId();
        ingredient2Id = ingredientRepository.save( ingredient2 ).getId();

        System.out.println( ingredient1Id + " " + ingredient2Id );
    }

    @Test
    @Transactional
    public void testAddIngredients () {
        final Ingredient i1 = ingredientRepository.findById( ingredient1Id ).get();
        assertAll( "Ingredient contents", () -> assertEquals( ingredient1Id, i1.getId() ),
                () -> assertEquals( IngredientType.COFFEE, i1.getIngredientType() ),
                () -> assertEquals( 5, i1.getAmount() ) );

        final Ingredient i2 = ingredientRepository.findById( ingredient2Id ).get();
        assertAll( "Ingredient contents", () -> assertEquals( ingredient2Id, i2.getId() ),
                () -> assertEquals( IngredientType.PUMPKIN_SPICE, i2.getIngredientType() ),
                () -> assertEquals( 10, i2.getAmount() ) );
    }

}
