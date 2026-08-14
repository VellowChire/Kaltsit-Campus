package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.PushClientConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.x */
/* JADX INFO: loaded from: classes5.dex */
public class C13013x {
    /* JADX INFO: renamed from: a */
    public JSONArray m58753a(Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            String strM58226e = C12929bf.m58226e();
            if (!TextUtils.isEmpty(strM58226e) && !strM58226e.startsWith("RISK")) {
                JSONArray jSONArray2 = new JSONArray(strM58226e);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i).getString("appName"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i).getString(PushClientConstants.TAG_PKG_NAME));
                    jSONObject.put("3", jSONArray2.getJSONObject(i).getString("appVersion"));
                    jSONObject.put("5", jSONArray2.getJSONObject(i).getString("system_app"));
                    jSONObject.put("6", jSONArray2.getJSONObject(i).getString("firstInstallTime"));
                    jSONObject.put("7", jSONArray2.getJSONObject(i).getString("lastUpdateTime"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
