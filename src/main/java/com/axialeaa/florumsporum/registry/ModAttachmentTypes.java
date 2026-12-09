package com.axialeaa.florumsporum.registry;

import com.axialeaa.florumsporum.FlorumSporum;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.function.Consumer;

public final class ModAttachmentTypes {

	public static final AttachmentType<Boolean> SPORE_PARTICLE_RAYCASTING = register(
		"spore_particle_raycasting",
		builder -> builder
			.initializer(() -> true)
			.persistent(Codec.BOOL)
			.syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
	);

	private ModAttachmentTypes() {}

	public static void init() {}

	private static <T> AttachmentType<T> register(String path, Consumer<AttachmentRegistry.Builder<T>> builder) {
		return AttachmentRegistry.create(FlorumSporum.id(path), builder);
	}

}