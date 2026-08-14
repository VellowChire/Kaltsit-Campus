package com.smartdigimkt.p1403s2;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.p1443z.RunnableC19282r;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.s2.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18860v extends AbstractC18840b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f68859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean[] f68860b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RunnableC18861w f68861c;

    public C18860v(RunnableC18861w runnableC18861w, boolean z, boolean[] zArr) {
        this.f68861c = runnableC18861w;
        this.f68859a = z;
        this.f68860b = zArr;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77593a(WebView webView) {
        C19202e.m78157a().m78162a(new RunnableC19282r((WTWebView) AbstractC19283s.f71091c.remove(this.f68861c.f68867f)));
        this.f68861c.f68865d.release();
        C17633f c17633f = new C17633f(C4691b.f13847b, "onRenderProcessGone");
        String str = this.f68861c.f68864c;
        c17633f.m76608a();
        new Throwable();
        boolean[] zArr = this.f68860b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        InterfaceC18862x interfaceC18862x = this.f68861c.f68868g;
        if (interfaceC18862x != null) {
            interfaceC18862x.mo77600a(c17633f);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: b */
    public final void mo77596b(WebView webView) {
        RunnableC18861w runnableC18861w = this.f68861c;
        if (runnableC18861w.f68866e == 1 && !this.f68859a) {
            AbstractC19283s.f71091c.put(runnableC18861w.f68867f, runnableC18861w.f68865d);
        }
        RunnableC18861w runnableC18861w2 = this.f68861c;
        String str = runnableC18861w2.f68864c;
        boolean[] zArr = this.f68860b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        InterfaceC18862x interfaceC18862x = runnableC18861w2.f68868g;
        if (interfaceC18862x != null) {
            interfaceC18862x.mo77599a();
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77594a(WebView webView, int i, String str, String str2) {
        C17633f c17633f;
        C19202e.m78157a().m78162a(new RunnableC19282r((WTWebView) AbstractC19283s.f71091c.remove(this.f68861c.f68867f)));
        this.f68861c.f68865d.release();
        if (i == -999) {
            c17633f = new C17633f(C4691b.f13866u, i + "_" + str);
        } else {
            c17633f = new C17633f(C4691b.f13847b, i + "_" + str);
        }
        String str3 = this.f68861c.f68864c;
        c17633f.m76608a();
        new Throwable();
        boolean[] zArr = this.f68860b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        InterfaceC18862x interfaceC18862x = this.f68861c.f68868g;
        if (interfaceC18862x != null) {
            interfaceC18862x.mo77600a(c17633f);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77595a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C19202e.m78157a().m78162a(new RunnableC19282r((WTWebView) AbstractC19283s.f71091c.remove(this.f68861c.f68867f)));
        this.f68861c.f68865d.release();
        C17633f c17633f = new C17633f(C4691b.f13847b, sslError != null ? sslError.toString() : "onReceivedSslError");
        String str = this.f68861c.f68864c;
        c17633f.m76608a();
        new Throwable();
        boolean[] zArr = this.f68860b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        InterfaceC18862x interfaceC18862x = this.f68861c.f68868g;
        if (interfaceC18862x != null) {
            interfaceC18862x.mo77600a(c17633f);
        }
    }
}
