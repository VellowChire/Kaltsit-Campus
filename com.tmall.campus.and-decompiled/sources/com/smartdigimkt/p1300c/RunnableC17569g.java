package com.smartdigimkt.p1300c;

import android.content.Context;
import android.util.Log;
import com.hollywood.nexus.Actor;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.c.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17569g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65188a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17570h f65189b;

    public RunnableC17569g(C17570h c17570h, Context context) {
        this.f65189b = c17570h;
        this.f65188a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C17570h c17570h = this.f65189b;
            String str = c17570h.f65191a;
            Objects.toString(c17570h.f65199i);
            String str2 = this.f65189b.f65191a;
            Actor.getInstance().init(this.f65188a, new C17568f(this));
            Actor.getInstance().notifyForeground(this.f65189b.f65203m);
        } catch (Throwable th) {
            String str3 = this.f65189b.f65191a;
            Log.getStackTraceString(th);
        }
    }
}
