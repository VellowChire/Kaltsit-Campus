package com.alipay.camera.util;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.scan.util.BQCSystemUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FocusWhiteList {
    public static final String TAG = "FocusWhiteList";
    public static boolean maxPictureSizeValid = false;
    private static HashMap<String, String> sDeviceFingerprint = null;
    public static boolean useNewFocusWhiteList = false;
    private static HashSet<String> whiteList;

    static {
        HashSet<String> hashSet = new HashSet<>();
        whiteList = hashSet;
        hashSet.add("Xiaomi/Redmi Note 4");
        whiteList.add("Xiaomi/Redmi Note 3");
        whiteList.add("Xiaomi/Redmi Note 2");
        whiteList.add("Xiaomi/Redmi 3S");
        whiteList.add("Xiaomi/MI NOTE Pro");
        whiteList.add("Xiaomi/MI 5");
        whiteList.add("Xiaomi/MI 5s");
        whiteList.add("Xiaomi/MI MAX");
        whiteList.add("HUAWEI/HUAWEI P8max");
        whiteList.add("HUAWEI/CUN-AL00");
        whiteList.add("LeEco/Le X620");
        whiteList.add("Meizu/M685C");
        whiteList.add("Meizu/MX6");
        whiteList.add("Meizu/m3");
        whiteList.add("vivo/vivo Xplay6");
        whiteList.add("vivo/vivo Y51A");
        whiteList.add("vivo/vivo X6D");
        whiteList.add("lge/LG-H990");
        whiteList.add("GiONEE/GN5001S");
        whiteList.add("GIONEE/GN5005");
        whiteList.add("nubia/NX531J");
        sDeviceFingerprint = new HashMap<>();
        sDeviceFingerprint.put(BQCCameraParam.FOCUS_TYPE_WX, ";msm8996:4640*3480;msm8937:4160*3120;");
    }

    public static void updateDeviceFingerPrint(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    String string = jSONObject.getString(next);
                    if (TextUtils.isEmpty(string)) {
                        sDeviceFingerprint.remove(next);
                    } else {
                        sDeviceFingerprint.put(next, string);
                    }
                }
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "updateDeviceFingerPrint: " + str + ", " + e.getMessage());
        }
    }

    public static boolean inWhiteList() {
        if (whiteList == null) {
            return false;
        }
        if (useNewFocusWhiteList) {
            newInWhiteList();
        }
        MPaasLogger.m2337d(TAG, "Continue Focus Contained(" + whiteList.contains(Build.BRAND + "/" + Build.MODEL) + ")");
        return true;
    }

    private static boolean newInWhiteList() {
        return maxPictureSizeValid;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String postValidFocusMode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strReflectSystemProperties = BQCSystemUtil.reflectSystemProperties("ro.board.platform");
        if (TextUtils.isEmpty(strReflectSystemProperties)) {
            return null;
        }
        for (String str2 : sDeviceFingerprint.keySet()) {
            String str3 = sDeviceFingerprint.get(str2);
            if (str3 != null) {
                if (!str3.contains(";" + strReflectSystemProperties + SymbolExpUtil.SYMBOL_COLON + str)) {
                    if (str3.contains(";" + strReflectSystemProperties + ":*")) {
                    }
                }
            }
            return str2;
        }
        return null;
    }
}
