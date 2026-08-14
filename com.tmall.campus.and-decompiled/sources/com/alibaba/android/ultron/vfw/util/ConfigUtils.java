package com.alibaba.android.ultron.vfw.util;

import android.content.Context;
import com.taobao.android.AliConfigInterface;
import com.taobao.android.AliConfigServiceFetcher;
import com.taobao.android.ultron.utils.DebugUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigUtils {
    public static AliConfigInterface mInterface = AliConfigServiceFetcher.getConfigService();
    public static boolean sForceDownloadRefresh = false;

    public static boolean downloadRefresh(Context context) {
        if (DebugUtils.isDebuggable(context) && sForceDownloadRefresh) {
            return true;
        }
        AliConfigInterface aliConfigInterface = mInterface;
        if (aliConfigInterface == null) {
            return false;
        }
        return Boolean.TRUE.toString().equals(aliConfigInterface.getConfig("newUltron_container", "downloadRefresh", "true"));
    }

    public static boolean disableScrollVisibilityCheck() {
        AliConfigInterface aliConfigInterface = mInterface;
        if (aliConfigInterface == null) {
            return true;
        }
        return Boolean.TRUE.toString().equals(aliConfigInterface.getConfig("newUltron_container", "disableScrollVisibilityCheck", "false"));
    }

    public static boolean dxDowngrade2Preset(Context context) {
        AliConfigInterface aliConfigInterface = mInterface;
        if (aliConfigInterface == null) {
            return false;
        }
        return Boolean.TRUE.toString().equals(aliConfigInterface.getConfig("newUltron_container", "downgradePreset", "true"));
    }
}
