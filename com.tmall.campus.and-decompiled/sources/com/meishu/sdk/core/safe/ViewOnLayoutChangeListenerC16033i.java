package com.meishu.sdk.core.safe;

import android.view.View;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.i */
/* JADX INFO: compiled from: SafeOnLayoutChangeListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnLayoutChangeListenerC16033i implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            safeOnLayoutChange(view, i, i2, i3, i4, i5, i6, i7, i8);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public void safeOnLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
    }
}
