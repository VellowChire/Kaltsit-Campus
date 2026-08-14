package com.smartdigimkt.p1365m1;

import android.net.http.SslError;
import android.webkit.WebView;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.res.C5094d;
import com.smartdigimkt.p1302c1.AbstractC17586a;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;

/* JADX INFO: renamed from: com.smartdigimkt.m1.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C18222p extends AbstractC18209c {

    /* JADX INFO: renamed from: a */
    public boolean f67656a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC18223q f67657b;

    public C18222p(RunnableC18223q runnableC18223q) {
        this.f67657b = runnableC18223q;
    }

    @Override // com.smartdigimkt.p1295b1.InterfaceC17531f
    /* JADX INFO: renamed from: a */
    public final void mo76504a(WebView webView, String str) {
        if (this.f67656a) {
            return;
        }
        this.f67656a = true;
        if (C5094d.f16966a.equals(str)) {
            RunnableC18223q runnableC18223q = this.f67657b;
            String str2 = runnableC18223q.f67662e;
            InterfaceC18224r interfaceC18224r = runnableC18223q.f67663f;
            if (interfaceC18224r != null) {
                interfaceC18224r.mo77288a(new C17633f(C4691b.f13860o, C4691b.f13827O));
                return;
            }
            return;
        }
        C18214h.m77281a().getClass();
        AbstractC17586a.m76562a(webView);
        RunnableC18223q runnableC18223q2 = this.f67657b;
        MraidWebView mraidWebView = runnableC18223q2.f67664g;
        if (mraidWebView != null) {
            AbstractC19283s.f71090b.put(runnableC18223q2.f67665h, mraidWebView);
        }
        RunnableC18223q runnableC18223q3 = this.f67657b;
        String str3 = runnableC18223q3.f67662e;
        InterfaceC18224r interfaceC18224r2 = runnableC18223q3.f67663f;
        if (interfaceC18224r2 != null) {
            interfaceC18224r2.mo77287a();
        }
    }

    @Override // com.smartdigimkt.p1365m1.AbstractC18209c, com.smartdigimkt.p1295b1.InterfaceC17531f
    /* JADX INFO: renamed from: a */
    public final void mo76502a(int i, String str) {
        if (this.f67656a) {
            return;
        }
        this.f67656a = true;
        C17633f c17633f = new C17633f(C4691b.f13847b, i + "_" + str);
        String str2 = this.f67657b.f67662e;
        c17633f.m76608a();
        InterfaceC18224r interfaceC18224r = this.f67657b.f67663f;
        if (interfaceC18224r != null) {
            interfaceC18224r.mo77288a(c17633f);
        }
    }

    @Override // com.smartdigimkt.p1365m1.AbstractC18209c, com.smartdigimkt.p1295b1.InterfaceC17531f
    /* JADX INFO: renamed from: a */
    public final void mo76503a(SslError sslError) {
        if (this.f67656a) {
            return;
        }
        this.f67656a = true;
        C17633f c17633f = new C17633f(C4691b.f13847b, sslError != null ? sslError.toString() : "onReceivedSslError");
        String str = this.f67657b.f67662e;
        c17633f.m76608a();
        InterfaceC18224r interfaceC18224r = this.f67657b.f67663f;
        if (interfaceC18224r != null) {
            interfaceC18224r.mo77288a(c17633f);
        }
    }
}
