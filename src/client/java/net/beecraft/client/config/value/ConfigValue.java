package net.beecraft.client.config.value;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public abstract class ConfigValue {
    public abstract void save(JsonWriter writer) throws IOException;

    public abstract void load(JsonReader reader) throws IOException;

    public abstract boolean tryParseSet(String string);

    public abstract void reset();

    public abstract String asString();
}
