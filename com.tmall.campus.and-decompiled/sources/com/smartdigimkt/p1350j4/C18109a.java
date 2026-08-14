package com.smartdigimkt.p1350j4;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.j4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18109a extends AbstractC18112d {
    public C18109a(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.p1350j4.AbstractC18112d, com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final C18086d mo77198a(C18085c c18085c) {
        if (!m77200c(c18085c)) {
            return null;
        }
        C18086d c18086dMo77198a = super.mo77198a(c18085c);
        if (c18086dMo77198a != null && c18086dMo77198a.f67099d) {
            c18086dMo77198a.f67100e = 699;
        }
        return c18086dMo77198a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77200c(C18085c c18085c) {
        if (this.f67143a == null || c18085c == null) {
            return false;
        }
        String str = c18085c.f67094a;
        return (C4875g.f14987b.equals(str) || C4875g.f14986a.equals(str) || C4875g.f14990e.equals(str)) && !TextUtils.isEmpty(c18085c.f67095b);
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final void mo77199a(C18085c c18085c, C18086d c18086d) {
        if (m77200c(c18085c)) {
            int i = c18086d.f67097b;
            String str = c18086d.f67096a;
            long j = c18086d.f67098c;
            if (i != 699 || j <= 0) {
                return;
            }
            synchronized (this.f67145c) {
                try {
                    ConcurrentHashMap concurrentHashMap = this.f67144b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.put(str, Long.valueOf(j));
                    }
                    AbstractC19261y.m78364a(this.f67143a, "sdm_adx_rp_app_pl_cl_retry", str, j);
                } finally {
                }
            }
        }
    }
}
