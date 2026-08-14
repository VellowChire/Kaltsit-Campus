package com.smartdigimkt.p1305c4;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1318e3.C17794a;

/* JADX INFO: renamed from: com.smartdigimkt.c4.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17617d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17619f f65308c;

    public RunnableC17617d(C17619f c17619f, Context context, String str) {
        this.f65308c = c17619f;
        this.f65306a = context;
        this.f65307b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Intent intentM76583a = C17619f.m76583a(this.f65308c, this.f65306a);
            intentM76583a.putExtra("a", 3);
            intentM76583a.putExtra("d", this.f65307b);
            C17794a.m76777a(this.f65306a).m76779a(intentM76583a);
        } catch (Throwable unused) {
        }
    }
}
