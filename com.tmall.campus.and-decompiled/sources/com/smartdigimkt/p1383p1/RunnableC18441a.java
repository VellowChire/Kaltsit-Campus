package com.smartdigimkt.p1383p1;

import android.content.Context;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.p1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18441a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68177a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18444d f68178b;

    public RunnableC18441a(C18444d c18444d, Context context) {
        this.f68178b = c18444d;
        this.f68177a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18444d c18444d = this.f68178b;
        Context contextM78225d = this.f68177a;
        synchronized (c18444d) {
            if (contextM78225d == null) {
                try {
                    contextM78225d = C19229g.m78213f().m78225d();
                } catch (Throwable th) {
                    throw th;
                }
            }
            c18444d.f68192h = AbstractC19261y.m78366b(contextM78225d, "sdm_adx_rp_sdk", "adx_optional_res_url");
        }
        C18444d c18444d2 = this.f68178b;
        c18444d2.f68191g = c18444d2.m77415c();
    }
}
