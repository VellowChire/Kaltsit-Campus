package com.alibaba.android.ultron.trade.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class SizeUtils {
    public static int dp2px(Context context, float f) {
        if (context == null) {
            return 0;
        }
        return (int) (context.getResources().getDisplayMetrics().density * f);
    }
}
