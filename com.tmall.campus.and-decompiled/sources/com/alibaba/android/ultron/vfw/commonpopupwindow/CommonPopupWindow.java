package com.alibaba.android.ultron.vfw.commonpopupwindow;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class CommonPopupWindow {
    public AlphaAnimation mAlphaAnimationOut;
    public View mBgdView;
    public boolean mConfirmed;
    public OnCancelListener mOnCancelListener;
    public RelativeLayout mRealView;
    public TranslateAnimation mTranslateAnimationOut;

    public interface OnCancelListener {
    }

    public void dismiss(boolean z) {
        this.mConfirmed = z;
        this.mBgdView.startAnimation(this.mAlphaAnimationOut);
        this.mRealView.startAnimation(this.mTranslateAnimationOut);
    }

    public void setOnCancelListener(OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }
}
