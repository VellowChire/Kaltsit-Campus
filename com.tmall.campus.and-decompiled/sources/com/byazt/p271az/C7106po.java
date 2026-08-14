package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.po */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1459})
public class C7106po {

    /* JADX INFO: renamed from: vf */
    public JSONObject f29491vf;

    public String toString() {
        JSONObject jSONObject = this.f29491vf;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public String m28738vf() {
        JSONObject jSONObject = this.f29491vf;
        JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("performance_js");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString("url");
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static C7106po m28736vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m28737vf(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7106po m28737vf(JSONObject jSONObject) {
        C7106po c7106po = new C7106po();
        c7106po.f29491vf = jSONObject;
        return c7106po;
    }
}
