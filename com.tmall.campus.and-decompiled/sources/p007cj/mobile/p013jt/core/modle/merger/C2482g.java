package p007cj.mobile.p013jt.core.modle.merger;

import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2472j;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.merger.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2482g implements InterfaceC2477b {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // p007cj.mobile.p013jt.core.modle.merger.InterfaceC2477b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1695a(C2455a c2455a, C2472j c2472j) {
        byte b;
        try {
            String string = new JSONObject(c2472j.f3714c).getString("text");
            String str = c2472j.f3712a;
            int iHashCode = str.hashCode();
            if (iHashCode != 3079825) {
                if (iHashCode != 110371416) {
                    b = (iHashCode == 1167648233 && str.equals("app_name")) ? (byte) 2 : (byte) -1;
                } else if (str.equals("title")) {
                    b = 0;
                }
            } else if (str.equals("desc")) {
                b = 1;
            }
            if (b == 0) {
                c2455a.f3644e = string;
            } else if (b == 1) {
                c2455a.f3645f = string;
            } else {
                if (b != 2) {
                    return;
                }
                c2455a.f3649j = string;
            }
        } catch (JSONException unused) {
        }
    }

    @Override // p007cj.mobile.p013jt.core.modle.merger.InterfaceC2477b
    /* JADX INFO: renamed from: a */
    public final boolean mo1696a(C2472j c2472j) {
        return c2472j.f3713b == 1;
    }
}
