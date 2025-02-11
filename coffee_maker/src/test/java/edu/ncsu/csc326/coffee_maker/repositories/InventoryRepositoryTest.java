package edu.ncsu.csc326.coffee_maker.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
import jakarta.transaction.Transactional;

/**
 * Tests InventoryRepository. Uses the real database - not an embedded one.
 */
@DataJpaTest
@AutoConfigureTestDatabase ( replace = Replace.NONE )
@Transactional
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
    public void setUp () {
        final EntityManager entityManager = testEntityManager.getEntityManager();

        // Clear previous data
        entityManager.createNativeQuery( "DELETE FROM inventory" ).executeUpdate();

        inventory = new Inventory( null );
        inventory.addInventory( "coffee", 20 );
        inventory.addInventory( "milk", 14 );
        inventory.addInventory( "sugar", 32 );
        inventory.addInventory( "chocolate", 10 );
        inventory = inventoryRepository.save( inventory );

        testEntityManager.flush();
        testEntityManager.clear();
    }

    /**
     * Test saving the inventory and retrieving from the repository.
     */
    @Test
    public void testSaveAndGetInventory () {
        final Long actualId = inventory.getId();

        final Inventory fetchedInventory = inventoryRepository.findById( actualId )
                .orElseThrow( () -> new AssertionError( "Inventory with ID " + actualId + " was not found" ) );

        final Map<String, Integer> ingredients = fetchedInventory.getInventory();

        assertAll( "Inventory contents", () -> assertEquals( 20, ingredients.get( "coffee" ) ),
                () -> assertEquals( 14, ingredients.get( "milk" ) ),
                () -> assertEquals( 32, ingredients.get( "sugar" ) ),
                () -> assertEquals( 10, ingredients.get( "chocolate" ) ) );
    }

    /**
     * Tests updating the inventory
     */
    @Test
    public void testUpdateInventory () {

        // Create a sample inventory
        final Inventory testInventory = new Inventory( null );
        testInventory.setInventory( Map.of( "coffee", 10, "milk", 5, "sugar", 3, "chocolate", 7 ) );

        // Save test inventory
        inventoryRepository.save( testInventory );

        final Inventory inventory = inventoryRepository.findById( testInventory.getId() ).orElse( null );
        assertEquals( 10, inventory.getInventory().get( "coffee" ) );

        // inventory.getInventory().put( "coffee", 15 );
        final Inventory newInventory = new Inventory( inventory.getId() );
        newInventory.addInventory( "coffee", 15 );
        inventoryRepository.save( newInventory );

        final Inventory updatedInventory = inventoryRepository.findById( testInventory.getId() ).orElse( null );
        assertThat( updatedInventory.getInventory() ).containsEntry( "coffee", 15 );
    }
}
