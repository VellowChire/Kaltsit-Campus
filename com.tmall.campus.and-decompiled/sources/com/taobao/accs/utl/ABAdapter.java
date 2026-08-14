package com.taobao.accs.utl;

import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.android.ab.api.ABGlobal;

/* JADX INFO: loaded from: classes6.dex */
public class ABAdapter {
    private static final String TAG = "ABAdapter-";
    public static boolean mABValid = false;

    static {
        try {
            Class.forName("com.taobao.android.ab.api.ABGlobal");
            mABValid = true;
        } catch (Exception unused) {
            mABValid = false;
            ALog.m78456e(TAG, "mABValid=" + mABValid, new Object[0]);
        }
    }

    public static boolean isFeatureOpened(String str) {
        boolean zIsFeatureOpened;
        if (!mABValid) {
            return false;
        }
        try {
            zIsFeatureOpened = ABGlobal.isFeatureOpened(GlobalClientInfo.getContext(), str);
            try {
                ALog.m78457i(TAG, "isFeatureOpened", "featureName", str, "opened", Boolean.valueOf(zIsFeatureOpened));
            } catch (Throwable th) {
                th = th;
                ALog.m78455e(TAG, "isFeatureOpened", th, new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
            zIsFeatureOpened = false;
        }
        return zIsFeatureOpened;
    }
}
