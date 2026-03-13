package net.beecraft.client.config;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap;
import net.beecraft.Beecraft;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Path;
import java.util.Map;

public class BeecraftConfig {
    public Object2ObjectAVLTreeMap<String, ConfigValue> values = new Object2ObjectAVLTreeMap<>();
    public ConfigFloat beeScale = floatValue("bee_scale", 1.0F);

    private ConfigFloat floatValue(String name, float defaultValue) {
        ConfigFloat configFloat = new ConfigFloat(defaultValue);
        values.put(name, configFloat);
        return configFloat;
    }

    public Path defaultPath() {
        return Path.of(FabricLoader.getInstance().getConfigDir().toString(), Beecraft.MOD_ID + ".json");
    }

    public void save(Writer writer) {
        Gson gson = new Gson();
        try (JsonWriter jsonWriter = gson.newJsonWriter(writer)) {
            jsonWriter.beginObject();
            for (Map.Entry<String, ConfigValue> entry : values.entrySet()) {
                jsonWriter.name(entry.getKey());
                entry.getValue().save(jsonWriter);
            }
            jsonWriter.endObject();
        } catch (IOException ignored) {
        }
    }

    public void load(Reader reader) {
        Gson gson = new Gson();
        try (JsonReader jsonReader = gson.newJsonReader(reader)) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String name = jsonReader.nextName();
                ConfigValue configValue = values.get(name);
                if (configValue != null) configValue.load(jsonReader);
            }
            jsonReader.endObject();
        } catch (IOException ignored) {
        }
    }
}
