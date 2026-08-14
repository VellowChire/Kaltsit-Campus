package com.smartdigimkt.p1395r0;

import android.os.Handler;
import android.os.Looper;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.r0.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C18569x {

    /* JADX INFO: renamed from: b */
    public final C18558m f68522b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f68523c;

    /* JADX INFO: renamed from: a */
    public final int f68521a = 0;

    /* JADX INFO: renamed from: d */
    public final long f68524d = 0;

    public C18569x(CopyOnWriteArrayList copyOnWriteArrayList, C18558m c18558m) {
        this.f68523c = copyOnWriteArrayList;
        this.f68522b = c18558m;
    }

    /* JADX INFO: renamed from: a */
    public final long m77547a(long j) {
        long jM76647b = AbstractC17745b.m76647b(j);
        if (jM76647b == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f68524d + jM76647b;
    }

    /* JADX INFO: renamed from: a */
    public static void m77546a(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
