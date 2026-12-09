package cc.unilock.sortedenchantments;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

public class SortedEnchantmentsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean enable = true;
    public boolean enableBooks = false;
    public boolean sortCursesBelow = true;

    public static SortedEnchantmentsConfig load(File file) {
        SortedEnchantmentsConfig cfg = null;
        if (file.exists() && file.isFile()) {
            try (
                    FileInputStream fis = new FileInputStream(file);
                    InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
                    BufferedReader reader = new BufferedReader(isr)
            ) {
                cfg = GSON.fromJson(reader, SortedEnchantmentsConfig.class);
            } catch (IOException | JsonParseException e) {
                SortedEnchantments.LOGGER.warn("Failed to read sorted_enchantments.json, using defaults", e);
            }
        }
        if (cfg == null) {
            cfg = new SortedEnchantmentsConfig();
        }
        cfg.save(file);
        return cfg;
    }

    public void save(File file) {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try (
                FileOutputStream fos = new FileOutputStream(file);
                Writer writer = new OutputStreamWriter(fos, StandardCharsets.UTF_8)
        ) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            SortedEnchantments.LOGGER.warn("Failed to write sorted_enchantments.json", e);
        }
    }
}
