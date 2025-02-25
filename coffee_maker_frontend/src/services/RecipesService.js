import axios from "axios"

/** Base URL for the Recipe API - Correspond to methods in Backend's Recipe Controller. */
const REST_API_BASE_URL = "http://localhost:8080/api/recipes"

/** GET Recipes - lists all recipes */
export const listRecipes = () => axios.get(REST_API_BASE_URL)

/** POST Recipe - creates a new recipe */
export const createRecipe = (recipe) => axios.post(REST_API_BASE_URL, recipe)

/** GET Recipe - gets a single recipe by id */
export const getRecipe = (id) => axios.get(REST_API_BASE_URL + "/" + id)

/** DELETE Recipe - deletes the recipe with the given id */
export const deleteRecipe = (id) => axios.delete(REST_API_BASE_URL + "/" + id)

/** GET Recipe - Get recipe by name */
export const getRecipeByName = (recipeName) => axios.get(`${REST_API_BASE_URL}/${recipeName}`);


/** PUT Recipe - Update by id */
export const updateRecipe = (id, recipeDto) => axios.put(`${REST_API_BASE_URL}/${id}`, recipeDto);