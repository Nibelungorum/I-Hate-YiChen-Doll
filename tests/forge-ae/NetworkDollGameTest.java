package github.ihatechpack.yichendoll.tests;

import appeng.api.features.GridLinkables;
import appeng.core.definitions.AEBlocks;
import com.mojang.authlib.GameProfile;
import github.ihatechpack.yichendoll.integration.ae2.AE2Bridge;
import github.ihatechpack.yichendoll.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

@GameTestHolder("ihateyichendoll")
@PrefixGameTestTemplate(false)
public final class NetworkDollGameTest {
    @GameTest(template = "empty", timeoutTicks = 240)
    public static void wirelessBindingSurvivesStackCopy(GameTestHelper helper) {
        var level = helper.getLevel();
        var ap = new BlockPos(1, 2, 1);
        var accessPoint = AEBlocks.WIRELESS_ACCESS_POINT.block();
        var facing = accessPoint.getOrientation(accessPoint.defaultBlockState());
        var back = facing.getSide(appeng.api.orientation.RelativeSide.BACK);
        helper.setBlock(ap.relative(back), AEBlocks.CREATIVE_ENERGY_CELL.block());
        helper.setBlock(ap, accessPoint);
        var player = new ServerPlayer(level.getServer(), level, new GameProfile(UUID.randomUUID(), "NetworkTest"));
        var doll = new ItemStack(ModItems.ITEMS.get("m_xm_").get());
        var handler = GridLinkables.get(doll.getItem());
        handler.link(doll, GlobalPos.of(level.dimension(), helper.absolutePos(ap)));
        var copy = doll.copy();
        handler.unlink(doll);
        helper.succeedWhen(() -> {
            helper.assertTrue(AE2Bridge.get().sample(player, copy).nodes() >= 2, "copied doll resolves powered grid");
            helper.assertTrue(AE2Bridge.get().sample(player, doll).nodes() == 0, "unlinked doll sees no network");
            helper.assertTrue(!AE2Bridge.get().consumeFE(player, copy, 100), "no Applied Flux stored FE: healing payment must fail");
        });
    }
}
