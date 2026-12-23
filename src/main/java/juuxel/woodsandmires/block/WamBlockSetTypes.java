package juuxel.woodsandmires.block;

import juuxel.woodsandmires.WoodsAndMires;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class WamBlockSetTypes {
    public static final BlockSetType PINE = registerWood("pine");

    public static void init() {
    }

    private static BlockSetType registerWood(String id) {
        return BlockSetTypeBuilder.copyOf(WoodType.SPRUCE.setType()).build();
    }
}
