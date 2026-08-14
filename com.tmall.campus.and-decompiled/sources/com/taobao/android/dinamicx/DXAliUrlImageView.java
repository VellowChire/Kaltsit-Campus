package com.taobao.android.dinamicx;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.taobao.android.AliUrlImageView;
import com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableScaleGestureDetector;

/* JADX INFO: loaded from: classes6.dex */
public class DXAliUrlImageView extends AliUrlImageView {
    MegaImageZoomableScaleGestureDetector megaImageZoomableScaleGestureDetector;

    public DXAliUrlImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public DXAliUrlImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public DXAliUrlImageView(Context context) {
        super(context);
        init();
    }

    public void init() {
        this.megaImageZoomableScaleGestureDetector = new MegaImageZoomableScaleGestureDetector(getContext(), this);
    }

    @Override // com.taobao.uikit.feature.view.TImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() >= 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        this.megaImageZoomableScaleGestureDetector.onTouchEvent(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }
}
