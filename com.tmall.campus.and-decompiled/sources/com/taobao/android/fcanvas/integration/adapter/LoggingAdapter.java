package com.taobao.android.fcanvas.integration.adapter;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface LoggingAdapter {
    public static final int DEBUG = 1;
    public static final int ERROR = 3;
    public static final int INFO = 0;
    public static final int WARNING = 2;

    void printLog(int i, String str, String str2, @Nullable Throwable th);
}
