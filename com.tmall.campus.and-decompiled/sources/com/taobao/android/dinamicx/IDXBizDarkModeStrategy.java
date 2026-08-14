package com.taobao.android.dinamicx;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXBizDarkModeStrategy {
    void disableForceDark(View view);

    boolean isInDarkTheme(Context context);
}
