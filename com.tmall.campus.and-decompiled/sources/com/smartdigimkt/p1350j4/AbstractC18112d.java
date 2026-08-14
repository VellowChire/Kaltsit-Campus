package com.smartdigimkt.p1350j4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.j4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18112d implements InterfaceC18117i {

    /* JADX INFO: renamed from: a */
    public final Context f67143a;

    /* JADX INFO: renamed from: c */
    public final Object f67145c = new Object();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f67144b = new ConcurrentHashMap(1);

    public AbstractC18112d(Context context) {
        this.f67143a = context;
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public C18086d mo77198a(C18085c c18085c) {
        String strMo77201b = mo77201b(c18085c);
        if (this.f67144b == null || TextUtils.isEmpty(strMo77201b)) {
            return null;
        }
        C18086d c18086d = new C18086d();
        synchronized (this.f67145c) {
            try {
                Long lValueOf = (Long) this.f67144b.get(strMo77201b);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(AbstractC19261y.m78363a(this.f67143a, "sdm_adx_rp_app_pl_cl_retry", strMo77201b));
                    this.f67144b.put(strMo77201b, lValueOf);
                }
                if (lValueOf.longValue() == 0) {
                    c18086d.f67099d = false;
                } else if (lValueOf.longValue() == -1) {
                    c18086d.f67099d = true;
                    c18086d.f67100e = 700;
                } else {
                    boolean z = System.currentTimeMillis() - lValueOf.longValue() < 0;
                    if (z) {
                        c18086d.f67100e = 700;
                    }
                    c18086d.f67099d = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c18086d;
    }

    /* JADX INFO: renamed from: b */
    public String mo77201b(C18085c c18085c) {
        return c18085c != null ? c18085c.f67095b : "";
    }
}
