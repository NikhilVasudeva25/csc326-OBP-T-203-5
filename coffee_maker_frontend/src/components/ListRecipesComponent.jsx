import React, { useEffect, useState } from 'react'
import { listRecipes, deleteRecipe } from '../services/RecipesService'
import { useNavigate } from 'react-router-dom'

/** Lists all the recipes and provide the option to create a new recipe
 * and delete an existing recipe.
 */
const ListRecipesComponent = () => {

    const [recipes, setRecipes] = useState([])

    const navigator = useNavigate();

    useEffect(() => {
        getAllRecipes()
    }, [])

    function getAllRecipes() {
        listRecipes().then((response) => {
            setRecipes(response.data)
        }).catch(error => {
            console.error(error)
        })
    }

    function addNewRecipe() {
        navigator('/add-recipe')
    }

    function removeRecipe(id) {
        console.log(id)

        deleteRecipe(id).then((response) => {
            getAllRecipes()
        }).catch(error => {
            console.error(error)
        })
    }

    return (
     <div class="recipe-container">
	 	<div class="list-recipe-container">
			<table class="recipe-table">
				<thead>
		    		<tr>
		        		<th>Recipe Name</th>
		            	<th>Recipe Price</th>
		            	<th>Amount Sugar</th>
		            	<th>Amount Chocolate</th>
		            	<th>Amount Coffee</th>
		            	<th>Amount Tea</th>
						<th>Amount Cream</th>
						<th>Amount Milk</th>
						<th>Amount Cinnamon</th>
		        	</tr>
		    	</thead>
				<tbody>
					<tr>
						<td>Mocha Coffee</td>
						<td>25</td>
						<td>3</td>
						<td>7</td>
						<td>5</td>
						<td>0</td>
						<td>4</td>
						<td>0</td>
						<td>0</td>
					</tr>
					<tr>
						<td>Tea</td>
						<td>15</td>
						<td>5</td>
						<td>0</td>
						<td>0</td>
						<td>5</td>
						<td>0</td>
						<td>0</td>
						<td>0</td>
					</tr>
				</tbody>
			</table>
			<div class="recipe-actions">
				<button class="recipe-action-button">Add Recipe</button>
				<button class="recipe-action-button">Edit Recipe</button>
				<button class="recipe-action-button">Delete Recipe</button>
			</div>
		</div>
		<div class="recipe-options-container">
			<div class="recipe-option">
				<h2>Inventory</h2>
				<a class="recipe-options-button recipe-big-button" href="http://localhost:3000/make-recipe">Order Beverage</a>
			</div>
			<div class="recipe-option">
				<h2>Inventory</h2>
				<a class="recipe-options-button recipe-big-button" href="http://localhost:3000/inventory">Update Inventory</a>
			</div>
			<div class="recipe-option">
				<h2>Ingredient</h2>
				<a class="recipe-options-button" href="http://localhost:3000/add-ingredient">Add Ingredient</a>
				<a class="recipe-options-button" href="#">Remove Ingredient</a>
			</div>
			
		</div>
	 </div>
    )

}

export default ListRecipesComponent