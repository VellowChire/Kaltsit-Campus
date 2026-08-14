package com.taobao.android.weex_framework.p1469ui;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class GestureConsumptionTouchListener implements View.OnTouchListener, GestureStateListener {
    private boolean consumed;
    private WeakReference<View> mGestureConsumptionView;
    private GestureStateListener mGestureStateListener;
    private MUSTouchInterceptWrapperView mWrapperView;
    private boolean hasDispatchCancel = true;
    private boolean jumpCancelEventForOnce = false;
    private boolean hasSetConsumed = false;
    private boolean interceptor = false;
    private ArrayList<MotionEvent> motionEvents = new ArrayList<>();

    public static void preloadClass() {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mGestureConsumptionView == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.hasSetConsumed = false;
            this.interceptor = false;
        }
        if (!this.hasSetConsumed) {
            this.motionEvents.add(MotionEvent.obtain(motionEvent));
        } else if (!this.consumed) {
            if (!this.hasDispatchCancel) {
                this.hasDispatchCancel = true;
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                this.jumpCancelEventForOnce = true;
                view.dispatchTouchEvent(motionEventObtain);
            }
            if (this.jumpCancelEventForOnce && motionEvent.getAction() == 3) {
                this.jumpCancelEventForOnce = false;
                this.interceptor = true;
                return false;
            }
            try {
                this.mWrapperView.setTouchDisabled(true);
                dispatchTouchEventForView(MotionEvent.obtain(motionEvent));
            } finally {
                this.mWrapperView.setTouchDisabled(false);
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.hasDispatchCancel = true;
        }
        return this.interceptor;
    }

    private boolean dispatchTouchEventForView(MotionEvent motionEvent) {
        View view;
        WeakReference<View> weakReference = this.mGestureConsumptionView;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return false;
        }
        return view.dispatchTouchEvent(motionEvent);
    }

    public void setGestureConsumptionView(WeakReference<View> weakReference) {
        this.mGestureConsumptionView = weakReference;
        reset();
    }

    private void reset() {
        this.motionEvents.clear();
        this.hasDispatchCancel = true;
        this.jumpCancelEventForOnce = false;
        this.hasSetConsumed = false;
    }

    public void setGestureStateListener(GestureStateListener gestureStateListener) {
        this.mGestureStateListener = gestureStateListener;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.GestureStateListener
    public void onGestureState(boolean z) {
        View view;
        GestureStateListener gestureStateListener = this.mGestureStateListener;
        if (gestureStateListener != null) {
            gestureStateListener.onGestureState(z);
        }
        if (this.mGestureConsumptionView == null) {
            return;
        }
        this.hasSetConsumed = true;
        try {
            this.mWrapperView.setTouchDisabled(true);
            if (!z) {
                WeakReference<View> weakReference = this.mGestureConsumptionView;
                if (weakReference != null && (view = weakReference.get()) != null) {
                    Iterator<MotionEvent> it = this.motionEvents.iterator();
                    while (it.hasNext()) {
                        view.dispatchTouchEvent(it.next());
                    }
                }
                this.hasDispatchCancel = false;
            } else if (this.motionEvents.size() > 0) {
                MotionEvent motionEvent = this.motionEvents.get(0);
                motionEvent.setAction(3);
                dispatchTouchEventForView(motionEvent);
            }
            this.mWrapperView.setTouchDisabled(false);
            this.motionEvents.clear();
            this.consumed = z;
        } catch (Throwable th) {
            this.mWrapperView.setTouchDisabled(false);
            throw th;
        }
    }

    public void setInterceptView(ViewGroup viewGroup) {
        this.mWrapperView = (MUSTouchInterceptWrapperView) viewGroup;
    }
}
