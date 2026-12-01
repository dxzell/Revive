package com.dxzell.revive.service;

import com.dxzell.revive.mechanic.KnockType;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

/**
 * Represents a knocked player and offers access to certain knock related information.
 *
 * @param playerUUID the id of the knocked player
 * @param knockType the knock type
 * @param armorStandUUID the uuid of the armor stand or null if knock type is not STATIC
 */
public record KnockedPlayer(UUID playerUUID, KnockType knockType, @Nullable UUID armorStandUUID) {}
