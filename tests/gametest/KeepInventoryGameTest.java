package github.ihatechpack.yichendoll.tests;

import com.mojang.authlib.GameProfile;
import github.ihatechpack.yichendoll.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.UUID;

@GameTestHolder
@PrefixGameTestTemplate(false)
public class KeepInventoryGameTest {
    @GameTest(template = "igloo/top")
    public static void keepInventoryParity(GameTestHelper helper) {
        var level = helper.getLevel();
        var rule = level.getGameRules().getRule(GameRules.RULE_KEEPINVENTORY);
        boolean previous = rule.get();
        try {
            rule.set(true, level.getServer());
            check(helper, "m_xm_", true, 0);
            rule.set(false, level.getServer());
            check(helper, "m_xm_", true, 8);
            check(helper, "m_xm_free", false, 16);
            helper.assertTrue(!rule.get(), "world rule must not change");
        } finally {
            rule.set(previous, level.getServer());
        }
        helper.succeed();
    }

    private static void check(GameTestHelper h, String doll, boolean keep, int offset) {
        var level = h.getLevel();
        var profile = new GameProfile(UUID.randomUUID(), "DollTest");
        var old = new ServerPlayer(level.getServer(), level, profile, ClientInformation.createDefault());
        old.connection = new ServerGamePacketListenerImpl(level.getServer(), new Connection(PacketFlow.SERVERBOUND),
                old, CommonListenerCookie.createInitial(profile, false));
        var pos = h.absolutePos(new BlockPos(offset, 2, 1));
        old.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        var item = ModItems.ITEMS.get(doll).get();
        CuriosApi.getCuriosInventory(old).orElseThrow().getStacksHandler("doll").orElseThrow()
                .getStacks().setStackInSlot(0, new ItemStack(item));
        old.getInventory().setItem(5, new ItemStack(Items.DIAMOND, 3));
        old.getInventory().setItem(16, new ItemStack(ModItems.ITEMS.get("m_xm_").get()));
        old.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
        old.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.SHIELD));
        old.giveExperiencePoints(123);
        old.setHealth(0);
        old.die(old.damageSources().generic());
        var box = old.getBoundingBox().inflate(3);
        h.assertTrue(level.getEntitiesOfClass(ItemEntity.class, box).isEmpty() == keep, "item drops: " + doll);
        h.assertTrue(level.getEntitiesOfClass(ExperienceOrb.class, box).isEmpty() == keep, "XP orbs: " + doll);
        var replacement = new ServerPlayer(level.getServer(), level, profile, ClientInformation.createDefault());
        replacement.restoreFrom(old, false);
        h.assertTrue(replacement.getInventory().getItem(5).getCount() == (keep ? 3 : 0), "hotbar");
        h.assertTrue(replacement.getInventory().getItem(16).isEmpty() != keep, "backpack");
        h.assertTrue(replacement.getItemBySlot(EquipmentSlot.HEAD).isEmpty() != keep, "armor");
        h.assertTrue(replacement.getOffhandItem().isEmpty() != keep, "offhand");
        h.assertTrue(replacement.totalExperience == (keep ? 123 : 0)
                && replacement.experienceLevel == (keep ? old.experienceLevel : 0)
                && replacement.experienceProgress == (keep ? old.experienceProgress : 0), "experience");
        var curio = CuriosApi.getCuriosInventory(replacement).orElseThrow().getStacksHandler("doll").orElseThrow();
        h.assertTrue(curio.getStacks().getStackInSlot(0).is(item) == keep, "Curios clone: " + doll);
    }
}
