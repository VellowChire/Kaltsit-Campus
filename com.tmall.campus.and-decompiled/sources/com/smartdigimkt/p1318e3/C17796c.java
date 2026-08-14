package com.smartdigimkt.p1318e3;

import android.content.Context;
import com.anythink.core.common.p117d.C4570t;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.e3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17796c {

    /* JADX INFO: renamed from: c */
    public static volatile C17796c f65895c;

    /* JADX INFO: renamed from: a */
    public final Context f65896a;

    /* JADX INFO: renamed from: b */
    public int f65897b;

    public C17796c(Context context) {
        this.f65897b = 2;
        new ConcurrentHashMap(5);
        if (context != null) {
            this.f65896a = context.getApplicationContext();
        }
        this.f65897b = AbstractC19261y.m78362a(this.f65896a, "sdm_adx_rp_sdk", C4570t.a.f11844p, 2);
    }

    /* JADX INFO: renamed from: a */
    public static C17796c m76781a(Context context) {
        if (f65895c == null) {
            synchronized (C17796c.class) {
                try {
                    if (f65895c == null) {
                        f65895c = new C17796c(context);
                    }
                } finally {
                }
            }
        }
        return f65895c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76782a() {
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a == null || c19181aM78058a.f70662f) {
            return this.f65897b != 1;
        }
        if (c19181aM78058a.f70671k == 0) {
            return true;
        }
        int i = this.f65897b;
        if (c19181aM78058a.f70670j == 1) {
            i = c19181aM78058a.f70668i;
        }
        return i == 0;
    }
}
