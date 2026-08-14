package com.byazt.nrl;

import com.byazt.gpz.C8044y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9146mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9865mj;
import com.byazt.ugc.C10210mj;

/* JADX INFO: renamed from: com.byazt.nrl.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 120})
public class C9213mj extends AbstractC9741dt<EnumC9865mj, C8044y> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9146mj f41005a = new InterfaceC9146mj() { // from class: com.byazt.nrl.mj.1
        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: a */
        public void mo33644a(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: dt */
        public void mo33645dt(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: i */
        public void mo33646i(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: mj */
        public void mo33647mj(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: t */
        public void mo33648t(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: vf */
        public void mo33649vf(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: w */
        public void mo33650w(C8044y c8044y, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9146mj
        /* JADX INFO: renamed from: y */
        public void mo33651y(C8044y c8044y, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mEasyPlayLifecycleObserver onEnd");
            if (c8044y == null || c8044y.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9213mj.this.f43814vf.remove(c8044y.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9213mj.this.f41005a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43455a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10210mj c10210mj = new C10210mj(str, str2);
        c10210mj.m46977vf(this.f41005a);
        m46971vf(str, c10210mj);
    }

    /* JADX INFO: renamed from: vf */
    public void m43457vf(String str, EnumC9865mj enumC9865mj, C9747y c9747y) {
        AbstractC9744t<EnumC9865mj, C8044y> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10210mj) {
            ((C10210mj) abstractC9744tM46969vf).m49854vf(enumC9865mj, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43456vf(String str, EnumC9865mj enumC9865mj) {
        m43457vf(str, enumC9865mj, null);
    }
}
