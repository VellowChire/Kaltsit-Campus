package com.anythink.core.common.p157m;

import android.content.Context;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p191u.C5160f;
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

/* JADX INFO: renamed from: com.anythink.core.common.m.x */
/* JADX INFO: loaded from: classes2.dex */
public class C4920x extends AbstractC4868b {

    /* JADX INFO: renamed from: A */
    public static final int f15345A = 21;

    /* JADX INFO: renamed from: B */
    public static final int f15346B = 22;

    /* JADX INFO: renamed from: C */
    public static final int f15347C = 23;

    /* JADX INFO: renamed from: D */
    public static final int f15348D = 24;

    /* JADX INFO: renamed from: E */
    public static final int f15349E = 25;

    /* JADX INFO: renamed from: F */
    public static final int f15350F = 26;

    /* JADX INFO: renamed from: G */
    public static final int f15351G = 27;

    /* JADX INFO: renamed from: H */
    public static final int f15352H = 28;

    /* JADX INFO: renamed from: J */
    private static final String f15353J = "x";

    /* JADX INFO: renamed from: a */
    public static final int f15354a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f15355b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f15356c = 3;

    /* JADX INFO: renamed from: l */
    public static final int f15357l = 4;

    /* JADX INFO: renamed from: m */
    public static final int f15358m = 5;

    /* JADX INFO: renamed from: n */
    public static final int f15359n = 6;

    /* JADX INFO: renamed from: o */
    public static final int f15360o = 7;

    /* JADX INFO: renamed from: p */
    public static final int f15361p = 8;

    /* JADX INFO: renamed from: q */
    public static final int f15362q = 9;

    /* JADX INFO: renamed from: r */
    public static final int f15363r = 10;

    /* JADX INFO: renamed from: s */
    public static final int f15364s = 11;

    /* JADX INFO: renamed from: t */
    public static final int f15365t = 12;

    /* JADX INFO: renamed from: u */
    public static final int f15366u = 13;

    /* JADX INFO: renamed from: v */
    public static final int f15367v = 15;

    /* JADX INFO: renamed from: w */
    public static final int f15368w = 16;

    /* JADX INFO: renamed from: x */
    public static final int f15369x = 18;

    /* JADX INFO: renamed from: y */
    public static final int f15370y = 19;

    /* JADX INFO: renamed from: z */
    public static final int f15371z = 20;

    /* JADX INFO: renamed from: K */
    private Context f15373K;

    /* JADX INFO: renamed from: N */
    private List<C4673o> f15376N;

    /* JADX INFO: renamed from: O */
    private C4673o f15377O;

    /* JADX INFO: renamed from: P */
    private int f15378P;

    /* JADX INFO: renamed from: I */
    boolean f15372I = false;

    /* JADX INFO: renamed from: L */
    private String f15374L = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: M */
    private String f15375M = C4569s.m8182b().m8337q();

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

    private C4920x(Context context, int i, List<C4673o> list) {
        this.f15373K = context;
        this.f15378P = i;
        this.f15376N = list;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4673o c4673o = this.f15377O;
        if (c4673o == null) {
            C4685i.m10824a();
            return C4685i.m10834d();
        }
        return c4673o.f13477b.f12948ba;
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
        List<C4673o> list = this.f15376N;
        C5160f.m14162a(Common.tkStr, adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), (String) null, String.valueOf(list != null ? list.size() : 1), "0", (ATAdRequest) null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f15374L;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15373K;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f15375M;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7203i.put("app_id", this.f15374L);
            jSONObjectMo7203i.put(C4902f.f15116S, this.f15378P);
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
        String strM14469a = C5196j.m14469a(mo7203i().toString());
        JSONArray jSONArray = new JSONArray();
        List<C4673o> list = this.f15376N;
        if (list != null) {
            Iterator<C4673o> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectMo9112a = it.next().mo9112a();
                m11798a(jSONObjectMo9112a);
                jSONArray.put(jSONObjectMo9112a);
            }
        } else {
            C4673o c4673o = this.f15377O;
            if (c4673o != null) {
                JSONObject jSONObjectMo9112a2 = c4673o.mo9112a();
                m11798a(jSONObjectMo9112a2);
                jSONArray.put(jSONObjectMo9112a2);
            }
        }
        String strM14469a2 = C5196j.m14469a(jSONArray.toString());
        String strM14601c = C5200n.m14601c(this.f15375M + "api_ver=1.0&common=" + strM14469a + "&data=" + strM14469a2);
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
    private void m11798a(JSONObject jSONObject) {
        if (!this.f15372I || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(C4902f.f15117T, 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
