package com.smartdigimkt.p1443z;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1403s2.AbstractC18863y;
import com.smartdigimkt.p1416u2.C19021a;
import com.smartdigimkt.p1422v2.C19103a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.z.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19276l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f71061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71062b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f71063c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f71064d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19277m f71065e;

    public RunnableC19276l(C19277m c19277m, String str, String str2, String str3, long j) {
        this.f71065e = c19277m;
        this.f71061a = str;
        this.f71062b = str2;
        this.f71063c = str3;
        this.f71064d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WTWebView wTWebView = new WTWebView(C19229g.m78213f().m78225d());
            try {
                int i = this.f71065e.f71070e.f71081h.f66589b;
                Object c19021a = (i == 1 || i == 3) ? new C19021a() : i != 4 ? null : new C19103a();
                String str = this.f71062b;
                String string = new File(this.f71063c).toURI().toString();
                C19275k c19275k = new C19275k(this);
                C19281q c19281q = this.f71065e.f71070e;
                AbstractC18863y.m77601a(1, c19281q.f71081h, c19281q.f71079f, c19275k, wTWebView, c19021a, str, string);
            } catch (Throwable th) {
                this.f71065e.m78375a(false, new C17633f(C4691b.f13824L, C4691b.f13841ab + th.getMessage()), 6, C4691b.f13833U + th.getMessage(), 0L, this.f71061a);
            }
        } catch (Throwable th2) {
            this.f71065e.m78375a(false, new C17633f(C4691b.f13824L, C4691b.f13841ab + th2.getMessage()), 6, C4691b.f13833U + th2.getMessage(), 0L, this.f71061a);
        }
    }
}
