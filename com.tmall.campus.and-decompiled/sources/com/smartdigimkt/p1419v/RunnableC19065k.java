package com.smartdigimkt.p1419v;

import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Window;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.p1406ui.MCView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.v.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19065k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WeakReference f70288a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WeakReference f70289b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f70290c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19067m f70291d;

    public RunnableC19065k(C19067m c19067m, WeakReference weakReference, WeakReference weakReference2, Runnable runnable) {
        this.f70291d = c19067m;
        this.f70288a = weakReference;
        this.f70289b = weakReference2;
        this.f70290c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MCView mCView = (MCView) this.f70288a.get();
        Activity activity = (Activity) this.f70289b.get();
        if (mCView == null || activity == null) {
            C19202e.m78157a().m78162a(this.f70290c);
            return;
        }
        int[] iArr = new int[2];
        mCView.getLocationOnScreen(iArr);
        int width = mCView.getWidth();
        int height = mCView.getHeight();
        if (width <= 0 || height <= 0) {
            C19202e.m78157a().m78160a(200L, this.f70290c);
            return;
        }
        mCView.handleMC(true);
        C19067m c19067m = this.f70291d;
        WeakReference weakReference = this.f70288a;
        WeakReference weakReference2 = this.f70289b;
        int i = iArr[0];
        int i2 = iArr[1];
        Runnable runnable = this.f70290c;
        c19067m.getClass();
        Activity activity2 = (Activity) weakReference2.get();
        if (activity2 == null) {
            MCView mCView2 = (MCView) weakReference.get();
            if (mCView2 != null) {
                mCView2.handleMC(false);
            }
            C19202e.m78157a().m78160a(200L, runnable);
            return;
        }
        float fNextFloat = (c19067m.f70297a.nextFloat() * width) + i;
        float fNextFloat2 = (c19067m.f70297a.nextFloat() * height) + i2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fNextFloat, fNextFloat2, 0);
        if (motionEventObtain != null) {
            Window window = activity2.getWindow();
            if (window == null || window.getCallback() == null) {
                activity2.dispatchTouchEvent(motionEventObtain);
            } else {
                window.getCallback().dispatchTouchEvent(motionEventObtain);
            }
        }
        motionEventObtain.recycle();
        C19202e.m78157a().m78160a(((long) (c19067m.f70297a.nextFloat() * 100.0f)) + 50, new RunnableC19066l(weakReference2, jUptimeMillis, fNextFloat, fNextFloat2, runnable));
    }
}
