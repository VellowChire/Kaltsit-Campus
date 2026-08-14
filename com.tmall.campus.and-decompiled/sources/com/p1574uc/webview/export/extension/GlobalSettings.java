package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.KeyIdMap;
import com.p1574uc.webview.base.annotations.Api;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class GlobalSettings extends com.p1574uc.webview.base.GlobalSettings {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @Deprecated
    public static final int BUSINESS_INFO_TYPE_ACCESSIBLE_LIST = 1;

    @Deprecated
    public static final int BUSINESS_INFO_TYPE_CDPARAM = 2;
    public static final int SETTINGS_TYPE_BOOL = 0;
    public static final int SETTINGS_TYPE_FLOAT = 2;
    public static final int SETTINGS_TYPE_INT = 1;
    private static final int SETTINGS_TYPE_LIST = 4;
    public static final int SETTINGS_TYPE_STRING = 3;
    private static final GlobalSettings sInstance = new GlobalSettings();

    public static GlobalSettings set(String str, boolean z) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), z);
        return sInstance;
    }

    @Deprecated
    public static void setBoolValue(String str, boolean z) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), z);
    }

    public static GlobalSettings set(String str, int i) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), i);
        return sInstance;
    }

    @Deprecated
    public static void setIntValue(String str, int i) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), i);
    }

    public static GlobalSettings set(String str, float f) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), f);
        return sInstance;
    }

    @Deprecated
    public static void setFloatValue(String str, float f) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), f);
    }

    public static GlobalSettings set(String str, String str2) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), str2);
        return sInstance;
    }

    @Deprecated
    public static void setStringValue(String str, String str2) {
        com.p1574uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), str2);
    }

    public static boolean getBoolValue(String str) {
        return com.p1574uc.webview.base.GlobalSettings.getBoolValue(KeyIdMap.getId(str));
    }

    public static String getStringValue(String str) {
        return com.p1574uc.webview.base.GlobalSettings.getStringValue(KeyIdMap.getId(str));
    }

    public static String get(String str, String str2) {
        return com.p1574uc.webview.base.GlobalSettings.get(KeyIdMap.getId(str), str2);
    }

    public static int getIntValue(String str) {
        return com.p1574uc.webview.base.GlobalSettings.getIntValue(KeyIdMap.getId(str));
    }

    public static float getFloatValue(String str) {
        return com.p1574uc.webview.base.GlobalSettings.getFloatValue(KeyIdMap.getId(str));
    }

    public static boolean isAccessible(String str, String str2) {
        return com.p1574uc.webview.base.GlobalSettings.isAccessible(KeyIdMap.getId(str), str2);
    }

    public static boolean isRunningInWebViewSdk() {
        return getBoolValue(SettingKeys.IsRunningInWebViewSdk);
    }

    public static void setValue(String str, String str2) {
        com.p1574uc.webview.base.GlobalSettings.setValue(KeyIdMap.getId(str), str2);
    }

    public static void setValue(String str, String[] strArr) {
        com.p1574uc.webview.base.GlobalSettings.setValue(KeyIdMap.getId(str), strArr);
    }

    /* JADX INFO: renamed from: com.uc.webview.export.extension.GlobalSettings$a */
    /* JADX INFO: compiled from: U4Source */
    public static class C23723a {

        /* JADX INFO: renamed from: a */
        static final int[][] f74199a;

        static {
            int[][] iArr = KeyIdMap.f74047c;
            int[] iArr2 = iArr[0];
            int[] iArr3 = {iArr2[0], iArr2[1]};
            int[] iArr4 = iArr[1];
            int[] iArr5 = {iArr4[0], iArr4[1]};
            int[] iArr6 = iArr[2];
            int[] iArr7 = {iArr6[0], iArr6[1]};
            int i = iArr[3][0];
            int[] iArr8 = iArr[4];
            int i2 = iArr8[1];
            f74199a = new int[][]{iArr3, iArr5, iArr7, new int[]{i, i2}, new int[]{iArr8[0], i2}};
        }
    }

    public static List<String> getCoreCareSettingKeys(int i) {
        int[] iArr = C23723a.f74199a[i];
        int i2 = iArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i3 = iArr[0]; i3 < i2; i3++) {
            arrayList.add(KeyIdMap.f74045a[i3]);
        }
        return arrayList;
    }

    public static Set<String> keySet() {
        return KeyIdMap.m81505a();
    }

    public static boolean containsKey(String str) {
        return KeyIdMap.getId(str) >= 0;
    }

    public static boolean containsKey(int i, String str) {
        int[] iArr = C23723a.f74199a[i];
        int id = KeyIdMap.getId(str);
        return id >= iArr[0] && id < iArr[1];
    }

    public static String[] getInitKeyList() {
        return KeyIdMap.f74046b;
    }
}
