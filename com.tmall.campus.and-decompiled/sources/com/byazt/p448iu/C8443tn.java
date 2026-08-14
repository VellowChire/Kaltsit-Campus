package com.byazt.p448iu;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p302ci.C7348a;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8976ot;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.iu.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 86})
public class C8443tn implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final vf f37151a;

    /* JADX INFO: renamed from: dt */
    public final C7348a f37152dt;

    /* JADX INFO: renamed from: i */
    public final C7348a f37153i;

    /* JADX INFO: renamed from: t */
    public final C7348a f37154t;

    /* JADX INFO: renamed from: vf */
    public final String f37155vf;

    /* JADX INFO: renamed from: w */
    public final boolean f37156w;

    /* JADX INFO: renamed from: com.byazt.iu.tn$vf */
    public enum vf {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: vf */
        public static vf m38591vf(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public C8443tn(String str, vf vfVar, C7348a c7348a, C7348a c7348a2, C7348a c7348a3, boolean z) {
        this.f37155vf = str;
        this.f37151a = vfVar;
        this.f37154t = c7348a;
        this.f37152dt = c7348a2;
        this.f37153i = c7348a3;
        this.f37156w = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38590vf() {
        return this.f37155vf;
    }

    public vf getType() {
        return this.f37151a;
    }

    /* JADX INFO: renamed from: a */
    public C7348a m38586a() {
        return this.f37152dt;
    }

    /* JADX INFO: renamed from: t */
    public C7348a m38589t() {
        return this.f37154t;
    }

    /* JADX INFO: renamed from: dt */
    public C7348a m38587dt() {
        return this.f37153i;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38588i() {
        return this.f37156w;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8976ot(abstractC7487t, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.f37154t + ", end: " + this.f37152dt + ", offset: " + this.f37153i + C3781i.f5608d;
    }
}
