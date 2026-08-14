package com.smartdigimkt.p1365m1;

import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;

/* JADX INFO: renamed from: com.smartdigimkt.m1.q */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18223q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f67658a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f67659b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f67660c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f67661d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f67662e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC18224r f67663f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MraidWebView f67664g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f67665h;

    public RunnableC18223q(C18016a c18016a, AbstractC18074c abstractC18074c, int i, boolean z, String str, InterfaceC18224r interfaceC18224r, MraidWebView mraidWebView, String str2) {
        this.f67658a = c18016a;
        this.f67659b = abstractC18074c;
        this.f67660c = i;
        this.f67661d = z;
        this.f67662e = str;
        this.f67663f = interfaceC18224r;
        this.f67664g = mraidWebView;
        this.f67665h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18016a c18016a = this.f67658a;
        AbstractC18074c abstractC18074c = this.f67659b;
        int i = this.f67660c;
        boolean z = this.f67661d;
        if (c18016a != null && abstractC18074c != null) {
            C18240c c18240c = new C18240c(null, null);
            c18240c.f67763a = "1004698";
            c18240c.m77297a(c18016a);
            c18240c.f67774l = abstractC18074c.f66765a;
            c18240c.f67775m = abstractC18074c.f66767b;
            c18240c.f67776n = abstractC18074c instanceof C18073b ? ((C18073b) abstractC18074c).f67010o0 : "";
            c18240c.f67777o = String.valueOf(c18016a.f66589b);
            c18240c.f67778p = String.valueOf(c18016a.f66596i);
            c18240c.f67779q = String.valueOf(i);
            c18240c.f67780r = String.valueOf(c18016a.f66598k);
            if (i != 5) {
                c18240c.f67781s = z ? "1" : "2";
            }
            AbstractC19029h.m77931a(c18240c);
        }
        C18212f c18212f = new C18212f();
        C18230x c18230x = new C18230x(this.f67662e);
        c18230x.f65092a = new C18222p(this);
        this.f67664g.setWebViewClient(c18230x);
        this.f67664g.setObject(c18212f);
        this.f67664g.loadUrl(this.f67662e);
    }
}
