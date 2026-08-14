package com.byazt.dvn;

import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p417hp.AbstractC8142a;
import com.byazt.p539nd.C9122a;
import com.byazt.p575oy.C9390c;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dvn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 63})
public class C7573a extends AbstractC8142a<List<AbstractC9897fo>> {
    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public /* bridge */ /* synthetic */ void mo32396vf(C7762a c7762a, List list, List<AbstractC9897fo> list2) {
        vf2(c7762a, (List<C7088k>) list, list2);
    }

    public C7573a(C9122a c9122a) {
        super(c9122a);
    }

    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public void mo32395vf(C7762a c7762a, List<C7088k> list, AbstractC8142a.vf<List<AbstractC9897fo>> vfVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C7574dt(C9390c.getContext(), it.next(), 5, c7762a));
        }
        if (vfVar != null) {
            vfVar.mo36759vf(arrayList);
        }
    }

    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method */
    public void vf2(C7762a c7762a, List<C7088k> list, List<AbstractC9897fo> list2) {
        for (int i = 0; i < list2.size(); i++) {
            C7088k c7088k = list.get(i);
            AbstractC9897fo abstractC9897fo = list2.get(i);
            C9122a c9122a = this.f35375vf;
            if (c9122a != null) {
                c9122a.m42852a().mo46223vf(c7762a, c7088k, (Object) abstractC9897fo, false);
            }
        }
    }
}
