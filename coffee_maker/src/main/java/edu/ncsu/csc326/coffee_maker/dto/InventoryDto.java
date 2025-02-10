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

    public Map<String, Integer> getInventory () {
        return inventoryMap;
    }

    public void setInventory ( final Map<String, Integer> inventoryMap ) {
        if ( inventoryMap != null && !inventoryMap.isEmpty() ) {
            this.inventoryMap.putAll( inventoryMap );
        }
    }

    public void addInventory ( final String name, final int amount ) {
        if ( name.isEmpty() || amount < 0 ) {
            throw new IllegalArgumentException( "Name/amount is incorrect." );
        }
        if ( inventoryMap.containsKey( name ) ) {
            throw new IllegalArgumentException( "Inventory already contains ingredient." );
        }
        inventoryMap.put( name, amount );

    }
}
