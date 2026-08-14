package com.smartdigimkt.p1390q1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.q1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18490b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f68327a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68328b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18491c f68329c;

    public RunnableC18490b(C18491c c18491c, View view, int i) {
        this.f68329c = c18491c;
        this.f68327a = view;
        this.f68328b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        if (this.f68329c.f68337h) {
        }
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d == null) {
            C18932l.m77862a().getClass();
            contextM78225d = C19229g.m78213f().m78225d();
        }
        if (contextM78225d == null && (view = this.f68327a) != null && (contextM78225d = view.getContext()) != null) {
            contextM78225d = contextM78225d.getApplicationContext();
        }
        C18491c c18491c = this.f68329c;
        String str = c18491c.f68330a;
        int i = this.f68328b;
        try {
            switch (i) {
                case 112:
                case 113:
                    break;
                case 114:
                    if (!c18491c.f68334e) {
                        c18491c.f68334e = true;
                        if (!c18491c.m77478a()) {
                            boolean z = !TextUtils.isEmpty(this.f68329c.f68331b.f66777i);
                            this.f68329c.getClass();
                            this.f68329c.getClass();
                            C18491c c18491c2 = this.f68329c;
                            C18016a c18016a = c18491c2.f68332c;
                            String str2 = c18016a != null ? c18016a.f66593f : "";
                            AbstractC18074c abstractC18074c = c18491c2.f68331b;
                            int iM77080d = abstractC18074c != null ? abstractC18074c.m77080d() : 0;
                            String str3 = this.f68329c.f68330a;
                            AbstractC19029h.m77935a("Omsdk Exception", "create omsdkAdEvent fail:is empty,requestId:" + str2 + ",offerResourceType:" + iM77080d, C19229g.m78213f().m78227g(), "");
                            if (z) {
                                this.f68329c.getClass();
                            }
                        }
                        break;
                    }
                    break;
                default:
                    if (i == 201) {
                        if (this.f68327a != null) {
                            if (!c18491c.m77478a()) {
                                boolean z2 = !TextUtils.isEmpty(this.f68329c.f68331b.f66777i);
                                C18491c c18491c3 = this.f68329c;
                                C18492d c18492dM77479a = C18492d.m77479a();
                                C18491c c18491c4 = this.f68329c;
                                AbstractC18074c abstractC18074c2 = c18491c4.f68331b;
                                C18016a c18016a2 = c18491c4.f68332c;
                                if (c18492dM77479a.m77480b()) {
                                    c18492dM77479a.f68339a.createNativeAdSession(contextM78225d, z2, abstractC18074c2, c18016a2);
                                }
                                c18491c3.getClass();
                            } else if (!(this.f68327a instanceof WebView) || contextM78225d == null) {
                                C18491c c18491c5 = this.f68329c;
                                String str4 = c18491c5.m77478a() ? "1" : TextUtils.isEmpty(c18491c5.f68331b.f66777i) ? "2" : "3";
                                C18016a c18016a3 = c18491c5.f68332c;
                                AbstractC18074c abstractC18074c3 = c18491c5.f68331b;
                                C18492d c18492dM77479a2 = C18492d.m77479a();
                                AbstractC19029h.m77918a(c18016a3, abstractC18074c3, c18492dM77479a2.m77480b() ? c18492dM77479a2.f68339a.getOmsdkVersion() : "", str4, "2", "omsdkMeasureView is not webview");
                            } else if (!TextUtils.isEmpty(this.f68329c.f68331b.f66739A)) {
                                C18491c c18491c6 = this.f68329c;
                                C18492d c18492dM77479a3 = C18492d.m77479a();
                                WebView webView = (WebView) this.f68327a;
                                C18491c c18491c7 = this.f68329c;
                                AbstractC18074c abstractC18074c4 = c18491c7.f68331b;
                                C18016a c18016a4 = c18491c7.f68332c;
                                if (c18492dM77479a3.m77480b()) {
                                    c18492dM77479a3.f68339a.createWebViewAdSession(contextM78225d, webView, abstractC18074c4, c18016a4);
                                }
                                c18491c6.getClass();
                            }
                            this.f68329c.getClass();
                            this.f68329c.f68337h = true;
                        } else {
                            String str5 = c18491c.m77478a() ? "1" : TextUtils.isEmpty(c18491c.f68331b.f66777i) ? "2" : "3";
                            C18016a c18016a5 = c18491c.f68332c;
                            AbstractC18074c abstractC18074c5 = c18491c.f68331b;
                            C18492d c18492dM77479a4 = C18492d.m77479a();
                            AbstractC19029h.m77918a(c18016a5, abstractC18074c5, c18492dM77479a4.m77480b() ? c18492dM77479a4.f68339a.getOmsdkVersion() : "", str5, "2", "omsdkMeasureView is empty");
                            this.f68329c.f68337h = true;
                        }
                        break;
                    }
                    break;
            }
        } catch (Throwable th) {
            if (C19229g.m78213f().m78231k()) {
                th.printStackTrace();
            }
            String str6 = this.f68329c.f68330a;
            th.getMessage();
            AbstractC19029h.m77935a("Omsdk Exception", "handle:" + this.f68328b + " with throwable:" + th.getMessage(), C19229g.m78213f().m78227g(), "");
        }
    }
}
