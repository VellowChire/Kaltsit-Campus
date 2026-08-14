package com.byazt.dvn;

import com.byazt.p417hp.AbstractC8146vf;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9659t;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dvn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 16})
public class C7576vf extends AbstractC8146vf<C9659t, List<AbstractC9897fo>> {

    /* JADX INFO: renamed from: a */
    public static final C7576vf f32178a = new C7576vf();

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf */
    public int mo32419vf() {
        return 5;
    }

    private C7576vf() {
    }

    /* JADX INFO: renamed from: dt */
    public static C7576vf m32415dt() {
        return f32178a;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32422vf(C9659t c9659t, List<AbstractC9897fo> list) {
        if (c9659t != null) {
            c9659t.mo39255vf(list);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo32421vf(C9659t c9659t, int i, String str) {
        if (c9659t != null) {
            c9659t.mo39254vf(i, str);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public List<String> mo32420vf(List<AbstractC9897fo> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC9897fo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLifecycleId());
        }
        return arrayList;
    }

    @Override // com.byazt.p417hp.AbstractC8146vf
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public String mo32416a(List<AbstractC9897fo> list) {
        Map<String, Object> mediaExtraInfo;
        if (list == null || list.isEmpty() || (mediaExtraInfo = list.get(0).getMediaExtraInfo()) == null || mediaExtraInfo.get("request_id") == null) {
            return null;
        }
        return (String) mediaExtraInfo.get("request_id");
    }
}
