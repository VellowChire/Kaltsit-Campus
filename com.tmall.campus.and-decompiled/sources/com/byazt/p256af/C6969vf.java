package com.byazt.p256af;

import com.byazt.etf.C7705a;
import com.byazt.etf.C7710vf;
import com.byazt.gpz.C8042vf;
import com.byazt.nrl.C9215vf;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9867vf;

/* JADX INFO: renamed from: com.byazt.af.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 16})
public class C6969vf {
    /* JADX INFO: renamed from: vf */
    public static void m26638vf(final C7088k c7088k, final String str, final int i, final int i2, String str2) {
        if (c7088k == null) {
            return;
        }
        C9215vf c9215vfM26637vf = m26637vf();
        c9215vfM26637vf.m43465a(str2, c7088k.m28184el());
        c9215vfM26637vf.m46972vf(str2, new C7705a());
        c9215vfM26637vf.m46972vf(str2, new C7710vf());
        c9215vfM26637vf.m46970vf(str2, new AbstractC9741dt.vf() { // from class: com.byazt.af.vf.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8042vf) {
                    C8042vf c8042vf = (C8042vf) interfaceC9740a;
                    c8042vf.f43822g = c7088k;
                    c8042vf.f43823mj = i;
                    c8042vf.f43825y = str;
                    c8042vf.f34765vf = i2;
                }
            }
        });
        m26639vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26639vf(String str) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            c9215vfM26637vf.m43466vf(str, EnumC9867vf.CREATED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26640vf(String str, int i) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9215vfM26637vf.m43467vf(str, EnumC9867vf.STARTED, c9747y);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26630a(String str, int i) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9215vfM26637vf.m43467vf(str, EnumC9867vf.MARKET_OPENED, c9747y);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26629a(String str) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            c9215vfM26637vf.m43466vf(str, EnumC9867vf.MARKET_CLOSED);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26636t(String str, int i) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9215vfM26637vf.m43467vf(str, EnumC9867vf.DOWNLOAD_STARTED, c9747y);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26635t(String str) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            c9215vfM26637vf.m43466vf(str, EnumC9867vf.DOWNLOAD_PAUSED);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26632dt(String str, int i) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9215vfM26637vf.m43467vf(str, EnumC9867vf.DOWNLOAD_FAILED, c9747y);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26631dt(String str) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            c9215vfM26637vf.m43466vf(str, EnumC9867vf.DOWNLOAD_CANCELED);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m26633i(String str) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            c9215vfM26637vf.m43466vf(str, EnumC9867vf.DOWNLOAD_FINISHED);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m26634i(String str, int i) {
        C9215vf c9215vfM26637vf = m26637vf();
        if (c9215vfM26637vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9215vfM26637vf.m43467vf(str, EnumC9867vf.END, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9215vf m26637vf() {
        return (C9215vf) C9742i.m46974vf(3);
    }
}
