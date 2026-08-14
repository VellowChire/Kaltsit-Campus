package com.taobao.analysis.util;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class Switcher {
    public static Boolean envEnable;
    public static Boolean fullTraceEnable;
    public static Boolean fullTraceV3Enable;
    public static Boolean loadVisualEnable;
    public static Boolean profileTraceXEnable;

    public static boolean isFullTraceEnable() {
        Boolean bool = fullTraceEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zExists = new File("/data/local/tmp/.falco_full_trace").exists();
        fullTraceEnable = new Boolean(zExists);
        return zExists;
    }

    public static boolean isLocalFullTraceV3Enable() {
        Boolean bool = fullTraceV3Enable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zExists = new File("/data/local/tmp/.falco_full_trace_v3").exists();
        fullTraceV3Enable = new Boolean(zExists);
        return zExists;
    }

    public static boolean isLocalLoadVisualEnable() {
        Boolean bool = loadVisualEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zExists = new File("/data/local/tmp/.falco_load_visual").exists();
        loadVisualEnable = new Boolean(zExists);
        return zExists;
    }

    public static boolean isFalcoTraceEnable() {
        Boolean bool = profileTraceXEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zExists = new File("/data/local/tmp/.trace_falco").exists();
        profileTraceXEnable = new Boolean(zExists);
        return zExists;
    }

    public static boolean isLocalEnvEnable() {
        Boolean bool = envEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zExists = new File("/data/local/tmp/.falco_env_enable").exists();
        envEnable = new Boolean(zExists);
        return zExists;
    }
}
