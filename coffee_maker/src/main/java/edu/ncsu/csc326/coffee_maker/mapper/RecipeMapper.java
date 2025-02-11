package edu.ncsu.csc326.coffee_maker.mapper;

import edu.ncsu.csc326.coffee_maker.dto.RecipeDto;
import edu.ncsu.csc326.coffee_maker.entity.Recipe;

/**
 * Converts between RecipeDto and Recipe entity
 */
public class RecipeMapper {

    public static RecipeDto mapToRecipeDto ( final Recipe recipe ) {
        final RecipeDto r = new RecipeDto( recipe.getId(), recipe.getName(), recipe.getPrice() );
        // for ( int i = 0; i < recipe.getIngredients().size(); i++ ) {
        // r.addIngredient( recipe.getIngredients().get( i ) );
        // }
        r.setIngredients( recipe.getIngredients() );
        return r;
    }

    /**
     * Converts a RecipeDto object to a Recipe entity.
     *
     * @param recipeDto
     *            RecipeDto to convert
     * @return Recipe entity
     */
    public static Recipe mapToRecipe ( final RecipeDto recipeDto ) {
        final Recipe r = new Recipe( recipeDto.getId(), recipeDto.getName(), recipeDto.getPrice() );
        // for ( int i = 0; i < recipeDto.getIngredients().size(); i++ ) {
        // r.addIngredient( recipeDto.getIngredients().get( i ) );
        // }
        r.setIngredients( recipeDto.getIngredients() );
        return r;
    }

}
