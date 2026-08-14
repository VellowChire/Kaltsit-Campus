package com.smartdigimkt.p1419v;

import android.app.Application;
import com.smartdigimkt.p1321f.C17825g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1407t.AbstractC18921a;
import com.smartdigimkt.p1417u3.AbstractC19029h;

/* JADX INFO: renamed from: com.smartdigimkt.v.f0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19058f0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18921a f70262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f70263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f70264c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f70265d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f70266e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C17825g f70267f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19060g0 f70268g;

    public RunnableC19058f0(C19060g0 c19060g0, C19056e0 c19056e0, AbstractC18074c abstractC18074c, String str, String str2, long j, C17825g c17825g) {
        this.f70268g = c19060g0;
        this.f70262a = c19056e0;
        this.f70263b = abstractC18074c;
        this.f70264c = str;
        this.f70265d = str2;
        this.f70266e = j;
        this.f70267f = c17825g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Application) this.f70268g.f70275b).unregisterActivityLifecycleCallbacks(this.f70262a);
        if (AbstractC19070p.m77978b(this.f70268g.f70275b, this.f70263b)) {
            String str = this.f70264c;
            AbstractC18074c abstractC18074c = this.f70263b;
            AbstractC19029h.m77934a(str, abstractC18074c.f66765a, this.f70265d, 6, (String) null, 0L, 0L, abstractC18074c, 0, this.f70266e);
        } else {
            String str2 = this.f70264c;
            AbstractC18074c abstractC18074c2 = this.f70263b;
            AbstractC19029h.m77934a(str2, abstractC18074c2.f66765a, this.f70265d, 13, (String) null, 0L, 0L, abstractC18074c2, 0, 0L);
        }
    }
}
