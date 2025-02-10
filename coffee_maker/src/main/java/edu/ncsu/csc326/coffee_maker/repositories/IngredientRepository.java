package edu.ncsu.csc326.coffee_maker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ncsu.csc326.coffee_maker.entity.Ingredient;

/**
 * IngredientRepository for working with the DB through the JpaRepository.
 */
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

}
