package com.byazt.nrl;

import com.byazt.gpz.C8042vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9148vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9867vf;
import com.byazt.ugc.C10212vf;

/* JADX INFO: renamed from: com.byazt.nrl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 16})
public class C9215vf extends AbstractC9741dt<EnumC9867vf, C8042vf> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9148vf f41009a = new InterfaceC9148vf() { // from class: com.byazt.nrl.vf.1
        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: a */
        public void mo33578a(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: dt */
        public void mo33579dt(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: g */
        public void mo33581g(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: i */
        public void mo33582i(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: mj */
        public void mo33583mj(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: t */
        public void mo33584t(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: vf */
        public void mo33585vf(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: w */
        public void mo33586w(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: y */
        public void mo33587y(C8042vf c8042vf, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9148vf
        /* JADX INFO: renamed from: fo */
        public void mo33580fo(C8042vf c8042vf, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAdDownloadLifecycleObserver onEnd");
            if (c8042vf == null || c8042vf.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9215vf.this.f43814vf.remove(c8042vf.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9215vf.this.f41009a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43465a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10212vf c10212vf = new C10212vf(str, str2);
        c10212vf.m46977vf(this.f41009a);
        m46971vf(str, c10212vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m43467vf(String str, EnumC9867vf enumC9867vf, C9747y c9747y) {
        AbstractC9744t<EnumC9867vf, C8042vf> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10212vf) {
            ((C10212vf) abstractC9744tM46969vf).m49858vf(enumC9867vf, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43466vf(String str, EnumC9867vf enumC9867vf) {
        m43467vf(str, enumC9867vf, null);
    }
}
