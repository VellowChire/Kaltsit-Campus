package com.anythink.core.common.p157m;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4850a extends AbstractC4868b {

    /* JADX INFO: renamed from: b */
    private static final String f14857b = "a";

    /* JADX INFO: renamed from: c */
    private Context f14859c;

    /* JADX INFO: renamed from: n */
    private List<String> f14862n;

    /* JADX INFO: renamed from: o */
    private int f14863o;

    /* JADX INFO: renamed from: p */
    private long f14864p;

    /* JADX INFO: renamed from: a */
    boolean f14858a = false;

    /* JADX INFO: renamed from: l */
    private String f14860l = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: m */
    private String f14861m = C4569s.m8182b().m8337q();

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final boolean mo11548a(int i) {
        return false;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: n */
    public final int mo7208n() {
        return 6;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: p */
    public final boolean mo11549p() {
        return true;
    }

    public C4850a(Context context, int i, List<String> list, long j) {
        this.f14859c = context;
        this.f14863o = i;
        this.f14862n = list;
        this.f14864p = j;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(C4685i.m10838h() ? C4559i.e.f11369H : C4559i.e.f11391l, C4875g.f14992g);
        if (c5263bM15374b != null) {
            String strM15220aN = c5263bM15374b.m15220aN();
            if (!TextUtils.isEmpty(strM15220aN)) {
                if (strM15220aN.startsWith("http")) {
                    return strM15220aN + "/v2/open/anr";
                }
                return C5202p.m14644a(strM8780a, strM15220aN);
            }
        }
        return strM8780a;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return AbstractC4868b.m11616a(mo7205k());
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f14860l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f14859c;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f14861m;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7203i.put("app_id", this.f14860l);
            Iterator<String> itKeys = jSONObjectMo7204j.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectMo7203i.put(next, jSONObjectMo7204j.opt(next));
            }
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m != null && mapM8329m.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                for (String str : mapM8329m.keySet()) {
                    Object obj = mapM8329m.get(str);
                    if (obj != null) {
                        jSONObject.put(str, obj.toString());
                    }
                }
                jSONObjectMo7203i.put("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        JSONObject jSONObject = new JSONObject();
        try {
            String strM14469a = C5196j.m14469a(mo7203i().toString());
            JSONArray jSONArray = new JSONArray();
            List<String> list = this.f14862n;
            if (list != null && !list.isEmpty()) {
                for (String str : this.f14862n) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(C4902f.f15227bx, C5198l.m14562r());
                    jSONObject3.put(C4902f.f15228by, C5065e.m13304a().m13315g());
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(C4902f.f15229bz, C5065e.m13304a().m13314f());
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(C4902f.f15226bw, str);
                    jSONObject2.put(C4902f.f15221br, this.f14864p);
                    jSONObject2.put("sdk_start_time", C4569s.m8182b().m8286ai());
                    jSONObject2.put(C4902f.f15223bt, jSONObject3.toString());
                    jSONObject2.put(C4902f.f15224bu, jSONObject4.toString());
                    jSONObject2.put(C4902f.f15225bv, jSONObject5.toString());
                    jSONArray.put(jSONObject2);
                }
            }
            String strM14469a2 = C5196j.m14469a(jSONArray.toString());
            String strM14601c = C5200n.m14601c(this.f14861m + "api_ver=1.0&common=" + strM14469a + "&data=" + strM14469a2);
            jSONObject.put("common", strM14469a);
            jSONObject.put("data", strM14469a2);
            jSONObject.put(C4902f.f15113P, "1.0");
            jSONObject.put("sign", strM14601c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m11547a(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            try {
                jSONObject.put(C4902f.f15117T, i);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
