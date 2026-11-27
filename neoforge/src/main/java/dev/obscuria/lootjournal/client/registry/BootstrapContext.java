package dev.obscuria.lootjournal.client.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import java.util.function.Function;
import java.util.function.Supplier;

/** Registers entries into one of Loot Journal's client-side codec registries. */
public record BootstrapContext<T>(Registry<T> registry, Function<String, Identifier> identifier) {

    public void register(String name, Supplier<? extends T> value) {
        Registry.register(registry, identifier.apply(name), value.get());
    }
}
