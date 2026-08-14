package com.smartdigimkt.china.api;

import android.content.Context;
import com.smartdigimkt.odopt.api.ATOaidHandler;
import com.smartdigimkt.odopt.api.OaidSDKCallbackListener;
import com.smartdigimkt.p1293b.AbstractC17518b;

/* JADX INFO: loaded from: classes6.dex */
public class ATChinaSDKHandler {
    public static void handleInitOaidSDK(Context context, OaidSDKCallbackListener oaidSDKCallbackListener) {
        try {
            ATOaidHandler.handleInitOaidSDK(context, oaidSDKCallbackListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void requestPermissionIfNecessary(Context context) {
        AbstractC17518b.m76497a(context, "android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static void setAllowUseMdidSDK(boolean z) {
        try {
            ATOaidHandler.setAllowUseMdidSDK(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
