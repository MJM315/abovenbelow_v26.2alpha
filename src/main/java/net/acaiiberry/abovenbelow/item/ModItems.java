package net.acaiiberry.abovenbelow.item;

import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {
    //public static final Item CHISEL = registerItem("chisel", new ChiselItem(new Item.Settings().maxDamage(32)));
    public static final Item STRONGHOLD_KEY = registerItem("stronghold_key",properties -> new Item(properties));
    public static final Item OMINOUS_STRONGHOLD_KEY = registerItem("ominous_stronghold_key",properties -> new Item(properties));

    public static final Item ENDERBERRIES = registerItem("strawberry", properties -> new Item(properties
            .food(ModFoodComponents.ENDERBERRY, ModFoodComponents.ENDERBERRY_CONSUMABLE)) {
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
            builder.accept(Component.translatable("tooltip.abovenbelow.strawberry"));
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        }
    });    //public static final Item PINK_GARNET = registerItem("pink_garnet", new Item(new Item.Settings()));
    //public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", new Item(new Item.Settings()));



    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name)))));
    }
    public static void registerModItems() {
        Abovenbelow.LOGGER.info("Registering Mod Items for " + Abovenbelow.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output->{
        });
    }
}
