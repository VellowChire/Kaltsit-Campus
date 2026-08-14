package com.anythink.core.common.p157m.p162d;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4889a extends AbstractC4898f {

    /* JADX INFO: renamed from: a */
    List<String> f15039a;

    /* JADX INFO: renamed from: b */
    int f15040b;

    /* JADX INFO: renamed from: c */
    long f15041c;

    /* JADX INFO: renamed from: n */
    private final String f15042n = C4889a.class.getSimpleName();

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return 10;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: b */
    public final int mo11733b() {
        return 3;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: d */
    public final boolean mo11735d() {
        return false;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: e */
    public final void mo11736e() {
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: f */
    public final int mo11737f() {
        return 4;
    }

    public C4889a(List<String> list, long j) {
        this.f15039a = list;
        this.f15040b = list.size();
        this.f15041c = j;
    }

    /* JADX INFO: renamed from: j */
    private int m11730j() {
        return this.f15040b;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        return AbstractC4898f.m11759a(m11731k());
    }

    /* JADX INFO: renamed from: k */
    private String m11731k() {
        JSONObject jSONObjectM11762h = super.m11762h();
        JSONObject jSONObjectM11763i = super.m11763i();
        if (jSONObjectM11762h != null) {
            try {
                jSONObjectM11762h.put("app_id", C4569s.m8182b().m8334p());
                jSONObjectM11762h.put("nw_ver", C5198l.m14540h().toString());
                Iterator<String> itKeys = jSONObjectM11763i.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectM11762h.put(next, jSONObjectM11763i.opt(next));
                }
                Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
                if (mapM8329m != null) {
                    try {
                        if (mapM8329m.size() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            for (String str : mapM8329m.keySet()) {
                                Object obj = mapM8329m.get(str);
                                if (obj != null) {
                                    jSONObject.put(str, obj.toString());
                                }
                            }
                            jSONObjectM11762h.put("custom", jSONObject);
                        }
                    } catch (Throwable unused) {
                    }
                }
                jSONObjectM11762h.put(C4902f.f15116S, this.f15079l);
                jSONObjectM11762h.put(C4902f.f15118U, this.f15080m);
                jSONObjectM11762h.put(C4902f.f15119V, this.f15080m);
            } catch (Exception unused2) {
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        String strM14469a = C5196j.m14469a(jSONObjectM11762h.toString());
        try {
            JSONArray jSONArray = new JSONArray();
            List<String> list = this.f15039a;
            if (list != null && !list.isEmpty()) {
                for (String str2 : this.f15039a) {
                    JSONObject jSONObject3 = new JSONObject();
                    System.currentTimeMillis();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(C4902f.f15227bx, C5198l.m14562r());
                    jSONObject4.put(C4902f.f15228by, C5065e.m13304a().m13315g());
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(C4902f.f15229bz, C5065e.m13304a().m13314f());
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put(C4902f.f15226bw, str2);
                    jSONObject3.put(C4902f.f15221br, this.f15041c);
                    jSONObject3.put("sdk_start_time", C4569s.m8182b().m8286ai());
                    jSONObject3.put(C4902f.f15223bt, jSONObject4.toString());
                    jSONObject3.put(C4902f.f15224bu, jSONObject5.toString());
                    jSONObject3.put(C4902f.f15225bv, jSONObject6.toString());
                    jSONArray.put(jSONObject3);
                }
            }
            String strM14469a2 = C5196j.m14469a(jSONArray.toString());
            String strM14601c = C5200n.m14601c(C4569s.m8182b().m8337q() + "api_ver=1.0&common=" + strM14469a + "&data=" + strM14469a2);
            jSONObject2.put("common", strM14469a);
            jSONObject2.put("data", strM14469a2);
            jSONObject2.put(C4902f.f15113P, "1.0");
            jSONObject2.put("sign", strM14601c);
        } catch (Exception unused3) {
        }
        return jSONObject2.toString();
    }
}
