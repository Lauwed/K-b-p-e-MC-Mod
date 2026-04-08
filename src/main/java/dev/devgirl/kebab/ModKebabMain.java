package dev.devgirl.kebab;

import com.mojang.logging.LogUtils;
import dev.devgirl.kebab.init.EnchantmentInit;
import dev.devgirl.kebab.init.ItemInit;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
@Mod(ModKebabMain.MOD_ID)
public class ModKebabMain {
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final String MOD_ID = "kebab";

    public ModKebabMain() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::setup);
        ItemInit.ITEMS.register(modEventBus);
//        EnchantmentInit.ENCHANTMENTS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {

    }
}