package com.taobao.android.abilitykit.ability.pop.render.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;

/* JADX INFO: loaded from: classes6.dex */
public class GestureRoundCornerFrameLayout extends FrameLayout {
    private boolean isDisAllowParentIntercept;
    private IGestureHandler mGestureHandler;

    public GestureRoundCornerFrameLayout(Context context) {
        this(context, null);
    }

    public GestureRoundCornerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureRoundCornerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isDisAllowParentIntercept = false;
        this.isDisAllowParentIntercept = OrangeUtil.requestDisAllowParentIntercept();
    }

    public void setRadius(float f) {
        setRadius(f, f, f, f);
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        if (f == 0.0f && f2 == 0.0f && f3 == 0.0f && f4 == 0.0f && !Utils.isLargeScreen(getContext())) {
            return;
        }
        RoundCornerUtil.setRadius(this, f, f2, f3, f4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.isDisAllowParentIntercept) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if ((action == 1 || action == 3) && getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        IGestureHandler iGestureHandler = this.mGestureHandler;
        if (iGestureHandler != null) {
            return iGestureHandler.onInterceptTouchEvent(motionEvent, this);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IGestureHandler iGestureHandler = this.mGestureHandler;
        if (iGestureHandler == null) {
            return true;
        }
        iGestureHandler.onTouchEvent(motionEvent, this);
        return true;
    }

    public void setGestureHandler(IGestureHandler iGestureHandler) {
        this.mGestureHandler = iGestureHandler;
    }
}
