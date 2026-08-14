package com.smartdigimkt.p1443z;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1365m1.RunnableC18223q;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;

/* JADX INFO: renamed from: com.smartdigimkt.z.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19272h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f71056a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71057b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19281q f71058c;

    public RunnableC19272h(C19281q c19281q, String str, String str2) {
        this.f71058c = c19281q;
        this.f71056a = str;
        this.f71057b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = this.f71056a;
            String str2 = this.f71057b;
            MraidWebView mraidWebView = new MraidWebView(C19229g.m78213f().m78225d());
            C19271g c19271g = new C19271g(this);
            C19281q c19281q = this.f71058c;
            C19202e.m78157a().m78162a(new RunnableC18223q(c19281q.f71081h, c19281q.f71079f, 5, false, str2, c19271g, mraidWebView, str));
        } catch (Throwable th) {
            this.f71058c.m78378a(new C17633f(C4691b.f13824L, C4691b.f13833U + th.getMessage()));
        }
    }
}
