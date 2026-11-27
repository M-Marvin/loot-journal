package dev.obscuria.lootjournal.config;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.HashSet;
import java.util.List;
import java.util.function.Supplier;

/** Builds the client TOML config through Forge Config API Port (same file format as before). */
public final class ConfigSpecBuilder {

    private final String fileName;
    private final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
    private final HashSet<ConfigValue<?>> values = new HashSet<>();

    private ConfigSpecBuilder(String fileName) {
        this.fileName = fileName;
    }

    public static ConfigSpecBuilder create(String fileName) {
        return new ConfigSpecBuilder(fileName);
    }

    public ConfigSpecBuilder comment(String... lines) {
        builder.comment(lines);
        return this;
    }

    public ConfigValue<Boolean> defineBoolean(String name, boolean defaultValue) {
        return wrap(builder.define(name, defaultValue));
    }

    public ConfigValue<Integer> defineInt(String name, int defaultValue, int min, int max) {
        return wrap(builder.defineInRange(name, defaultValue, min, max, Integer.class));
    }

    public ConfigValue<Double> defineDouble(String name, double defaultValue, double min, double max) {
        return wrap(builder.defineInRange(name, defaultValue, min, max, Double.class));
    }

    public ConfigValue<String> defineString(String name, String defaultValue) {
        return wrap(builder.define(name, defaultValue));
    }

    public <T extends Enum<T>> ConfigValue<T> DefineEnum(String name, T defaultValue) {
        return wrap(builder.defineEnum(name, defaultValue));
    }

    public <T> ConfigValue<List<? extends T>> defineList(String name, List<T> defaultValue, Supplier<T> newElement) {
        return wrap(builder.defineList(name, defaultValue, newElement, it -> it != null));
    }

    public HashSet<ConfigValue<?>> buildClient(String modId) {
        ConfigRegistry.INSTANCE.register(modId, ModConfig.Type.CLIENT, builder.build(), fileName);
        return values;
    }

    private <T> ConfigValue<T> wrap(ModConfigSpec.ConfigValue<T> handle) {
        var value = new ConfigValue<>(handle);
        values.add(value);
        return value;
    }
}
