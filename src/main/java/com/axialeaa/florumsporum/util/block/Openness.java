package com.axialeaa.florumsporum.util.block;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

import static com.axialeaa.florumsporum.util.block.SporeBlossomProperties.getAge;

public enum Openness implements StringRepresentable {

    CLOSED, AJAR, PARTIAL, FULL;

    @Override
    @NonNull
    public String getSerializedName() {
        return this.name().toLowerCase(Locale.ROOT);
    }

	static Openness maxForAge(BlockState state) {
		return values()[getAge(state)];
	}

}
