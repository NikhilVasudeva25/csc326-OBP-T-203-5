/** All backend Services that will be called in frontedn */
import axios from 'axios';
/** Ingredient URL */
const BASE_URL = 'http://localhost:8080/api/ingredients'; 

/** POST /api/ingredients */ 
export function createIngredient(ingredientDto) {
  return axios.post(BASE_URL, ingredientDto);
}
/** Not needed right now */
export function getAllIngredients() {
  return axios.get(BASE_URL);
}
/** Not needed right now */
export function deleteIngredientById(id) {
  return axios.delete(`${BASE_URL}/${id}`);
}
/** Not needed right now */
export function deleteAllIngredients() {
  return axios.delete(`${BASE_URL}/deleteAll`);
}