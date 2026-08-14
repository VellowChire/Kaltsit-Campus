package com.smartdigimkt.p1403s2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.s2.y */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18863y {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f68870a = 0;

    /* JADX INFO: renamed from: a */
    public static void m77601a(int i, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18862x interfaceC18862x, WTWebView wTWebView, Object obj, String str, String str2) {
        if (wTWebView == null) {
            C17633f c17633f = new C17633f(C4691b.f13847b, "wtWebView is null");
            c17633f.m76608a();
            interfaceC18862x.mo77600a(c17633f);
        } else {
            if (obj == null) {
                C17633f c17633f2 = new C17633f(C4691b.f13847b, "h5 template not support this format");
                c17633f2.m76608a();
                interfaceC18862x.mo77600a(c17633f2);
            }
            C19202e.m78157a().m78162a(new RunnableC18861w(i, c18016a, abstractC18074c, interfaceC18862x, wTWebView, obj, str2, str));
        }
    }
}
