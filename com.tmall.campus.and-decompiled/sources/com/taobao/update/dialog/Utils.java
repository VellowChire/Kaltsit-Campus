package com.taobao.update.dialog;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {
    public static int dpToPx(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }
}
