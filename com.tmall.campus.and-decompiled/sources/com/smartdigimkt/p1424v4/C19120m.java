package com.smartdigimkt.p1424v4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C19120m {

    /* JADX INFO: renamed from: c */
    public static volatile C19120m f70426c;

    /* JADX INFO: renamed from: a */
    public final C19126s f70427a = new C19126s(C19229g.m78213f().m78225d());

    /* JADX INFO: renamed from: b */
    public final C19124q f70428b = new C19124q();

    /* JADX INFO: renamed from: a */
    public static C19120m m78070a() {
        if (f70426c == null) {
            synchronized (C19120m.class) {
                try {
                    if (f70426c == null) {
                        f70426c = new C19120m();
                    }
                } finally {
                }
            }
        }
        return f70426c;
    }

    /* JADX INFO: renamed from: a */
    public final void m78073a(String str, C19185e c19185e, JSONObject jSONObject) {
        String strM78214a = C19229g.m78213f().m78214a();
        C19126s c19126s = this.f70427a;
        if (c19126s.f70446a == null || TextUtils.isEmpty(strM78214a) || TextUtils.isEmpty(str)) {
            return;
        }
        String strM77238a = AbstractC18152a.m77238a(strM78214a, str);
        c19126s.f70447b.put(strM77238a, c19185e);
        boolean z = c19185e.f70710i == 1;
        boolean z2 = c19185e.f70713l == 1;
        if (!z || jSONObject == null || z2) {
            return;
        }
        C19202e.m78157a().m78165c(new RunnableC19125r(c19126s, jSONObject, strM77238a));
    }

    /* JADX INFO: renamed from: a */
    public final C19185e m78071a(String str) {
        String strM78214a = C19229g.m78213f().m78214a();
        C19126s c19126s = this.f70427a;
        c19126s.getClass();
        String str2 = strM78214a + str;
        ConcurrentHashMap concurrentHashMap = c19126s.f70447b;
        C19185e c19185e = (C19185e) concurrentHashMap.get(str2);
        if (c19185e != null) {
            return c19185e;
        }
        String strM78366b = AbstractC19261y.m78366b(c19126s.f70446a, "sdm_adx_rp_sdk", str2 + "_PL_SY");
        if (!TextUtils.isEmpty(strM78366b)) {
            try {
                C19185e c19185eM78144b = C19185e.m78144b(str, new JSONObject(strM78366b));
                concurrentHashMap.put(str2, c19185eM78144b);
                return c19185eM78144b;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m78072a(String str, C19185e c19185e) {
        if (c19185e == null) {
            return;
        }
        C19126s c19126s = this.f70427a;
        String strM78214a = C19229g.m78213f().m78214a();
        c19126s.getClass();
        String strM77238a = AbstractC18152a.m77238a(strM78214a, str);
        c19126s.f70447b.remove(strM77238a);
        Context context = c19126s.f70446a;
        String strM77238a2 = AbstractC18152a.m77238a(strM77238a, "_PL_SY");
        if (context == null) {
            return;
        }
        try {
            C18806c.m77581a().m77582a(context, "sdm_adx_rp_sdk").remove(strM77238a2);
        } catch (Throwable unused) {
        }
    }
}
