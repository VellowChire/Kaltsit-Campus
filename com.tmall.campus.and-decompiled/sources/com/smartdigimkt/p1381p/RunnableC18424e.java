package com.smartdigimkt.p1381p;

import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.p.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18424e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f68130c;

    public RunnableC18424e(int i, String str, long j) {
        this.f68128a = i;
        this.f68129b = str;
        this.f68130c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C19229g.m78213f().m78225d() == null) {
            return;
        }
        int iM78362a = AbstractC19261y.m78362a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "oaid_fail_count", 0);
        if (this.f68128a != 6) {
            if (iM78362a >= 3) {
                return;
            }
            iM78362a++;
            AbstractC19261y.m78367b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "oaid_fail_count", iM78362a);
        }
        AbstractC19029h.m77911a(iM78362a, this.f68128a, this.f68129b, this.f68130c);
    }
}
