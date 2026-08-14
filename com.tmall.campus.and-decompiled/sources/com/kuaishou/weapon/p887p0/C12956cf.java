package com.kuaishou.weapon.p887p0;

import android.content.Context;
import com.anythink.core.common.inner.p124b.C4691b;
import com.kwad.sdk.p1147e.C15333b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cf */
/* JADX INFO: loaded from: classes5.dex */
public class C12956cf {

    /* JADX INFO: renamed from: a */
    private Context f54357a;

    /* JADX INFO: renamed from: b */
    private int f54358b;

    public C12956cf(Context context, int i) {
        this.f54357a = context;
        this.f54358b = i;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58391a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (C12996h.m58591a(this.f54357a, "re_po_rt").m58601b(C12981dd.f54610y, 1) != 1) {
                return null;
            }
            try {
                JSONArray jSONArrayM58753a = new C13013x().m58753a(this.f54357a);
                if (jSONArrayM58753a != null && jSONArrayM58753a.length() > 0) {
                    jSONObject.put(C4691b.f13847b, jSONArrayM58753a);
                    jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                    jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                    jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58390a(String str) {
        JSONObject jSONObjectM58391a;
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54357a);
            if (jSONObjectM58402a != null && (jSONObjectM58391a = m58391a()) != null && jSONObjectM58391a.length() != 0) {
                jSONObjectM58402a.put("module_section", jSONObjectM58391a);
                return jSONObjectM58402a.toString();
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
