package edu.ncsu.csc326.coffee_maker.dto;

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

    private Map<String, Integer> inventoryMap;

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
    public InventoryDto ( final Long id, final Map<String, Integer> inventoryMap ) {
        super();
        this.id = id;
        this.inventoryMap = inventoryMap;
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

    public Map<String, Integer> getInventory () {
        return inventoryMap;
    }

    public void setInventory ( final Map<String, Integer> inventoryMap ) {
        this.inventoryMap = inventoryMap;
    }
}
