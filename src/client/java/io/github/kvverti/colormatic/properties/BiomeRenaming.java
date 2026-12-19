/*
 * Colormatic
 * Copyright (C) 2021  Thalia Nero
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * As an additional permission, when conveying the Corresponding Source of an
 * object code form of this work, you may exclude the Corresponding Source for
 * "Minecraft" by Mojang Studios, AB.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package io.github.kvverti.colormatic.properties;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import io.github.kvverti.colormatic.Colormatic;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

import net.minecraft.util.Identifier;

/**
 * Keeps track of renamed and removed biomes so outdated resource packs can be warned and converted.
 */
public final class BiomeRenaming {

    private static final Logger log = LogManager.getLogger(Colormatic.MODID);

    private static final Set<Identifier> REMOVED_BIOMES = createRemovedBiomeSet();

    private static final Map<Identifier, Identifier> RENAMED_BIOMES = createRenamedBiomeMap();

    /**
     * Updates the given biome ID taking biome renames and removals into account.
     *
     * @param biomeId The possibly outdated biome ID.
     * @return The updated biome ID, or null if the biome was removed.
     */
    @Nullable
    public static Identifier updateName(Identifier biomeId, Identifier context) {
        if(REMOVED_BIOMES.contains(biomeId)) {
            log.warn("{}: Biome ID '{}' no longer exists and should be removed", context, biomeId);
            return null;
        }
        var renamed = RENAMED_BIOMES.get(biomeId);
        if(renamed != null) {
            log.warn("{}: Biome ID '{}' has been renamed to '{}' and should be updated", context, biomeId, renamed);
            return renamed;
        }
        return biomeId;
    }


    private static Set<Identifier> createRemovedBiomeSet() {
        var set = new HashSet<Identifier>();
        set.add(Identifier.of("snowy_taiga_mountains"));
        set.add(Identifier.of("giant_tree_taiga_hills"));
        set.add(Identifier.of("taiga_hills"));
        set.add(Identifier.of("modified_gravelly_mountains"));
        set.add(Identifier.of("desert_hills"));
        set.add(Identifier.of("snowy_taiga_hills"));
        set.add(Identifier.of("jungle_hills"));
        set.add(Identifier.of("mushroom_field_shore"));
        set.add(Identifier.of("shattered_savanna_plateau"));
        set.add(Identifier.of("mountain_edge"));
        set.add(Identifier.of("wooded_hills"));
        set.add(Identifier.of("bamboo_jungle_hills"));
        set.add(Identifier.of("modified_wooded_badlands_plateau"));
        set.add(Identifier.of("desert_lakes"));
        set.add(Identifier.of("dark_forest_hills"));
        set.add(Identifier.of("birch_forest_hills"));
        set.add(Identifier.of("modified_badlands_plateau"));
        set.add(Identifier.of("badlands_plateau"));
        set.add(Identifier.of("modified_jungle_edge"));
        set.add(Identifier.of("giant_spruce_taiga_hills"));
        set.add(Identifier.of("swamp_hills"));
        set.add(Identifier.of("modified_jungle"));
        set.add(Identifier.of("tall_birch_hills"));
        set.add(Identifier.of("snowy_mountains"));
        set.add(Identifier.of("deep_warm_ocean"));
        return set;
    }

    private static Map<Identifier, Identifier> createRenamedBiomeMap() {
        var map = new HashMap<Identifier, Identifier>();
        map.put(Identifier.of("mountains"), Identifier.of("windswept_hills"));
        map.put(Identifier.of("snowy_tundra"), Identifier.of("snowy_plains"));
        map.put(Identifier.of("jungle_edge"), Identifier.of("sparse_jungle"));
        map.put(Identifier.of("stone_shore"), Identifier.of("stony_shore"));
        map.put(Identifier.of("giant_tree_taiga"), Identifier.of("old_growth_pine_taiga"));
        map.put(Identifier.of("wooded_mountains"), Identifier.of("windswept_forest"));
        map.put(Identifier.of("wooded_badlands_plateau"), Identifier.of("wooded_badlands"));
        map.put(Identifier.of("gravelly_mountains"), Identifier.of("windswept_gravelly_hills"));
        map.put(Identifier.of("tall_birch_forest"), Identifier.of("old_growth_birch_forest"));
        map.put(Identifier.of("giant_spruce_taiga"), Identifier.of("old_growth_spruce_taiga"));
        map.put(Identifier.of("shattered_savanna"), Identifier.of("windswept_savanna"));
        return map;
    }
}
