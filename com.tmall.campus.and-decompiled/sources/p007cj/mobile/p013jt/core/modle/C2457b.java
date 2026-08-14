package p007cj.mobile.p013jt.core.modle;

import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.core.modle.merger.C2479d;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2457b implements InterfaceC2465f {
    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2465f
    /* JADX INFO: renamed from: a */
    public final void mo1684a(C2468g0 c2468g0, C2469h c2469h) {
        C2479d c2479d = C2467g.f3679b;
        C2455a c2455a = c2468g0.f3685b;
        c2479d.getClass();
        if (c2455a != null) {
            c2455a.f3643d = c2469h.f3705p;
            c2455a.f3642c = c2469h.f3695f;
            c2455a.f3641b = c2469h.f3697h;
            c2455a.f3652m = c2469h.f3696g;
            c2455a.f3653n = c2469h.f3698i;
            c2455a.f3646g = c2469h.f3699j;
            JSONObject jSONObject = c2469h.f3700k;
            if (jSONObject != null) {
                try {
                    c2455a.f3656q = C2310e1.m1475a(jSONObject.toString(), String.class);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
