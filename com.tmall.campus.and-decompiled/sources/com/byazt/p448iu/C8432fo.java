package com.byazt.p448iu;

import android.graphics.PointF;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8969h;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.iu.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 88})
public class C8432fo implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final vf f37075a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC7354ju<PointF, PointF> f37076dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f37077fo;

    /* JADX INFO: renamed from: g */
    public final C7348a f37078g;

    /* JADX INFO: renamed from: i */
    public final C7348a f37079i;

    /* JADX INFO: renamed from: mj */
    public final C7348a f37080mj;

    /* JADX INFO: renamed from: t */
    public final C7348a f37081t;

    /* JADX INFO: renamed from: vf */
    public final String f37082vf;

    /* JADX INFO: renamed from: w */
    public final C7348a f37083w;

    /* JADX INFO: renamed from: y */
    public final C7348a f37084y;

    /* JADX INFO: renamed from: z */
    public final boolean f37085z;

    /* JADX INFO: renamed from: com.byazt.iu.fo$vf */
    public enum vf {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: t */
        public final int f37089t;

        vf(int i) {
            this.f37089t = i;
        }

        /* JADX INFO: renamed from: vf */
        public static vf m38540vf(int i) {
            for (vf vfVar : values()) {
                if (vfVar.f37089t == i) {
                    return vfVar;
                }
            }
            return null;
        }
    }

    public C8432fo(String str, vf vfVar, C7348a c7348a, InterfaceC7354ju<PointF, PointF> interfaceC7354ju, C7348a c7348a2, C7348a c7348a3, C7348a c7348a4, C7348a c7348a5, C7348a c7348a6, boolean z, boolean z2) {
        this.f37082vf = str;
        this.f37075a = vfVar;
        this.f37081t = c7348a;
        this.f37076dt = interfaceC7354ju;
        this.f37079i = c7348a2;
        this.f37083w = c7348a3;
        this.f37080mj = c7348a4;
        this.f37084y = c7348a5;
        this.f37078g = c7348a6;
        this.f37077fo = z;
        this.f37085z = z2;
    }

    /* JADX INFO: renamed from: vf */
    public String m38537vf() {
        return this.f37082vf;
    }

    public vf getType() {
        return this.f37075a;
    }

    /* JADX INFO: renamed from: a */
    public C7348a m38530a() {
        return this.f37081t;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC7354ju<PointF, PointF> m38536t() {
        return this.f37076dt;
    }

    /* JADX INFO: renamed from: dt */
    public C7348a m38531dt() {
        return this.f37079i;
    }

    /* JADX INFO: renamed from: i */
    public C7348a m38534i() {
        return this.f37083w;
    }

    /* JADX INFO: renamed from: w */
    public C7348a m38538w() {
        return this.f37080mj;
    }

    /* JADX INFO: renamed from: mj */
    public C7348a m38535mj() {
        return this.f37084y;
    }

    /* JADX INFO: renamed from: y */
    public C7348a m38539y() {
        return this.f37078g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m38533g() {
        return this.f37077fo;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m38532fo() {
        return this.f37085z;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8969h(c8318y, abstractC7487t, this);
    }
}
