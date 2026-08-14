package com.autonavi.amap.mapcore;

import android.content.Context;
import com.amap.api.col.p0933l.C3990gy;

/* JADX INFO: loaded from: classes2.dex */
public class MsgProcessor {
    private static C3990gy mDelegate = new C3990gy();

    public static native int nativeInit(Context context);

    public static void nativeInitInfo(Context context, boolean z, String str, String str2, String str3, String[] strArr) {
        mDelegate.m4813a(context, z, str, str2, str3, strArr);
        nativeInit(context);
    }

    public static void nativeMsgProcessor(String str, String str2) {
        mDelegate.m4814a(str, str2);
    }
}
