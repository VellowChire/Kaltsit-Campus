package com.anythink.core.api;

import android.content.Context;
import com.anythink.core.api.bridge.NetworkAgentEventManager;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5202p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ATInitMediation {
    public static final String KEY_LOCAL = "anythink_local";
    protected String devBundleName;

    public List getActivityStatus() {
        return null;
    }

    public abstract int getAdapterBridgeVersion();

    public List getMetaValutStatus() {
        return null;
    }

    public List getPermissionStatus() {
        return null;
    }

    public Map<String, Boolean> getPluginClassStatus() {
        return null;
    }

    public List getProviderStatus() {
        return null;
    }

    public List getResourceStatus() {
        return null;
    }

    public List getServiceStatus() {
        return null;
    }

    public abstract void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback);

    public boolean needCheckAdapterVersion() {
        return true;
    }

    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    public String getNetworkName() {
        return "";
    }

    public String getNetworkVersion() {
        return "";
    }

    public String getNetworkSDKClass() {
        return "";
    }

    public String getAdapterVersion() {
        return "";
    }

    public final void runOnThreadPool(Runnable runnable) {
        C4569s.m8182b();
        C4569s.m8195c(runnable);
    }

    public final void runOnMainThread(Runnable runnable) {
        C4569s.m8182b().m8293b(runnable);
    }

    public final void checkToSaveInitData(String str, Map<String, Object> map, String... strArr) {
        C4569s.m8182b().m8271a(str, map, strArr);
    }

    public static String getStringFromMap(Map<String, Object> map, String str) {
        return getStringFromMap(map, str, "");
    }

    public static String getStringFromMap(Map<String, Object> map, String str, String str2) {
        return (String) C5202p.m14643a(map, str, str2);
    }

    public static int getIntFromMap(Map<String, Object> map, String str) {
        return getIntFromMap(map, str, 0);
    }

    public static int getIntFromMap(Map<String, Object> map, String str, int i) {
        return ((Integer) C5202p.m14643a(map, str, Integer.valueOf(i))).intValue();
    }

    public static long getLongFromMap(Map<String, Object> map, String str) {
        return getLongFromMap(map, str, 0L);
    }

    public static long getLongFromMap(Map<String, Object> map, String str, long j) {
        return ((Long) C5202p.m14643a(map, str, Long.valueOf(j))).longValue();
    }

    public static double getDoubleFromMap(Map<String, Object> map, String str) {
        return getDoubleFromMap(map, str, 0.0d);
    }

    public static double getDoubleFromMap(Map<String, Object> map, String str, double d) {
        return ((Double) C5202p.m14643a(map, str, Double.valueOf(d))).doubleValue();
    }

    public static boolean getBooleanFromMap(Map<String, Object> map, String str) {
        return getBooleanFromMap(map, str, false);
    }

    public static boolean getBooleanFromMap(Map<String, Object> map, String str, boolean z) {
        return ((Boolean) C5202p.m14643a(map, str, Boolean.valueOf(z))).booleanValue();
    }

    public String getBundleName() {
        return C4569s.m8182b().m8245W();
    }

    public void setDevBundleName(String str) {
        this.devBundleName = str;
    }

    public String getDevBundleName() {
        return this.devBundleName;
    }

    public String getUserId() {
        Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
        if (mapM8329m != null) {
            return getStringFromMap(mapM8329m, "user_id");
        }
        return "";
    }

    public final void sendNetworkEvent(final int i, final int i2, final Map<String, Object> map) {
        runOnThreadPool(new Runnable() { // from class: com.anythink.core.api.ATInitMediation.1
            @Override // java.lang.Runnable
            public final void run() {
                NetworkAgentEventManager.handNetworkAgentEvent(i, i2, map);
            }
        });
    }
}
