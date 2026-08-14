package com.byazt.p399gv;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gv.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 88})
public class C8066fo {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m36150vf(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    jSONObject.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.opt("value"));
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
