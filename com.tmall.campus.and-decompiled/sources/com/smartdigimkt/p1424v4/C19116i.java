package com.smartdigimkt.p1424v4;

import android.content.Context;
import com.smartdigimkt.p1435x3.AbstractRunnableC19204g;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.v4.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C19116i extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19117j f70408b;

    public C19116i(C19117j c19117j) {
        this.f70408b = c19117j;
    }

    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    public final void mo77300b() {
        try {
            Context contextM78225d = C19229g.m78213f().m78225d();
            if (contextM78225d == null) {
                return;
            }
            C19117j c19117j = this.f70408b;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c19117j.getClass();
            String strM78062a = C19117j.m78062a(jCurrentTimeMillis);
            AbstractC19261y.m78365a(contextM78225d, "interaction_control", "last_save_date", strM78062a);
            String str = this.f70408b.f70423n;
            if (str != null) {
                strM78062a = str;
            }
            AbstractC19261y.m78365a(contextM78225d, "interaction_control", "daily_count_day", strM78062a);
            AbstractC19261y.m78364a(contextM78225d, "interaction_control", "sp_cross_last_time", this.f70408b.f70412c);
            AbstractC19261y.m78367b(contextM78225d, "interaction_control", "sp_cross_daily_count", this.f70408b.f70413d);
            AbstractC19261y.m78364a(contextM78225d, "interaction_control", "sp_shake_last_time", this.f70408b.f70414e);
            AbstractC19261y.m78367b(contextM78225d, "interaction_control", "sp_shake_daily_count", this.f70408b.f70415f);
            AbstractC19261y.m78364a(contextM78225d, "interaction_control", "sp_swipe_last_time", this.f70408b.f70416g);
            AbstractC19261y.m78367b(contextM78225d, "interaction_control", "sp_swipe_daily_count", this.f70408b.f70417h);
            AbstractC19261y.m78364a(contextM78225d, "interaction_control", "sp_twist_last_time", this.f70408b.f70418i);
            AbstractC19261y.m78367b(contextM78225d, "interaction_control", "sp_twist_daily_count", this.f70408b.f70419j);
        } catch (Throwable unused) {
        }
    }
}
