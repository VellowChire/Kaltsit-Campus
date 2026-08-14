package com.byazt.p435ih;

import com.byazt.bvr.AbstractC7295vf;
import com.byazt.p271az.C7088k;
import com.byazt.p339dz.C7592w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;

/* JADX INFO: renamed from: com.byazt.ih.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 602, 15})
public class C8324t {

    /* JADX INFO: renamed from: dt */
    public final int f36791dt;

    /* JADX INFO: renamed from: i */
    public int f36792i;

    /* JADX INFO: renamed from: mj */
    public final AbstractC7295vf f36793mj;

    /* JADX INFO: renamed from: w */
    public final C7592w f36796w;

    /* JADX INFO: renamed from: vf */
    public int f36795vf = 0;

    /* JADX INFO: renamed from: a */
    public int f36790a = 0;

    /* JADX INFO: renamed from: t */
    public int f36794t = 1000;

    public C8324t(boolean z, C7088k c7088k, C7592w c7592w, AbstractC7295vf abstractC7295vf) {
        int iM52288i;
        this.f36796w = c7592w;
        this.f36793mj = abstractC7295vf;
        if (z) {
            iM52288i = C9390c.m44357a().m52246dt(C11136po.m54514l(c7088k));
        } else {
            iM52288i = C9390c.m44357a().m52288i(C11136po.m54514l(c7088k));
        }
        this.f36791dt = iM52288i;
    }

    /* JADX INFO: renamed from: vf */
    public long m38206vf() {
        return this.f36796w.m32637mg();
    }

    /* JADX INFO: renamed from: a */
    public int m38198a() {
        return this.f36792i;
    }

    /* JADX INFO: renamed from: vf */
    public void m38207vf(int i) {
        this.f36792i += i;
    }

    /* JADX INFO: renamed from: t */
    public int m38204t() {
        return this.f36791dt;
    }

    /* JADX INFO: renamed from: dt */
    public int m38200dt() {
        return this.f36793mj.m30435ab();
    }

    /* JADX INFO: renamed from: i */
    public int m38202i() {
        return this.f36795vf;
    }

    /* JADX INFO: renamed from: w */
    public int m38208w() {
        return this.f36790a;
    }

    /* JADX INFO: renamed from: mj */
    public void m38203mj() {
        this.f36795vf++;
    }

    /* JADX INFO: renamed from: y */
    public void m38209y() {
        this.f36790a++;
    }

    /* JADX INFO: renamed from: a */
    public void m38199a(int i) {
        this.f36790a = i;
    }

    /* JADX INFO: renamed from: t */
    public void m38205t(int i) {
        this.f36794t = i;
    }

    /* JADX INFO: renamed from: g */
    public int m38201g() {
        return this.f36794t;
    }
}
