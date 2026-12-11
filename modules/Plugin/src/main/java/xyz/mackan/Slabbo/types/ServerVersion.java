package xyz.mackan.Slabbo.types;

import org.bukkit.Bukkit;


import org.bukkit.Bukkit;

import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class ServerVersion {
    private static final int[] current = parse(Bukkit.getBukkitVersion());

    private static int[] parse (String version) {
        String[] parts = version.split("-")[0].split("\\.");

        int[] parsed = new int[3];

        for (int i = 0; i < Math.min(3, parts.length); i++) {
            if (!parts[i].matches("\\d+")) break;

            parsed[i] = Integer.parseInt(parts[i]);
        }

        return parsed;
    }

    public static boolean isSameOrLater (int major, int minor, int patch) {
        int[] target = { major, minor, patch };

        for (int i = 0; i < 3; i++) {
            if (current[i] != target[i]) return current[i] > target[i];
        }

        return true;
    }

    public static String getLegacyVersion () {
        String packageName = Bukkit.getServer().getClass().getPackage().getName();
        String version = packageName.substring(packageName.lastIndexOf('.') + 1);

        if (!version.matches("v\\d+_\\d+_R\\d+")) {
            throw new IllegalStateException("Unsupported legacy server version: " + packageName);
        }

        return version;
    }
}
