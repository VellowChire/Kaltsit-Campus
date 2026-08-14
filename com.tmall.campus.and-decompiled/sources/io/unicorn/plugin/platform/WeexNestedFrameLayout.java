package io.unicorn.plugin.platform;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class WeexNestedFrameLayout extends FrameLayout {
    private static final String TAG = "WeexNestedFrameLayout";
    public boolean isIntercept;
    private boolean isInterceptRoll;
    private boolean isMoveSlideUp;
    public boolean isPlatformListCanScroll;
    public boolean isWeex2Scrolling;
    private float mDispatchDownY;
    private float mDownX;
    private float mDownY;
    private boolean mIsActionMove;

    public WeexNestedFrameLayout(Context context) {
        super(context);
        this.isPlatformListCanScroll = false;
        this.isWeex2Scrolling = false;
        this.isIntercept = false;
        this.mIsActionMove = false;
        this.isInterceptRoll = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mDispatchDownY = motionEvent.getRawY();
            this.mIsActionMove = false;
            this.isWeex2Scrolling = false;
            this.isInterceptRoll = false;
        } else if (action == 1) {
            if (this.isInterceptRoll) {
                return false;
            }
            this.mIsActionMove = false;
        } else if (action != 2) {
            if (action == 3) {
            }
        } else {
            if (this.isInterceptRoll) {
                return false;
            }
            this.mIsActionMove = true;
            this.isWeex2Scrolling = true;
            if (this.isPlatformListCanScroll && this.isIntercept) {
                motionEvent.setAction(0);
            }
            this.isMoveSlideUp = motionEvent.getRawY() - this.mDispatchDownY > 0.0f;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mDownX = motionEvent.getRawX();
            this.mDownY = motionEvent.getRawY();
        } else if ((action == 1 || action == 2) && this.mDownX == motionEvent.getRawX() && this.mDownY == motionEvent.getRawY()) {
            return false;
        }
        if (!this.isPlatformListCanScroll && this.isWeex2Scrolling) {
            this.isIntercept = true;
            return true;
        }
        this.isIntercept = false;
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setPlatformListCanScroll(boolean z) {
        this.isPlatformListCanScroll = z;
    }

    public boolean isMoveSlideUp() {
        return this.isMoveSlideUp;
    }

    public boolean isActionMove() {
        return this.mIsActionMove;
    }

    public void setInterceptRoll(boolean z) {
        this.isInterceptRoll = z;
    }
}
