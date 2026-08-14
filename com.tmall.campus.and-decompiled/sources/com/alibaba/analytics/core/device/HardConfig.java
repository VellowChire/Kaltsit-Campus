package com.alibaba.analytics.core.device;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class HardConfig {
    public static final String GLOBAL_PERSISTENT_CONFIG_DIR = ".UTSystemConfig" + File.separator + "Global";

    public static PersistentConfiguration getDevicePersistentConfig(Context context) {
        if (context != null) {
            return new PersistentConfiguration(context, GLOBAL_PERSISTENT_CONFIG_DIR, "Alvin3", false, true);
        }
        return null;
    }

    public static PersistentConfiguration getNewDevicePersistentConfig(Context context) {
        if (context != null) {
            return new PersistentConfiguration(context, GLOBAL_PERSISTENT_CONFIG_DIR, "UTCommon", false, true);
        }
        return null;
    }
}
