package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyMediaView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private boolean f14510a;

    public ThirdPartyMediaView(Context context) {
        this(context, null);
    }

    public ThirdPartyMediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThirdPartyMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 1 || action == 2) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f14510a;
    }

    public void setInterceptTouchEvent(boolean z) {
        this.f14510a = z;
    }
}
