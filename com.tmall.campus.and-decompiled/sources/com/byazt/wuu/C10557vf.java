package com.byazt.wuu;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wuu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 180, 16})
public class C10557vf {
    /* JADX INFO: renamed from: vf */
    public static Object m51597vf(JSONObject jSONObject, String str) {
        return m51598vf(jSONObject, str, null);
    }

    /* JADX INFO: renamed from: vf */
    public static Object m51598vf(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null && str != null && !str.isEmpty()) {
            String[] strArrSplit = str.split("\\.");
            try {
                int length = strArrSplit.length;
                int i = 0;
                Object obj2 = jSONObject;
                while (i < length) {
                    String str2 = strArrSplit[i];
                    if (!(obj2 instanceof JSONObject)) {
                        return obj;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    if (!jSONObject2.has(str2)) {
                        return obj;
                    }
                    i++;
                    obj2 = jSONObject2.get(str2);
                }
                return obj2;
            } catch (Exception unused) {
            }
        }
        return obj;
    }
}
