package com.byazt.p256af;

import com.byazt.etf.C7707i;
import com.byazt.gpz.C8038dt;
import com.byazt.nrl.C9211dt;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9863dt;

/* JADX INFO: renamed from: com.byazt.af.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 15})
public class C6968t {
    /* JADX INFO: renamed from: vf */
    public static void m26625vf(final C7088k c7088k, final String str, final int i, final int i2, String str2) {
        if (c7088k == null) {
            return;
        }
        C9211dt c9211dtM26624vf = m26624vf();
        c9211dtM26624vf.m43445a(str2, c7088k.m28184el());
        c9211dtM26624vf.m46972vf(str2, new C7707i());
        c9211dtM26624vf.m46970vf(str2, new AbstractC9741dt.vf() { // from class: com.byazt.af.t.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8038dt) {
                    C8038dt c8038dt = (C8038dt) interfaceC9740a;
                    c8038dt.f43822g = c7088k;
                    c8038dt.f43823mj = i;
                    c8038dt.f43825y = str;
                    c8038dt.f34745vf = i2;
                }
            }
        });
        m26626vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26626vf(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.CREATED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26618a(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.INITIALIZED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26627vf(String str, int i) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9211dtM26624vf.m43447vf(str, EnumC9863dt.STARTED, c9747y);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26622t(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.PREPARED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26619a(String str, int i) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9211dtM26624vf.m43447vf(str, EnumC9863dt.PLAYED, c9747y);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26620dt(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.BUFFERED);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m26621i(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.PAUSED);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m26628w(String str) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            c9211dtM26624vf.m43446vf(str, EnumC9863dt.COMPLETED);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26623t(String str, int i) {
        C9211dt c9211dtM26624vf = m26624vf();
        if (c9211dtM26624vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9211dtM26624vf.m43447vf(str, EnumC9863dt.END, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9211dt m26624vf() {
        return (C9211dt) C9742i.m46974vf(2);
    }
}
