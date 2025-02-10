package edu.ncsu.csc326.coffee_maker.entity;

import java.util.HashMap;
import java.util.Map; // For the inventory HashMaps.

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Inventory for the coffee maker. Inventory is a Data Access Object (DAO) is
 * tied to the database using Hibernate libraries. InventoryRepository provides
 * the methods for database CRUD operations.
 */
@Entity
public class Inventory {

    /** id for inventory entry */
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private Long                 id;

    private Map<String, Integer> inventoryMap;

    /**
     * Empty constructor for Hibernate
     */
    public Inventory () {
        // Intentionally empty so that Hibernate can instantiate
        // Inventory object.
    }

    /**
     * Creates an Inventory with all fields
     *
     * @param id
     *            inventory's id
     */
    public Inventory ( final Long id ) {
        super();
        this.id = id;
        this.inventoryMap = new HashMap<>();
    }

    /**
     * Returns the ID of the entry in the DB
     *
     * @return long
     */
    public Long getId () {
        return id;
    }

    /**
     * Set the ID of the Inventory (Used by Hibernate)
     *
     * @param id
     *            the ID
     */
    public void setId ( final Long id ) {
        this.id = id;
    }

    public Map<String, Integer> getInventory () {
        return new HashMap<>( inventoryMap );
    }

    public void setInventory ( final Map<String, Integer> inventoryMap ) {
        this.inventoryMap = inventoryMap;
    }

}
