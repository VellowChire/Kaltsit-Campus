package com.smartdigimkt.p1294b0;

import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.b0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17525g {

    /* JADX INFO: renamed from: a */
    public final HashMap f65089a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final void m76500a(JSONArray jSONArray) {
        this.f65089a.clear();
        if (jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String strOptString = jSONObject.optString(BQCCameraParam.FOCUS_TYPE_MACRO);
                    if (!TextUtils.isEmpty(strOptString)) {
                        C17524f c17524f = new C17524f();
                        c17524f.f65086a = strOptString;
                        c17524f.f65087b = jSONObject.optInt("action", 1);
                        c17524f.f65088c = jSONObject.optString("value", "");
                        this.f65089a.put(strOptString, c17524f);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
