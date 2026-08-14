package com.anythink.core.p215e;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5160f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5266e {

    /* JADX INFO: renamed from: a */
    private JSONObject f18428a;

    /* JADX INFO: renamed from: b */
    private Map<String, String> f18429b;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f18430c;

    /* JADX INFO: renamed from: d */
    final String f18431d = C5266e.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    private Map<String, String> f18432e;

    /* JADX INFO: renamed from: f */
    private int f18433f;

    /* JADX INFO: renamed from: g */
    private int f18434g;

    /* JADX INFO: renamed from: a */
    public final void m15381a(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("cached");
        Map<String, String> mapM15384aZ = m15384aZ();
        if (TextUtils.isEmpty(strOptString) || this.f18428a == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString2 = jSONObject2.optString(next);
                String str2 = mapM15384aZ.get(next);
                jSONObject.put(next, this.f18428a.opt(next));
                if (!TextUtils.equals(strOptString2, str2)) {
                    String str3 = "1";
                    if (!TextUtils.isEmpty(str)) {
                        str3 = "2";
                    }
                    C5160f.m14158a(str, str3, next, strOptString2, str2);
                    jSONObject2.put(next, str2);
                }
            }
            jSONObject.put("cached", jSONObject2.toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: aX */
    public final JSONObject m15382aX() {
        return this.f18428a;
    }

    /* JADX INFO: renamed from: b */
    public final void m15385b(JSONObject jSONObject) {
        this.f18428a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m15379a() {
        return this.f18429b;
    }

    /* JADX INFO: renamed from: c */
    public final void m15388c(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("cached");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.f18429b = map;
    }

    /* JADX INFO: renamed from: b */
    private Map<String, String> m15380b() {
        return this.f18430c;
    }

    /* JADX INFO: renamed from: aY */
    public final boolean m15383aY() {
        Map<String, String> map = this.f18430c;
        return map == null || map.size() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m15389d(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(C4902f.f15167aq);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.f18430c = map;
    }

    /* JADX INFO: renamed from: aZ */
    public final synchronized Map<String, String> m15384aZ() {
        try {
            if (this.f18432e == null) {
                HashMap map = new HashMap();
                this.f18432e = map;
                Map<String, String> map2 = this.f18429b;
                if (map2 != null) {
                    map.putAll(map2);
                }
                Map<String, String> map3 = this.f18430c;
                if (map3 != null) {
                    this.f18432e.putAll(map3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18432e;
    }

    /* JADX INFO: renamed from: ba */
    public final boolean m15386ba() {
        return this.f18434g > 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m15390e(int i) {
        this.f18434g = i;
    }

    /* JADX INFO: renamed from: bb */
    public final int m15387bb() {
        return this.f18433f;
    }

    /* JADX INFO: renamed from: f */
    public final void m15391f(int i) {
        this.f18433f = i;
    }
}
