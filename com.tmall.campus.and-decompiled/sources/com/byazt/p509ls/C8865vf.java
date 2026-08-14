package com.byazt.p509ls;

import com.byazt.p417hp.AbstractC8146vf;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9657i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ls.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 301, 16})
public class C8865vf extends AbstractC8146vf<C9657i, List<AbstractC9901ju>> {

    /* JADX INFO: renamed from: a */
    public static final C8865vf f39263a = new C8865vf();

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf */
    public int mo32419vf() {
        return 1;
    }

    private C8865vf() {
    }

    /* JADX INFO: renamed from: dt */
    public static C8865vf m41264dt() {
        return f39263a;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32422vf(C9657i c9657i, List<AbstractC9901ju> list) {
        if (c9657i != null) {
            c9657i.mo46176vf(list);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32421vf(C9657i c9657i, int i, String str) {
        if (c9657i != null) {
            c9657i.mo46175vf(i, str);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public List<String> mo32420vf(List<AbstractC9901ju> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC9901ju> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLifecycleId());
        }
        return arrayList;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public String mo32416a(List<AbstractC9901ju> list) {
        Map<String, Object> mediaExtraInfo;
        if (list == null || list.isEmpty() || (mediaExtraInfo = list.get(0).getMediaExtraInfo()) == null || mediaExtraInfo.get("request_id") == null) {
            return null;
        }
        return (String) mediaExtraInfo.get("request_id");
    }
}
