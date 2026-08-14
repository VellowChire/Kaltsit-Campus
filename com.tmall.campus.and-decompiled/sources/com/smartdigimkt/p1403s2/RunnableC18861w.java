package com.smartdigimkt.p1403s2;

import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1410t2.AbstractC18962f;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.s2.w */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18861w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f68862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18016a f68863b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f68864c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WTWebView f68865d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f68866e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f68867f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC18862x f68868g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f68869h;

    public RunnableC18861w(int i, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18862x interfaceC18862x, WTWebView wTWebView, Object obj, String str, String str2) {
        this.f68862a = abstractC18074c;
        this.f68863b = c18016a;
        this.f68864c = str;
        this.f68865d = wTWebView;
        this.f68866e = i;
        this.f68867f = str2;
        this.f68868g = interfaceC18862x;
        this.f68869h = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC18075d abstractC18075d;
        AbstractC18074c abstractC18074c = this.f68862a;
        if (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null) {
            C18016a c18016a = this.f68863b;
            abstractC18075d = c18016a != null ? c18016a.f66605r : null;
        }
        boolean z = abstractC18075d != null && abstractC18075d.f66797A1 == 1;
        this.f68865d.initData(abstractC18074c, this.f68863b, this.f68866e == 1);
        boolean[] zArr = {false};
        this.f68865d.setWebViewListener(new C18860v(this, z, zArr));
        Object obj = this.f68869h;
        if (obj instanceof AbstractC18962f) {
            AbstractC18962f abstractC18962f = (AbstractC18962f) obj;
            AbstractC18074c abstractC18074c2 = this.f68862a;
            C18016a c18016a2 = this.f68863b;
            abstractC18962f.f70047c = abstractC18074c2;
            abstractC18962f.f70048d = c18016a2;
        }
        this.f68865d.setJsCommunicationObject(obj);
        this.f68865d.loadUrl(this.f68864c);
        if (this.f68866e == 1 && z) {
            AbstractC19283s.f71091c.put(this.f68867f, this.f68865d);
            zArr[0] = true;
            InterfaceC18862x interfaceC18862x = this.f68868g;
            if (interfaceC18862x != null) {
                interfaceC18862x.mo77599a();
            }
        }
    }
}
