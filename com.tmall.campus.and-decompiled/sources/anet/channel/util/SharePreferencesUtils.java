package anet.channel.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class SharePreferencesUtils {
    public static volatile SharedPreferences corePreferences;

    public static SharedPreferences getCorePreferences(Context context) {
        if (corePreferences == null) {
            synchronized (SharePreferencesUtils.class) {
                try {
                    if (corePreferences == null) {
                        corePreferences = context.getSharedPreferences("network_core_init_config", 0);
                    }
                } finally {
                }
            }
        }
        return corePreferences;
    }
}
