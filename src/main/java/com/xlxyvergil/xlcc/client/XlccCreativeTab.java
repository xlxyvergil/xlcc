package com.xlxyvergil.xlcc.client;

import com.mojang.logging.LogUtils;
import com.xlxyvergil.xlcc.Xlcc;
import com.xlxyvergil.xlvlib.client.CreativeTabWeaponMods;
import com.xlxyvergil.xlvlib.client.LibCreativeTabs;
import com.xlxyvergil.xlvlib.registry.LibContent;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

import java.util.List;

/**
 * XLCC 创造模式物品栏：只列出定义命名空间为 {@code xlcc} 的普通改装件，
 * 宿主统一使用 XLVLib 的 {@code xlvlib:normal} / {@code xlvlib:special} 物品。
 * 核心材料、工作台、未揭示裂罅及裂罅展示样品位于 XLVLib 核心页。
 *
 * <p>页本身、页内条目排序与页间相邻位置全部交给 {@link LibCreativeTabs}：
 * 本类只在模组构造期登记「页 id + 标题/图标 + 条目收集器」，不写排序也不写
 * {@code withTabsBefore/withTabsAfter}。</p>
 */
public final class XlccCreativeTab {

    private static final Logger LOGGER = LogUtils.getLogger();

    public static final int ENTRY_COUNT = 126;

    public static final ResourceLocation TAB_ID = ResourceLocation.fromNamespaceAndPath(Xlcc.MODID, "tacz_curio_tab");

    public static final ResourceKey<CreativeModeTab> TAB_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, TAB_ID);

    private XlccCreativeTab() {
    }

    private static ItemStack iconStack() {
        return new ItemStack(LibContent.RIFT_SILVER.get());
    }

    /** 在 {@link Xlcc} 构造期调用：把本页登记进 XLVLib 的统一创造页表。 */
    public static void register() {
        LibCreativeTabs.register(TAB_ID,
                builder -> builder
                        .title(Component.translatable("itemGroup.xlcc.tacz_curio_tab"))
                        .icon(XlccCreativeTab::iconStack),
                XlccCreativeTab::entries);
        LOGGER.info("创造模式物品栏已登记到 XLVLib: {} ({} 个条目)", TAB_ID, ENTRY_COUNT);
    }

    private static List<ItemStack> entries() {
        return CreativeTabWeaponMods.cardStacks("xlcc/",
                new Item[]{LibContent.NORMAL.get(), LibContent.SPECIAL.get()});
    }
}
