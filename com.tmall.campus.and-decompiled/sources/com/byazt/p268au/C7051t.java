package com.byazt.p268au;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.fim.C7776t;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.C7340vf;
import com.byazt.p315cx.C7452ju;
import com.byazt.p483kk.C8651a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.p710uy.InterfaceC10291t;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.p824zu.InterfaceC11204t;
import com.byazt.qrv.C9660vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.au.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1456, 15})
public class C7051t implements InterfaceC10291t {

    /* JADX INFO: renamed from: a */
    public C10885vf f28748a;

    /* JADX INFO: renamed from: dt */
    public boolean f28749dt;

    /* JADX INFO: renamed from: t */
    public C9660vf f28750t;

    /* JADX INFO: renamed from: vf */
    public C7452ju f28751vf;

    public C7051t(Context context, C10885vf c10885vf, C9660vf c9660vf, boolean z) {
        this.f28748a = c10885vf;
        this.f28749dt = z;
        C8651a.m40000a(MediationConstant.TAG, "CSJMSplashLoader 构造函数创建 mAdSlotValueSet = " + this.f28748a + " mAdSlotValueSet.getCodeId() = " + this.f28748a.mo28810dt());
        if (this.f28748a != null) {
            this.f28751vf = new C7452ju(context);
            this.f28750t = c9660vf;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        mo27502vf(-1);
    }

    @Override // com.byazt.p710uy.InterfaceC10291t
    /* JADX INFO: renamed from: vf */
    public void mo27502vf(int i) {
        final C7776t c7776tM53087ju;
        C8651a.m40000a(MediationConstant.TAG, "CSJMSplashLoader load timeout = ".concat(String.valueOf(i)));
        C8149vf.m36815vf().m36819a();
        C10105a c10105a = new C10105a(3, this.f28748a.m53107n(), this.f28748a.m34116s());
        c10105a.m49229vf(this.f28749dt);
        if (i != -1) {
            c10105a.mo49231w(i);
        }
        C10881a c10881aM53109yz = this.f28748a.m53109yz();
        this.f28751vf.m31489vf(c10105a, (c10881aM53109yz == null || (c7776tM53087ju = c10881aM53109yz.m53087ju()) == null || TextUtils.isEmpty(c7776tM53087ju.m34283vf()) || TextUtils.isEmpty(c7776tM53087ju.m34282t()) || TextUtils.isEmpty(c7776tM53087ju.m34280a())) ? null : new AbstractC10174z() { // from class: com.byazt.au.t.1
            @Override // com.byazt.p688tw.AbstractC10174z
            /* JADX INFO: renamed from: vf */
            public int mo27506vf() {
                String strM34283vf = c7776tM53087ju.m34283vf();
                strM34283vf.hashCode();
                switch (strM34283vf) {
                    case "klevin":
                        return 9;
                    case "pangle":
                        return 1;
                    case "sigmob":
                        return 8;
                    case "xiaomi":
                        return 10;
                    case "ks":
                        return 7;
                    case "gdt":
                        return 3;
                    case "baidu":
                        return 6;
                    case "mintegral":
                        return 4;
                    default:
                        return super.mo27506vf();
                }
            }

            @Override // com.byazt.p688tw.AbstractC10174z
            /* JADX INFO: renamed from: a */
            public String mo27503a() {
                return c7776tM53087ju.m34280a();
            }

            @Override // com.byazt.p688tw.AbstractC10174z
            /* JADX INFO: renamed from: t */
            public String mo27505t() {
                return c7776tM53087ju.m34282t();
            }

            @Override // com.byazt.p688tw.AbstractC10174z
            /* JADX INFO: renamed from: dt */
            public String mo27504dt() {
                return c7776tM53087ju.m34281dt();
            }
        }, new InterfaceC11204t() { // from class: com.byazt.au.t.2
            @Override // com.byazt.p824zu.InterfaceC11204t
            /* JADX INFO: renamed from: vf */
            public void mo27508vf(C7303vf c7303vf) {
                C8651a.m40000a(MediationConstant.TAG, "CSJMSplashLoader onSplashAdLoadFail");
                if (c7303vf == null || C7051t.this.f28750t == null) {
                    return;
                }
                C7340vf c7340vf = new C7340vf(c7303vf.f30746vf, c7303vf.f30742a);
                C7051t.this.f28750t.mo39210vf(c7340vf);
                C7051t.this.f28750t.mo39209vf(null, c7340vf);
            }

            @Override // com.byazt.p824zu.InterfaceC11204t
            /* JADX INFO: renamed from: vf */
            public void mo27507vf() {
                C8651a.m40000a(MediationConstant.TAG, "CSJMSplashLoader onSplashAdLoadSuccess");
                if (C7051t.this.f28750t != null) {
                    C7052vf c7052vf = new C7052vf(C7051t.this.f28751vf, C7051t.this.f28750t);
                    C7051t.this.f28750t.mo39208vf(c7052vf);
                    C7051t.this.f28750t.mo39207a(c7052vf);
                }
            }
        });
    }
}
