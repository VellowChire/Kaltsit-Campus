package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.kwad.sdk.widget.KSFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PhotoSpeedControlFrameLayout extends KSFrameLayout {
    private final List<GestureDetector> aaA;
    private boolean aaz;

    /* JADX INFO: renamed from: a */
    public final void m63814a(GestureDetector gestureDetector) {
        if (gestureDetector == null || this.aaA.contains(gestureDetector)) {
            return;
        }
        this.aaA.add(gestureDetector);
    }

    /* JADX INFO: renamed from: b */
    public final void m63815b(GestureDetector gestureDetector) {
        if (gestureDetector != null) {
            this.aaA.remove(gestureDetector);
        }
    }

    public PhotoSpeedControlFrameLayout(Context context) {
        super(context);
        this.aaz = false;
        this.aaA = new ArrayList();
    }

    public PhotoSpeedControlFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aaz = false;
        this.aaA = new ArrayList();
    }

    public PhotoSpeedControlFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aaz = false;
        this.aaA = new ArrayList();
    }

    public void setIntercepted(boolean z) {
        this.aaz = z;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.aaz) {
            motionEvent.getAction();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        Iterator<GestureDetector> it = this.aaA.iterator();
        while (it.hasNext()) {
            zDispatchTouchEvent = it.next().onTouchEvent(motionEvent) || zDispatchTouchEvent;
        }
        return zDispatchTouchEvent;
    }
}
