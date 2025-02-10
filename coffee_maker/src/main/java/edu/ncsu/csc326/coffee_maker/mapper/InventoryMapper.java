package edu.ncsu.csc326.coffee_maker.mapper;

import edu.ncsu.csc326.coffee_maker.dto.InventoryDto;
import edu.ncsu.csc326.coffee_maker.entity.Inventory;

/**
 * Converts between InventoryDto and Inventory entity.
 */
public class InventoryMapper {

    /**
     * Converts an Inventory entity to InventoryDto
     *
     * @param inventory
     *            Inventory to convert
     * @return InventoryDto object
     */
    public static InventoryDto mapToInventoryDto ( final Inventory inventory ) {
        final InventoryDto in = new InventoryDto( inventory.getId() );
        in.setInventory( inventory.getInventory() );
        return in;

    }

    /**
     * Converts an InventoryDto to an Inventory entity
     *
     * @param inventoryDto
     *            InventoryDto to convert
     * @return Inventory entity
     */
    public static Inventory mapToInventory ( final InventoryDto inventoryDto ) {
        final Inventory in = new Inventory( inventoryDto.getId() );
        in.setInventory( inventoryDto.getInventory() );
        return in;

    }
}
