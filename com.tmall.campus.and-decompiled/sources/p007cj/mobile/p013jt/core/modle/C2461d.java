package p007cj.mobile.p013jt.core.modle;

import org.json.JSONObject;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.core.modle.merger.C2476a;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2461d implements InterfaceC2465f {
    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2465f
    /* JADX INFO: renamed from: a */
    public final void mo1684a(C2468g0 c2468g0, C2469h c2469h) {
        C2471i c2471i;
        C2476a c2476a = C2467g.f3680c;
        C2503v c2503v = c2468g0.f3688e;
        c2476a.getClass();
        if (c2503v == null || (c2471i = c2469h.f3690a) == null) {
            return;
        }
        String str = c2471i.f3711b;
        c2503v.f3788b = str;
        c2503v.f3787a = c2471i.f3710a;
        if (C2310e1.m1476a(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(c2503v.f3788b);
            int i = c2503v.f3787a;
            if (i == 3) {
                c2503v.f3789c = jSONObject.optString("packet");
            } else if (i == 2) {
                jSONObject.optInt("dur");
                jSONObject.optInt("height");
                jSONObject.optInt("width");
            } else {
                jSONObject.optInt("height");
                jSONObject.optInt("width");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
