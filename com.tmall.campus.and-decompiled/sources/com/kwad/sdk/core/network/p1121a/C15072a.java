package com.kwad.sdk.core.network.p1121a;

import android.util.Log;
import com.kwad.framework.p1061b.C14251a;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.core.network.p1123c.C15082a;
import com.kwad.sdk.core.network.p1123c.C15083b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15072a {
    private static AdHttpProxy aUa;

    /* JADX INFO: renamed from: com.kwad.sdk.core.network.a.a$a */
    public static class a {
        public String msg;
    }

    /* JADX INFO: renamed from: Ml */
    private static boolean m68564Ml() {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h != null) {
            return interfaceC15530h.mo70143FV();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m68565a(String str, OutputStream outputStream, a aVar, long j, boolean z, AdHttpResponseListener adHttpResponseListener) {
        AdHttpProxy c15082a;
        boolean zM68564Ml = m68564Ml();
        AdHttpProxy adHttpProxy = aUa;
        if (adHttpProxy == null) {
            C14994c.m68247d("VideoCacheHelper", "isAdCacheEnable:" + zM68564Ml);
            if (zM68564Ml) {
                c15082a = C15349h.m69943EG();
            } else {
                c15082a = new C15082a();
            }
            adHttpProxy = c15082a;
            aUa = adHttpProxy;
        }
        AdHttpProxy adHttpProxy2 = adHttpProxy;
        if (C14251a.f59544pe.booleanValue()) {
            if (adHttpProxy2 instanceof C15083b) {
                C14994c.m68247d("VideoCacheHelper", "okHttp");
            } else {
                C14994c.m68247d("VideoCacheHelper", "Http");
            }
        }
        try {
            C14994c.m68247d("VideoCacheHelper", "downloadUrlToStream success size:" + j + " url:" + str);
            adHttpProxy2.downloadUrlToStream(str, outputStream, j, z, adHttpResponseListener);
            return true;
        } catch (Exception e) {
            C14994c.m68247d("VideoCacheHelper", Log.getStackTraceString(e));
            aVar.msg = e.getMessage();
            return false;
        }
    }
}
