package com.byazt.tby;

import com.byazt.p417hp.AbstractC8146vf;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9655a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.tby.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1356, 16})
public class C10099vf extends AbstractC8146vf<C9655a, List<AbstractC9898g>> {

    /* JADX INFO: renamed from: a */
    public static final C10099vf f45523a = new C10099vf();

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf */
    public int mo32419vf() {
        return 9;
    }

    private C10099vf() {
    }

    /* JADX INFO: renamed from: dt */
    public static C10099vf m49121dt() {
        return f45523a;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32422vf(C9655a c9655a, List<AbstractC9898g> list) {
        if (c9655a != null) {
            c9655a.mo39225vf(list);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32421vf(C9655a c9655a, int i, String str) {
        if (c9655a != null) {
            c9655a.mo39224vf(i, str);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public List<String> mo32420vf(List<AbstractC9898g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC9898g> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLifecycleId());
        }
        return arrayList;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public String mo32416a(List<AbstractC9898g> list) {
        Map<String, Object> mediaExtraInfo;
        if (list == null || list.isEmpty() || (mediaExtraInfo = list.get(0).getMediaExtraInfo()) == null || mediaExtraInfo.get("request_id") == null) {
            return null;
        }
        return (String) mediaExtraInfo.get("request_id");
    }
}
