package com.p1574uc.webview.base;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@com.p1574uc.webview.base.annotations.Interface
public class SdkGlobalSettings {

    /* JADX INFO: compiled from: U4Source */
    @com.p1574uc.webview.base.annotations.Interface
    public interface Interface {
        String get(int i);

        Map<Integer, String> getModified();

        boolean isAccessible(int i, String str);

        boolean set(int i, String str);
    }

    public static String getUniqueId() {
        return "7560646cef766f1a0630a25c3e24ff0598683019";
    }

    public static String[] getSdkSettingKeys() {
        return KeyIdMap.f74045a;
    }

    public static Interface switchToCore(Interface r0) {
        return C23691d.switchToCore(r0);
    }

    private static boolean isAccessibleExactMatch(String str, String str2) {
        for (String str3 : str2.split("\\^\\^")) {
            if (str.equals(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAccessible(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return isAccessibleExactMatch(str, str2);
    }
}
