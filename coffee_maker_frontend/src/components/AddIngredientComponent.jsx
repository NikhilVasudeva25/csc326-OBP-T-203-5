import React from 'react';
import { Link } from 'react-router-dom';
import '../Styles.css'

const AddIngredientComponent = () => {
  return (
  	<div class="new-ingredient-container">
		<div class="new-ingredient-input-box">
			<h2>New Ingredient</h2>
			<div class="new-ingredient-input-container">
				<lablel class="new-ingredient-label">Recipe ID</lablel>
				<input class="new-ingredient-input" type="text" placeholder="Enter Recipe ID"></input>
			</div>
			<div class="new-ingredient-input-container">
				<lablel class="new-ingredient-label">Name</lablel>
				<input class="new-ingredient-input" type="text" placeholder="Enter Recipe Name"></input>
			</div>
			<div class="new-ingredient-input-container">
				<lablel class="new-ingredient-label">Amount</lablel>
				<input class="new-ingredient-input" type="text" placeholder="Enter Amount"></input>
			</div>
		</div> 
		<div class="new-ingredient-action-container">
			<button class="new-ingredient-button">Add Ingredient</button>
			<button class="new-ingredient-button">Back to Menu</button>
		</div>
		<div id="add-new-ingredient-button-container">
			<button id="add-new-ingredient-button">Add New Ingredient</button>
		</div>
	</div>
  );
};

export default AddIngredientComponent