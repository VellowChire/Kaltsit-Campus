package com.beizi.fusion;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.lp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6376lp extends AbstractC6165ea {
    public C6376lp(Context context, AbstractC6138da abstractC6138da, EnumC6127d enumC6127d) {
        super(context, abstractC6138da, enumC6127d);
    }

    @Override // com.beizi.fusion.AbstractC6165ea
    /* JADX INFO: renamed from: a */
    public void mo20643a(List list) {
        this.f23818d = true;
        InterfaceC6143df interfaceC6143df = (InterfaceC6143df) m21027c();
        if (interfaceC6143df != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C6504pp((InterfaceC6603td) it.next()));
            }
            interfaceC6143df.mo20711a(arrayList);
        }
    }
}
