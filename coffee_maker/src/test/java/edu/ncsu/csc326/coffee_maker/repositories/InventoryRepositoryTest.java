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

    // /** Reference to InventoryService (and InventoryServiceImpl). */
    // @Autowired
    // private InventoryService inventoryService;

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

    // /**
    // * Tests updating the inventory
    // */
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
        // // Get actual inventory ID
        // final Long actualId = inventory.getId();
        //
        // // // Fetch the inventory from DB
        // // final Inventory fetchedInventory = inventoryRepository.findById(
        // // actualId )
        // // .orElseThrow( () -> new AssertionError( "Inventory with ID " +
        // // actualId + " was not found" ) );
        //
        // // Convert to DTO
        // final Inventory original = new Inventory( 1L );
        // original.addInventory( "coffee", 13 );
        // original.addInventory( "milk", 14 );
        // original.addInventory( "sugar", 27 );
        // original.addInventory( "chocolate", 23 );
        //
        // final Inventory savedOrginal = inventoryRepository.save( inventory );
        //
        // final InventoryDto newInventory = new InventoryDto( 1L );
        // newInventory.addInventory( "coffee", 20 );
        // newInventory.addInventory( "milk", 10 );
        // newInventory.addInventory( "sugar", 24 );
        // newInventory.addInventory( "chocolate", 22 );
        //
        // // final InventoryDto newInventoryDto =
        // // InventoryMapper.mapToInventoryDto( newInventory );
        //
        // final InventoryDto updatedInventoryDto =
        // inventoryService.updateInventory( newInventory );
        //
        // final Inventory updatedInventoryEntity =
        // InventoryMapper.mapToInventory( updatedInventoryDto );
        //
        // inventoryRepository.save( updatedInventoryEntity );
        //
        // // Fetch the inventory from DB
        // final Inventory fetchedInventory = inventoryRepository.findById(
        // actualId )
        // .orElseThrow( () -> new AssertionError( "Inventory with ID " +
        // actualId + " was not found" ) );
        //
        // assertEquals( 4, fetchedInventory.getInventory().size() );
        // assertEquals( 20, fetchedInventory.getInventory().get( "coffee" ) );
        //
        // // // Update inventory values
        // // final Map<String, Integer> updatedIngredients = new HashMap<>(
        // // originalDto.getInventory() );
        // // updatedIngredients.put( "coffee", 13 );
        // // updatedIngredients.put( "milk", 14 );
        // // updatedIngredients.put( "sugar", 27 );
        // // updatedIngredients.put( "chocolate", 23 );
        //
        // //
        // // // Convert DTO back to entity
        // // final InventoryDto updatedDto = new InventoryDto(
        // originalDto.getId()
        // // );
        // // final Inventory updatedInventory = InventoryMapper.mapToInventory(
        // // updatedDto );
        // //
        // // // Save the updated inventory
        // // inventoryRepository.save( updatedInventory );
        // // testEntityManager.flush();
        // // testEntityManager.clear();
        // //
        // // // Fetch the inventory again to verify updates
        // // final Inventory verifiedInventory = inventoryRepository.findById(
        // // actualId )
        // // .orElseThrow( () -> new AssertionError( "Updated inventory not
        // found"
        // // ) );
        // //
        // // // Convert verified entity to DTO for final validation
        // // final InventoryDto verifiedDto =
        // InventoryMapper.mapToInventoryDto(
        // // verifiedInventory );
        //
        // // assertAll( "Updated Inventory contents", () -> assertEquals(
        // // actualId, verifiedDto.getId() ),
        // // () -> assertEquals( 13, verifiedDto.getInventory().get( "coffee" )
        // ),
        // // () -> assertEquals( 14, verifiedDto.getInventory().get( "milk" )
        // ),
        // // () -> assertEquals( 27, verifiedDto.getInventory().get( "sugar" )
        // ),
        // // () -> assertEquals( 23, verifiedDto.getInventory().get(
        // "chocolate" )
        // // ) );
    }
}
