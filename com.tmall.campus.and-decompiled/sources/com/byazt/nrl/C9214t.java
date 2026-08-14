package com.byazt.nrl;

import com.byazt.gpz.C8041t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9147t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9866t;
import com.byazt.ugc.C10211t;

/* JADX INFO: renamed from: com.byazt.nrl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 15})
public class C9214t extends AbstractC9741dt<EnumC9866t, C8041t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9147t f41007a = new InterfaceC9147t() { // from class: com.byazt.nrl.t.1
        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: a */
        public void mo33593a(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: dt */
        public void mo33594dt(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: i */
        public void mo33595i(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: t */
        public void mo33597t(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: vf */
        public void mo33598vf(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: w */
        public void mo33599w(C8041t c8041t, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9147t
        /* JADX INFO: renamed from: mj */
        public void mo33596mj(C8041t c8041t, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAdShowCenterObserver onEnd");
            if (c8041t == null || c8041t.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9214t.this.f43814vf.remove(c8041t.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9214t.this.f41007a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43460a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10211t c10211t = new C10211t(str, str2);
        c10211t.m46977vf(this.f41007a);
        m46971vf(str, c10211t);
    }

    /* JADX INFO: renamed from: vf */
    public void m43462vf(String str, EnumC9866t enumC9866t, C9747y c9747y) {
        AbstractC9744t<EnumC9866t, C8041t> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10211t) {
            ((C10211t) abstractC9744tM46969vf).m49856vf(enumC9866t, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43461vf(String str, EnumC9866t enumC9866t) {
        m43462vf(str, enumC9866t, null);
    }
}
