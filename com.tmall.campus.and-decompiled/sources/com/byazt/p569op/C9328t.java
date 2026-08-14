package com.byazt.p569op;

import android.content.Context;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7458y;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p776xs.InterfaceC10827a;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9656dt;

/* JADX INFO: renamed from: com.byazt.op.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, 15})
public class C9328t implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C10885vf f41322a;

    /* JADX INFO: renamed from: dt */
    public C9329vf f41323dt;

    /* JADX INFO: renamed from: t */
    public C9656dt f41324t;

    /* JADX INFO: renamed from: vf */
    public C7458y f41325vf;

    public C9328t(Context context, C10885vf c10885vf, C9656dt c9656dt) {
        this.f41322a = c10885vf;
        if (c10885vf != null) {
            this.f41325vf = new C7458y(context);
            this.f41324t = c9656dt;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        this.f41325vf.m31614vf(new C10105a(8, this.f41322a.m53107n(), this.f41322a.m34116s()), new InterfaceC10827a() { // from class: com.byazt.op.t.1
            @Override // com.byazt.p776xs.InterfaceC10827a
            /* JADX INFO: renamed from: vf */
            public void mo44075vf(C7303vf c7303vf) {
                if (c7303vf == null || C9328t.this.f41324t == null) {
                    return;
                }
                C9328t.this.f41324t.mo39309vf(c7303vf.f30746vf, c7303vf.f30742a);
            }

            @Override // com.byazt.p776xs.InterfaceC10827a
            /* JADX INFO: renamed from: vf */
            public void mo44074vf() {
                if (C9328t.this.f41324t != null) {
                    if (C9328t.this.f41323dt == null) {
                        C9328t c9328t = C9328t.this;
                        c9328t.f41323dt = new C9329vf(c9328t.f41325vf);
                    }
                    C9328t.this.f41324t.mo39310vf(C9328t.this.f41323dt);
                }
            }

            @Override // com.byazt.p776xs.InterfaceC10827a
            /* JADX INFO: renamed from: a */
            public void mo44073a() {
                if (C9328t.this.f41324t != null) {
                    C9328t.this.f41324t.mo39308vf();
                    if (C9328t.this.f41323dt == null) {
                        C9328t c9328t = C9328t.this;
                        c9328t.f41323dt = new C9329vf(c9328t.f41325vf);
                    }
                    C9328t.this.f41324t.mo39307a(C9328t.this.f41323dt);
                }
            }
        });
    }
}
