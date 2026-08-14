package com.smartdigimkt.p1392q3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.q3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18498c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18499d f68350b;

    public RunnableC18498c(C18499d c18499d, Context context) {
        this.f68350b = c18499d;
        this.f68349a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a.f70662f) {
            return;
        }
        String str = c19181aM78058a.f70654Y;
        if (TextUtils.isEmpty(str)) {
            C18499d c18499d = this.f68350b;
            Context context = this.f68349a;
            synchronized (c18499d) {
                c18499d.f68353b = str;
                AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "app_default_h5_zip_url", str);
            }
            return;
        }
        if (!TextUtils.equals(str, this.f68350b.m77494a(this.f68349a)) && this.f68350b.f68354c.compareAndSet(false, true)) {
            C18505j c18505j = new C18505j(new C18480o(5, str));
            c18505j.f68370e = new C18497b(this);
            c18505j.m77576b();
        }
    }
}
