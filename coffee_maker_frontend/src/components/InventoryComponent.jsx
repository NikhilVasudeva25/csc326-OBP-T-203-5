/** GENERATIVE AI WAS USED. It should be noted that ChatGPT was used for this class with prompt:
 * for this jsx, it currently displays the contents of the inventory. I want it to display the contents
 * with an update button next to the amount. once clicked the amount will turn into a textbox that will 
 * let the users type in how much they want to add. can you make this?
 * *Insert old jsx file.*
 */


import React, { useEffect, useState } from 'react';
import { getInventory, updateInventory } from '../services/InventoryService';
import '../Styles.css';

// Inventory Component
const InventoryComponent = () => {
  // State for inventory
  const [inventory, setInventory] = useState({});
  // State for editing an item in the inventory
  const [editingItem, setEditingItem] = useState(null);
  // State for the new amount in the inventory
  const [newAmount, setNewAmount] = useState('');
  // State for the error
  const [error, setError] = useState('');

  useEffect(() => {
    fetchInventory();
  }, []);

  // Gets the inventory.
  const fetchInventory = () => {
    getInventory()
      .then((response) => {
        setInventory(response.data.inventory);
      })
      .catch((err) => {
        console.error(err);
        setError('Could not fetch inventory.');
      });
  };

  // Hangles the editing and setting of the new amount.
  const handleUpdateClick = (ingredient, currentAmount) => {
    setEditingItem(ingredient);
    setNewAmount(currentAmount);
  };

  // Handles the change in the amount.
  const handleAmountChange = (e) => {
    setNewAmount(e.target.value);
  };

  // Handles the amount when submitting with calls to the backend for updateInventory.
  const handleAmountSubmit = (ingredient) => {
	// Amount entered.
    const updatedInventory = { [ingredient]: parseInt(newAmount, 10)};

	// If the inventory is valid.
    updateInventory({ inventory: updatedInventory })
      .then(() => {
        fetchInventory();
        setEditingItem(null);
		setError("");
      })
	  // If the inventory is not valid.
      .catch((err) => {
        console.error(err);
        setError('Could not update inventory.');
      });
  };

  return (
    <div className="inventory-container">
      <h2>Add Inventory</h2>
      {error && <p style={{ color: 'red' }}>{error}</p>}

      {Object.keys(inventory).length === 0 ? (
        <p>No ingredients found.</p>
      ) : (
        <table className="inventory-table">
          <thead>
            <tr>
              <th>Ingredient</th>
              <th>Amount</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {Object.entries(inventory).map(([ingredientName, amount]) => (
              <tr key={ingredientName}>
                <td>{ingredientName}</td>
                <td>
                  {editingItem === ingredientName ? (
                    <input
                      type="number"
                      value={newAmount}
                      onChange={handleAmountChange}
                      onKeyDown={(e) => {
                        if (e.key === 'Enter') handleAmountSubmit(ingredientName);
                      }}
                      autoFocus
                    />
                  ) : (
                    amount
                  )}
                </td>
                <td>
                  {editingItem === ingredientName ? (
                    <button onClick={() => handleAmountSubmit(ingredientName)}>Save</button>
                  ) : (
                    <button onClick={() => handleUpdateClick(ingredientName, amount)}>Update</button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default InventoryComponent;