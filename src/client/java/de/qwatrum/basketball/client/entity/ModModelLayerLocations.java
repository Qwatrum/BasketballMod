package de.qwatrum.basketball.client.entity;

import de.qwatrum.basketball.Basketball;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {

    public static final ModelLayerLocation BASKETBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"), "main");
    public static final ModelLayerLocation COACH =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "coach"), "main");
}
