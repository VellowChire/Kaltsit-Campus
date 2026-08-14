package com.byazt.p256af;

import com.byazt.etf.C7711w;
import com.byazt.gpz.C8039i;
import com.byazt.nrl.C9212i;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9864i;

/* JADX INFO: renamed from: com.byazt.af.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 71})
public class C6966dt {
    /* JADX INFO: renamed from: vf */
    public static void m26604vf(final C7088k c7088k, final String str, final int i, String str2) {
        if (c7088k == null) {
            return;
        }
        C9212i c9212iM26603vf = m26603vf();
        c9212iM26603vf.m43450a(str2, c7088k.m28184el());
        c9212iM26603vf.m46972vf(str2, new C7711w());
        c9212iM26603vf.m46970vf(str2, new AbstractC9741dt.vf() { // from class: com.byazt.af.dt.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8039i) {
                    C8039i c8039i = (C8039i) interfaceC9740a;
                    C7088k c7088k2 = c7088k;
                    c8039i.f43822g = c7088k2;
                    c8039i.f43823mj = i;
                    c8039i.f43825y = str;
                    c8039i.f34747dt = c7088k2.m28539zc();
                }
            }
        });
        m26605vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26605vf(String str) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            c9212iM26603vf.m43451vf(str, EnumC9864i.CREATED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26598a(String str) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            c9212iM26603vf.m43451vf(str, EnumC9864i.ATTACHED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26606vf(String str, int i) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9212iM26603vf.m43452vf(str, EnumC9864i.FOCUSED, c9747y);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26602t(String str) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            c9212iM26603vf.m43451vf(str, EnumC9864i.VISIBLED);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26600dt(String str) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            c9212iM26603vf.m43451vf(str, EnumC9864i.INVISIBLED);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m26601i(String str) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            c9212iM26603vf.m43451vf(str, EnumC9864i.DETACHED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26599a(String str, int i) {
        C9212i c9212iM26603vf = m26603vf();
        if (c9212iM26603vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9212iM26603vf.m43452vf(str, EnumC9864i.END, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9212i m26603vf() {
        return (C9212i) C9742i.m46974vf(5);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m26607w(String str) {
        InterfaceC9740a context = m26603vf().getContext(str);
        return (context instanceof C8039i) && ((C8039i) context).f34749vf != null;
    }
}
