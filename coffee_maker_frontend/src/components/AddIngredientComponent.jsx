/** Handle Add Ingredient page. It should be noted that ChatGPT was used for the creation of the
 * style code in Styles.css and this component class. The following prompt was used:
 * Image was inserted showing the current static frontend main menu
 * Can you help me design a separate page when I click on the Add Ingredient Button shown in the image.
 * I should have to enter in the Name of an Ingredient and the Amount of the ingredient. There should be a button
 * where I can click Add Ingredient, and then the input text fields show for what to add for the name and amount. I will
 * enter in values. There should also be another button called Back to Menu. Just make this a static button that shows the text. I 
 * will implement the functionality of it. Here is my current Styles.css
 * *Insert styles.css*
 * Update my styles.css and help me create an AddIngredientComponent file.
 */
import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom'; // 1) Import useNavigate
import { createIngredient } from '../services/IngredientService'; 
import '../Styles.css';

const AddIngredientComponent = () => {
  /** Name of Ingredient */
  const [name, setName] = useState('');
  /** Amount of ingredient */
  const [amount, setAmount] = useState('');
  /** error message from backend */
  const [error, setError] = useState('');
  /** success message from backend */
  const [success, setSuccess] = useState('');

  const navigate = useNavigate();
  /** Handle error or success */
  const handleAddIngredient = (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');
    if (!name || !amount) {
      setError('Please enter both a name and an amount.');
      return;
    }
    const numericAmount = parseInt(amount, 10);
    if (isNaN(numericAmount) || numericAmount < 1) {
      setError('Amount must be a positive integer.');
      return;
    }
    createIngredient({ name, amount: numericAmount })
      .then((response) => {
        setSuccess(`Ingredient ${response.data.name} added successfully!`);
        setName('');
        setAmount('');
      })
      .catch((err) => {
        if (err.response && err.response.status === 400) {
          setError('Error: That ingredient is duplicate or invalid.');
        } else {
          setError('An error occurred while creating the ingredient.');
        }
      });
  };
	/** Returning JSON body */
  return (
    <div className="new-ingredient-container">
      <div className="new-ingredient-input-box">
        <h2>New Ingredient</h2>
        {error && <p style={{ color: 'red' }}>{error}</p>}
        {success && <p style={{ color: 'green' }}>{success}</p>}
        <div className="new-ingredient-input-container">
          <label className="new-ingredient-label">Ingredient Name</label>
          <input
            className="new-ingredient-input"
            type="text"
            placeholder="Enter Ingredient Name"
            value={name}
            onChange={(e) => setName(e.target.value)}
          />
        </div>
        <div className="new-ingredient-input-container">
          <label className="new-ingredient-label">Amount</label>
          <input
            className="new-ingredient-input"
            type="number"
            placeholder="Enter Amount"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
          />
        </div>
      </div>

      <div className="new-ingredient-action-container">
        <button className="new-ingredient-button" onClick={handleAddIngredient}>
          Add Ingredient
        </button>
        <button
          className="new-ingredient-button"
          onClick={() => {
            navigate('/');
          }}
        >
          Back to Menu
        </button>
      </div>
    </div>
  );
};

export default AddIngredientComponent;
