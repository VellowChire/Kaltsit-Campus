package com.byazt.p278bf;

import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7118vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11136po;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.bf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 16})
public class C7176vf {

    /* JADX INFO: renamed from: vf */
    public static final LruCache<String, C7071dt> f29971vf = new LruCache<>(10);

    /* JADX INFO: renamed from: vf */
    public static void m29413vf(String str, C7071dt c7071dt) {
        if (TextUtils.isEmpty(str) || c7071dt == null || !c7071dt.m27772mj()) {
            return;
        }
        f29971vf.put(str, c7071dt);
    }

    /* JADX INFO: renamed from: vf */
    public static C7071dt m29410vf(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        String strM28361qt = c7088k.m28361qt();
        String strM54543td = C11136po.m54543td(c7088k);
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        return m29411vf(strM28361qt + "_" + strM54543td + "_" + (c7083iMo28284lg != null ? c7083iMo28284lg.m28034a() : null));
    }

    /* JADX INFO: renamed from: vf */
    public static C7071dt m29411vf(String str) {
        C7071dt c7071dt = f29971vf.get(str);
        if (c7071dt == null || !c7071dt.m27772mj()) {
            return null;
        }
        return c7071dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29412vf(C7118vf c7118vf) {
        List<C7088k> listM28914a;
        if (c7118vf == null || (listM28914a = c7118vf.m28914a()) == null || listM28914a.isEmpty()) {
            return;
        }
        Iterator<C7088k> it = listM28914a.iterator();
        while (it.hasNext()) {
            m29407a(it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m29407a(final C7088k c7088k) {
        if (m29409t(c7088k) && C10635y.m51841i(c7088k)) {
            final String strM28034a = c7088k.mo28284lg() != null ? c7088k.mo28284lg().m28034a() : "";
            C8075y.m36204vf(new AbstractRunnableC10183mj("preloadAppInfo") { // from class: com.byazt.bf.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C9390c.m44358vf().mo44450vf(c7088k, strM28034a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m29409t(C7088k c7088k) {
        return m29408dt(c7088k) && C10635y.m51845vf(c7088k) == 2;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m29408dt(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        if (!TextUtils.isEmpty(c7088k.mo28284lg() != null ? c7088k.mo28284lg().m28034a() : "") && c7088k.mo28209g() == 4 && TextUtils.isEmpty(c7088k.mo28178e())) {
            return (c7088k.mo28414u_() == null || c7088k.mo28414u_().m27645a() == 0) && !C11136po.m54478a(C11136po.m54543td(c7088k));
        }
        return false;
    }
}
