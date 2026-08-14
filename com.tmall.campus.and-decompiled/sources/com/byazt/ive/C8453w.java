package com.byazt.ive;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7450g;
import com.byazt.p321de.InterfaceC7493dt;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9659t;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ive.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 80})
public class C8453w implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C10885vf f37257a;

    /* JADX INFO: renamed from: dt */
    public boolean f37258dt;

    /* JADX INFO: renamed from: t */
    public C9659t f37259t;

    /* JADX INFO: renamed from: vf */
    public C7450g f37260vf;

    public C8453w(Context context, C10885vf c10885vf, C9659t c9659t, boolean z) {
        this.f37257a = c10885vf;
        this.f37258dt = z;
        if (c10885vf != null) {
            this.f37260vf = new C7450g(context);
            this.f37259t = c9659t;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        C10105a c10105a = new C10105a(5, this.f37257a.m53107n(), this.f37257a.m34116s());
        c10105a.m49229vf(this.f37258dt);
        this.f37260vf.m31468vf(c10105a, new InterfaceC7493dt() { // from class: com.byazt.ive.w.1
            @Override // com.byazt.p321de.InterfaceC7493dt
            /* JADX INFO: renamed from: vf */
            public void mo32041vf(@NonNull List<AbstractC10288t> list) {
                if (list != null) {
                    if (C8453w.this.f37259t != null) {
                        LinkedList linkedList = new LinkedList();
                        Iterator<AbstractC10288t> it = list.iterator();
                        while (it.hasNext()) {
                            linkedList.add(new C8448a(C8453w.this.f37260vf, it.next(), C8453w.this.f37260vf.m31405tn()));
                        }
                        C8453w.this.f37259t.mo39255vf(linkedList);
                        return;
                    }
                    return;
                }
                mo32040vf(new C7303vf(80001, "list is null"));
            }

            @Override // com.byazt.p321de.InterfaceC7493dt
            /* JADX INFO: renamed from: vf */
            public void mo32040vf(@NonNull C7303vf c7303vf) {
                if (c7303vf == null || C8453w.this.f37259t == null) {
                    return;
                }
                C8453w.this.f37259t.mo39254vf(c7303vf.f30746vf, c7303vf.f30742a);
            }
        });
    }
}
