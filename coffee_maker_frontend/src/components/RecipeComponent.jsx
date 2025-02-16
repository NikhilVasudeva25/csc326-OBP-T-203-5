/** Frontend for Adding a Recipe and Editing a Recipe 
 * It should be noticed that two prompts were given to ChatGpt to create this file.
 * Prompt 1: *Image was given of Add Recipe page* 
 * Look at my current page right here in the image. Here is the code for this component that I 
 * have so far. How do I add code to make it where Everytime I click a Add Ingredient, two new text
 * boxes appear with no values inside of them. Also, I have the remove button. How do I make it where
 * when the remove button is clicked, that row is gone fro the table. Also, when Im updating the value 
 * in one of the text boxes, what do I do to actually make it update.
 * 
 * 
 * Prompt 2: Can you make it where the remove button is read and actually fits in the column under Actions.
 * Also can you make it where the Add Ingredient button is green. Here is my code
 * *An image of my component page was given too*
*/
import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createRecipe } from '../services/RecipesService';

const RecipeComponent = () => {
  const navigate = useNavigate();
  /** name of Recipe */
  const [name, setName] = useState('');
  /** price of recipe */
  const [price, setPrice] = useState('');

  // Ingredients array
  const [ingredients, setIngredients] = useState([]);

  // Error or success messages
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  /** Adds a blank ingredient row to the table so user can fill it in. */
  const handleAddIngredient = () => {
    setIngredients((prev) => [...prev, { name: '', amount: '' }]);
  };

  /** Removes ingredient at the given index. */
  const handleRemoveIngredient = (index) => {
    setIngredients((prev) => prev.filter((_, i) => i !== index));
  };

  /** Called when user changes ingredient name or amount in a table row. */
  const handleIngredientChange = (index, field, value) => {
    setIngredients((prev) => {
      const updated = [...prev];
      updated[index] = { ...updated[index], [field]: value };
      return updated;
    });
  };

  /** Validates and then calls POST /api/recipes with the final data. */
  const handleSaveRecipe = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    // Basic validations
    if (!name.trim()) {
      setError('Recipe name is required.');
      return;
    }

    const numericPrice = parseInt(price, 10);
    if (isNaN(numericPrice) || numericPrice <= 0) {
      setError('Recipe price must be a positive integer.');
      return;
    }
    if (ingredients.length === 0) {
      setError('Recipe must have at least one ingredient.');
      return;
    }
    // Convert each ingredient's amount to integer and validate
    const finalIngredients = [];
    for (const ing of ingredients) {
      if (!ing.name.trim()) {
        setError('All ingredients must have a name.');
        return;
      }
      const amt = parseInt(ing.amount, 10);
      if (isNaN(amt) || amt <= 0) {
        setError(`Ingredient "${ing.name}" must have a positive integer amount.`);
        return;
      }
      finalIngredients.push({ name: ing.name, amount: amt });
    }
    // Construct the recipe object the backend expects
    const recipePayload = {
      name: name,
      price: numericPrice,
      ingredients: finalIngredients
    };

    try {
      const response = await createRecipe(recipePayload);
      console.log('Recipe created:', response.data);
      setSuccess(`Recipe "${response.data.name}" created successfully!`);
      // Optionally navigate to list of recipes
      navigate('/recipes');
    } catch (err) {
      // Handle error responses from the backend
      console.error(err);
      if (err.response) {
        if (err.response.status === 409) {
          setError('Duplicate recipe name. Please choose another name.');
        } else if (err.response.status === 400) {
          setError('Invalid input or recipe at capacity (maybe 3 recipes max).');
        } else {
          setError('Invalid number of recipes');
        }
      } else {
        setError('Network error or server is down.');
      }
    }
  };

  return (
    <div className="container">
      <h2>Add Recipe</h2>
      {error && <p style={{ color: 'red' }}>{error}</p>}
      {success && <p style={{ color: 'green' }}>{success}</p>}
      <div>
        <label style={{ display: 'block', marginTop: '1rem' }}>Recipe Name</label>
        <input
          type="text"
          placeholder="Enter recipe name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />

        <label style={{ display: 'block', marginTop: '1rem' }}>Recipe Price</label>
        <input
          type="number"
          placeholder="Enter recipe price"
          value={price}
          onChange={(e) => setPrice(e.target.value)}
        />
      </div>
      <h3 style={{ marginTop: '2rem' }}>Ingredients</h3>
      <table style={{ borderCollapse: 'collapse' }}>
        <thead>
          <tr>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Name</th>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Amount</th>
            <th style={{ border: '1px solid #ccc', padding: '8px' }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {ingredients.map((ing, index) => (
            <tr key={index}>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <input
                  type="text"
                  value={ing.name}
                  onChange={(e) => handleIngredientChange(index, 'name', e.target.value)}
                />
              </td>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <input
                  type="number"
                  value={ing.amount}
                  onChange={(e) => handleIngredientChange(index, 'amount', e.target.value)}
                />
              </td>
              <td style={{ border: '1px solid #ccc', padding: '8px' }}>
                <button
                  style={{
                    backgroundColor: 'red',
                    color: 'white',
                    border: 'none',
                    padding: '6px 12px',
                    cursor: 'pointer',
                    borderRadius: '4px'
                  }}
                  onClick={() => handleRemoveIngredient(index)}
                >
                  Remove
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <button
        style={{
          marginTop: '1rem',
          backgroundColor: 'green',
          color: 'white',
          border: 'none',
          padding: '6px 12px',
          cursor: 'pointer',
          borderRadius: '4px'
        }}
        onClick={handleAddIngredient}
      >
        + Add Ingredient
      </button>
      <br />
      <button style={{ marginTop: '2rem' }} onClick={handleSaveRecipe}>
        Save Recipe
      </button>
    </div>
  );
};

export default RecipeComponent;
