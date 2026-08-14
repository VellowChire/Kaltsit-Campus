package p007cj.mobile.p013jt.core.modle.merger;

import android.text.TextUtils;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2472j;
import p007cj.mobile.p013jt.core.modle.C2495n;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.merger.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2480e implements InterfaceC2477b {
    @Override // p007cj.mobile.p013jt.core.modle.merger.InterfaceC2477b
    /* JADX INFO: renamed from: a */
    public final boolean mo1696a(C2472j c2472j) {
        return c2472j.f3713b == 4;
    }

    @Override // p007cj.mobile.p013jt.core.modle.merger.InterfaceC2477b
    /* JADX INFO: renamed from: a */
    public final void mo1695a(C2455a c2455a, C2472j c2472j) {
        String str = c2472j.f3714c;
        C2495n c2495n = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C2495n c2495n2 = new C2495n();
                jSONObject.optString("hash");
                jSONObject.optString("contenttype");
                c2495n2.f3740b = jSONObject.optString("url");
                jSONObject.optString("properties");
                c2495n2.f3739a = jSONObject.optInt("format");
                c2495n2.f3741c = jSONObject.optString("coverUrl");
                c2495n = c2495n2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (c2495n != null) {
            String str2 = c2472j.f3712a;
            int i = c2495n.f3739a;
            c2455a.f3640a = i;
            if ("app_logo".equals(str2)) {
                C2168a.m1335a("app_logo  url " + c2495n.f3740b);
                c2455a.f3648i = c2495n.f3740b;
            }
            if ("material".equals(str2)) {
                if (i == 2) {
                    c2455a.f3650k = c2495n.f3740b;
                    c2455a.f3651l = c2495n.f3741c;
                } else if (i == 1) {
                    c2455a.f3647h = c2495n.f3740b;
                }
            }
        }
    }
}
