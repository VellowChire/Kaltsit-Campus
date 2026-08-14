package com.taobao.android.abilitykit.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class ScreenUtil {
    public static int dip2px(@NonNull Context context, float f) {
        return Math.round(f * context.getResources().getDisplayMetrics().density);
    }

    public static int px2dip(@NonNull Context context, float f) {
        return Math.round(f / context.getResources().getDisplayMetrics().density);
    }

    private ScreenUtil() {
    }
}
