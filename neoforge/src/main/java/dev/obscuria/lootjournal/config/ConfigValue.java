package dev.obscuria.lootjournal.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Thin wrapper over a Forge Config API Port value. */
public final class ConfigValue<T> {

    private final ModConfigSpec.ConfigValue<T> handle;

    ConfigValue(ModConfigSpec.ConfigValue<T> handle) {
        this.handle = handle;
    }

    public String name() {
        return String.join(".", handle.getPath());
    }

    public T get() {
        return handle.get();
    }

    public T getDefault() {
        return handle.getDefault();
    }

    public void set(T value) {
        handle.set(value);
    }

    public void save() {
        handle.save();
    }
}
