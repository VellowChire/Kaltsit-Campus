package com.ali.alihadeviceevaluator.display;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public class AliHADisplayInfo {
    public static AliHADisplayInfo mDisplayInfo;
    public float mDensity;
    public int mHeightPixels;
    public int mWidthPixels;

    public static AliHADisplayInfo getDisplayInfo(Context context) {
        if (context == null) {
            return null;
        }
        AliHADisplayInfo aliHADisplayInfo = mDisplayInfo;
        if (aliHADisplayInfo != null) {
            return aliHADisplayInfo;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        AliHADisplayInfo aliHADisplayInfo2 = new AliHADisplayInfo();
        mDisplayInfo = aliHADisplayInfo2;
        aliHADisplayInfo2.mDensity = displayMetrics.density;
        aliHADisplayInfo2.mHeightPixels = displayMetrics.heightPixels;
        aliHADisplayInfo2.mWidthPixels = displayMetrics.widthPixels;
        return aliHADisplayInfo2;
    }
}
