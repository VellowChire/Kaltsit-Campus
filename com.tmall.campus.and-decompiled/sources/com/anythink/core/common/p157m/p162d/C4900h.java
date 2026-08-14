package com.anythink.core.common.p157m.p162d;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5141c;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4900h extends AbstractC4898f {

    /* JADX INFO: renamed from: a */
    List<C5141c> f15087a;

    /* JADX INFO: renamed from: b */
    boolean f15088b;

    /* JADX INFO: renamed from: c */
    private final String f15089c = C4900h.class.getSimpleName();

    /* JADX INFO: renamed from: n */
    private int f15090n;

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: b */
    public final int mo11733b() {
        return 3;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: e */
    public final void mo11736e() {
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: f */
    public final int mo11737f() {
        return 6;
    }

    public C4900h(List<C5141c> list) {
        this.f15087a = list;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        List<C5141c> list = this.f15087a;
        if (list != null && list.size() > 0) {
            return AbstractC4898f.m11759a(m11766j());
        }
        return new byte[0];
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: d */
    public final boolean mo11735d() {
        return this.f15088b;
    }

    /* JADX INFO: renamed from: j */
    private String m11766j() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM11762h = super.m11762h();
        JSONObject jSONObjectM11763i = super.m11763i();
        try {
            jSONObjectM11762h.put("app_id", C4569s.m8182b().m8334p());
            jSONObjectM11762h.put(C4902f.f15116S, this.f15079l);
            jSONObjectM11762h.put(C4902f.f15118U, this.f15080m);
            Iterator<String> itKeys = jSONObjectM11763i.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM11762h.put(next, jSONObjectM11763i.opt(next));
            }
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m != null) {
                try {
                    if (mapM8329m.size() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (String str : mapM8329m.keySet()) {
                            Object obj = mapM8329m.get(str);
                            if (obj != null) {
                                jSONObject2.put(str, obj.toString());
                            }
                        }
                        jSONObjectM11762h.put("custom", jSONObject2);
                    }
                } catch (Throwable unused) {
                }
            }
            C4902f.m11779b(jSONObjectM11762h);
        } catch (JSONException unused2) {
        }
        String strM14469a = C5196j.m14469a(jSONObjectM11762h.toString());
        JSONArray jSONArray = new JSONArray();
        List<C5141c> list = this.f15087a;
        if (list != null) {
            for (C5141c c5141c : list) {
                JSONObject jSONObjectM13978a = c5141c.m13978a();
                if (jSONObjectM13978a != null) {
                    try {
                        jSONObjectM13978a.put(C4902f.f15117T, c5141c.m13980b());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jSONArray.put(jSONObjectM13978a);
                }
            }
        }
        String strM14469a2 = C5196j.m14469a(jSONArray.toString());
        String strM14601c = C5200n.m14601c(C4569s.m8182b().m8337q() + "api_ver=1.0&common=" + strM14469a + "&data=" + strM14469a2);
        try {
            jSONObject.put("common", strM14469a);
            jSONObject.put("data", strM14469a2);
            jSONObject.put(C4902f.f15113P, "1.0");
            jSONObject.put("sign", strM14601c);
        } catch (Exception unused3) {
        }
        return jSONObject.toString();
    }
}
