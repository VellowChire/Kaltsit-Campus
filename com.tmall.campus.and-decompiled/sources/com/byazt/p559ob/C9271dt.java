package com.byazt.p559ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ob.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 103, 71})
public class C9271dt {

    /* JADX INFO: renamed from: a */
    public final String f41172a;

    /* JADX INFO: renamed from: dt */
    public final String f41173dt;

    /* JADX INFO: renamed from: i */
    public String[] f41174i;

    /* JADX INFO: renamed from: vf */
    public final String f41176vf;

    /* JADX INFO: renamed from: t */
    public final Map<String, Float> f41175t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w */
    public final Map<String, C9272i> f41177w = new ConcurrentHashMap();

    public C9271dt(String str, String str2, @NonNull JSONObject jSONObject) {
        this.f41176vf = str;
        this.f41172a = str2;
        this.f41173dt = jSONObject.optString(AtomString.ATOM_symbol);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("score_fit_type");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.f41174i = new String[jSONArrayOptJSONArray.length()];
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f41174i[i] = strOptString;
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strOptString);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("range");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("value");
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0 && jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                            this.f41177w.put(strOptString, new C9272i(strOptString, jSONArrayOptJSONArray2, jSONArrayOptJSONArray3));
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rule_exc_mode");
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() <= 0) {
            return;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f41175t.put(next, Float.valueOf((float) jSONObjectOptJSONObject2.optDouble(next, 0.0d)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m43810vf() {
        return this.f41176vf;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Float> m43806a() {
        return this.f41175t;
    }

    /* JADX INFO: renamed from: t */
    public String[] m43809t() {
        return this.f41174i;
    }

    /* JADX INFO: renamed from: dt */
    public String m43807dt() {
        return this.f41173dt;
    }

    /* JADX INFO: renamed from: i */
    public Map<String, C9272i> m43808i() {
        return this.f41177w;
    }
}
