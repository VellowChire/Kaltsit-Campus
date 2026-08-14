package com.taobao.android.dinamicx;

import android.content.Context;
import android.view.View;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXDarkModeInterface {
    default boolean disableDarkModeColorMap() {
        return false;
    }

    void disableForceDark(View view);

    boolean isDark(Context context);

    @ColorInt
    int switchDarkModeColor(int i, @ColorInt int i2);
}
