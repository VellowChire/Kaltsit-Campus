package com.byazt.nrl;

import com.byazt.gpz.C8043w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9149w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9868w;
import com.byazt.ugc.C10213w;

/* JADX INFO: renamed from: com.byazt.nrl.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 80})
public class C9216w extends AbstractC9741dt<EnumC9868w, C8043w> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9149w f41011a = new InterfaceC9149w() { // from class: com.byazt.nrl.w.1
        @Override // com.byazt.p544nj.InterfaceC9149w
        /* JADX INFO: renamed from: a */
        public void mo33617a(C8043w c8043w, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9149w
        /* JADX INFO: renamed from: t */
        public void mo33619t(C8043w c8043w, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9149w
        /* JADX INFO: renamed from: vf */
        public void mo33620vf(C8043w c8043w, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9149w
        /* JADX INFO: renamed from: dt */
        public void mo33618dt(C8043w c8043w, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAppLifecycleObserver onEnd");
            if (c8043w == null || c8043w.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9216w.this.f43814vf.remove(c8043w.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9216w.this.f41011a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43470a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10213w c10213w = new C10213w(str, str2);
        c10213w.m46977vf(this.f41011a);
        m46971vf(str, c10213w);
    }

    /* JADX INFO: renamed from: vf */
    public void m43472vf(String str, EnumC9868w enumC9868w, C9747y c9747y) {
        AbstractC9744t<EnumC9868w, C8043w> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10213w) {
            ((C10213w) abstractC9744tM46969vf).m49860vf(enumC9868w, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43471vf(String str, EnumC9868w enumC9868w) {
        m43472vf(str, enumC9868w, null);
    }
}
