import React, { useEffect, useState } from 'react';
import { listRecipes, deleteRecipe } from '../services/RecipesService';
import { useNavigate } from 'react-router-dom';

const ListRecipesComponent = () => {
  const [recipes, setRecipes] = useState([]);
  const [allIngredients, setAllIngredients] = useState([]); 
  const navigate = useNavigate();

  useEffect(() => {
    getAllRecipes();
  }, []);

  // Fetches all recipes and extracts unique ingredient names. 
  function getAllRecipes() {
    listRecipes()
      .then((response) => {
        const recipeData = response.data; 
        setRecipes(recipeData);

		// Gather distinct ingredient names across all recipes. 
        const names = getAllIngredientNames(recipeData);
        setAllIngredients(names);
      })
      .catch((error) => {
        console.error(error);
      });
  }

  // Navigates to the "Add Recipe" page.
  function addNewRecipe() {
    navigate('/add-recipe');
  }

  // Delets a recipe by its id and refreshes the list. 
  function removeRecipe(id) {
    deleteRecipe(id)
      .then(() => {
        getAllRecipes();
      })
      .catch((error) => {
        console.error(error);
      });
  }

  // Gets all unique ingredient names from an array of recipes. 
  function getAllIngredientNames(recipeArray) {
    const ingredientSet = new Set();
    recipeArray.forEach((recipe) => {
      recipe.ingredients.forEach((ing) => {
        ingredientSet.add(ing.name);
      });
    });
    return Array.from(ingredientSet); 
  }

  // Returns the amount of a given ingredient for a recipe, or 0 if not found. 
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
              {allIngredients.map((ingName) => (
                <th key={ingName}>Amount {ingName}</th>
              ))}
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {recipes.map((recipe) => (
              <tr key={recipe.id}>
                <td>{recipe.name}</td>
                <td>{recipe.price}</td>
                {allIngredients.map((ingName) => (
                  <td key={ingName}>
                    {getIngredientAmount(recipe.ingredients, ingName)}
                  </td>
                ))}
                <td>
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
						navigate(`/edit-recipe/${recipe.name}`)
                    }}
                  >
                    Edit
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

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