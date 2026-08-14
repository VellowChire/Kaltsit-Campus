package com.byazt.ive;

import android.content.Context;
import com.byazt.fim.C7773a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7450g;
import com.byazt.p321de.InterfaceC7493dt;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9661w;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ive.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 73})
public class C8450i implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C9661w f37244a;

    /* JADX INFO: renamed from: dt */
    public boolean f37245dt;

    /* JADX INFO: renamed from: t */
    public C7450g f37246t;

    /* JADX INFO: renamed from: vf */
    public C10885vf f37247vf;

    public C8450i(Context context, C10885vf c10885vf, C9661w c9661w, boolean z) {
        this.f37247vf = c10885vf;
        this.f37245dt = z;
        if (c10885vf != null) {
            this.f37246t = new C7450g(context);
            this.f37244a = c9661w;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        C10105a c10105a = new C10105a(5, this.f37247vf.m53107n(), this.f37247vf.m34116s());
        c10105a.m49229vf(this.f37245dt);
        this.f37246t.m31468vf(c10105a, new InterfaceC7493dt() { // from class: com.byazt.ive.i.1
            @Override // com.byazt.p321de.InterfaceC7493dt
            /* JADX INFO: renamed from: vf */
            public void mo32041vf(List<AbstractC10288t> list) {
                C10881a c10881aM53109yz;
                if (list != null) {
                    if (C8450i.this.f37244a != null) {
                        C7773a c7773aM53083fo = (C8450i.this.f37247vf == null || (c10881aM53109yz = C8450i.this.f37247vf.m53109yz()) == null) ? null : c10881aM53109yz.m53083fo();
                        LinkedList linkedList = new LinkedList();
                        Iterator<AbstractC10288t> it = list.iterator();
                        while (it.hasNext()) {
                            linkedList.add(new C8449dt(C8450i.this.f37246t, it.next(), C8450i.this.f37246t.m31405tn(), c7773aM53083fo));
                        }
                        C8450i.this.f37244a.mo39119vf(linkedList);
                        return;
                    }
                    return;
                }
                mo32040vf(new C7303vf(80001, "list is null"));
            }

            @Override // com.byazt.p321de.InterfaceC7493dt
            /* JADX INFO: renamed from: vf */
            public void mo32040vf(C7303vf c7303vf) {
                if (c7303vf == null || C8450i.this.f37244a == null) {
                    return;
                }
                C8450i.this.f37244a.mo39118vf(c7303vf.f30746vf, c7303vf.f30742a);
            }
        });
    }
}
