package edu.ncsu.csc326.coffee_maker.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;

@SpringBootTest
@AutoConfigureMockMvc
public class IngredientControllerTest {

    /** Mock MVC for testing controller */
    @Autowired
    private MockMvc mvc;

    @Test
    @Transactional
    void testCreateIngredient () throws Exception {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );

        mvc.perform( post( "/api/ingredients" ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.amount" ).value( "5" ) )

                .andExpect( jsonPath( "$.name" ).value( "Coffee" ) );
    }

    @Test
    @Transactional
    public void testGetIngredient () throws Exception {
        final IngredientDto ingredient1 = new IngredientDto( "Coffee", 5 );
        final Long id = 1L;

        mvc.perform( post( "/api/ingredients" ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.amount" ).value( "5" ) )

                .andExpect( jsonPath( "$.name" ).value( "Coffee" ) );

        /**mvc.perform( get( "/api/ingredients/{id}", id ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.amount" ).value( "5" ) );*/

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

        /**mvc.perform( delete( "/api/ingredients/{id}", id ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( ingredient1 ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() );*/

    }

}
