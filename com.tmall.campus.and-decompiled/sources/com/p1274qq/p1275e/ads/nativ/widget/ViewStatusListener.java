package com.p1274qq.p1275e.ads.nativ.widget;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes6.dex */
public interface ViewStatusListener {
    void onAttachToWindow();

    void onDetachFromWindow();

    void onDispatchTouchEvent(MotionEvent motionEvent);

    void onWindowFocusChanged(boolean z);

    void onWindowVisibilityChanged(int i);
}
