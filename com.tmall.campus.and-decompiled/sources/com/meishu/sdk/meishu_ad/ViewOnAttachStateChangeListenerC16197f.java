package com.meishu.sdk.meishu_ad;

import android.view.View;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.f */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnAttachStateChangeListenerC16197f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16276v f60520a;

    public ViewOnAttachStateChangeListenerC16197f(C16276v c16276v) {
        this.f60520a = c16276v;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C16276v.m72145a(this.f60520a);
    }
}
