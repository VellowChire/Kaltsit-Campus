package com.byazt.p704uq;

import android.text.TextUtils;
import com.byazt.p271az.C7080gt;
import com.byazt.p271az.C7082hz;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7118vf;
import com.byazt.p427hz.C8192dt;
import com.byazt.p593ps.C9519a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;

/* JADX INFO: renamed from: com.byazt.uq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1308, 63})
public class C10254a extends C10260vf {

    /* JADX INFO: renamed from: dt */
    public int f46483dt;

    /* JADX INFO: renamed from: fo */
    public boolean f46484fo;

    /* JADX INFO: renamed from: g */
    public int f46485g;

    /* JADX INFO: renamed from: i */
    public C9519a f46486i;

    /* JADX INFO: renamed from: ju */
    public boolean f46487ju;

    /* JADX INFO: renamed from: l */
    public boolean f46488l;

    /* JADX INFO: renamed from: mj */
    public int f46489mj;

    /* JADX INFO: renamed from: w */
    public int f46490w;

    /* JADX INFO: renamed from: y */
    public C8192dt f46491y;

    /* JADX INFO: renamed from: z */
    public C7118vf f46492z;

    public C10254a(C7088k c7088k, boolean z) {
        if (c7088k == null) {
            return;
        }
        this.f46529a = c7088k;
        this.f46487ju = z;
        this.f46488l = C7084if.m28061vf(c7088k) == 2;
        m50138a(c7088k);
    }

    /* JADX INFO: renamed from: a */
    private void m50138a(C7088k c7088k) {
        int iM28479vi = c7088k.m28479vi();
        C7082hz c7082hzM28068w = C7084if.m28068w(c7088k);
        C7080gt c7080gtM28058mj = C7084if.m28058mj(c7088k);
        if (TextUtils.isEmpty(C7104ox.m28725vf(c7088k))) {
            this.f46483dt = 1;
        } else if (m50143t(c7088k)) {
            if (m50146vf(c7082hzM28068w) || m50145vf(c7080gtM28058mj)) {
                this.f46483dt = 2;
            } else {
                if (m50140a(c7082hzM28068w) || m50139a(c7080gtM28058mj)) {
                    C7084if.m28064vf(c7088k, 1);
                }
                this.f46483dt = 1;
            }
        } else if (iM28479vi == 1) {
            this.f46483dt = 1;
        } else {
            this.f46483dt = 2;
        }
        m50141dt(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50146vf(C7082hz c7082hz) {
        return c7082hz != null && m50144vf(c7082hz.m28030y()) == 2;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50145vf(C7080gt c7080gt) {
        return c7080gt != null && c7080gt.m27995mj() == 2;
    }

    /* JADX INFO: renamed from: a */
    private boolean m50140a(C7082hz c7082hz) {
        return c7082hz != null && m50144vf(c7082hz.m28030y()) == 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m50139a(C7080gt c7080gt) {
        return c7080gt != null && c7080gt.m27995mj() == 0;
    }

    /* JADX INFO: renamed from: vf */
    private int m50144vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m50143t(C7088k c7088k) {
        return C7084if.m28061vf(c7088k) == 2;
    }

    /* JADX INFO: renamed from: dt */
    private void m50141dt(C7088k c7088k) {
        m50142i(c7088k);
        m50147w(c7088k);
    }

    /* JADX INFO: renamed from: i */
    private void m50142i(C7088k c7088k) {
        C7109r c7109r;
        if (c7088k.m28346pv() == null || (c7109r = c7088k.m28346pv().get(0)) == null) {
            return;
        }
        String strM28759vf = c7109r.m28759vf();
        if (TextUtils.isEmpty(strM28759vf)) {
            return;
        }
        this.f46490w = c7109r.m28752a();
        this.f46489mj = c7109r.m28758t();
        this.f46486i = new C9519a(strM28759vf, c7109r.m28757mj());
    }

    /* JADX INFO: renamed from: w */
    private void m50147w(C7088k c7088k) {
        this.f46491y = C7104ox.m28719lg(c7088k);
        this.f46485g = C11136po.m54514l(c7088k);
        this.f46484fo = c7088k.m28254ja();
    }

    /* JADX INFO: renamed from: dt */
    public C9519a m50148dt() {
        return this.f46486i;
    }

    /* JADX INFO: renamed from: i */
    public int m50151i() {
        return this.f46490w;
    }

    /* JADX INFO: renamed from: w */
    public int m50157w() {
        return this.f46489mj;
    }

    /* JADX INFO: renamed from: mj */
    public C8192dt m50154mj() {
        return this.f46491y;
    }

    /* JADX INFO: renamed from: y */
    public int m50158y() {
        return this.f46485g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m50150g() {
        return this.f46484fo;
    }

    /* JADX INFO: renamed from: fo */
    public int m50149fo() {
        return this.f46483dt;
    }

    /* JADX INFO: renamed from: z */
    public C7118vf m50159z() {
        return this.f46492z;
    }

    /* JADX INFO: renamed from: vf */
    public void m50155vf(C7118vf c7118vf) {
        this.f46492z = c7118vf;
    }

    /* JADX INFO: renamed from: l */
    public boolean m50153l() {
        return this.f46488l;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m50152ju() {
        return this.f46487ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m50156vf(boolean z) {
        this.f46487ju = z;
    }
}
