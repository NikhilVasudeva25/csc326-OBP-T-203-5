import React, { useEffect, useState } from 'react';
import { getInventory } from '../services/InventoryService';
import '../Styles.css';

const InventoryComponent = () => {
  const [inventory, setInventory] = useState({});
  const [error, setError] = useState('');

  useEffect(() => {
    getInventory()
      .then((response) => {
        setInventory(response.data.inventory);
      })
      .catch((err) => {
        console.error(err);
        setError('Could not fetch inventory.');
      });
  }, []);

  return (
    <div className="inventory-container">
      <h2>Inventory</h2>
      {error && <p style={{ color: 'red' }}>{error}</p>}

      {Object.keys(inventory).length === 0 ? (
        <p>No ingredients found.</p>
      ) : (
        <table className="inventory-table">
          <thead>
            <tr>
              <th>Ingredient</th>
              <th>Amount</th>
            </tr>
          </thead>
          <tbody>
            {Object.entries(inventory).map(([ingredientName, amount]) => (
              <tr key={ingredientName}>
                <td>{ingredientName}</td>
                <td>{amount}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
      
    </div>
  );
};

export default InventoryComponent;
