package com.smartdigimkt.p1417u3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.SDMAdxSetting;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.u3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19026e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18240c f70180a;

    public RunnableC19026e(C18240c c18240c) {
        this.f70180a = c18240c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        if (r3.contains(r2.f67749G) != false) goto L31;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zM77942b;
        try {
            if (TextUtils.isEmpty(this.f70180a.f67766d)) {
                this.f70180a.f67766d = C19229g.m78213f().m78227g();
            }
            if (!TextUtils.isEmpty(this.f70180a.f67765c)) {
                this.f70180a.f67767e = C19229g.m78213f().m78223b(this.f70180a.f67765c);
                C18240c c18240c = this.f70180a;
                C19185e c19185eM78071a = C19120m.m78070a().m78071a(c18240c.f67765c);
                if (c19185eM78071a != null) {
                    c18240c.f67753K = c19185eM78071a.f70725x;
                }
                if (SDMAdxSetting.getInstance().isAdxNetworkMode(this.f70180a.f67765c)) {
                    this.f70180a.f67757O = 1;
                }
            }
            this.f70180a.f67770h = String.valueOf(System.currentTimeMillis());
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (c19181aM78058a == null) {
                zM77942b = false;
            } else {
                if (AbstractC19029h.m77939a(this.f70180a, c19181aM78058a)) {
                    return;
                }
                C18240c c18240c2 = this.f70180a;
                Map map = c19181aM78058a.f70681u;
                if (map != null) {
                    if (TextUtils.isEmpty(c18240c2.f67749G)) {
                        if (map.containsKey(c18240c2.f67763a)) {
                            Context contextM78225d = C19229g.m78213f().m78225d();
                            if (C19034m.f70212e == null) {
                                synchronized (C19034m.class) {
                                    try {
                                        if (C19034m.f70212e == null) {
                                            C19034m.f70212e = new C19034m(contextM78225d);
                                        }
                                    } finally {
                                    }
                                }
                            }
                            C19034m.f70212e.m77951a(this.f70180a, true);
                            return;
                        }
                    } else if (map.containsKey(c18240c2.f67763a)) {
                        String str = (String) map.get(c18240c2.f67763a);
                        if (!TextUtils.isEmpty(str)) {
                        }
                    }
                }
                zM77942b = AbstractC19029h.m77942b(this.f70180a, c19181aM78058a);
            }
            C19033l.m77944a().m77947a(this.f70180a, zM77942b);
        } catch (Throwable unused) {
        }
    }
}
