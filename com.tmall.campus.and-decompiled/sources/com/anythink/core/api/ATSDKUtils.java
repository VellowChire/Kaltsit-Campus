package com.anythink.core.api;

import android.content.Context;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5205s;

/* JADX INFO: loaded from: classes2.dex */
public class ATSDKUtils {
    public static int dip2px(Context context, float f) {
        return C5202p.m14640a(context, f);
    }

    public static int px2dip(Context context, float f) {
        return C5202p.m14659b(context, f);
    }

    public static double getUsdChangeToRmbRate() {
        return C5205s.m14708a();
    }

    public static double getRmbChangeToUsdRate() {
        return C5205s.m14712b();
    }
}
