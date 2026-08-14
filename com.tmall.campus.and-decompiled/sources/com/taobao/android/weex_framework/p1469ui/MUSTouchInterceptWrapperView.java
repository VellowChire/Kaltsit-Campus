package com.taobao.android.weex_framework.p1469ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class MUSTouchInterceptWrapperView extends FrameLayout {
    private boolean mTouchDisabled;

    public MUSTouchInterceptWrapperView(@NonNull Context context) {
        super(context);
    }

    public MUSTouchInterceptWrapperView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MUSTouchInterceptWrapperView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mTouchDisabled) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean isTouchDisabled() {
        return this.mTouchDisabled;
    }

    public void setTouchDisabled(boolean z) {
        this.mTouchDisabled = z;
    }
}
