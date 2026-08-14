package com.byazt.nrl;

import com.byazt.gpz.C8039i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9145i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9864i;
import com.byazt.ugc.C10209i;

/* JADX INFO: renamed from: com.byazt.nrl.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 73})
public class C9212i extends AbstractC9741dt<EnumC9864i, C8039i> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9145i f41003a = new InterfaceC9145i() { // from class: com.byazt.nrl.i.1
        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: a */
        public void mo33632a(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: dt */
        public void mo33633dt(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: i */
        public void mo33634i(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: t */
        public void mo33636t(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: vf */
        public void mo33637vf(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: w */
        public void mo33638w(C8039i c8039i, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9145i
        /* JADX INFO: renamed from: mj */
        public void mo33635mj(C8039i c8039i, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAdViewCenterObserver onEnd");
            if (c8039i == null || c8039i.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9212i.this.f43814vf.remove(c8039i.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9212i.this.f41003a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43450a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10209i c10209i = new C10209i(str, str2);
        c10209i.m46977vf(this.f41003a);
        m46971vf(str, c10209i);
    }

    /* JADX INFO: renamed from: vf */
    public void m43452vf(String str, EnumC9864i enumC9864i, C9747y c9747y) {
        AbstractC9744t<EnumC9864i, C8039i> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10209i) {
            ((C10209i) abstractC9744tM46969vf).m49852vf(enumC9864i, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43451vf(String str, EnumC9864i enumC9864i) {
        m43452vf(str, enumC9864i, null);
    }
}
