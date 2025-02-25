/** 
 * GENERATIVE AI WAS USED: 
 * PROMPT:
 * *INSERT CURRENT ListRecipesComponent.jsx
 * Insert Current RecipeController.java and RecipeServiceImpl.java
 * Right now my Edit Button does nothing and does not lead to any page:
 * Can you make me a page when I click Edit on the Recipe where I can edit the ingredient values. I should also be able to 
 * Add an Ingredient and Remove an Ingredient. From there, when I go back to the main display page, I should see
 * the updated values. Use the POST/PUT Requests in my backend because I want to be able to see the update in the Recipe
 * values when I save the newly edited recipe. This new page will be called EditRecipeComponent. 
 */
import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getRecipeByName, updateRecipe } from '../services/RecipesService';

const EditRecipeComponent = () => {
  const { recipeName } = useParams();
  const navigate = useNavigate();

  const [recipeId, setRecipeId] = useState(null); 
  const [name, setName] = useState('');
  const [price, setPrice] = useState('');
  const [ingredients, setIngredients] = useState([]);
  
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  // Fetch recipe details when recipeName changes
  useEffect(() => {
    loadRecipeByName(recipeName);
  }, [recipeName]);

  // Get Recipe details using the recipe name
  function loadRecipeByName(rName) {
    getRecipeByName(rName)
      .then((response) => {
        const data = response.data;
        setRecipeId(data.id);    
        setName(data.name);
        setPrice(data.price);
        setIngredients(data.ingredients || []);
      })
      .catch((err) => {
        console.error(err);
      });
  }

  // Handler for changing the recipe name
  function handleNameChange(e) {
    setName(e.target.value);
  }
  
  // Handler for chaning recipe price
  function handlePriceChange(e) {
    setPrice(e.target.value);
  }

  // Handler for updating an ingredietns's field name or amount
  function handleIngredientChange(index, field, value) {
    setIngredients((prev) => {
      const updated = [...prev];
      updated[index] = { ...updated[index], [field]: value };
      return updated;
    });
  }

  // Adds a new blank ingredient to the ingredients list. 
  function handleAddIngredient() {
    setIngredients((prev) => [...prev, { name: '', amount: '' }]);
  }

  // Removes an ingredient from the list of ingredients 
  function handleRemoveIngredient(index) {
    setIngredients((prev) => prev.filter((_, i) => i !== index));
  }

  // Validates and submits the updated recipe details
  function handleSave(e) {
    e.preventDefault();
    setError('');
    setSuccess('');

    if (!name.trim()) {
      setError('Recipe name cannot be empty.');
      return;
    }
    const numericPrice = parseInt(price, 10);
    if (isNaN(numericPrice) || numericPrice <= 0) {
      setError('Price must be a positive integer.');
      return;
    }
    if (ingredients.length === 0) {
      setError('At least one ingredient is required.');
      return;
    }

    const finalIngredients = ingredients.map((ing) => ({
      ...ing,
      amount: parseInt(ing.amount, 10) || 0
    }));

    const updatedRecipeDto = {
      name: name,
      price: numericPrice,
      ingredients: finalIngredients
    };

    updateRecipe(recipeId, updatedRecipeDto)
      .then((res) => {
        setSuccess(`Recipe "${res.data.name}" updated successfully!`);

      })
      .catch((err) => {
        console.error(err);
        if (err.response && err.response.status === 400) {
          setError('Invalid input or ingredient amounts must be positive.');
        } else {
          setError('error capacity reached');
        }
      });
  }

  return (
    <div style={{ margin: '1rem' }}>
      <h2>Edit Recipe by Name: {recipeName}</h2>

      {error && <div style={{ color: 'red' }}>{error}</div>}
      {success && <div style={{ color: 'green' }}>{success}</div>}

      <div style={{ marginBottom: '1rem' }}>
        <label>Recipe Name: </label>
        <input
          type="text"
          value={name}
          onChange={handleNameChange}
          style={{ marginLeft: '0.5rem' }}
        />
      </div>

      <div style={{ marginBottom: '1rem' }}>
        <label>Price: </label>
        <input
          type="number"
          value={price}
          onChange={handlePriceChange}
          style={{ marginLeft: '0.5rem' }}
        />
      </div>

      <h3>Ingredients</h3>
      <table style={{ borderCollapse: 'collapse' }}>
        <thead>
          <tr>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Name</th>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Amount</th>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {ingredients.map((ing, idx) => (
            <tr key={idx}>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <input
                  type="text"
                  value={ing.name}
                  onChange={(e) => handleIngredientChange(idx, 'name', e.target.value)}
                />
              </td>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <input
                  type="number"
                  value={ing.amount}
                  onChange={(e) => handleIngredientChange(idx, 'amount', e.target.value)}
                />
              </td>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <button 
                  style={{ backgroundColor: 'red', color: 'white' }}
                  onClick={() => handleRemoveIngredient(idx)}
                >
                  Remove
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <button 
        style={{ marginTop: '1rem', backgroundColor: 'green', color: 'white' }}
        onClick={handleAddIngredient}
      >
        + Add Ingredient
      </button>

      <br /><br />
      <button onClick={handleSave}>Save Recipe</button>
      <button style={{ marginLeft: '1rem' }} onClick={() => navigate('/recipes')}>
        	Back to Main Menu
      </button>
    </div>
  );
};

export default EditRecipeComponent;