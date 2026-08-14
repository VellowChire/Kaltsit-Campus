package com.byazt.p704uq;

import android.content.Context;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uq.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1308, 15})
public class C10259t extends C10260vf {

    /* JADX INFO: renamed from: dt */
    public C10262y f46520dt;

    /* JADX INFO: renamed from: fo */
    public C7762a f46521fo;

    /* JADX INFO: renamed from: g */
    public int f46522g;

    /* JADX INFO: renamed from: i */
    public C10261w f46523i;

    /* JADX INFO: renamed from: l */
    public boolean f46524l;

    /* JADX INFO: renamed from: mj */
    public String f46525mj;

    /* JADX INFO: renamed from: w */
    public Context f46526w;

    /* JADX INFO: renamed from: y */
    public int f46527y = 1;

    /* JADX INFO: renamed from: z */
    public boolean f46528z;

    public C10259t(Context context, String str, C10261w c10261w, C10262y c10262y, C7762a c7762a, boolean z) {
        this.f46526w = context;
        this.f46525mj = str;
        this.f46523i = c10261w;
        this.f46528z = c10261w.m50219i();
        this.f46529a = c10261w.mo50210a();
        this.f46520dt = c10262y;
        this.f46521fo = c7762a;
        this.f46524l = z;
    }

    /* JADX INFO: renamed from: dt */
    public C10261w m50203dt() {
        return this.f46523i;
    }

    /* JADX INFO: renamed from: i */
    public C10262y m50206i() {
        return this.f46520dt;
    }

    public Context getContext() {
        return this.f46526w;
    }

    /* JADX INFO: renamed from: w */
    public String m50208w() {
        return this.f46525mj;
    }

    /* JADX INFO: renamed from: mj */
    public C7762a m50207mj() {
        return this.f46521fo;
    }

    /* JADX INFO: renamed from: y */
    public int m50209y() {
        return this.f46522g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m50205g() {
        return this.f46528z;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m50204fo() {
        return this.f46524l;
    }
}
