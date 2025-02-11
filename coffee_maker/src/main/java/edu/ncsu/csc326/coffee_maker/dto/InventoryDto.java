package edu.ncsu.csc326.coffee_maker.dto;

import java.util.HashMap;
import java.util.Map; // For the inventory Map.

/**
 * Used to transfer Inventory data between the client and server. This class
 * will serve as the response in the REST API.
 */
public class InventoryDto {
    /** id for inventory entry */
    private Long                 id;

    /**
     * Map for the inventory, where key is the name of the ingredient and value
     * is the number of each ingredient.
     */

    private Map<String, Integer> inventoryMap = new HashMap<>();

    /**
     * Default InventoryDto constructor.
     */
    public InventoryDto () {

    }

    /**
     * Constructs an InventoryDto object from field values.
     *
     * @param id
     *            inventory id
     */
    public InventoryDto ( final Long id ) {
        super();
        this.id = id;
        this.inventoryMap = new HashMap<>();
    }

    /**
     * Gets the inventory id.
     *
     * @return the id
     */
    public Long getId () {
        return id;
    }

    /**
     * Inventory id to set.
     *
     * @param id
     *            the id to set
     */
    public void setId ( final Long id ) {
        this.id = id;
    }

    /**
     * Gets the InventoryMap.
     *
     * @return HashMap of the Inventory.
     */
    public Map<String, Integer> getInventory () {
        return inventoryMap;
    }

    /**
     * Sets the inventory and checks if any of the existing key/value pairs are
     * invalid.
     *
     * @param inventoryMap
     *            HashMap of the inventory.
     * @throws IllegalArgumentException
     *             if Ingredient has an invalid quantity.
     */
    public void setInventory ( final Map<String, Integer> inventoryMap ) {
        if ( inventoryMap == null ) {
            this.inventoryMap = new HashMap<>();
        }
        else {
            this.inventoryMap.clear();
            this.inventoryMap.putAll( inventoryMap );
        }

        // Checks for invalid key/value pairs.
        for ( final Map.Entry<String, Integer> entry : inventoryMap.entrySet() ) {
            if ( entry.getValue() <= 0 ) {
                throw new IllegalArgumentException(
                        "Ingredient " + entry.getKey() + " has an invalid quantity: " + entry.getValue() );
            }
        }
    }

    /**
     * Adds Inventory to the HashMap of the Inventory.
     *
     * @param name
     *            name of the ingredient.
     * @param amount
     *            how much of the ingredient is being updated.
     */
    public void addInventory ( final String name, final int amount ) {
        if ( name.isEmpty() || amount < 0 ) {
            throw new IllegalArgumentException( "Name/amount is incorrect." );
        }
        inventoryMap.put( name, amount );

    }
}
