package com.smartdigimkt.p1419v;

import android.content.Context;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;

/* JADX INFO: renamed from: com.smartdigimkt.v.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19068n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f70298a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f70299b;

    public RunnableC19068n(Context context, AbstractC18074c abstractC18074c) {
        this.f70298a = abstractC18074c;
        this.f70299b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f70298a instanceof AbstractC18079h) {
            C19054d0.m77966a(this.f70299b).m77968a();
            C19054d0 c19054d0M77966a = C19054d0.m77966a(this.f70299b);
            AbstractC18074c abstractC18074c = this.f70298a;
            c19054d0M77966a.f70256b.put(abstractC18074c.f66765a, abstractC18074c);
        }
    }
}
