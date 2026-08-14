package com.taobao.application.common;

import android.app.Activity;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface IScrollListener {
    public static final int SCROLL_TYPE_FINGER = 1;
    public static final int SCROLL_TYPE_VIEW = 2;

    void onDoFrame(long j);

    @Keep
    default void onScrollEnd(Activity activity, int i, String str) {
    }

    @Deprecated
    default void onScrollEnd(Activity activity, String str) {
    }

    void onScrollStart(Activity activity, int i);

    void onStopMonitorDoFrame();
}
