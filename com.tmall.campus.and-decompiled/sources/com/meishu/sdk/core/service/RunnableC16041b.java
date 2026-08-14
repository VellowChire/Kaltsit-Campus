package com.meishu.sdk.core.service;

import android.app.Activity;
import com.meishu.sdk.core.utils.C16109p0;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.meishu.sdk.core.service.b */
/* JADX INFO: compiled from: MsLifecycleUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC16041b implements Runnable {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        try {
            WeakReference<Activity> weakReference = C16043d.f60026b;
            Activity activity = weakReference != null ? weakReference.get() : null;
            if (activity != null && !activity.isFinishing()) {
                C16109p0.b.f60246a.f60245a = null;
                activity.finish();
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
