package com.taobao.phenix.compat;

import android.content.Context;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.compat.mtop.MtopHttpLoader;
import com.taobao.phenix.intf.Phenix;

/* JADX INFO: loaded from: classes6.dex */
public class TBNetwork4Phenix {
    public static boolean mIsUseNewThread = false;
    public static boolean sInited;
    public static boolean sUserAgentAddTraceId;

    public static void setupHttpLoader(Context context) {
        try {
            Phenix.instance().httpLoaderBuilder().with(new MtopHttpLoader(context));
            sInited = true;
            UnitedLog.m78576i("TBNetwork4Phenix", "http loader setup", new Object[0]);
        } catch (RuntimeException e) {
            UnitedLog.m78573e("TBNetwork4Phenix", "http loader setup error=%s", e);
        }
    }

    public static void setUseNewThread(boolean z) {
        mIsUseNewThread = z;
    }

    public static boolean isUseNewThread() {
        return mIsUseNewThread;
    }

    public static boolean isUserAgentAddTraceId() {
        return sUserAgentAddTraceId;
    }
}
