package p007cj.mobile.p013jt.common.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2358y {

    /* JADX INFO: renamed from: a */
    public static final Handler f3345a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static boolean m1559a() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
