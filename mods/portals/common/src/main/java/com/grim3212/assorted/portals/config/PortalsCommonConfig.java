package com.grim3212.assorted.portals.config;

import com.grim3212.assorted.lib.config.ConfigurationType;
import com.grim3212.assorted.lib.config.IConfigurationBuilder;
import com.grim3212.assorted.lib.platform.Services;
import com.grim3212.assorted.portals.Constants;
import com.grim3212.assorted.portals.common.block.VoidPortalShape;

import java.util.function.Supplier;

public class PortalsCommonConfig {

    public final Supplier<Integer> voidPortalMaxSize;

    public PortalsCommonConfig() {
        final IConfigurationBuilder builder = Services.CONFIG.createBuilder(ConfigurationType.NOT_SYNCED, Constants.MOD_ID + "-common");

        voidPortalMaxSize = builder.defineInteger("voidPortal.maxSize", VoidPortalShape.DEFAULT_MAX_SIZE, VoidPortalShape.MIN_SIZE, VoidPortalShape.SIZE_LIMIT, "The most blocks wide or tall the opening of a void portal can be.");

        builder.setup();
    }
}
