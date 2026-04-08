package dev.devgirl.kebab.init;

import dev.devgirl.kebab.ModKebabMain;
import dev.devgirl.kebab.util.KebabSwordItem;
import dev.devgirl.kebab.util.ModItemTier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.CreativeModeTab;

public class ItemInit extends Item {
    public ItemInit(Properties properties) {
        super(properties);
    }
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ModKebabMain.MOD_ID);
    public static final RegistryObject<Item> SWORD_KEBAB = ITEMS.register("sword_kebab", () -> new KebabSwordItem(ModItemTier.KEBAB, 5, -1F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));

}
