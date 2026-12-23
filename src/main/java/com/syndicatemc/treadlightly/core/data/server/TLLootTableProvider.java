package com.syndicatemc.treadlightly.core.data.server;

import com.google.common.collect.ImmutableList;
import com.syndicatemc.treadlightly.common.block.LitterBlock;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLLootTableProvider extends LootTableProvider {
    public TLLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, BuiltInLootTables.all(), ImmutableList.of(
                new LootTableProvider.SubProviderEntry(TLBlockLoot::new, LootContextParamSets.BLOCK)
        ), provider);
    }

    @Override
    protected void validate(WritableRegistry<LootTable> registry, ValidationContext context, ProblemReporter.Collector collector) {}


    public static class TLBlockLoot extends BlockLootSubProvider {
        private static final Set<Item> EXPLOSION_RESISTANT = Stream.of(Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX).map(ItemLike::asItem).collect(Collectors.toSet());

        protected TLBlockLoot(HolderLookup.Provider provider) {
            super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags(), provider);
        }

        @Override
        public void generate() {
            this.add(SHORTER_GRASS.get(), this::createGrassDrops);
            this.add(CUT_GRASS.get(), this::createGrassDrops);
            this.add(SHORT_DRY_GRASS.get(), this::createGrassDrops);
            this.add(TALL_DRY_GRASS.get(), this::createGrassDrops);

            this.add(LEAF_LITTER.get(), this::createLitterDrops);
            this.add(DRY_LEAF_LITTER.get(), this::createLitterDrops);
            this.add(PINE_PILE.get(), this::createLitterDrops);

            this.add(BAMBOO_SHOOTS.get(), this::createShootDrops);

            this.add(BUSH.get(), block -> this.createShearsDispatchTable(block,
                            this.applyExplosionDecay(block,
                                    LootItem.lootTableItem(Items.STICK).apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                            )
                    )
            );
            this.add(WHEATGRASS.get(), this::createWheatgrassDrops);

            this.add(CUT_SPORE_SPROUTS.get(), this::createSporeSproutDrops);
            this.add(SHORT_SPORE_SPROUTS.get(), this::createSporeSproutDrops);
            this.add(TALL_SPORE_SPROUTS.get(), this::createSporeSproutDrops);

            this.add(ECHINACEA.get(), block -> this.createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

            //drop self
            for (DeferredBlock<Block> object : new DeferredBlock[]{
                    MARIGOLD, ROSE,
                    MOREL, CHANTERELLE,

                    COBBLED_ANDESITE, COBBLED_ANDESITE_STAIRS, COBBLED_ANDESITE_WALL,
                    COBBLED_DIORITE, COBBLED_DIORITE_STAIRS, COBBLED_DIORITE_WALL,
                    COBBLED_GRANITE, COBBLED_GRANITE_STAIRS, COBBLED_GRANITE_WALL,
                    COBBLED_MALACHITE, COBBLED_MALACHITE_STAIRS, COBBLED_MALACHITE_WALL,
                    COBBLED_TUFF, COBBLED_TUFF_STAIRS, COBBLED_TUFF_WALL,

                    ANDESITE_BRICKS, ANDESITE_BRICK_STAIRS, ANDESITE_BRICK_WALL,
                    DIORITE_BRICKS, DIORITE_BRICK_STAIRS, DIORITE_BRICK_WALL,
                    GRANITE_BRICKS, GRANITE_BRICK_STAIRS, GRANITE_BRICK_WALL,
                    MALACHITE_BRICKS, MALACHITE_BRICK_STAIRS, MALACHITE_BRICK_WALL,

                    ANDESITE_TILES, ANDESITE_TILE_STAIRS, ANDESITE_TILE_WALL,
                    DIORITE_TILES, DIORITE_TILE_STAIRS, DIORITE_TILE_WALL,
                    GRANITE_TILES, GRANITE_TILE_STAIRS, GRANITE_TILE_WALL,
                    MALACHITE_TILES, MALACHITE_TILE_STAIRS, MALACHITE_TILE_WALL,
                    TUFF_TILES, TUFF_TILE_STAIRS, TUFF_TILE_WALL,

                    MALACHITE, MALACHITE_STAIRS, MALACHITE_WALL,
                    POLISHED_MALACHITE, POLISHED_MALACHITE_STAIRS, POLISHED_MALACHITE_WALL,

                    ANDESITE_SPELEOTHEM
            }) {
                this.dropSelf(object.get());
            }

            for (DeferredBlock<Block> object : new DeferredBlock[]{
                    COBBLED_ANDESITE_SLAB, COBBLED_DIORITE_SLAB, COBBLED_GRANITE_SLAB, COBBLED_MALACHITE_SLAB, COBBLED_TUFF_SLAB,
                    ANDESITE_BRICK_SLAB, DIORITE_BRICK_SLAB, GRANITE_BRICK_SLAB, MALACHITE_BRICK_SLAB,
                    ANDESITE_TILE_SLAB, DIORITE_TILE_SLAB, GRANITE_TILE_SLAB, MALACHITE_TILE_SLAB, TUFF_TILE_SLAB,

                    MALACHITE_SLAB, POLISHED_MALACHITE_SLAB
            }) {
                this.add(object.get(), this::createSlabItemTable);
            }

            this.add(PEBBLES.get(), this::createPebbleDrops);
            this.add(ANDESITE_PEBBLES.get(), this::createPebbleDrops);
            this.add(DIORITE_PEBBLES.get(), this::createPebbleDrops);
            this.add(GRANITE_PEBBLES.get(), this::createPebbleDrops);
            this.add(MALACHITE_PEBBLES.get(), this::createPebbleDrops);
            this.add(TUFF_PEBBLES.get(), this::createPebbleDrops);

            this.add(POTTED_MARIGOLD.get(), this.createPotFlowerItemTable(MARIGOLD));
            this.add(POTTED_ROSE.get(), this.createPotFlowerItemTable(ROSE));
        }

        @Override
        public Iterable<Block> getKnownBlocks() {
            return BuiltInRegistries.BLOCK.stream().filter(block -> BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(TreadLightly.MOD_ID)).collect(Collectors.toSet());
        }

        public LootTable.Builder createLitterDrops(Block litterBlock) {
            return LootTable.lootTable().withPool(
                    LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(HAS_SHEARS)
                            .add(this.applyExplosionDecay(litterBlock, LootItem.lootTableItem(litterBlock).apply(
                                    IntStream.rangeClosed(1, 4).boxed().toList(),
                                    (count) -> SetItemCountFunction.setCount(ConstantValue.exactly(count)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(litterBlock).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(LitterBlock.AMOUNT, count))))))
            );
        }

        public LootTable.Builder createPebbleDrops(Block litterBlock) {
            return LootTable.lootTable().withPool(
                    LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                            .add(this.applyExplosionDecay(litterBlock, LootItem.lootTableItem(litterBlock).apply(
                                    IntStream.rangeClosed(1, 4).boxed().toList(),
                                    (count) -> SetItemCountFunction.setCount(ConstantValue.exactly(count)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(litterBlock).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(LitterBlock.AMOUNT, count))))))
            );
        }

        public LootTable.Builder createShootDrops(Block shootBlock) {
            return LootTable.lootTable().withPool(
                    LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                            .add(this.applyExplosionDecay(shootBlock, LootItem.lootTableItem(Items.BAMBOO).apply(
                                    IntStream.rangeClosed(1, 4).boxed().toList(),
                                    (count) -> SetItemCountFunction.setCount(ConstantValue.exactly(count)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(shootBlock).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(LitterBlock.AMOUNT, count))))))
            );
        }

        @Override
        protected LootTable.Builder createGrassDrops(Block block) {
            HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
            return this.createShearsDispatchTable(block, this.applyExplosionDecay(block, (LootItem.lootTableItem(TLItems.GRASS_SEEDS).when(LootItemRandomChanceCondition.randomChance(0.125F))).apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 2))));
        }

        protected LootTable.Builder createSporeSproutDrops(Block block) {
            HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
            return this.createShearsDispatchTable(block, this.applyExplosionDecay(block, (LootItem.lootTableItem(TLItems.MYCELIUM_SPORES).when(LootItemRandomChanceCondition.randomChance(0.125F))).apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 2))));
        }

        protected LootTable.Builder createTallSporeSproutDrops(Block block, Block sheared) {
            LootPoolEntryContainer.Builder<?> builder = LootItem.lootTableItem(sheared).apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F))).when(HAS_SHEARS).otherwise(this.applyExplosionCondition(block, LootItem.lootTableItem(TLItems.MYCELIUM_SPORES))).when(LootItemRandomChanceCondition.randomChance(0.125F));
            return LootTable.lootTable().withPool(LootPool.lootPool().add(builder).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER))).when(LocationCheck.checkLocation(net.minecraft.advancements.critereon.LocationPredicate.Builder.location().setBlock(net.minecraft.advancements.critereon.BlockPredicate.Builder.block().of(block).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER))), new BlockPos(0, 1, 0)))).withPool(LootPool.lootPool().add(builder).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER))).when(LocationCheck.checkLocation(net.minecraft.advancements.critereon.LocationPredicate.Builder.location().setBlock(net.minecraft.advancements.critereon.BlockPredicate.Builder.block().of(block).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER))), new BlockPos(0, -1, 0))));
        }

        protected LootTable.Builder createWheatgrassDrops(Block block) {
            HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
            return this.createShearsDispatchTable(block, this.applyExplosionDecay(block, (LootItem.lootTableItem(Items.WHEAT_SEEDS).when(LootItemRandomChanceCondition.randomChance(0.5F))).apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 2))));
        }
    }
}
