package com.byazt.fdf;

import android.text.TextUtils;
import com.byazt.p357ew.C7716a;
import com.byazt.p537nb.C9101qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fdf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1366, 15})
public final class C7760t {

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f33146a;

    /* JADX INFO: renamed from: vf */
    public final String f33147vf;

    private C7760t(String str, Map<String, Object> map) {
        this.f33147vf = str;
        this.f33146a = map;
    }

    /* JADX INFO: renamed from: vf */
    public static C7760t m34082vf(C9101qa c9101qa, JSONObject jSONObject, Map<String, Object> map) {
        String strM33684vf;
        JSONObject jSONObjectM42687t = c9101qa != null ? c9101qa.m42687t() : null;
        HashMap map2 = new HashMap();
        if (jSONObjectM42687t == null) {
            strM33684vf = "";
        } else {
            strM33684vf = C7716a.m33684vf(jSONObjectM42687t.optString("type"), jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObjectM42687t.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, m34084vf(jSONObjectOptJSONObject.opt(next), jSONObject));
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        return new C7760t(strM33684vf, map2);
    }

    /* JADX INFO: renamed from: vf */
    public static C7760t m34083vf(C11095w.vf vfVar, JSONObject jSONObject, Map<String, Object> map) {
        String strM33684vf = C7716a.m33684vf(vfVar != null ? vfVar.m54130a() : "", jSONObject);
        HashMap map2 = new HashMap();
        if (vfVar != null && vfVar.m54135t() != null) {
            for (Map.Entry<String, Object> entry : vfVar.m54135t().entrySet()) {
                map2.put(entry.getKey(), m34084vf(entry.getValue(), jSONObject));
            }
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        return new C7760t(strM33684vf, map2);
    }

    /* JADX INFO: renamed from: vf */
    public String m34090vf() {
        return this.f33147vf;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m34085a() {
        return this.f33146a;
    }

    /* JADX INFO: renamed from: vf */
    public String m34091vf(String str) {
        Map<String, Object> map = this.f33146a;
        Object obj = map != null ? map.get(str) : null;
        return obj == null ? "" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: vf */
    public int m34088vf(String str, int i) {
        Map<String, Object> map = this.f33146a;
        Object obj = map != null ? map.get(str) : null;
        if (obj == null) {
            return i;
        }
        try {
            return Integer.parseInt(String.valueOf(obj));
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m34086a(String str) {
        Map<String, Object> map = this.f33146a;
        Object obj = map != null ? map.get(str) : null;
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
            try {
                return new JSONObject(String.valueOf(obj));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public JSONArray m34087t(String str) {
        Map<String, Object> map = this.f33146a;
        Object obj = map != null ? map.get(str) : null;
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
            try {
                return new JSONArray(String.valueOf(obj));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public <T> T m34089vf(String str, Class<T> cls) {
        Map<String, Object> map = this.f33146a;
        T t = map != null ? (T) map.get(str) : null;
        if (t != null && cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static Object m34084vf(Object obj, JSONObject jSONObject) {
        return obj instanceof JSONObject ? obj : C7716a.m33684vf(Objects.toString(obj, ""), jSONObject);
    }
}
