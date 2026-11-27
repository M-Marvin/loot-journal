package dev.obscuria.lootjournal.client.registry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Lifecycle;
import net.minecraft.core.MappedRegistry;
import dev.obscuria.lootjournal.LootJournal;
import dev.obscuria.lootjournal.client.themes.Theme;
import dev.obscuria.lootjournal.client.themes.match.PickupMatch;
import dev.obscuria.lootjournal.client.themes.styles.PickupStyle;
import dev.obscuria.lootjournal.client.themes.styles.banners.PickupBanner;
import dev.obscuria.lootjournal.client.themes.styles.icons.PickupIcon;
import dev.obscuria.lootjournal.client.themes.styles.icons.effects.IconEffect;
import dev.obscuria.lootjournal.client.themes.styles.panels.PickupPanel;
import dev.obscuria.lootjournal.client.themes.variables.Variable;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public final class LootJournalRegistries {

    public static final Registry<MapCodec<? extends Variable<?>>> THEME_VARIABLE_TYPE = createRegistry(Key.THEME_VARIABLE_TYPE);
    public static final Registry<MapCodec<? extends PickupPanel>> PICKUP_PANEL_TYPE = createRegistry(Key.PICKUP_PANEL_TYPE);
    public static final Registry<MapCodec<? extends PickupBanner>> PICKUP_BANNER_TYPE = createRegistry(Key.PICKUP_BANNER_TYPE);
    public static final Registry<MapCodec<? extends PickupIcon>> PICKUP_ICON_TYPE = createRegistry(Key.PICKUP_ICON_TYPE);
    public static final Registry<MapCodec<? extends PickupMatch>> PICKUP_MATCH_TYPE = createRegistry(Key.PICKUP_MATCH_TYPE);
    public static final Registry<MapCodec<? extends IconEffect>> ICON_EFFECT_TYPE = createRegistry(Key.ICON_EFFECT_TYPE);

    public static final class Resource {

        public static final ResourceRegistry<PickupStyle> PICKUP_STYLE = new ResourceRegistry<>("style");
        public static final ResourceRegistry<Theme> THEME = new ResourceRegistry<>("theme");
    }

    public static final class Key {

        public static final ResourceKey<Registry<MapCodec<? extends Variable<?>>>> THEME_VARIABLE_TYPE = create("theme_variable_type");
        public static final ResourceKey<Registry<MapCodec<? extends PickupPanel>>> PICKUP_PANEL_TYPE = create("pickup_panel_type");
        public static final ResourceKey<Registry<MapCodec<? extends PickupBanner>>> PICKUP_BANNER_TYPE = create("pickup_banner_type");
        public static final ResourceKey<Registry<MapCodec<? extends PickupIcon>>> PICKUP_ICON_TYPE = create("pickup_icon_type");
        public static final ResourceKey<Registry<MapCodec<? extends PickupMatch>>> PICKUP_MATCH_TYPE = create("pickup_match_type");
        public static final ResourceKey<Registry<MapCodec<? extends IconEffect>>> ICON_EFFECT_TYPE = create("icon_effect_type");

        private static <T> ResourceKey<Registry<T>> create(String name) {
            return ResourceKey.createRegistryKey(LootJournal.identifier(name));
        }
    }

    public static void init() {
        Variable.bootstrap(new BootstrapContext<>(THEME_VARIABLE_TYPE, LootJournal::identifier));
        PickupPanel.bootstrap(new BootstrapContext<>(PICKUP_PANEL_TYPE, LootJournal::identifier));
        PickupBanner.bootstrap(new BootstrapContext<>(PICKUP_BANNER_TYPE, LootJournal::identifier));
        PickupIcon.bootstrap(new BootstrapContext<>(PICKUP_ICON_TYPE, LootJournal::identifier));
        PickupMatch.bootstrap(new BootstrapContext<>(PICKUP_MATCH_TYPE, LootJournal::identifier));
        IconEffect.bootstrap(new BootstrapContext<>(ICON_EFFECT_TYPE, LootJournal::identifier));
        for (var registry : java.util.List.of(THEME_VARIABLE_TYPE, PICKUP_PANEL_TYPE, PICKUP_BANNER_TYPE,
                PICKUP_ICON_TYPE, PICKUP_MATCH_TYPE, ICON_EFFECT_TYPE)) {
            registry.freeze();
        }
    }

    private static <T> Registry<T> createRegistry(ResourceKey<Registry<T>> key) {
        return new MappedRegistry<>(key, Lifecycle.stable());
    }
}
