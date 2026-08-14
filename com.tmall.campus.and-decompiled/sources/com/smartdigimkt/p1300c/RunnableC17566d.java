package com.smartdigimkt.p1300c;

import android.util.Log;
import com.hollywood.nexus.Actor;

/* JADX INFO: renamed from: com.smartdigimkt.c.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17566d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f65182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17570h f65183b;

    public RunnableC17566d(C17570h c17570h, boolean z) {
        this.f65183b = c17570h;
        this.f65182a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65183b.f65194d.get()) {
            try {
                Actor.getInstance().notifyForeground(this.f65182a);
            } catch (Throwable th) {
                String str = this.f65183b.f65191a;
                Log.getStackTraceString(th);
            }
        }
    }
}
