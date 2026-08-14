package com.smartdigimkt.p1419v;

import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Window;
import com.smartdigimkt.p1435x3.C19202e;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.v.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19066l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WeakReference f70292a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f70293b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f70294c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70295d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Runnable f70296e;

    public RunnableC19066l(WeakReference weakReference, long j, float f, float f2, Runnable runnable) {
        this.f70292a = weakReference;
        this.f70293b = j;
        this.f70294c = f;
        this.f70295d = f2;
        this.f70296e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = (Activity) this.f70292a.get();
        if (activity != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(this.f70293b, SystemClock.uptimeMillis(), 1, this.f70294c, this.f70295d, 0);
            if (motionEventObtain != null) {
                Window window = activity.getWindow();
                if (window == null || window.getCallback() == null) {
                    activity.dispatchTouchEvent(motionEventObtain);
                } else {
                    window.getCallback().dispatchTouchEvent(motionEventObtain);
                }
            }
            motionEventObtain.recycle();
        }
        C19202e.m78157a().m78160a(200L, this.f70296e);
    }
}
