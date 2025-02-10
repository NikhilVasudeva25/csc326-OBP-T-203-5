package edu.ncsu.csc326.coffee_maker.repositories;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import edu.ncsu.csc326.coffee_maker.entity.Inventory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

/**
 * Tests InventoryRepository. Uses the real database - not an embedded one.
 */
@DataJpaTest
@AutoConfigureTestDatabase ( replace = Replace.NONE )
public class InventoryRepositoryTest {

    /** Reference to inventory repository */
    @Autowired
    private InventoryRepository inventoryRepository;

    /** Reference to EntityManager */
    @Autowired
    private TestEntityManager   testEntityManager;

    /** Reference to inventory */
    private Inventory           inventory;

    /**
     * Sets up the test case. We assume only one inventory row.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        final EntityManager entityManager = testEntityManager.getEntityManager();
        final Query query = entityManager.createNativeQuery( "TRUNCATE TABLE inventory" );
        query.executeUpdate();

        final Map<String, Integer> ingredients = new HashMap<>();
        ingredients.put( "coffee", 20 );
        ingredients.put( "milk", 14 );
        ingredients.put( "sugar", 32 );
        ingredients.put( "chocolate", 10 );

        // Make sure that Inventory always has an id of 1L.
        inventory = new Inventory( 1L );
        inventoryRepository.save( inventory );
    }

    /**
     * Test saving the inventory and retrieving from the repository.
     */
    @Test
    public void testSaveAndGetInventory () {
        final Inventory fetchedInventory = inventoryRepository.findById( 1L ).get();

        final Map<String, Integer> ingredients = fetchedInventory.getInventory();

        assertAll( "Inventory contents", () -> assertEquals( 1L, fetchedInventory.getId() ),
                () -> assertEquals( 20, ingredients.get( "coffee" ) ),
                () -> assertEquals( 14, ingredients.get( "milk" ) ),
                () -> assertEquals( 32, ingredients.get( "sugar" ) ),
                () -> assertEquals( 10, ingredients.get( "chocolate" ) ) );
    }

    // /**
    // * Tests updating the inventory
    // */
    // @Test
    // public void testUpdateInventory () {
    // final Inventory fetchedInventory = inventoryRepository.findById( 1L
    // ).get();
    //
    // final Inventory updatedInventory = inventoryRepository.save(
    // fetchedInventory );
    // assertAll( "Inventory contents", () -> assertEquals( 1L,
    // updatedInventory.getId() ),
    // () -> assertEquals( 13, updatedInventory.getCoffee() ),
    // () -> assertEquals( 14, updatedInventory.getMilk() ),
    // () -> assertEquals( 27, updatedInventory.getSugar() ),
    // () -> assertEquals( 23, updatedInventory.getChocolate() ) );
    // }
}
