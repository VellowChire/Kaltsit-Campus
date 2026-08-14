package com.taobao.monitor.impl.data;

import com.taobao.android.autosize.TBDeviceInfo;
import com.taobao.monitor.impl.common.Global;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class GlobalStats {
    public static ActivityStatusManager activityStatusManager = new ActivityStatusManager();
    public static long appLauncherStartTime = -1;
    public static String appVersion = "unknown";
    public static int contentId = 0;
    public static int createdPageCount = 0;
    public static String curJumpPageSchemaUrl = null;
    public static volatile boolean hasSplash = false;
    public static String installType = "unknown";
    public static boolean isBackground = false;
    public static boolean isFirstInstall = false;
    public static boolean isFirstLaunch = false;
    public static long jumpTime = -1;
    public static String lastAppVersion = "";
    public static int lastLaunchStatus = 0;
    public static long lastProcessStartTime = -1;
    public static String lastValidPage = "background";
    public static long lastValidTime = -1;
    public static long launchStartTime = -1;
    public static String oppoCPUResource = "false";
    public static long processStartTime = -1;
    public static String topActivity = "";
    public static String topFragment = "";

    public static class ActivityStatusManager {
        public HashMap<String, Boolean> names = new HashMap<>();

        public boolean isFirst(String str) {
            Boolean bool = this.names.get(str);
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        }

        public void setFirst(String str) {
            if (this.names.get(str) == null) {
                this.names.put(str, Boolean.TRUE);
            } else {
                this.names.put(str, Boolean.FALSE);
            }
        }
    }

    public static String getDeviceType() {
        return TBDeviceInfo.toTypeString(TBDeviceInfo.getType(Global.instance().context()));
    }
}
