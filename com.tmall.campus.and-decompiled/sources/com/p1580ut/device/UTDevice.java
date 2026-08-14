package com.p1580ut.device;

import android.content.Context;
import com.p1450ta.audid.Variables;
import com.p1450ta.utdid2.android.utils.PhoneInfoUtils;
import com.p1450ta.utdid2.device.AppUtdid;
import com.p1450ta.utdid2.device.UTUtdid;

/* JADX INFO: loaded from: classes8.dex */
public class UTDevice {
    @Deprecated
    public static void getAidAsync(String str, String str2, Context context, AidCallback aidCallback) {
    }

    @Deprecated
    public static void setAppChannel(String str) {
    }

    @Deprecated
    public static void setAppKey(String str) {
    }

    @Deprecated
    public static void setOldMode(Context context, boolean z) {
    }

    public static String getUtdid(Context context) {
        return com.p1450ta.utdid2.device.UTDevice.getUtdid(context);
    }

    public static void setPrivacyMode(boolean z) {
        PhoneInfoUtils.setPrivacyMode(z);
    }

    public static void setExtendFactor(String str) {
        UTUtdid.setExtendFactor(str);
    }

    @Deprecated
    public static int getType() {
        return com.p1450ta.utdid2.device.UTDevice.getType();
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return getUtdid(context);
    }

    @Deprecated
    public static void setDebug(boolean z) {
        Variables.getInstance().setDebug(z);
    }

    @Deprecated
    public static String getAid(String str, String str2, Context context) {
        return "";
    }

    @Deprecated
    public static void setCollectDelayTime(long j) {
        AppUtdid.setCollectDelayTime(j);
    }
}
