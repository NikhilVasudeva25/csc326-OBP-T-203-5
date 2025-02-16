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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import edu.ncsu.csc326.coffee_maker.services.IngredientService;
import edu.ncsu.csc326.coffee_maker.services.InventoryService;

@CrossOrigin ( "*" )
@RestController
@RequestMapping ( "/api/ingredients" )
public class IngredientController {

    /** Connection to ingredient service */
    @Autowired
    IngredientService ingredientService;

    @Autowired
    InventoryService  inventoryService;

    /**
     * REST API method to provide POST access to the Ingredient model.
     *
     * @param ingredientDto
     *            Valid ingredient to be saved.
     * @return ResponseEntity indicating success if the Ingredient could be
     *         saved to ingredients, or an error if it could not be
     */
    @PostMapping
    public ResponseEntity<IngredientDto> createIngredient ( @RequestBody final IngredientDto ingredientDto ) {
        if ( ingredientDto.getAmount() < 1 ) {
            return new ResponseEntity<>( ingredientDto, HttpStatus.BAD_REQUEST );
        }
        InventoryDto inventoryDto = inventoryService.getInventory();
        if ( inventoryDto.getInventory().containsKey( ingredientDto.getName() ) ) {
            return new ResponseEntity<>( ingredientDto, HttpStatus.BAD_REQUEST );
        }

        final IngredientDto savedIngredientDto = ingredientService.createIngredient( ingredientDto );
        return ResponseEntity.ok( savedIngredientDto );
    }

    /**
     * REST API method to provide GET access to a specific ingredient, as
     * indicated by the path variable provided (the name of the ingredient
     * desired)
     *
     * @param id
     *            ingredient name
     * @return response to the request
     */
    @GetMapping ( "{id}" )
    public ResponseEntity<IngredientDto> getIngredient ( @PathVariable ( "id" ) final Long id ) {
        final IngredientDto ingredientDto = ingredientService.getIngredientById( id );
        return ResponseEntity.ok( ingredientDto );
    }

    /**
     * REST API method to provide GET access to all ingredients in the system
     *
     * @return JSON representation of all ingredients
     */
    @GetMapping
    public List<IngredientDto> getIngredients () {
        return ingredientService.getAllIngredients();
    }

    /**
     * REST API method to allow deleting a Ingredient from the CoffeeMaker's
     * Recipe, by making a DELETE request to the API endpoint and indicating the
     * ingredient to delete (as a path variable)
     *
     * @param id
     *            The id of the ingredient to delete
     * @return Success if the ingredient could be deleted; an error if the
     *         ingredient does not exist
     */
    @DeleteMapping ( "{id}" )
    public ResponseEntity<String> deleteIngredient ( @PathVariable ( "id" ) final Long id ) {
        ingredientService.deleteIngredient( id );
        return ResponseEntity.ok( "Ingredient deleted successfully." );
    }

    /**
     * REST API method to allow deleting of all Ingredients from the
     * CoffeeMaker's Recipe, by making a DELETE request to the API endpoint and
     * indicating the ingredient to delete (as a path variable)
     *
     * @return Success if all ingredients could be deleted; an error if all
     *         ingredients could not be deleted
     */
    @DeleteMapping ( "/deleteAll" )
    public ResponseEntity<String> deleteAllIngredients () {
        ingredientService.deleteAllIngredients();
        return ResponseEntity.ok( "All ingredients have been deleted successfully." );
    }

}