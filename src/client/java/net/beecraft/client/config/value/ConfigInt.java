package net.beecraft.client.config.value;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public class ConfigInt extends ConfigValue {
    public final int defaultValue;
    public int value;

    public ConfigInt(int defaultValue) {
        this.defaultValue = defaultValue;
        value = defaultValue;
    }

    @Override
    public void save(JsonWriter writer) throws IOException {
        writer.value(value);
    }

    @Override
    public void load(JsonReader reader) throws IOException {
        value = reader.nextInt();
    }

    @Override
    public boolean tryParseSet(String string) {
        if (!string.matches("[-+]?\\d+")) return false;
        value = Integer.parseInt(string);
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
