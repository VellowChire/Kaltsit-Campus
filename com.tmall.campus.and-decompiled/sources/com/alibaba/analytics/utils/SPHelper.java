package com.alibaba.analytics.utils;

import android.annotation.TargetApi;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class SPHelper {
    @TargetApi(9)
    public static void apply(SharedPreferences.Editor editor) {
        editor.apply();
    }
}
