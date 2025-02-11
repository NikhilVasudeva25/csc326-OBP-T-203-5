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

import com.fasterxml.jackson.databind.ObjectMapper;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.RecipeDto;
import edu.ncsu.csc326.coffee_maker.entity.Ingredient;
import edu.ncsu.csc326.coffee_maker.repositories.RecipeRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class RecipeControllerTest {

    /** Mock MVC for testing controller */
    @Autowired
    private MockMvc            mvc;

    /** Reference to recipe repository */
    @Autowired
    private RecipeRepository   recipeRepository;

    private final ObjectMapper mapper = new ObjectMapper();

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
        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200 );
        final Ingredient ing = new Ingredient();
        ing.setName( "Tea" );
        ing.setAmount( 2 );
        recipeDto.addIngredient( ing );
        mvc.perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) );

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

        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200 );
        final Ingredient ing = new Ingredient();
        ing.setName( "Tea" );
        ing.setAmount( 2 );
        recipeDto.addIngredient( ing );
        final ResultActions result = mvc
                .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                        .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) );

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
        final RecipeDto recipeDto = new RecipeDto( 0L, "Mocha", 200 );
        final Ingredient ing = new Ingredient();
        ing.setName( "Tea" );
        ing.setAmount( 2 );
        recipeDto.addIngredient( ing );
        final ResultActions result = mvc
                .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON )
                        .content( TestUtils.asJsonString( recipeDto ) ).accept( MediaType.APPLICATION_JSON ) )
                .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value( "Mocha" ) )
                .andExpect( jsonPath( "$.price" ).value( "200" ) );

        final String resultStr = result.andReturn().getResponse().getContentAsString();
        final String name = resultStr.substring( ( resultStr.indexOf( "name" ) + 7 ), resultStr.indexOf( "\"," ) );
        final String recipe = mvc.perform( get( "/api/recipes/" + name ) ).andDo( print() ).andExpect( status().isOk() )
                .andReturn().getResponse().getContentAsString();
        assertTrue( recipe.contains( "Mocha" ) );
    }

    // @Test
    // @Transactional
    // public void testAddIngredient () throws Exception {
    // final RecipeDto recipeDto = new RecipeDto( 0L, "Latte", 300 );
    // final Ingredient ing = new Ingredient();
    // ing.setName( "Tea" );
    // ing.setAmount( 2 );
    // recipeDto.addIngredient( ing );
    //
    // final ResultActions createResult = mvc
    // .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON
    // )
    // .content( TestUtils.asJsonString( recipeDto ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk() ).andExpect( jsonPath( "$.name" ).value(
    // "Latte" ) );
    // final String createResp =
    // createResult.andReturn().getResponse().getContentAsString();
    // final JsonNode root = mapper.readTree( createResp );
    // final long recipeId = root.get( "id" ).asLong();
    // final IngredientDto ingredientDto = new IngredientDto();
    // ingredientDto.setName( "Coffee" );
    // ingredientDto.setAmount( 2 );
    // final ResultActions addResult = mvc
    // .perform( post( "/api/recipes/" + recipeId + "/ingredients"
    // ).contentType( MediaType.APPLICATION_JSON )
    // .content( TestUtils.asJsonString( ingredientDto ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk() ).andExpect( jsonPath( "$.id" ).value(
    // recipeId ) )
    // .andExpect( jsonPath( "$.ingredients[1].ingredientType" ).value( "COFFEE"
    // ) )
    // .andExpect( jsonPath( "$.ingredients[1].amount" ).value( 2 ) );
    // final String addResp =
    // addResult.andReturn().getResponse().getContentAsString();
    // assertTrue( addResp.contains( "COFFEE" ) );
    // }

    // @Test
    // @Transactional
    // public void testRemoveIngredient () throws Exception {
    // final RecipeDto recipeDto = new RecipeDto( 0L, "Latte", 300 );
    // final Ingredient ing = new Ingredient();
    // ing.setName( "Tea" );
    // ing.setAmount( 2 );
    // recipeDto.addIngredient( ing );
    // final String createStr = mvc
    // .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON
    // )
    // .content( TestUtils.asJsonString( recipeDto ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk()
    // ).andReturn().getResponse().getContentAsString();
    // final JsonNode root = mapper.readTree( createStr );
    // final long recipeId = root.get( "id" ).asLong();
    // final IngredientDto ingredientDto = new IngredientDto();
    // ingredientDto.setName( "Coffee" );
    // ingredientDto.setAmount( 2 );
    // final String addResp = mvc
    // .perform( post( "/api/recipes/" + recipeId + "/ingredient/" +
    // ing.getName() )
    // .contentType( MediaType.APPLICATION_JSON ).content(
    // TestUtils.asJsonString( ingredientDto ) )
    // .accept( MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk()
    // ).andReturn().getResponse().getContentAsString();
    // final JsonNode addRoot = mapper.readTree( addResp );
    // final long ingredientId = addRoot.get( "ingredients" ).get( 0 ).get( "id"
    // ).asLong();
    // final String removeResp = mvc.perform( delete( "/api/recipes/" + recipeId
    // + "/ingredients/" + ingredientId ) )
    // .andExpect( status().isOk()
    // ).andReturn().getResponse().getContentAsString();
    // final JsonNode removeRoot = mapper.readTree( removeResp );
    // assertTrue( removeRoot.get( "ingredients" ).size() == 1 );
    // }

    // @Test
    // @Transactional
    // public void testEditIngredient () throws Exception {
    // final RecipeDto recipeDto = new RecipeDto( 0L, "Latte", 300 );
    // final Ingredient ing = new Ingredient();
    // ing.setName( "Tea" );
    // ing.setAmount( 2 );
    // recipeDto.addIngredient( ing );
    // final String createStr = mvc
    // .perform( post( "/api/recipes" ).contentType( MediaType.APPLICATION_JSON
    // )
    // .content( TestUtils.asJsonString( recipeDto ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk()
    // ).andReturn().getResponse().getContentAsString();
    // final JsonNode root = mapper.readTree( createStr );
    // final long recipeId = root.get( "id" ).asLong();
    // final IngredientDto ingredientDto = new IngredientDto();
    // ingredientDto.setName( "Coffee" );
    // ingredientDto.setAmount( 2 );
    // final String addResp = mvc
    // .perform( post( "/api/recipes/" + recipeId + "/ingredients"
    // ).contentType( MediaType.APPLICATION_JSON )
    // .content( TestUtils.asJsonString( ingredientDto ) ).accept(
    // MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk()
    // ).andReturn().getResponse().getContentAsString();
    // final JsonNode addRoot = mapper.readTree( addResp );
    // final long ingredientId = addRoot.get( "ingredients" ).get( 0 ).get( "id"
    // ).asLong();
    // final IngredientDto updatedIng = new IngredientDto();
    // updatedIng.setName( "Sugar" );
    // updatedIng.setAmount( 5 );
    // final String editResp = mvc
    // .perform( put( "/api/recipes/" + recipeId + "/ingredients/" +
    // ingredientId )
    // .contentType( MediaType.APPLICATION_JSON ).content(
    // TestUtils.asJsonString( updatedIng ) )
    // .accept( MediaType.APPLICATION_JSON ) )
    // .andExpect( status().isOk() )
    // .andExpect( jsonPath( "$.ingredients[0].ingredientType" ).value( "SUGAR"
    // ) )
    // .andExpect( jsonPath( "$.ingredients[0].amount" ).value( 5 )
    // ).andReturn().getResponse()
    // .getContentAsString();
    // final JsonNode editRoot = mapper.readTree( editResp );
    // assertTrue( editRoot.get( "ingredients" ).get( 0 ).get( "ingredientType"
    // ).asText().equals( "SUGAR" ) );
    // assertTrue( editRoot.get( "ingredients" ).get( 0 ).get( "amount"
    // ).asInt() == 5 );
    // }

}
