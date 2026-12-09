package com.axialeaa.florumsporum.datagen.provider;

import com.axialeaa.florumsporum.FlorumSporum;
import com.axialeaa.florumsporum.util.block.Openness;

import com.axialeaa.florumsporum.util.block.SporeBlossomProperties;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public final class SporeBlossomModels {

    private static final TextureSlot FLOWER_TEXTURE_KEY = TextureSlot.create("flower");

    private static final int IDENTIFIER_COUNT = SporeBlossomProperties.GROWTH_STAGE_COUNT * Openness.values().length;
    private static final Identifier[] IDENTIFIERS = new Identifier[IDENTIFIER_COUNT];

	private SporeBlossomModels() {}

	public static Identifier getId(int age, Openness openness) {
        return IDENTIFIERS[getIdArrayIndex(age, openness)];
    }

    private static void setId(int age, Openness openness, Identifier id) {
        IDENTIFIERS[getIdArrayIndex(age, openness)] = id;
    }

    private static int getIdArrayIndex(int age, Openness openness) {
        return age * SporeBlossomProperties.GROWTH_STAGE_COUNT + openness.ordinal();
    }

    public static void setIds(BlockModelGenerators generators) {
        for (int age = 0; age <= SporeBlossomProperties.MAX_AGE; age++) {
            for (Openness openness : Openness.values())
                setId(age, openness, upload(generators, age, openness));
        }
    }

    private static Identifier upload(BlockModelGenerators generators, int age, Openness openness) {
        ModelTemplate template = template(openness);
        TextureMapping mapping = new TextureMapping().put(FLOWER_TEXTURE_KEY, getMaterial(age));

        return template.create(
			getPrefixedBlockId(openness.getSerializedName() + "/stage_" + age),
			mapping,
			generators.modelOutput
		);
    }

    private static ModelTemplate template(Openness openness) {
        String suffix = '_' + openness.getSerializedName();
        Identifier id = getPrefixedBlockId("template_spore_blossom" + suffix);

        return new ModelTemplate(Optional.of(id), Optional.of(suffix), FLOWER_TEXTURE_KEY);
    }

    private static Identifier getPrefixedBlockId(String path) {
        return FlorumSporum.id(path).withPrefix("block/");
    }

	private static Material getMaterial(int age) {
		if (age == SporeBlossomProperties.MAX_AGE)
			return TextureMapping.getBlockTexture(Blocks.SPORE_BLOSSOM);

		return new Material(getPrefixedBlockId("spore_blossom_stage_" + age));
	}

}
