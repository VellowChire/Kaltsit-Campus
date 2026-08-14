package com.byazt.kql;

import com.byazt.dif.C7517a;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7118vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p417hp.AbstractC8142a;
import com.byazt.p539nd.C9122a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11134ot;
import com.byazt.wuj.C10554vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kql.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 576, 16})
public class C8689vf extends AbstractC8686i<C7517a> {
    @Override // com.byazt.kql.AbstractC8686i
    /* JADX INFO: renamed from: vf */
    public boolean mo40270vf() {
        return false;
    }

    @Override // com.byazt.kql.AbstractC8686i
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo40265a(C7762a c7762a, List list, C7517a c7517a) {
        m40291vf(c7762a, (List<C7088k>) list, c7517a);
    }

    public C8689vf(C9122a c9122a) {
        super(c9122a);
    }

    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public void mo32395vf(C7762a c7762a, List<C7088k> list, AbstractC8142a.vf<C7517a> vfVar) {
        C7517a c7517a = new C7517a(C9390c.getContext(), list.get(0), c7762a);
        if (vfVar != null) {
            vfVar.mo36759vf(c7517a);
        }
    }

    @Override // com.byazt.kql.AbstractC8686i
    /* JADX INFO: renamed from: vf */
    public boolean mo40271vf(C7118vf c7118vf) {
        List<C7088k> listM28914a;
        if (c7118vf != null && (listM28914a = c7118vf.m28914a()) != null) {
            C7088k c7088k = listM28914a.get(0);
            if (C7094mg.m28579vf(c7088k)) {
                return c7088k.m28276kw().m28583t() != 1;
            }
            if (C7110s.m28771a(mo40270vf(), c7088k, false) && C7110s.m28772dt(c7088k) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.kql.AbstractC8686i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo40269vf(C7517a c7517a) {
        c7517a.setVideoCacheCallbackResult(1);
    }

    /* JADX INFO: renamed from: vf */
    public void m40291vf(C7762a c7762a, List<C7088k> list, C7517a c7517a) {
        C7088k c7088k = list.get(0);
        if (c7088k.m28411ty() <= 0) {
            c7517a.setExpirationTimestamp(System.currentTimeMillis() + 10500000);
        } else {
            c7517a.setExpirationTimestamp(c7088k.m28411ty() * 1000);
        }
        if (C10554vf.m51549vf(c7088k) || C11134ot.m54451t(c7088k) || C7086jr.m28091vf(c7088k) || !c7088k.m28542zq()) {
            return;
        }
        c7517a.setPreload();
    }
}
