package net.beecraft.client.config.value;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public class ConfigHex extends ConfigValue {
    public final int defaultValue;
    public int value;

    public ConfigHex(int defaultValue) {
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
        if (!string.matches("[a-fA-F0-9]{1,8}")) return false;
        value = Integer.parseUnsignedInt(string, 16);
        return true;
    }

    @Override
    public void reset() {
        value = defaultValue;
    }

    @Override
    public String asString() {
        return Integer.toHexString(value);
    }
}
