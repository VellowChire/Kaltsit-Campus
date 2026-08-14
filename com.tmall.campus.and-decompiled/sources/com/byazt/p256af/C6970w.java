package com.byazt.p256af;

import com.byazt.etf.C7712y;
import com.byazt.gpz.C8044y;
import com.byazt.nrl.C9213mj;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9865mj;

/* JADX INFO: renamed from: com.byazt.af.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 80})
public class C6970w {
    /* JADX INFO: renamed from: vf */
    public static void m26648vf(final C7088k c7088k, final String str, final int i, final int i2, String str2) {
        if (c7088k == null) {
            return;
        }
        C9213mj c9213mjM26647vf = m26647vf();
        c9213mjM26647vf.m43455a(str2, c7088k.m28184el());
        c9213mjM26647vf.m46972vf(str2, new C7712y());
        c9213mjM26647vf.m46970vf(str2, new AbstractC9741dt.vf() { // from class: com.byazt.af.w.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8044y) {
                    C8044y c8044y = (C8044y) interfaceC9740a;
                    c8044y.f43822g = c7088k;
                    c8044y.f43823mj = i;
                    c8044y.f43825y = str;
                    c8044y.f34770vf = i2;
                }
            }
        });
        m26649vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26649vf(String str) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            c9213mjM26647vf.m43456vf(str, EnumC9865mj.CREATED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26641a(String str) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            c9213mjM26647vf.m43456vf(str, EnumC9865mj.STARTED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26650vf(String str, int i) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9213mjM26647vf.m43457vf(str, EnumC9865mj.LOADED, c9747y);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26645t(String str) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            c9213mjM26647vf.m43456vf(str, EnumC9865mj.RENDER_STARTED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26642a(String str, int i) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9213mjM26647vf.m43457vf(str, EnumC9865mj.RENDERED, c9747y);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26646t(String str, int i) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9213mjM26647vf.m43457vf(str, EnumC9865mj.SHOWED, c9747y);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26643dt(String str) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            c9213mjM26647vf.m43456vf(str, EnumC9865mj.CLICKED);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26644dt(String str, int i) {
        C9213mj c9213mjM26647vf = m26647vf();
        if (c9213mjM26647vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9213mjM26647vf.m43457vf(str, EnumC9865mj.END, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9213mj m26647vf() {
        return (C9213mj) C9742i.m46974vf(6);
    }
}
