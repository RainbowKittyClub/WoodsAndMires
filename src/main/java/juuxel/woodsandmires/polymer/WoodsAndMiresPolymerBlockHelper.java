package juuxel.woodsandmires.polymer;

import com.terraformersmc.terraform.wood.api.polymer.block.mod.ModPolymerBlockHelper;
import com.terraformersmc.terraform.wood.api.polymer.block.type.BaseFactoryBlock;
import com.terraformersmc.terraform.wood.api.polymer.block.type.StatePolymerBlock;
import com.terraformersmc.terraform.wood.api.polymer.res.ResourcePackGenerator;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import juuxel.woodsandmires.block.BranchBlock;
import juuxel.woodsandmires.block.ShrubLogBlock;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import org.jetbrains.annotations.Nullable;

public class WoodsAndMiresPolymerBlockHelper implements ModPolymerBlockHelper {
    public static final WoodsAndMiresPolymerBlockHelper INSTANCE = new WoodsAndMiresPolymerBlockHelper();

    @Override
    public @Nullable PolymerBlock requestPolymerBlock(Identifier id, Block block) {
        return switch (id.getPath()) {
            case "fireweed", "tansy" -> StatePolymerBlock.of(id, block, BlockModelType.BIOME_PLANT, BaseFactoryBlock.PLANT);
            // Patchy ground cover: a climbable vine stand-in would slow players walking through it.
            case "heather", "fell_lichen" -> StatePolymerBlock.of(id, block, BlockModelType.TRIPWIRE, BaseFactoryBlock.PLANT);
            default -> switch (block) {
                case ShrubLogBlock ignored -> BaseFactoryBlock.BARRIER;
                case RotatedPillarBlock ignored -> StatePolymerBlock.of(id, block, BlockModelType.FULL_BLOCK);
                case BranchBlock ignored -> ResourcePackGenerator.expandBlockModel(id, BranchPolymerBlock.INSTANCE);
                default -> null;
            };
        };
    }
}
