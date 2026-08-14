package com.smartdigimkt.p1423v3;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.v3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19106c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f70383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f70384b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f70385c;

    public RunnableC19106c(View view, float f, View view2) {
        this.f70383a = view;
        this.f70384b = f;
        this.f70385c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        this.f70383a.getHitRect(rect);
        int iWidth = ((int) ((this.f70384b - 1.0f) * rect.width())) / 2;
        int iHeight = ((int) ((this.f70384b - 1.0f) * rect.height())) / 2;
        int i = rect.top - iHeight;
        if (i < 0) {
            rect.top = 0;
        } else {
            rect.top = i;
        }
        if (rect.bottom + iHeight > this.f70385c.getHeight()) {
            rect.bottom = this.f70385c.getHeight();
        } else {
            rect.bottom += iHeight;
        }
        int i2 = rect.left - iWidth;
        if (i2 < 0) {
            rect.left = 0;
        } else {
            rect.left = i2;
        }
        if (rect.right + iWidth > this.f70385c.getWidth()) {
            rect.right = this.f70385c.getWidth();
        } else {
            rect.right += iWidth;
        }
        this.f70385c.setTouchDelegate(new TouchDelegate(rect, this.f70383a));
    }
}
