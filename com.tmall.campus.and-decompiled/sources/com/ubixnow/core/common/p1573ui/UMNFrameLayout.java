package com.ubixnow.core.common.p1573ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public class UMNFrameLayout extends FrameLayout {
    private boolean OooO00o;

    public UMNFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.OooO00o) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setFlag(boolean z) {
        this.OooO00o = z;
    }

    public UMNFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public UMNFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
