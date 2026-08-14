package com.anythink.core.common.p183r;

import android.os.Handler;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.r.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5082e {

    /* JADX INFO: renamed from: a */
    private static final String f16810a = "e";

    /* JADX INFO: renamed from: b */
    private final Map<String, Integer> f16811b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, RunnableC5083f> f16812c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    private Handler f16813d;

    /* JADX INFO: renamed from: a */
    public final void m13401a(C5085h c5085h, Handler handler, InterfaceC5078a interfaceC5078a) {
        Integer numValueOf;
        try {
            this.f16813d = handler;
            C5084g c5084g = c5085h != null ? c5085h.f16838j : null;
            if (c5084g != null && c5084g.m13408a(16, c5085h.f16830b)) {
                String str = c5085h.f16830b;
                Integer num = this.f16811b.get(str);
                if (num != null) {
                    numValueOf = Integer.valueOf(num.intValue() + 1);
                } else {
                    numValueOf = 1;
                }
                c5085h.f16837i = numValueOf.intValue();
                this.f16811b.put(str, numValueOf);
                if (numValueOf.intValue() > c5084g.m13414g()) {
                    return;
                }
                long jM13415h = c5084g.m13415h() * ((long) numValueOf.intValue());
                RunnableC5083f runnableC5083f = new RunnableC5083f(c5085h, interfaceC5078a);
                this.f16812c.put(str, runnableC5083f);
                handler.postDelayed(runnableC5083f, jM13415h);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13400a(C5085h c5085h) {
        RunnableC5083f runnableC5083fRemove;
        if (c5085h == null) {
            return;
        }
        String str = c5085h.f16830b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            c5085h.f16837i = 0;
            this.f16811b.remove(str);
            if (this.f16813d == null || (runnableC5083fRemove = this.f16812c.remove(str)) == null) {
                return;
            }
            this.f16813d.removeCallbacks(runnableC5083fRemove);
        } catch (Throwable unused) {
        }
    }
}
