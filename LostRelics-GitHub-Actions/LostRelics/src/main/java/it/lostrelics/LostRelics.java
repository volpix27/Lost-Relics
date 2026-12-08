package it.lostrelics;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LostRelics implements ModInitializer {
    public static final String MOD_ID = "lostrelics";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item ANCIENT_COIN = registerItem("ancient_coin");
    public static final Item TIDE_SHARD = registerItem("tide_shard");
    public static final Item RELIC_COMPASS = registerItem("relic_compass");

    private static Item registerItem(String name) {
        return Registry.register(
                Registries.ITEM,
                Identifier.of(MOD_ID, name),
                new Item(new Item.Settings())
        );
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ANCIENT_COIN);
            entries.add(TIDE_SHARD);
            entries.add(RELIC_COMPASS);
        });

        LOGGER.info("Lost Relics loaded. The search begins...");
    }
}
