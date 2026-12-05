package org.bitwisemadness.mobinfocommon;

import com.mojang.logging.LogUtils;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
//?} elif forge {
/*import net.minecraftforge.fml.common.Mod;
 *///?} else {
/*import net.fabricmc.api.ModInitializer;
 *///?}
import org.slf4j.Logger;

/**
 * Shared mob-information logic for the Bitwise Madness Tensura addons.
 *
 * <p>The library ships no gameplay and renders nothing of its own: Pseudocore
 * reads its variant names for the horn's Race line, and Tensura Jade reads the
 * same names for Jade's entity title plus the analysis gating that decides who
 * may see EP. Every foreign mod it touches - Tensura, Mobs of Mythology,
 * Mysticism - sits behind a {@code ModList} gate, so the library loads (and
 * simply resolves nothing) on an installation that has none of them.</p>
 */
//? if neoforge {
@Mod(MobInfoCommon.MOD_ID)
public final class MobInfoCommon {
//?} elif forge {
/*@Mod(MobInfoCommon.MOD_ID)
public final class MobInfoCommon {
*///?} else {
/*public final class MobInfoCommon implements ModInitializer {
 *///?}

    public static final String MOD_ID = "mob_info_common";
    public static final Logger LOGGER = LogUtils.getLogger();

    //? if neoforge {
    public MobInfoCommon(IEventBus modBus) {
    }
    //?} elif forge {
    /*public MobInfoCommon() {
    }
    *///?} else {
    /*@Override
    public void onInitialize() {
    }
    *///?}
}
