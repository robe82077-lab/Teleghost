package org.telegram.mod;

import android.content.SharedPreferences;
import org.telegram.messenger.MessagesController;

public class GhostMode {
    public static final String READ = "ghost_dont_read";
    public static final String TYPING = "ghost_dont_type";
    public static final String ONLINE = "ghost_hide_online";

    private static SharedPreferences prefs() {
        return MessagesController.getGlobalMainSettings();
    }

    public static boolean get(String key) {
        return prefs().getBoolean(key, false);
    }

    public static boolean toggle(String key) {
        boolean value = !get(key);
        prefs().edit().putBoolean(key, value).apply();
        return value;
    }
}
