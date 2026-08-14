package com.anythink.core.api.bridge;

import android.app.Activity;
import android.os.Looper;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AnyThinkBaseAdapter {
    boolean isRefresh;
    protected WeakReference<Activity> mActivityRef;
    private C4652bx mUnitGroupInfo;

    public final C4652bx getUnitGroupInfo() {
        return this.mUnitGroupInfo;
    }

    public final void setUnitGroupInfo(C4652bx c4652bx) {
        this.mUnitGroupInfo = c4652bx;
    }

    public final void setRefresh(boolean z) {
        this.isRefresh = z;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void refreshActivityContext(Activity activity) {
        this.mActivityRef = new WeakReference<>(activity);
    }

    public final void postOnMainThread(Runnable runnable) {
        C4569s.m8182b().m8293b(runnable);
    }

    public final void postOnMainThreadDelayed(Runnable runnable, long j) {
        C4569s.m8182b().m8264a(runnable, j);
    }

    public final void runOnNetworkRequestThread(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C5185d.m14395a().m14412d(runnable);
        } else {
            runnable.run();
        }
    }
}
