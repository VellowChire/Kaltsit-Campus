package com.smartdigimkt.p1350j4;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1399r4.InterfaceC18804a;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.j4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18110b extends AbstractC18112d {

    /* JADX INFO: renamed from: d */
    public volatile boolean f67139d;

    /* JADX INFO: renamed from: e */
    public volatile long f67140e;

    /* JADX INFO: renamed from: f */
    public volatile long f67141f;

    public C18110b(Context context) {
        super(context);
        this.f67139d = false;
        this.f67140e = 0L;
        this.f67141f = 0L;
    }

    @Override // com.smartdigimkt.p1350j4.AbstractC18112d, com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final C18086d mo77198a(C18085c c18085c) {
        C18086d c18086d = null;
        if (!m77203c(c18085c)) {
            return null;
        }
        String str = c18085c.f67095b;
        String strMo77201b = mo77201b(c18085c);
        String strM77238a = AbstractC18152a.m77238a(str, "_req_count");
        String strM77238a2 = AbstractC18152a.m77238a(str, "_req_count_limit");
        String strM77238a3 = AbstractC18152a.m77238a(str, "_req_first_timestamp");
        try {
            C18086d c18086dMo77198a = super.mo77198a(c18085c);
            if (c18086dMo77198a == null) {
                return null;
            }
            try {
                synchronized (this.f67145c) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC18804a interfaceC18804aM77582a = C18806c.m77581a().m77582a(this.f67143a, "sdm_adx_rp_app_pl_cl_retry");
                        long jLongValue = ((Long) interfaceC18804aM77582a.mo77580b(24L, strM77238a2)).longValue();
                        if (!c18086dMo77198a.f67099d) {
                            long jLongValue2 = this.f67140e;
                            long jLongValue3 = 0;
                            if (jLongValue2 <= 0) {
                                jLongValue2 = ((Long) interfaceC18804aM77582a.mo77580b(0L, strM77238a3)).longValue();
                            }
                            this.f67140e = jLongValue2;
                            if (this.f67140e <= 0 || jCurrentTimeMillis - this.f67140e >= 86400000) {
                                this.f67140e = jCurrentTimeMillis;
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(jCurrentTimeMillis), strM77238a3);
                            } else {
                                jLongValue3 = ((Long) interfaceC18804aM77582a.mo77580b(0L, strM77238a)).longValue();
                            }
                            long j = 1;
                            if (jLongValue3 >= jLongValue - 1) {
                                long j2 = this.f67140e + 86400000;
                                ConcurrentHashMap concurrentHashMap = this.f67144b;
                                if (concurrentHashMap != null) {
                                    concurrentHashMap.put(strMo77201b, Long.valueOf(j2));
                                }
                                long j3 = jLongValue / 4;
                                if (j3 > 1) {
                                    j = j3;
                                }
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(j), strM77238a2);
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(j2), strMo77201b);
                            } else {
                                long j4 = jLongValue3 + 1;
                                this.f67141f = j4;
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(j4), strM77238a);
                            }
                        } else if (!this.f67139d) {
                            this.f67139d = true;
                            String str2 = str + "_agent_event";
                            if (!((Boolean) interfaceC18804aM77582a.mo77580b(Boolean.FALSE, str2)).booleanValue()) {
                                long j5 = this.f67140e;
                                long j6 = this.f67141f;
                                C18240c c18240c = new C18240c("", "");
                                c18240c.f67763a = "3000008";
                                c18240c.f67774l = String.valueOf(j5);
                                c18240c.f67775m = String.valueOf(j6);
                                c18240c.f67776n = String.valueOf(jLongValue);
                                AbstractC19029h.m77931a(c18240c);
                                interfaceC18804aM77582a.mo77577a(Boolean.TRUE, str2);
                            }
                        }
                    } finally {
                    }
                }
                return c18086dMo77198a;
            } catch (Throwable th) {
                th = th;
                c18086d = c18086dMo77198a;
                th.getMessage();
                return c18086d;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77202b(C18085c c18085c, C18086d c18086d) {
        try {
            InterfaceC18804a interfaceC18804aM77582a = C18806c.m77581a().m77582a(this.f67143a, "sdm_adx_rp_app_pl_cl_retry");
            String str = c18085c.f67095b;
            String strMo77201b = mo77201b(c18085c);
            String str2 = str + "_req_count_limit";
            this.f67144b.put(strMo77201b, 0L);
            interfaceC18804aM77582a.mo77577a(0L, strMo77201b);
            interfaceC18804aM77582a.mo77577a(24L, str2);
            interfaceC18804aM77582a.mo77577a(0L, str + "_req_count");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77203c(C18085c c18085c) {
        if (this.f67143a != null && c18085c != null && C4875g.f14987b.equals(c18085c.f67094a)) {
            String str = c18085c.f67095b;
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (this.f67143a != null && !TextUtils.isEmpty(str) && ((c19181aM78058a == null || c19181aM78058a.f70665g0 != 1) && AbstractC19247k.m78341g(this.f67143a))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.p1350j4.AbstractC18112d
    /* JADX INFO: renamed from: b */
    public final String mo77201b(C18085c c18085c) {
        if (c18085c != null) {
            return AbstractC17571i.m76523a(new StringBuilder(), c18085c.f67095b, "_req_next_time");
        }
        return "";
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final void mo77199a(C18085c c18085c, C18086d c18086d) {
        if (m77203c(c18085c)) {
            synchronized (this.f67145c) {
                m77202b(c18085c, c18086d);
            }
        }
    }
}
