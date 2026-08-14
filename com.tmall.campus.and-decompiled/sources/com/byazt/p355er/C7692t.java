package com.byazt.p355er;

import android.content.Context;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7454mj;
import com.byazt.p617qv.InterfaceC9670a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9655a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.er.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1043, 15})
public class C7692t implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C10885vf f32744a;

    /* JADX INFO: renamed from: t */
    public C9655a f32745t;

    /* JADX INFO: renamed from: vf */
    public C7454mj f32746vf;

    public C7692t(Context context, C10885vf c10885vf, C9655a c9655a) {
        this.f32744a = c10885vf;
        if (c10885vf != null) {
            this.f32746vf = new C7454mj(context);
            this.f32745t = c9655a;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        this.f32746vf.m31545vf(new C10105a(9, this.f32744a.m53107n(), this.f32744a.m34116s()), new InterfaceC9670a() { // from class: com.byazt.er.t.1
            @Override // com.byazt.p617qv.InterfaceC9670a
            /* JADX INFO: renamed from: vf */
            public void mo33315vf(List<AbstractC10288t> list) {
                if (list != null) {
                    if (C7692t.this.f32745t != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<AbstractC10288t> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C7693vf(C7692t.this.f32746vf, it.next(), C7692t.this.f32746vf.m31405tn()));
                        }
                        C7692t.this.f32745t.mo39225vf(arrayList);
                        return;
                    }
                    return;
                }
                mo33314vf(new C7303vf(80001, "list is null"));
            }

            @Override // com.byazt.p617qv.InterfaceC9670a
            /* JADX INFO: renamed from: vf */
            public void mo33314vf(C7303vf c7303vf) {
                if (c7303vf == null || C7692t.this.f32745t == null) {
                    return;
                }
                C7692t.this.f32745t.mo39224vf(c7303vf.f30746vf, c7303vf.f30742a);
            }
        });
    }
}
