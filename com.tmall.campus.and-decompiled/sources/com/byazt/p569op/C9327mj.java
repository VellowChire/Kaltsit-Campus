package com.byazt.p569op;

import android.content.Context;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7456vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10885vf;
import com.byazt.p812zi.InterfaceC11069a;
import com.byazt.qrv.C9656dt;

/* JADX INFO: renamed from: com.byazt.op.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, 120})
public class C9327mj implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C10885vf f41317a;

    /* JADX INFO: renamed from: dt */
    public C9326i f41318dt;

    /* JADX INFO: renamed from: t */
    public C9656dt f41319t;

    /* JADX INFO: renamed from: vf */
    public C7456vf f41320vf;

    public C9327mj(Context context, C10885vf c10885vf, C9656dt c9656dt) {
        this.f41317a = c10885vf;
        if (c10885vf != null) {
            this.f41320vf = new C7456vf(context);
            this.f41319t = c9656dt;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        this.f41320vf.m31558vf(new C10105a(10, this.f41317a.m53107n(), this.f41317a.m34116s()), new InterfaceC11069a() { // from class: com.byazt.op.mj.1
            @Override // com.byazt.p812zi.InterfaceC11069a
            /* JADX INFO: renamed from: vf */
            public void mo44068vf(C7303vf c7303vf) {
                if (c7303vf == null || C9327mj.this.f41319t == null) {
                    return;
                }
                C9327mj.this.f41319t.mo39309vf(c7303vf.f30746vf, c7303vf.f30742a);
            }

            @Override // com.byazt.p812zi.InterfaceC11069a
            /* JADX INFO: renamed from: vf */
            public void mo44067vf() {
                if (C9327mj.this.f41319t != null) {
                    if (C9327mj.this.f41318dt == null) {
                        C9327mj c9327mj = C9327mj.this;
                        c9327mj.f41318dt = new C9326i(c9327mj.f41320vf);
                    }
                    C9327mj.this.f41319t.mo39310vf(C9327mj.this.f41318dt);
                }
            }

            @Override // com.byazt.p812zi.InterfaceC11069a
            /* JADX INFO: renamed from: a */
            public void mo44066a() {
                if (C9327mj.this.f41319t != null) {
                    C9327mj.this.f41319t.mo39308vf();
                    if (C9327mj.this.f41318dt == null) {
                        C9327mj c9327mj = C9327mj.this;
                        c9327mj.f41318dt = new C9326i(c9327mj.f41320vf);
                    }
                    C9327mj.this.f41319t.mo39307a(C9327mj.this.f41318dt);
                }
            }
        });
    }
}
