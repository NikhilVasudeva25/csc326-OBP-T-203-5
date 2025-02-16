package edu.ncsu.csc326.coffee_maker.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.dto.RecipeDto;
import edu.ncsu.csc326.coffee_maker.exception.ResourceNotFoundException;
import edu.ncsu.csc326.coffee_maker.repositories.RecipeRepository;
import edu.ncsu.csc326.coffee_maker.services.RecipeService;

/**
 * Controller for Recipes.
 */
@CrossOrigin ( "*" )
@RestController
@RequestMapping ( "/api/recipes" )
public class RecipeController {

    /** Connection to RecipeService */
    @Autowired
    private RecipeService recipeService;
    @Autowired
    private RecipeRepository recipeRepository;

    /**
     * REST API method to provide GET access to all recipes in the system
     *
     * @return JSON representation of all recipes
     */
    @GetMapping
    public List<RecipeDto> getRecipes () {
        return recipeService.getAllRecipes();
    }

    /**
     * REST API method to provide GET access to a specific recipe, as indicated
     * by the path variable provided (the name of the recipe desired)
     *
     * @param name
     *            recipe name
     * @return response to the request
     */
    @GetMapping ( "{name}" )
    public ResponseEntity<RecipeDto> getRecipe ( @PathVariable ( "name" ) final String name ) {
        final RecipeDto recipeDto = recipeService.getRecipeByName( name );
        return ResponseEntity.ok( recipeDto );
    }

    /**
     * REST API method to provide POST access to the Recipe model.
     *
     * @param recipeDto
     *            The valid Recipe to be saved.
     * @return ResponseEntity indicating success if the Recipe could be saved to
     *         the inventory, or an error if it could not be
     */
    @PostMapping
    public ResponseEntity<RecipeDto> createRecipe ( @RequestBody final RecipeDto recipeDto ) {
    	if(recipeRepository.findAll().size() >= 3) return new ResponseEntity<>( recipeDto, HttpStatus.BAD_REQUEST );
        if ( recipeService.isDuplicateName( recipeDto.getName() ) ) {
            return new ResponseEntity<>( recipeDto, HttpStatus.CONFLICT );
        }
        if ( recipeDto.getIngredients().isEmpty() ) {
            return new ResponseEntity<>( recipeDto, HttpStatus.BAD_REQUEST );
        }
        if ( recipeDto.getIngredients().stream().anyMatch( i -> i.getAmount() <= 0 ) ) {
            return new ResponseEntity<>( recipeDto, HttpStatus.BAD_REQUEST );
        }
        if ( recipeDto.getPrice() <= 0 ) {
            return new ResponseEntity<>( recipeDto, HttpStatus.BAD_REQUEST );
        }
        if ( recipeService.getAllRecipes().size() < 3 ) {
            final RecipeDto savedRecipeDto = recipeService.createRecipe( recipeDto );
            return ResponseEntity.ok( savedRecipeDto );
        }
        else {
            return new ResponseEntity<>( recipeDto, HttpStatus.INSUFFICIENT_STORAGE );
        }
    }

    /**
     * REST API method to allow deleting a Recipe from the CoffeeMaker's
     * Inventory, by making a DELETE request to the API endpoint and indicating
     * the recipe to delete (as a path variable)
     *
     * @param name
     *            The name of the Recipe to delete
     * @return Success if the recipe could be deleted; an error if the recipe
     *         does not exist
     */
    @DeleteMapping ( "{id}" )
    public ResponseEntity<String> deleteRecipe ( @PathVariable ( "id" ) final Long recipeId ) {
        recipeService.deleteRecipe( recipeId );
        return ResponseEntity.ok( "Recipe deleted successfully." );
    }

    /**
     * REST API method to allow adding ingredient to Recipe by making Post
     * request
     *
     * @param recipeId
     * @param ingredientDto
     * @return Http Status
     */
    @PostMapping ( "/{recipeId}/ingredients")
    public ResponseEntity<RecipeDto> addIngredientRecipe ( @PathVariable ( "recipeId" ) final Long recipeId,
            @RequestBody final IngredientDto ingredientDto ) {
        final RecipeDto recipe = recipeService.addIngredient( recipeId, ingredientDto );
        return ResponseEntity.ok( recipe );
    }

    /**
     * REST API method to remove an ingredient from a RECIPE using a Delete
     * request
     *
     * @param recipeId
     * @param ingredientid
     * @return Http Status
     */
    @DeleteMapping ( "{recipeId}/ingredients/{ingredientName}" )
    public ResponseEntity<RecipeDto> removeIngredientRecipe ( @PathVariable ( "recipeId" ) final Long recipeId,
            @PathVariable ( "ingredientName" ) final String name ) {
        final RecipeDto recipe = recipeService.removeIngredient( recipeId, name );
        return ResponseEntity.ok( recipe );
    }

    /**
     * REST API method to edit an ingredient from a Recipe using a Put Request
     *
     * @param recipeId
     * @param ingredientId
     * @param ingredientDto
     * @return HTTP status
     */
    @PutMapping ( "/{recipeId}/ingredients/{ingredientName}" )
    public ResponseEntity<RecipeDto> editIngredientInRecipe ( @PathVariable ( "recipeId" ) final Long recipeId,
            @PathVariable ( "ingredientName" ) final String name, @RequestBody final IngredientDto ingredientDto ) {
    	try {
    		final RecipeDto updatedRecipe = recipeService.editIngredient( recipeId, ingredientDto );
            return ResponseEntity.ok( updatedRecipe );
    	}
        catch(IllegalArgumentException e) {
        	return ResponseEntity.badRequest().body(null);
        }
    }
    
    /**
     * Method for UC4
     * @param recipeId
     * @param recipeDto
     * @return HttpStatus
     */
    @PutMapping("{recipeId}")
    public ResponseEntity<RecipeDto> updateRecipe( @PathVariable("recipeId") final Long recipeId, @RequestBody final RecipeDto recipeDto) {
        if (recipeDto.getIngredients() == null || recipeDto.getIngredients().isEmpty()) {
            return new ResponseEntity<>(recipeDto, HttpStatus.BAD_REQUEST);
        }
        if (recipeDto.getIngredients().stream().anyMatch(i -> i.getAmount() <= 0)) {
            return new ResponseEntity<>(recipeDto, HttpStatus.BAD_REQUEST);
        }
        if (recipeDto.getPrice() == null || recipeDto.getPrice() <= 0) {
            return new ResponseEntity<>(recipeDto, HttpStatus.BAD_REQUEST);
        }

        final RecipeDto updatedRecipe = recipeService.updateRecipe(recipeId, recipeDto);
        return ResponseEntity.ok(updatedRecipe);
    }
    
    
}