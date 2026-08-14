package com.byazt.ajc;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ajc.C6993w;
import com.byazt.ajc.C6994y;
import com.byazt.fvh.C7909vf;
import com.byazt.gvs.AbstractC8079vf;
import com.byazt.gvs.C8077a;
import com.byazt.njz.C9150vf;
import com.byazt.nmf.C9185t;
import com.byazt.p546nm.AbstractC9166vf;
import com.byazt.p546nm.C9164i;
import com.byazt.p546nm.C9165t;
import com.byazt.p546nm.InterfaceC9162a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ygw.InterfaceC10906vf;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.byazt.ajc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 16})
public abstract class AbstractC6992vf implements InterfaceRunnableC6990mj {

    /* JADX INFO: renamed from: l */
    public static final AtomicLong f28363l = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final C9185t f28364a;

    /* JADX INFO: renamed from: g */
    public volatile C6994y f28367g;

    /* JADX INFO: renamed from: i */
    public InterfaceC10906vf f28369i;

    /* JADX INFO: renamed from: mj */
    public volatile String f28371mj;

    /* JADX INFO: renamed from: vf */
    public volatile AbstractC8079vf f28373vf;

    /* JADX INFO: renamed from: w */
    public volatile List<C6993w.a> f28374w;

    /* JADX INFO: renamed from: y */
    public volatile String f28375y;

    /* JADX INFO: renamed from: t */
    public final AtomicInteger f28372t = new AtomicInteger();

    /* JADX INFO: renamed from: dt */
    public final AtomicLong f28365dt = new AtomicLong();

    /* JADX INFO: renamed from: fo */
    public volatile boolean f28366fo = false;

    /* JADX INFO: renamed from: z */
    public final long f28376z = f28363l.incrementAndGet();

    /* JADX INFO: renamed from: ju */
    public final AtomicInteger f28370ju = new AtomicInteger(0);

    /* JADX INFO: renamed from: h */
    public int f28368h = -1;

    public AbstractC6992vf(AbstractC8079vf abstractC8079vf, C9185t c9185t) {
        this.f28373vf = abstractC8079vf;
        this.f28364a = c9185t;
    }

    /* JADX INFO: renamed from: vf */
    public void m26866vf() {
        this.f28370ju.compareAndSet(0, 1);
    }

    /* JADX INFO: renamed from: a */
    public boolean m26861a() {
        return this.f28370ju.get() == 1;
    }

    /* JADX INFO: renamed from: t */
    public void m26864t() {
        this.f28370ju.compareAndSet(0, 2);
    }

    /* JADX INFO: renamed from: dt */
    public void m26862dt() throws C7909vf {
        if (m26861a()) {
            throw new C7909vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9166vf m26865vf(C6994y.vf vfVar, int i, int i2, String str) throws IOException {
        InterfaceC9162a interfaceC9162aM43085a = C9165t.m43084vf().m43085a();
        C9164i c9164i = new C9164i();
        HashMap map = new HashMap();
        c9164i.f40657a = vfVar.f28401vf;
        c9164i.f40661vf = 0;
        if ("HEAD".equalsIgnoreCase(str)) {
            c9164i.f40661vf = 4;
        }
        List<C6993w.a> list = this.f28374w;
        if (list != null && !list.isEmpty()) {
            for (C6993w.a aVar : list) {
                if (!"Range".equalsIgnoreCase(aVar.f28382vf) && !"Connection".equalsIgnoreCase(aVar.f28382vf) && !"Proxy-Connection".equalsIgnoreCase(aVar.f28382vf) && !"Host".equalsIgnoreCase(aVar.f28382vf)) {
                    map.put(aVar.f28382vf, aVar.f28381a);
                }
            }
        }
        String strM42933vf = C9150vf.m42933vf(i, i2);
        if (strM42933vf != null) {
            map.put("Range", strM42933vf);
        }
        if (C6988dt.f28333y) {
            map.put("Cache-Control", HttpHeaderConstant.NO_CACHE);
        }
        c9164i.f40659i = map;
        if (this.f28366fo) {
            this.f28366fo = false;
            return null;
        }
        return interfaceC9162aM43085a.mo43083vf(c9164i);
    }

    /* JADX INFO: renamed from: i */
    public int m26863i() {
        return this.f28373vf instanceof C8077a ? 1 : 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m26868w() {
        return m26863i() == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m26867vf(int i, int i2) {
        if (i <= 0 || i2 < 0) {
            return;
        }
        int i3 = C6988dt.f28327g;
        int iM26863i = m26863i();
        if (i3 == 1 || (i3 == 2 && iM26863i == 1)) {
            int i4 = (int) ((i2 / i) * 100.0f);
            if (i4 > 100) {
                i4 = 100;
            }
            synchronized (this) {
                try {
                    if (i4 <= this.f28368h) {
                        return;
                    }
                    this.f28368h = i4;
                    C9150vf.m42926a(new Runnable() { // from class: com.byazt.ajc.vf.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC6992vf abstractC6992vf = AbstractC6992vf.this;
                            if (abstractC6992vf.f28369i != null) {
                                C6994y c6994y = abstractC6992vf.f28367g;
                                int unused = AbstractC6992vf.this.f28368h;
                            }
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
