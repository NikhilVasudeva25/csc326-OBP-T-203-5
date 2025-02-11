package edu.ncsu.csc326.coffee_maker.services;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

/**
 * Tests InventoryServiceImpl.
 */
@SpringBootTest
public class InventoryServiceTest {

    /** Reference to InventoryService (and InventoryServiceImpl). */
    @Autowired
    private InventoryService inventoryService;

    /** Reference to EntityManager */
    @Autowired
    private EntityManager    entityManager;

    /**
     * Sets up the test case. We assume only one inventory row. Because
     * inventory is treated as a singleton (only one row), we must truncate for
     * auto increment on the id to work correctly.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        final Query query = entityManager.createNativeQuery( "DELETE FROM inventory" );
        query.executeUpdate();
    }

    /**
     * Tests InventoryService.createInventory().
     */
    @Test
    @Transactional
    public void testCreateInventory () {

        final InventoryDto inventoryDto = new InventoryDto( null );
        inventoryDto.addInventory( "coffee", 5 );
        inventoryDto.addInventory( "milk", 9 );
        inventoryDto.addInventory( "sugar", 14 );
        inventoryDto.addInventory( "chocolate", 23 );
        assertEquals( 4, inventoryDto.getInventory().size() );
        assertEquals( 5, inventoryDto.getInventory().get( "coffee" ) );

        final InventoryDto createdInventoryDto = inventoryService.createInventory( inventoryDto );

        // Check contents of returned InventoryDto
        assertAll( "InventoryDto contents", () -> assertEquals( 5, createdInventoryDto.getInventory().get( "coffee" ) ),
                () -> assertEquals( 9, createdInventoryDto.getInventory().get( "milk" ) ),
                () -> assertEquals( 14, createdInventoryDto.getInventory().get( "sugar" ) ),
                () -> assertEquals( 23, createdInventoryDto.getInventory().get( "chocolate" ) ) );
    }

    /**
     * Tests InventoryService.updateInventory()
     */
    @Test
    @Transactional
    public void testUpdateInventory () {
        // Ensure there is an inventory entry
        InventoryDto inventoryDto = inventoryService.getInventory();
        if ( inventoryDto.getInventory() == null || inventoryDto.getInventory().isEmpty() ) {
            final Map<String, Integer> initialIngredients = new HashMap<>();
            initialIngredients.put( "coffee", 10 );
            initialIngredients.put( "milk", 10 );
            initialIngredients.put( "sugar", 10 );
            initialIngredients.put( "chocolate", 10 );
            inventoryDto = inventoryService.createInventory( new InventoryDto( null ) );
        }

        // Modify inventory values
        final Map<String, Integer> updatedIngredients = new HashMap<>( inventoryDto.getInventory() );
        updatedIngredients.put( "coffee", 35 );
        updatedIngredients.put( "milk", 17 );
        updatedIngredients.put( "sugar", 12 );
        updatedIngredients.put( "chocolate", 14 );

        inventoryDto.setInventory( updatedIngredients );

        final InventoryDto updatedInventoryDto = inventoryService.updateInventory( inventoryDto );

        assertAll( "Updated InventoryDto contents",
                () -> assertEquals( 35, updatedInventoryDto.getInventory().get( "coffee" ) ),
                () -> assertEquals( 17, updatedInventoryDto.getInventory().get( "milk" ) ),
                () -> assertEquals( 12, updatedInventoryDto.getInventory().get( "sugar" ) ),
                () -> assertEquals( 14, updatedInventoryDto.getInventory().get( "chocolate" ) ) );
    }
}
