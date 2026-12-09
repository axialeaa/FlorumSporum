package com.axialeaa.florumsporum.registry;

import com.axialeaa.florumsporum.FlorumSporum;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleEvents;
import net.minecraft.SharedConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import org.jspecify.annotations.Nullable;

public final class ModGameRules {

    public static final GameRuleCategory CATEGORY = GameRuleCategory.register(FlorumSporum.id("main"));

    public static final GameRule<Double> GROWTH_CHANCE = register(
		GameRuleBuilder.forDouble(0.1).range(0.0, 1.0),
		"spore_blossom_growth_chance",
		null
	);

    public static final GameRule<Integer> UNFURL_INTERVAL = register(
		GameRuleBuilder.forInteger(10).minValue(1),
		"spore_blossom_unfurl_interval",
		null
	);

    public static final GameRule<Integer> ENTITY_CHECK_INTERVAL = register(
		GameRuleBuilder.forInteger(SharedConstants.TICKS_PER_SECOND * 3).minValue(1),
		"spore_blossom_entity_check_interval",
		null
	);

	private ModGameRules() {}

    public static void init() {
		registerWithAttachment(
			GameRuleBuilder.forBoolean(true),
			"spore_particle_raycasting",
			ModAttachmentTypes.SPORE_PARTICLE_RAYCASTING
		);
	}

	private static <T> void registerWithAttachment(GameRuleBuilder<T> builder, String path, AttachmentType<T> attachmentType) {
		register(builder, path, (value, server) -> {
			for (ServerLevel level : server.getAllLevels())
				level.setAttached(attachmentType, value);
		});
	}

	private static <T> GameRule<T> register(GameRuleBuilder<T> builder, String path, GameRuleEvents.@Nullable ValueUpdate<T> onValueChanged) {
		GameRule<T> gameRule = builder.category(CATEGORY).buildAndRegister(FlorumSporum.id(path));

		if (onValueChanged != null)
			GameRuleEvents.changeCallback(gameRule).register(onValueChanged);

		return gameRule;
	}

}
