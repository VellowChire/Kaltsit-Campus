package com.kuaishou.weapon.p887p0;

import android.content.Context;
import com.anythink.core.common.inner.p124b.C4691b;
import com.kwad.sdk.p1147e.C15333b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cg */
/* JADX INFO: loaded from: classes5.dex */
public class C12957cg {

    /* JADX INFO: renamed from: a */
    private Context f54359a;

    /* JADX INFO: renamed from: b */
    private int f54360b;

    public C12957cg(Context context, int i) {
        this.f54359a = context;
        this.f54360b = i;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58393a() {
        JSONArray jSONArrayM58749a;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (!WeaponHI.f54159as) {
                return null;
            }
            C12996h c12996hM58591a = C12996h.m58591a(this.f54359a, "re_po_rt");
            int iM58601b = c12996hM58591a.m58601b(C12981dd.f54600o, 0);
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if (iM58601b == 1 && ((zM58613e || zM58613e2) && (jSONArrayM58749a = new C13012w(this.f54359a).m58749a(0)) != null)) {
                jSONObject.put(C4691b.f13847b, jSONArrayM58749a);
                try {
                    jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                    jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                    jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
                } catch (Throwable unused) {
                }
                jSONObject.put("11007", System.currentTimeMillis() - jCurrentTimeMillis);
                jSONObject.put("11017", jSONObject.toString().length());
                return jSONObject;
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m58392a(String str) {
        JSONObject jSONObjectM58393a;
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54359a);
            if (jSONObjectM58402a == null || (jSONObjectM58393a = m58393a()) == null) {
                return null;
            }
            jSONObjectM58402a.put("module_section", jSONObjectM58393a);
            return jSONObjectM58402a.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
