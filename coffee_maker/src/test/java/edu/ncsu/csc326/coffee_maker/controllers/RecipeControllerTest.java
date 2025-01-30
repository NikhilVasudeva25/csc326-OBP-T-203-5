package edu.ncsu.csc326.coffee_maker.controllers;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.RecipeDto;
import edu.ncsu.csc326.coffee_maker.repositories.RecipeRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class RecipeControllerTest {

    /** Mock MVC for testing controller */
    @Autowired
    private MockMvc          mvc;

    /** Reference to recipe repository */
    @Autowired
    private RecipeRepository recipeRepository;

    /**
     * Sets up the test case.
     *
     * @throws java.lang.Exception
     *             if error
     */
    @BeforeEach
    public void setUp () throws Exception {
        recipeRepository.deleteAll();
    }

    @Test
    @Transactional
    public void testGetRecipes () throws Exception {
        final String recipe = mvc.perform( get( "/api/recipes" ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertFalse( recipe.contains( "Mocha" ) );

    }

    @Test
    @Transactional
    public void testCreateRecipe () throws Exception {
        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200, 2, 1, 1, 3 );

        mvc.perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) ).andExpect( jsonPath( "$.coffee" ).value( "2" ) )
                .andExpect( jsonPath( "$.milk" ).value( "1" ) ).andExpect( jsonPath( "$.sugar" ).value( "1" ) )
                .andExpect( jsonPath( "$.chocolate" ).value( "3" ) );

        final String recipe = mvc.perform( get( "/api/recipes" ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertTrue( recipe.contains( "Mocha" ) );
    }

    @Test
    @Transactional
    public void testDeleteRecipe () throws Exception {
        final String recipe = mvc.perform( get( "/api/recipes" ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertFalse( recipe.contains( "Mocha" ) );

        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200, 2, 1, 1, 3 );

        final ResultActions result = mvc
                .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                        .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) ).andExpect( jsonPath( "$.coffee" ).value( "2" ) )
                .andExpect( jsonPath( "$.milk" ).value( "1" ) ).andExpect( jsonPath( "$.sugar" ).value( "1" ) )
                .andExpect( jsonPath( "$.chocolate" ).value( "3" ) );

        final String resultStr = result.andReturn().getResponse().getContentAsString();
        final String id = resultStr.substring( ( resultStr.indexOf( ":" ) + 1 ), resultStr.indexOf( "," ) );

        final String recipe2 = mvc.perform( get( "/api/recipes" ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertTrue( recipe2.contains( "Mocha" ) );

        mvc.perform( delete( "/api/recipes/" + id ) ).andExpect( status().isOk() );
        final String recipe3 = mvc.perform( get( "/api/recipes" ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertFalse( recipe3.contains( "Mocha" ) );
    }

    @Test
    @Transactional
    public void testGetRecipe () throws Exception {
        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200, 2, 1, 1, 3 );

        final ResultActions result = mvc
                .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                        .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) ).andExpect( jsonPath( "$.coffee" ).value( "2" ) )
                .andExpect( jsonPath( "$.milk" ).value( "1" ) ).andExpect( jsonPath( "$.sugar" ).value( "1" ) )
                .andExpect( jsonPath( "$.chocolate" ).value( "3" ) );

        final String resultStr = result.andReturn().getResponse().getContentAsString();
        final String name = resultStr.substring( ( resultStr.indexOf( "name" ) + 7 ), resultStr.indexOf( "\"," ) );
        final String recipe = mvc.perform( get( "/api/recipes/" + name ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertTrue( recipe.contains( "Mocha" ) );
    }

}
