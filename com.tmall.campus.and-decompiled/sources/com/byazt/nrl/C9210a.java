package com.byazt.nrl;

import com.byazt.gpz.C8037a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9143a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9862a;
import com.byazt.ugc.C10207a;

/* JADX INFO: renamed from: com.byazt.nrl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 63})
public class C9210a extends AbstractC9741dt<EnumC9862a, C8037a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9143a f40999a = new InterfaceC9143a() { // from class: com.byazt.nrl.a.1
        @Override // com.byazt.p544nj.InterfaceC9143a
        /* JADX INFO: renamed from: a */
        public void mo33622a(C8037a c8037a, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9143a
        /* JADX INFO: renamed from: t */
        public void mo33624t(C8037a c8037a, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9143a
        /* JADX INFO: renamed from: vf */
        public void mo33625vf(C8037a c8037a, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9143a
        /* JADX INFO: renamed from: dt */
        public void mo33623dt(C8037a c8037a, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAdLoadCenterObserver onLoaded");
            if (c8037a == null || c8037a.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9210a.this.f43814vf.remove(c8037a.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9210a.this.f40999a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43440a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10207a c10207a = new C10207a(str, str2);
        c10207a.m46977vf(this.f40999a);
        m46971vf(str, c10207a);
    }

    /* JADX INFO: renamed from: vf */
    public void m43442vf(String str, EnumC9862a enumC9862a, C9747y c9747y) {
        AbstractC9744t<EnumC9862a, C8037a> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10207a) {
            ((C10207a) abstractC9744tM46969vf).m49848vf(enumC9862a, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43441vf(String str, EnumC9862a enumC9862a) {
        m43442vf(str, enumC9862a, null);
    }
}
