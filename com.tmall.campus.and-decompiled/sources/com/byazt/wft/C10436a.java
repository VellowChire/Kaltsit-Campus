package com.byazt.wft;

import com.byazt.hel.C8118t;
import com.byazt.p253ac.InterfaceC6960vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wft.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 832, 63})
public class C10436a implements InterfaceC6960vf {

    /* JADX INFO: renamed from: vf */
    public static C10436a f47462vf;

    /* JADX INFO: renamed from: a */
    public C8118t.vf f47463a;

    private C10436a() {
    }

    /* JADX INFO: renamed from: vf */
    public C8118t.vf m50947vf() {
        return this.f47463a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m50945vf(C8118t.vf vfVar, boolean z) {
        C10436a c10436a = new C10436a();
        f47462vf = c10436a;
        if (z) {
            c10436a.f47463a = new C10439vf(vfVar);
        } else {
            c10436a.f47463a = vfVar;
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m50946dt(String str, String str2) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36506a(str, str2);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: vf */
    public void mo26517vf(String str, String str2) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36510t(str, str2);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: a */
    public void mo26514a(String str, String str2) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36508dt(str, str2);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: vf */
    public void mo26518vf(String str, String str2, Throwable th) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36513vf(str, str2, th);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: t */
    public void mo26516t(String str, String str2) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36509i(str, str2);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: a */
    public void mo26515a(String str, String str2, Throwable th) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36507a(str, str2, th);
        }
    }

    @Override // com.byazt.p253ac.InterfaceC6960vf
    /* JADX INFO: renamed from: vf */
    public void mo26519vf(String str, Throwable th) {
        C8118t.vf vfVar = this.f47463a;
        if (vfVar != null) {
            vfVar.mo36514vf(str, th);
        }
    }
}
