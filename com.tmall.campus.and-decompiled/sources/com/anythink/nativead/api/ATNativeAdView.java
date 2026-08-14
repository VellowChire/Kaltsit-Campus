package com.anythink.nativead.api;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5132a;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.nativead.api.NativeAd;
import com.anythink.nativead.unitgroup.AbstractC5318a;

/* JADX INFO: loaded from: classes2.dex */
public class ATNativeAdView extends FrameLayout {
    private static final String TAG = "ATNativeAdView";
    View mAdView;
    NativeAd.ImpressionEventListener mImpressionEventListener;
    boolean mIsInWindow;
    NativeAd mNativeAd;
    int mNativeAdId;

    public ATNativeAdView(Context context) {
        super(context);
    }

    public ATNativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ATNativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void renderView(int i, View view, NativeAd.ImpressionEventListener impressionEventListener) {
        View view2 = this.mAdView;
        if (view2 != null) {
            removeView(view2);
        }
        this.mAdView = view;
        this.mNativeAdId = i;
        this.mImpressionEventListener = impressionEventListener;
        addView(view);
        if (this.mIsInWindow && getVisibility() == 0) {
            callbackImpression();
        }
    }

    public synchronized void attachNativeAd(NativeAd nativeAd) {
        this.mNativeAd = nativeAd;
    }

    public synchronized void clear() {
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd != null) {
            try {
                nativeAd.clear(this);
            } catch (Throwable unused) {
            }
            this.mNativeAd = null;
        }
    }

    public void clearImpressionListener(int i) {
        if (this.mNativeAdId == i) {
            this.mImpressionEventListener = null;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0 && getVisibility() == 0) {
            callbackImpression();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsInWindow = true;
        if (getVisibility() == 0) {
            callbackImpression();
        }
        if (isHardwareAccelerated()) {
            return;
        }
        Log.w(TAG, "Native ads of some video types may display abnormally, because this view is attached to a window that does not enable hardware acceleration.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbstractC5318a abstractC5318a;
        super.onDetachedFromWindow();
        this.mIsInWindow = false;
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd == null || (abstractC5318a = nativeAd.mBaseNativeAd) == null) {
            return;
        }
        clearAdClickRecord(abstractC5318a.getDetail());
    }

    private void callbackImpression() {
        NativeAd.ImpressionEventListener impressionEventListener = this.mImpressionEventListener;
        if (impressionEventListener != null) {
            impressionEventListener.onImpression();
        }
    }

    public boolean isAttachInWindow() {
        return this.mIsInWindow;
    }

    public void destory() {
        this.mImpressionEventListener = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC5318a abstractC5318a;
        C4672n detail;
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd != null && (abstractC5318a = nativeAd.mBaseNativeAd) != null && (detail = abstractC5318a.getDetail()) != null) {
            C5132a.m13902a(getContext(), motionEvent, detail);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void clearAdClickRecord(C4672n c4672n) {
        C5189c.m14421a().m14427b().m14001d(c4672n);
    }
}
