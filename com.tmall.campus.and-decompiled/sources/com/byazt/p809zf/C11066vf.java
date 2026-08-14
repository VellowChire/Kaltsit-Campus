package com.byazt.p809zf;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p505ln.C8806c;
import com.byazt.p506lp.C8838a;
import com.byazt.p506lp.InterfaceC8845vf;
import com.byazt.p573ou.C9370t;
import com.byazt.p644rz.C9858mj;
import com.byazt.p644rz.C9860vf;
import com.byazt.p644rz.C9861w;
import com.byazt.p644rz.InterfaceC9855a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10336a;
import com.byazt.p720vi.C10338i;
import com.byazt.p720vi.C10339t;
import com.byazt.p720vi.C10340vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.zf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_UNSUPPORTED, 16})
public class C11066vf {

    /* JADX INFO: renamed from: a */
    public C9861w f50745a;

    /* JADX INFO: renamed from: t */
    public int f50746t;

    /* JADX INFO: renamed from: vf */
    public C7898l f50747vf;

    private C11066vf(vf vfVar) {
        C7898l.vf vfVar2 = new C7898l.vf();
        long j = vfVar.f50753vf;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C7898l.vf vfVarM34936a = vfVar2.m34938vf(j, timeUnit).m34937t(vfVar.f50752t, timeUnit).m34936a(vfVar.f50748a, timeUnit);
        if (vfVar.f50749dt) {
            C9861w c9861w = new C9861w();
            this.f50745a = c9861w;
            vfVarM34936a.m34940vf(c9861w);
        }
        List<InterfaceC7893g> list = vfVar.f50750i;
        if (list != null && list.size() > 0) {
            Iterator<InterfaceC7893g> it = vfVar.f50750i.iterator();
            while (it.hasNext()) {
                vfVarM34936a.m34940vf(it.next());
            }
        }
        if (vfVar.f50751mj != null) {
            vfVarM34936a.m34939vf(vfVar.f50751mj);
        }
        vfVarM34936a.m34943vf(vfVar.f50754w);
        if (vfVar.f50755y == null) {
            vfVarM34936a.m34941vf(new C8838a());
        } else {
            vfVarM34936a.m34941vf(vfVar.f50755y);
        }
        this.f50747vf = vfVarM34936a.m34944vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m53997vf(Context context, boolean z, InterfaceC9855a interfaceC9855a) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (interfaceC9855a == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int iMo42508vf = interfaceC9855a.mo42508vf();
        this.f50746t = iMo42508vf;
        C9861w c9861w = this.f50745a;
        if (c9861w != null) {
            c9861w.m47413vf(iMo42508vf);
        }
        C9858mj.m47384vf().m47385vf(this.f50746t).m47381vf(z);
        C9858mj.m47384vf().m47385vf(this.f50746t).m47380vf(interfaceC9855a);
        C9858mj.m47384vf().m47385vf(this.f50746t).m47377vf(context, C8806c.m40980vf(context));
    }

    /* JADX INFO: renamed from: vf */
    public void m53996vf(Context context, boolean z) {
        C9860vf.m47390a(true);
        if (m53990vf(context) || (!C8806c.m40980vf(context) && z)) {
            C9858mj.m47384vf().m47386vf(this.f50746t, context).m47406dt();
            C9858mj.m47384vf().m47386vf(this.f50746t, context).m47410vf();
        }
        if (C8806c.m40980vf(context)) {
            C9858mj.m47384vf().m47386vf(this.f50746t, context).m47406dt();
            C9858mj.m47384vf().m47386vf(this.f50746t, context).m47410vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53989vf() {
        C9370t.m44280vf(C9370t.vf.DEBUG);
    }

    /* JADX INFO: renamed from: a */
    public C10338i m53991a() {
        return new C10338i(this.f50747vf);
    }

    /* JADX INFO: renamed from: t */
    public C10339t m53994t() {
        return new C10339t(this.f50747vf);
    }

    /* JADX INFO: renamed from: dt */
    public C10336a m53992dt() {
        return new C10336a(this.f50747vf);
    }

    /* JADX INFO: renamed from: vf */
    public C10336a m53995vf(String str, String str2, String str3) {
        return new C10336a(this.f50747vf, str, str2, str3);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m53990vf(Context context) {
        String strM40977a = C8806c.m40977a(context);
        if (strM40977a != null) {
            return strM40977a.endsWith(":push") || strM40977a.endsWith(":pushservice");
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public C10340vf m53993i() {
        return new C10340vf(this.f50747vf);
    }

    /* JADX INFO: renamed from: w */
    public C7898l m53998w() {
        return this.f50747vf;
    }

    /* JADX INFO: renamed from: com.byazt.zf.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_UNSUPPORTED, 303})
    public static final class vf {

        /* JADX INFO: renamed from: mj */
        public Bundle f50751mj;

        /* JADX INFO: renamed from: w */
        public Set<String> f50754w;

        /* JADX INFO: renamed from: y */
        public InterfaceC8845vf f50755y;

        /* JADX INFO: renamed from: dt */
        public boolean f50749dt = true;

        /* JADX INFO: renamed from: i */
        public final List<InterfaceC7893g> f50750i = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public int f50753vf = 10000;

        /* JADX INFO: renamed from: a */
        public int f50748a = 10000;

        /* JADX INFO: renamed from: t */
        public int f50752t = 10000;

        /* JADX INFO: renamed from: vf */
        public vf m54005vf(long j, TimeUnit timeUnit) {
            this.f50753vf = m54001vf("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m54003a(long j, TimeUnit timeUnit) {
            this.f50748a = m54001vf("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m54004t(long j, TimeUnit timeUnit) {
            this.f50752t = m54001vf("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m54008vf(boolean z) {
            this.f50749dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m54006vf(InterfaceC7893g interfaceC7893g) {
            this.f50750i.add(interfaceC7893g);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m54007vf(Set<String> set) {
            this.f50754w = set;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        private static int m54001vf(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }

        /* JADX INFO: renamed from: vf */
        public C11066vf m54009vf() {
            return new C11066vf(this);
        }
    }
}
