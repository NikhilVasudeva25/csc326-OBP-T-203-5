package edu.ncsu.csc326.coffee_maker.controllers;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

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

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import edu.ncsu.csc326.coffee_maker.TestUtils;
import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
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

    @Test
    @Transactional
    public void testAddIngredient() throws Exception {
        RecipeDto recipeDto = new RecipeDto(0L, "Latte", 300);
        Ingredient ing = new Ingredient();
        ing.setName("Tea");
        ing.setAmount(2);
        recipeDto.addIngredient(ing);
        ResultActions createResult = mvc
            .perform(post("/api/recipes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(recipeDto))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Latte"))
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"))
            .andExpect(jsonPath("$.ingredients[0].amount").value(2));
        String createResp = createResult.andReturn().getResponse().getContentAsString();
        JsonNode createJson = mapper.readTree(createResp);
        long recipeId = createJson.get("id").asLong();
        IngredientDto newIng = new IngredientDto();
        newIng.setName("Coffee");
        newIng.setAmount(2);
        ResultActions addResult = mvc
            .perform(post("/api/recipes/" + recipeId + "/ingredients")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(newIng))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(recipeId))
            .andExpect(jsonPath("$.ingredients[1].name").value("Coffee"))
            .andExpect(jsonPath("$.ingredients[1].amount").value(2));
        String addResp = addResult.andReturn().getResponse().getContentAsString();
        assertTrue(addResp.contains("\"Coffee\""));
    }

    @Test
    @Transactional
    public void testRemoveIngredient() throws Exception {
        RecipeDto recipeDto = new RecipeDto(0L, "Latte", 300);
        Ingredient ing1 = new Ingredient();
        ing1.setName("Tea");
        ing1.setAmount(2);
        recipeDto.addIngredient(ing1);
        Ingredient ing2 = new Ingredient();
        ing2.setName("Coffee");
        ing2.setAmount(3);
        recipeDto.addIngredient(ing2);
        ResultActions createResult = mvc
            .perform(post("/api/recipes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(recipeDto))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Latte"))
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"))
            .andExpect(jsonPath("$.ingredients[1].name").value("Coffee"));
        String createResp = createResult.andReturn().getResponse().getContentAsString();
        JsonNode createJson = mapper.readTree(createResp);
        long recipeId = createJson.get("id").asLong();
        ResultActions deleteResult = mvc
            .perform(delete("/api/recipes/" + recipeId + "/ingredients/Coffee"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.ingredients").isArray())
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"));
        String deleteResp = deleteResult.andReturn().getResponse().getContentAsString();
        assertFalse(deleteResp.contains("\"Coffee\""));
    }

    @Test
    @Transactional
    public void testEditIngredient() throws Exception {
        RecipeDto recipeDto = new RecipeDto(0L, "Latte", 300);
        Ingredient ing = new Ingredient();
        ing.setName("Tea");
        ing.setAmount(2);
        recipeDto.addIngredient(ing);
        ResultActions createResult = mvc
            .perform(post("/api/recipes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(recipeDto))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Latte"))
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"))
            .andExpect(jsonPath("$.ingredients[0].amount").value(2));
        String createResp = createResult.andReturn().getResponse().getContentAsString();
        JsonNode createJson = mapper.readTree(createResp);
        long recipeId = createJson.get("id").asLong();
        IngredientDto updatedIng = new IngredientDto();
        updatedIng.setName("Tea");
        updatedIng.setAmount(10);
        ResultActions editResult = mvc
            .perform(put("/api/recipes/" + recipeId + "/ingredients/Tea")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(updatedIng))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"))
            .andExpect(jsonPath("$.ingredients[0].amount").value(10));
        String editResp = editResult.andReturn().getResponse().getContentAsString();
        assertTrue(editResp.contains("\"Tea\""));
        assertTrue(editResp.contains("\"amount\":10"));
    }
    
    @Test
    @Transactional
    public void testUpdateRecipe() throws Exception {
        RecipeDto originalRecipe = new RecipeDto(0L, "Mocha", 200);
        Ingredient ingredient = new Ingredient();
        ingredient.setName("Tea");
        ingredient.setAmount(2);
        originalRecipe.addIngredient(ingredient);
        ResultActions createResult = mvc.perform(
                post("/api/recipes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(originalRecipe))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Mocha"))
            .andExpect(jsonPath("$.price").value(200))
            .andExpect(jsonPath("$.ingredients[0].name").value("Tea"))
            .andExpect(jsonPath("$.ingredients[0].amount").value(2));
        String createResponse = createResult.andReturn().getResponse().getContentAsString();
        JsonNode createJson = mapper.readTree(createResponse);
        long recipeId = createJson.get("id").asLong();
        RecipeDto updatedRecipe = new RecipeDto();
        updatedRecipe.setName("Espresso");
        updatedRecipe.setPrice(300);
        Ingredient updatedIngredient = new Ingredient();
        updatedIngredient.setName("Coffee");
        updatedIngredient.setAmount(5);
        updatedRecipe.addIngredient(updatedIngredient);
        ResultActions updateResult = mvc.perform(
                put("/api/recipes/" + recipeId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtils.asJsonString(updatedRecipe))
                    .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Espresso"))
            .andExpect(jsonPath("$.price").value(300))
            .andExpect(jsonPath("$.ingredients[0].name").value("Coffee"))
            .andExpect(jsonPath("$.ingredients[0].amount").value(5));
        String updateResponse = updateResult.andReturn().getResponse().getContentAsString();
        assertTrue(updateResponse.contains("Espresso"));
        assertTrue(updateResponse.contains("\"amount\":5"));
    }
}