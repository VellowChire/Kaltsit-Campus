package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.z.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C19277m {

    /* JADX INFO: renamed from: a */
    public volatile boolean f71066a = false;

    /* JADX INFO: renamed from: b */
    public final C19274j f71067b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f71068c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f71069d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19281q f71070e;

    public C19277m(C19281q c19281q, long j, long j2, boolean z) {
        this.f71070e = c19281q;
        this.f71068c = j2;
        this.f71069d = z;
        C19274j c19274j = new C19274j(this);
        this.f71067b = c19274j;
        C18969g.m77886a().f70062a.mo77882a(c19274j, j);
    }

    /* JADX INFO: renamed from: a */
    public final void m78374a(long j, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C19281q c19281q = this.f71070e;
        if (c19281q.f71080g.f66945y1 != 1) {
            m78375a(true, null, 0, "", j, str);
        } else {
            C19202e.m78157a().m78162a(new RunnableC19276l(this, str, AbstractC19283s.m78382a(3, (C18016a) null, c19281q.f71079f), str2, j));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78373a(int i, String str, String str2) {
        m78375a(false, new C17633f(C4691b.f13842ac, C4691b.f13842ac + str2), i, str2, 0L, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m78375a(boolean z, C17633f c17633f, int i, String str, long j, String str2) {
        if (this.f71066a) {
            return;
        }
        this.f71066a = true;
        C18969g.m77886a().mo77881a(this.f71067b);
        if (!z) {
            C19281q c19281q = this.f71070e;
            AbstractC19029h.m77926a(c19281q.f71079f, c19281q.f71081h, false, System.currentTimeMillis() - this.f71068c, i, str, 0L, str2);
            if (this.f71069d) {
                this.f71070e.m78377a(5);
                return;
            } else {
                this.f71070e.m78378a(c17633f);
                return;
            }
        }
        C19281q c19281q2 = this.f71070e;
        AbstractC19029h.m77926a(c19281q2.f71079f, c19281q2.f71081h, true, System.currentTimeMillis() - this.f71068c, 0, "", j, str2);
        this.f71070e.m78377a(5);
    }
}
