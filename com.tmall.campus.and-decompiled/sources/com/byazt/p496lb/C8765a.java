package com.byazt.p496lb;

import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.InterfaceC10625i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 63})
public class C8765a implements InterfaceC10625i {

    /* JADX INFO: renamed from: vf */
    public List<AbstractC8766dt> f38887vf = new ArrayList();

    public C8765a(View view, List<C7045vf> list) {
        Iterator<C7045vf> it = list.iterator();
        while (it.hasNext()) {
            AbstractC8766dt abstractC8766dtM40768vf = C8776t.m40767vf().m40768vf(view, it.next());
            if (abstractC8766dtM40768vf != null) {
                this.f38887vf.add(abstractC8766dtM40768vf);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40754vf() {
        Iterator<AbstractC8766dt> it = this.f38887vf.iterator();
        while (it.hasNext()) {
            try {
                it.next().m40756t();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.byazt.p758wy.InterfaceC10625i
    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        Iterator<AbstractC8766dt> it = this.f38887vf.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo40753a();
            } catch (Exception unused) {
            }
        }
    }
}
