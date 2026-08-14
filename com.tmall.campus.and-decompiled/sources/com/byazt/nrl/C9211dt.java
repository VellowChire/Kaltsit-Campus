package com.byazt.nrl;

import com.byazt.gpz.C8038dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9144dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9863dt;
import com.byazt.ugc.C10208dt;

/* JADX INFO: renamed from: com.byazt.nrl.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 54, 71})
public class C9211dt extends AbstractC9741dt<EnumC9863dt, C8038dt> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9144dt f41001a = new InterfaceC9144dt() { // from class: com.byazt.nrl.dt.1
        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: a */
        public void mo33605a(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: dt */
        public void mo33606dt(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: g */
        public void mo33608g(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: i */
        public void mo33609i(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: mj */
        public void mo33610mj(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: t */
        public void mo33611t(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: vf */
        public void mo33612vf(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: w */
        public void mo33613w(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: y */
        public void mo33614y(C8038dt c8038dt, C9747y c9747y) {
        }

        @Override // com.byazt.p544nj.InterfaceC9144dt
        /* JADX INFO: renamed from: fo */
        public void mo33607fo(C8038dt c8038dt, C9747y c9747y) {
            AbstractC9744t abstractC9744t;
            C8826qa.m41136vf("Tmee_lifecycle", "mAdShowCenterObserver onEnd");
            if (c8038dt == null || c8038dt.m46979vf() == null || (abstractC9744t = (AbstractC9744t) C9211dt.this.f43814vf.remove(c8038dt.m46979vf())) == null) {
                return;
            }
            abstractC9744t.m46976a(C9211dt.this.f41001a);
        }
    };

    /* JADX INFO: renamed from: a */
    public void m43445a(String str, String str2) {
        if (str == null) {
            return;
        }
        C10208dt c10208dt = new C10208dt(str, str2);
        c10208dt.m46977vf(this.f41001a);
        m46971vf(str, c10208dt);
    }

    /* JADX INFO: renamed from: vf */
    public void m43447vf(String str, EnumC9863dt enumC9863dt, C9747y c9747y) {
        AbstractC9744t<EnumC9863dt, C8038dt> abstractC9744tM46969vf = m46969vf(str);
        if (abstractC9744tM46969vf instanceof C10208dt) {
            ((C10208dt) abstractC9744tM46969vf).m49850vf(enumC9863dt, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43446vf(String str, EnumC9863dt enumC9863dt) {
        m43447vf(str, enumC9863dt, null);
    }
}
