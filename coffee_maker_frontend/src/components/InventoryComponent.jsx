import { useEffect, useState } from 'react'
import { getInventory, updateInventory } from '../services/InventoryService'
import '../Styles.css'

/** Creates the page for viewing and updating the inventory. */
const InventoryComponent = () => {

    const [coffee, setCoffee] = useState("")
    const [milk, setMilk] = useState("")
    const [sugar, setSugar] = useState("")
    const [chocolate, setChocolate] = useState("")

    const [errors, setErrors] = useState({
        general: "",
        coffee: "",
        milk: "",
        sugar: "",
        chocolate: "",
    })

    useEffect(() => {
        getInventory().then((response) => {
            setCoffee(response.data.coffee)
            setMilk(response.data.milk)
            setSugar(response.data.sugar)
            setChocolate(response.data.chocolate)
        }).catch(error => {
            console.error(error)
        })
    }, [])

    function modifyInventory(e) {
        e.preventDefault()

        if (validateForm()) {
            const inventory = {coffee, milk, sugar, chocolate}
            console.log(inventory)

            updateInventory(inventory).then((response) => {
                console.log(response.data)
            }).catch(error => {
                console.error(error)
            })
        }
    }

    function validateForm() {
        let valid = true

        const errorsCopy = {... errors}
		
		const inventory = {coffee, milk, sugar, chocolate}
		console.log(inventory)

		if (coffee < 0) {
            errorsCopy.coffee = "Coffee amount must be a positive integer"
			valid = false;
        }

		if (milk < 0) {
            errorsCopy.milk = "Milk amount must be a positive integer"
			valid = false;
        }
		
		if (sugar < 0) {
            errorsCopy.sugar = "Sugar amount must be a positive integer"
			valid = false;
        }

		if (chocolate < 0) {
            errorsCopy.chocolate = "Chocolate amount must be a positive integer"
			valid = false;
        }
		
		setErrors(errorsCopy)

        return valid
    }

    function getGeneralErrors() {
        if (errors.general) {
            return <div className="p-3 mb-2 bg-danger text-white">{errors.general}</div>
        }
    }

    return (
		<div class="inventory-container">
	    	<div class="ingredients-container">
				<h2>Inventory of Ingredients</h2>
				<div class="ingredient">
					<label class="ingredient-label">Amount Sugar</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Sugar"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Chocolate</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Chocolate"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Coffee</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Coffee"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Tea</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Tea"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Cream</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Cream"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Milk</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Milk"></input>
				</div>
				<div class="ingredient">
					<label class="ingredient-label">Amount Cinnamon</label>
					<input class="ingredient-input" type="text" placeholder="Enter amount of Cinnamon"></input>
				</div>
			</div>
			<div class="action-container">
				<button class="ingredient-button">Save Inventory</button>
				<button class="ingredient-button">Back to Menu</button>
			</div>
		</div>
    )
}

export default InventoryComponent