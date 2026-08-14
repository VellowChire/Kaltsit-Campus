package com.tmall.campus.p1499ui.exposure;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExposureHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0012J\b\u0010\"\u001a\u00020\u0015H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/ui/exposure/ExposureHandler;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "mAttachedToWindow", "", "mExposure", "mExposureCallback", "Lcom/tmall/campus/ui/exposure/IExposureCallback;", "mHasWindowFocus", "mRect", "Landroid/graphics/Rect;", "mShowRatio", "", "mStartExposureTime", "", "mTimeLimit", "", "mVisibilityAggregated", "onAttachedToWindow", "", "onDetachedFromWindow", "onPreDraw", "onVisibilityAggregated", "isVisible", "onWindowFocusChanged", "hasWindowFocus", "setExposureCallback", "callback", "setShowArea", "area", "setTimeLimit", "index", "tryExposure", "tryStopExposure", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExposureHandler implements ViewTreeObserver.OnPreDrawListener {
    public boolean mAttachedToWindow;
    public boolean mExposure;

    @Nullable
    public IExposureCallback mExposureCallback;
    public boolean mHasWindowFocus;

    @NotNull
    public final Rect mRect;
    public float mShowRatio;
    public long mStartExposureTime;
    public int mTimeLimit;
    public boolean mVisibilityAggregated;

    @NotNull
    public final View view;

    public ExposureHandler(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.mHasWindowFocus = true;
        this.mVisibilityAggregated = true;
        this.mRect = new Rect();
    }

    public final void onAttachedToWindow() {
        this.mAttachedToWindow = true;
        this.view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public final void onDetachedFromWindow() {
        this.mAttachedToWindow = false;
        this.view.getViewTreeObserver().removeOnPreDrawListener(this);
        tryStopExposure();
    }

    public final void onWindowFocusChanged(boolean hasWindowFocus) {
        this.mHasWindowFocus = hasWindowFocus;
        if (hasWindowFocus) {
            return;
        }
        tryStopExposure();
    }

    public final void onVisibilityAggregated(boolean isVisible) {
        this.mVisibilityAggregated = isVisible;
        if (isVisible) {
            return;
        }
        tryStopExposure();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onPreDraw() {
        if (!this.view.getLocalVisibleRect(this.mRect) || !this.view.isShown()) {
            tryStopExposure();
            return true;
        }
        if (this.mShowRatio > 0.0f) {
            Rect rect = this.mRect;
            if (Math.abs(rect.bottom - rect.top) > this.view.getHeight() * this.mShowRatio) {
                Rect rect2 = this.mRect;
                if (Math.abs(rect2.right - rect2.left) > this.view.getWidth() * this.mShowRatio) {
                    tryExposure();
                } else {
                    tryStopExposure();
                }
            }
        } else {
            tryExposure();
        }
        return true;
    }

    public final void setExposureCallback(@NotNull IExposureCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mExposureCallback = callback;
    }

    public final void setShowArea(float area) {
        this.mShowRatio = area;
    }

    public final void setTimeLimit(int index) {
        this.mTimeLimit = index;
    }

    public final void tryExposure() {
        if (this.mAttachedToWindow && this.mHasWindowFocus && this.mVisibilityAggregated && !this.mExposure) {
            this.mExposure = true;
            this.mStartExposureTime = System.currentTimeMillis();
        }
    }

    public final void tryStopExposure() {
        IExposureCallback iExposureCallback;
        if (this.mExposure) {
            this.mExposure = false;
            if (this.mTimeLimit <= 0 || System.currentTimeMillis() - this.mStartExposureTime <= this.mTimeLimit || (iExposureCallback = this.mExposureCallback) == null) {
                return;
            }
            iExposureCallback.show(System.currentTimeMillis() - this.mStartExposureTime);
        }
    }
}
