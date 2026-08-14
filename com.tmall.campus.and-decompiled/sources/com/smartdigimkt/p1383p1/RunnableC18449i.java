package com.smartdigimkt.p1383p1;

import android.content.Context;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.p1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18449i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68206a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18453m f68207b;

    public RunnableC18449i(C18453m c18453m, Context context) {
        this.f68207b = c18453m;
        this.f68206a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18453m c18453m = this.f68207b;
        Context contextM78225d = this.f68206a;
        synchronized (c18453m) {
            if (contextM78225d == null) {
                try {
                    contextM78225d = C19229g.m78213f().m78225d();
                } catch (Throwable th) {
                    throw th;
                }
            }
            c18453m.f68227l = AbstractC19261y.m78366b(contextM78225d, "sdm_adx_rp_sdk", "omsdk_sdk_js_url");
        }
        C18453m.m77419a(this.f68207b, this.f68206a);
        C18453m c18453m2 = this.f68207b;
        c18453m2.f68220e = c18453m2.m77420a("omsdk_sdk_js.txt");
        C18453m c18453m3 = this.f68207b;
        c18453m3.f68222g = c18453m3.m77420a("omsdk_webview_injection_content.txt");
    }
}
