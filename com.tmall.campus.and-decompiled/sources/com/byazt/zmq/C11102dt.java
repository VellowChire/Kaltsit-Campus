package com.byazt.zmq;

import com.byazt.p505ln.C8832w;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zmq.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1289, 71})
public class C11102dt {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m54141vf(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String upperCase = C8832w.m41168a("id=" + str + "&timestamp=" + iCurrentTimeMillis + "&ext=" + str2).toUpperCase();
            jSONObject.put("id", str);
            jSONObject.put("timestamp", iCurrentTimeMillis);
            jSONObject.put("sign", upperCase);
            jSONObject.put("ext", str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
