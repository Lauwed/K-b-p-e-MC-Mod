package dev.devgirl.kebab.init;

import dev.devgirl.kebab.ModKebabMain;
//import dev.devgirl.kebab.enchants.ShinyKebab;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EnchantmentInit {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, ModKebabMain.MOD_ID);
//    public static final RegistryObject<Enchantment> SHINY_KEBAB = ENCHANTMENTS.register("bridge", ShinyKebab::new);
}
