package edu.ncsu.csc326.coffee_maker.entity;

import java.util.HashMap;
import java.util.Map; // For the inventory HashMaps.

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;

/**
 * Inventory for the coffee maker. Inventory is a Data Access Object (DAO) is
 * tied to the database using Hibernate libraries. InventoryRepository provides
 * the methods for database CRUD operations.
 */
@Entity
@Table ( name = "inventory" )
public class Inventory {

    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private Long                 id;

    @ElementCollection
    @CollectionTable ( name = "inventory_items", joinColumns = @JoinColumn ( name = "inventory_id" ) )
    @MapKeyColumn ( name = "ingredient_name" )
    @Column ( name = "quantity" )
    private Map<String, Integer> inventoryMap = new HashMap<>();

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
