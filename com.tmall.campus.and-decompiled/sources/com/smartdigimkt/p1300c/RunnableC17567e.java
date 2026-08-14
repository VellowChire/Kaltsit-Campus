package com.smartdigimkt.p1300c;

import android.os.Bundle;
import android.util.Log;
import com.hollywood.nexus.Actor;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.c.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17567e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f65185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17570h f65186c;

    public RunnableC17567e(C17570h c17570h, int i, Bundle bundle) {
        this.f65186c = c17570h;
        this.f65184a = i;
        this.f65185b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f65186c.f65191a;
        Objects.toString(this.f65185b);
        if (this.f65186c.f65194d.get()) {
            try {
                int i = this.f65184a;
                if (i == 5) {
                    Actor.getInstance().notifyAdl(this.f65185b);
                } else if (i == 6) {
                    Actor.getInstance().notifyAds(this.f65185b);
                } else if (i == 7) {
                    Actor.getInstance().notifyAdc(this.f65185b);
                }
            } catch (Throwable th) {
                String str2 = this.f65186c.f65191a;
                Log.getStackTraceString(th);
            }
        }
    }
}
