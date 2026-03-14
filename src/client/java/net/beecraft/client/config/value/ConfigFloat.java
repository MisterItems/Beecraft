package net.beecraft.client.config.value;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public class ConfigFloat extends ConfigValue {
    public final float defaultValue;
    public float value;

    public ConfigFloat(float defaultValue) {
        this.defaultValue = defaultValue;
        value = defaultValue;
    }

    @Override
    public void save(JsonWriter writer) throws IOException {
        writer.value(value);
    }

    @Override
    public void load(JsonReader reader) throws IOException {
        value = (float) reader.nextDouble();
    }

    @Override
    public boolean tryParseSet(String string) {
        if (!string.matches("[-+]?[0-9]*\\.?[0-9]+")) return false;
        value = Float.parseFloat(string);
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
