/**
 *
 */
package edu.ncsu.csc326.coffee_maker.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

/**
 *
 */
@SpringBootTest
@AutoConfigureMockMvc
public class InventoryControllerTest {

    /** Mock MVC for testing controller */
    @Autowired
    private MockMvc       mvc;

    /** Reference to EntityManager */
    @Autowired
    private EntityManager entityManager;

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
     * Tests the GET /api/inventory endpoint.
     *
     * @throws Exception
     *             if issue when running the test.
     */
    @Test
    @Transactional
    public void testGetInventory () throws Exception {
        final Map<String, Integer> initialIngredients = new HashMap<>();
        initialIngredients.put( "coffee", 0 );
        initialIngredients.put( "milk", 0 );
        initialIngredients.put( "sugar", 0 );
        initialIngredients.put( "chocolate", 0 );

        final InventoryDto expectedInventory = new InventoryDto( null, initialIngredients );

        mvc.perform( get( "/api/inventory" ) ).andExpect( status().isOk() )
                .andExpect( content().json( TestUtils.asJsonString( expectedInventory ) ) );
    }

    /**
     * Tests the PUT /api/inventory endpoint.
     *
     * @throws Exception
     *             if issue when running the test.
     */
    // @Test
    // @Transactional
    // public void testUpdateInventory () throws Exception {
    // final InventoryDto expectedInventory = new InventoryDto( 1L, 0, 0, 0, 0
    // );
    //
    // mvc.perform( get( "/api/inventory" ) )
    // .andExpect( content().string( TestUtils.asJsonString( expectedInventory )
    // ) )
    // .andExpect( status().isOk() );
    //
    // final InventoryDto updatedInventory = new InventoryDto( 1L, 5, 10, 15, 20
    // );
    //
    // mvc.perform( put( "/api/inventory" ).contentType(
    // MediaType.APPLICATION_JSON )
    // .content( TestUtils.asJsonString( updatedInventory ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk() ).andExpect( jsonPath( "$.coffee" ).value(
    // "5" ) )
    // .andExpect( jsonPath( "$.milk" ).value( "10" ) ).andExpect( jsonPath(
    // "$.sugar" ).value( "15" ) )
    // .andExpect( jsonPath( "$.chocolate" ).value( "20" ) );
    //
    // }

}
