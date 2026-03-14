package net.beecraft.client.config.value;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.util.Locale;

public class ConfigBoolean extends ConfigValue {
    public final boolean defaultValue;
    public boolean value;

    public ConfigBoolean(boolean defaultValue) {
        this.defaultValue = defaultValue;
        value = defaultValue;
    }

    @Override
    public void save(JsonWriter writer) throws IOException {
        writer.value(value);
    }

    @Override
    public void load(JsonReader reader) throws IOException {
        value = reader.nextBoolean();
    }

    @Override
    public boolean tryParseSet(String string) {
        string = string.toLowerCase(Locale.ROOT);
        if (!string.matches("true|false")) return false;
        value = Boolean.parseBoolean(string);
        return true;
    }

    @Override
    public void reset() {
        value = defaultValue;
    }

    @Override
    public String asString() {
        return String.valueOf(value);
    }
}
