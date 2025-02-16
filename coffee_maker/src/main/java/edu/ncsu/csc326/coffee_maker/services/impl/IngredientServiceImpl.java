package edu.ncsu.csc326.coffee_maker.services.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ncsu.csc326.coffee_maker.dto.IngredientDto;
import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import edu.ncsu.csc326.coffee_maker.entity.Ingredient;
import edu.ncsu.csc326.coffee_maker.entity.Inventory;
import edu.ncsu.csc326.coffee_maker.exception.ResourceNotFoundException;
import edu.ncsu.csc326.coffee_maker.mapper.IngredientMapper;
import edu.ncsu.csc326.coffee_maker.mapper.InventoryMapper;
import edu.ncsu.csc326.coffee_maker.repositories.IngredientRepository;
import edu.ncsu.csc326.coffee_maker.repositories.InventoryRepository;
import edu.ncsu.csc326.coffee_maker.services.IngredientService;
import edu.ncsu.csc326.coffee_maker.services.InventoryService;

/**
 * Implementation of the IngredientService interface.
 */
@Service
public class IngredientServiceImpl implements IngredientService {

    /** Connection to the repository to work with the DAO + database */
    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    InventoryService             inventoryService;

    @Autowired
    InventoryRepository          inventoryRepository;

    /**
     * Creates the ingredient
     *
     * @param ingredientDto
     *            IngredientDto to create
     * @return updated Ingredient after creation
     */
    @Override
    public IngredientDto createIngredient ( final IngredientDto ingredientDto ) {
        final Ingredient ingredient = IngredientMapper.mapToIngredient( ingredientDto );
        final Ingredient savedIngredient = ingredientRepository.save( ingredient );
        InventoryDto inventory = inventoryService.getInventory();
        Map<String, Integer> map = inventory.getInventory();
        map.put( ingredient.getName(), ingredient.getAmount() );
        Inventory inventoryReal = InventoryMapper.mapToInventory( inventory );
        inventoryRepository.save( inventoryReal );

        return IngredientMapper.mapToIngredientDto( savedIngredient );
    }

    /**
     * Returns ingredient with matching id
     *
     * @param ingredientId
     *            IngredientId to get Ingredient
     * @return Ingredient
     */
    @Override
    public IngredientDto getIngredientById ( final Long ingredientId ) {
        final Ingredient ingredient = ingredientRepository.findById( ingredientId ).orElseThrow(
                () -> new ResourceNotFoundException( "Ingredient does not exitst with id" + ingredientId ) );
        return IngredientMapper.mapToIngredientDto( ingredient );
    }

    /**
     * Returns a list of all ingredients in a Recipe
     *
     * @return List of all ingredients
     */
    @Override
    public List<IngredientDto> getAllIngredients () {
        final List<Ingredient> ingredients = ingredientRepository.findAll();
        return ingredients.stream().map( ( ingredient ) -> IngredientMapper.mapToIngredientDto( ingredient ) )
                .collect( Collectors.toList() );
    }

    /**
     * Deletes an ingredient with the given id
     *
     * @param ingredientId
     *            ingredient's id
     */
    @Override
    public void deleteIngredient ( final Long ingredientId ) {
        final Ingredient ingredient = ingredientRepository.findById( ingredientId ).orElseThrow(
                () -> new ResourceNotFoundException( "Ingredient does not exitst with id" + ingredientId ) );
        ingredientRepository.delete( ingredient );
    }

    /**
     * Deletes all ingredients
     */
    @Override
    public void deleteAllIngredients () {
        ingredientRepository.deleteAll();
    }
}