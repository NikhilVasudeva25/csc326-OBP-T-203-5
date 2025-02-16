package edu.ncsu.csc326.coffee_maker.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import edu.ncsu.csc326.coffee_maker.repositories.IngredientRepository;
import edu.ncsu.csc326.coffee_maker.repositories.InventoryRepository;
import edu.ncsu.csc326.coffee_maker.services.InventoryService;

@SpringBootTest
@AutoConfigureMockMvc
public class IngredientControllerTest {

    /** Mock MVC for testing controller */
    @Autowired
    private MockMvc      mvc;

    @Autowired
    IngredientController ingredientController;

    @Autowired
    IngredientRepository ingredientRepository;

    @Autowired
    InventoryRepository  inventoryRepository;
    @Autowired
    InventoryService     inventoryService;

    @BeforeEach
    public void setUp () throws Exception {
        ingredientRepository.deleteAll();
        // inventoryRepository.deleteAll();

    }

    @Test
    @Transactional
    void testCreateIngredient () throws Exception {
        mvc.perform( get( "/api/inventory" ) ).andExpect( status().isOk() );
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        ResponseEntity<IngredientDto> response = ingredientController.createIngredient( ingredient1 );
        assertEquals( response.getStatusCode(), HttpStatus.OK );
        InventoryDto inventoryDto = inventoryService.getInventory();
        Map<String, Integer> map = inventoryDto.getInventory();
        assertTrue( map.containsKey( "Coffee" ) );

        response = ingredientController.createIngredient( ingredient1 );
        assertEquals( response.getStatusCode(), HttpStatus.BAD_REQUEST );
        IngredientDto ingredient2 = new IngredientDto( "Cream", -10 );
        response = ingredientController.createIngredient( ingredient2 );
        assertEquals( response.getStatusCode(), HttpStatus.BAD_REQUEST );

    }

    @Test
    @Transactional
    public void testGetIngredient () throws Exception {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        final Long id = 1L;
        ResponseEntity<IngredientDto> response = ingredientController.createIngredient( ingredient1 );
        assertEquals( response.getStatusCode(), HttpStatus.OK );
        assertEquals( 1, ingredientController.getIngredients().size() );
        assertEquals( response.getStatusCode(), HttpStatus.OK );

        /**
         * mvc.perform( get( "/api/ingredients/{id}", id ).contentType(
         * MediaType.APPLICATION_JSON ) .content( TestUtils.asJsonString(
         * ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) ) .andExpect(
         * status().isOk() ).andExpect( jsonPath( "$.amount" ).value( "5" ) );
         */

    }

    @Test
    @Transactional
    public void testDeleteIngredient () throws Exception {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        final Long id = 1L;

        mvc.perform( post( "/api/ingredients" ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.amount" ).value( "5" ) )

                .andExpect( jsonPath( "$.name" ).value( "Coffee" ) );

        /**
         * mvc.perform( delete( "/api/ingredients/{id}", id ).contentType(
         * MediaType.APPLICATION_JSON ) .content( TestUtils.asJsonString(
         * ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) ) .andExpect(
         * status().isOk() );
         */

    }

}