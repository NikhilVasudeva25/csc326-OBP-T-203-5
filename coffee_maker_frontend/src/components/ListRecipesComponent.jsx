import React, { useEffect, useState } from 'react';
import { listRecipes, deleteRecipe } from '../services/RecipesService';
import { useNavigate } from 'react-router-dom';

const ListRecipesComponent = () => {
  const [recipes, setRecipes] = useState([]);
  const [allIngredients, setAllIngredients] = useState([]); // holds all unique ingredient names
  const navigate = useNavigate();

  useEffect(() => {
    getAllRecipes();
  }, []);

  /** Fetch recipes, then gather all unique ingredient names */
  function getAllRecipes() {
    listRecipes()
      .then((response) => {
        const recipeData = response.data; // array of RecipeDto
        setRecipes(recipeData);

        // Gather distinct ingredient names across all recipes
        const names = getAllIngredientNames(recipeData);
        setAllIngredients(names);
      })
      .catch((error) => {
        console.error(error);
      });
  }

  /** Navigates to /add-recipe */
  function addNewRecipe() {
    navigate('/add-recipe');
  }

  /** Calls DELETE /api/recipes/{id}, then refetches */
  function removeRecipe(id) {
    deleteRecipe(id)
      .then(() => {
        getAllRecipes();
      })
      .catch((error) => {
        console.error(error);
      });
  }

  /** Returns an array of all unique ingredient names from all recipes */
  function getAllIngredientNames(recipeArray) {
    const ingredientSet = new Set();
    recipeArray.forEach((recipe) => {
      recipe.ingredients.forEach((ing) => {
        ingredientSet.add(ing.name);
      });
    });
    return Array.from(ingredientSet); // convert Set -> Array
  }

  /** Helper to return the amount of a given ingredient or 0 if missing */
  function getIngredientAmount(ingredients, name) {
    const found = ingredients.find(
      (ing) => ing.name.toLowerCase() === name.toLowerCase()
    );
    return found ? found.amount : 0;
  }

  return (
    <div className="recipe-container">
      <div className="list-recipe-container">
        <table className="recipe-table">
          <thead>
            <tr>
              <th>Recipe Name</th>
              <th>Recipe Price</th>
              {/* One column per unique ingredient name */}
              {allIngredients.map((ingName) => (
                <th key={ingName}>Amount {ingName}</th>
              ))}
              {/* New "Actions" column */}
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {recipes.map((recipe) => (
              <tr key={recipe.id}>
                <td>{recipe.name}</td>
                <td>{recipe.price}</td>
                {/* Show each ingredient's amount or 0 */}
                {allIngredients.map((ingName) => (
                  <td key={ingName}>
                    {getIngredientAmount(recipe.ingredients, ingName)}
                  </td>
                ))}
                <td>
                  {/* Red Delete Button */}
                  <button
                    style={{
                      backgroundColor: 'red',
                      color: 'white',
                      border: 'none',
                      padding: '6px 12px',
                      cursor: 'pointer',
                      borderRadius: '4px',
                      marginRight: '6px'
                    }}
                    onClick={() => removeRecipe(recipe.id)}
                  >
                    Delete
                  </button>
                  {/* Edit Button (does nothing for now) */}
                  <button
                    style={{
                      backgroundColor: '#ccc',
                      color: '#000',
                      border: 'none',
                      padding: '6px 12px',
                      cursor: 'pointer',
                      borderRadius: '4px'
                    }}
                    onClick={() => {
                      // TODO: Implement your "Edit" flow later
                    }}
                  >
                    Edit
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

        {/* 
          We keep only the "Add Recipe" button below, 
          removing the big "Edit Recipe" and "Delete Recipe" 
        */}
        <div className="recipe-actions">
          <button className="recipe-action-button" onClick={addNewRecipe}>
            Add Recipe
          </button>
        </div>
      </div>

      <div className="recipe-options-container">
        <div className="recipe-option">
          <h2>Inventory</h2>
          <a
            className="recipe-options-button recipe-big-button"
            href="http://localhost:3000/make-recipe"
          >
            Order Beverage
          </a>
        </div>
        <div className="recipe-option">
          <h2>Inventory</h2>
          <a
            className="recipe-options-button recipe-big-button"
            href="http://localhost:3000/inventory"
          >
            Update Inventory
          </a>
        </div>
        <div className="recipe-option">
          <h2>Ingredient</h2>
          <a className="recipe-options-button" href="http://localhost:3000/add-ingredient">
            Add Ingredient
          </a>
          <a className="recipe-options-button" href="#">
            Remove Ingredient
          </a>
        </div>
      </div>
    </div>
  );
};

export default ListRecipesComponent;
