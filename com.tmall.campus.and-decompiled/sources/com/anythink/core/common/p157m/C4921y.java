package com.anythink.core.common.p157m;

import android.content.Context;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5141c;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.anythink.core.common.m.y */
/* JADX INFO: loaded from: classes2.dex */
public class C4921y extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private static final String f15379a = "y";

    /* JADX INFO: renamed from: b */
    private Context f15380b;

    /* JADX INFO: renamed from: c */
    private String f15381c = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: l */
    private String f15382l = C4569s.m8182b().m8337q();

    /* JADX INFO: renamed from: m */
    private List<C5141c> f15383m;

    /* JADX INFO: renamed from: n */
    private C5141c f15384n;

    /* JADX INFO: renamed from: o */
    private int f15385o;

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

    public C4921y(Context context, int i, List<C5141c> list) {
        this.f15380b = context;
        this.f15385o = i;
        this.f15383m = list;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10834d();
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
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        List<C5141c> list = this.f15383m;
        int size = list != null ? list.size() : 1;
        String platformCode = adError.getPlatformCode();
        String platformMSG = adError.getPlatformMSG();
        C4685i.m10824a();
        C5160f.m14162a(Common.tkStr, platformCode, platformMSG, C4685i.m10834d(), (String) null, String.valueOf(size), "0", (ATAdRequest) null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f15381c;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15380b;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f15382l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7203i.put("app_id", this.f15381c);
            jSONObjectMo7203i.put(C4902f.f15116S, this.f15385o);
            Iterator<String> itKeys = jSONObjectMo7204j.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectMo7203i.put(next, jSONObjectMo7204j.opt(next));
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
                        jSONObjectMo7203i.put("custom", jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            C4902f.m11779b(jSONObjectMo7203i);
        } catch (JSONException unused2) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        JSONObject jSONObjectM13978a;
        JSONObject jSONObject = new JSONObject();
        String strM14469a = C5196j.m14469a(mo7203i().toString());
        JSONArray jSONArray = new JSONArray();
        List<C5141c> list = this.f15383m;
        if (list != null) {
            for (C5141c c5141c : list) {
                JSONObject jSONObjectM13978a2 = c5141c.m13978a();
                if (jSONObjectM13978a2 != null) {
                    m11799a(jSONObjectM13978a2, c5141c.m13980b());
                    jSONArray.put(jSONObjectM13978a2);
                }
            }
        } else {
            C5141c c5141c2 = this.f15384n;
            if (c5141c2 != null && (jSONObjectM13978a = c5141c2.m13978a()) != null) {
                m11799a(jSONObjectM13978a, this.f15384n.m13980b());
                jSONArray.put(jSONObjectM13978a);
            }
        }
        String strM14469a2 = C5196j.m14469a(jSONArray.toString());
        String strM14601c = C5200n.m14601c(this.f15382l + "api_ver=1.0&common=" + strM14469a + "&data=" + strM14469a2);
        try {
            jSONObject.put("common", strM14469a);
            jSONObject.put("data", strM14469a2);
            jSONObject.put(C4902f.f15113P, "1.0");
            jSONObject.put("sign", strM14601c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m11799a(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            try {
                jSONObject.put(C4902f.f15117T, i);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
