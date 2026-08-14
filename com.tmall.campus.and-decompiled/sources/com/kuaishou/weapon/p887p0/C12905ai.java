package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ai */
/* JADX INFO: loaded from: classes5.dex */
public class C12905ai {
    /* JADX INFO: renamed from: a */
    public static JSONObject m58075a(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = BiddingConst.ADN_ID.OTHER;
            }
            int i = Integer.parseInt(property2);
            if (TextUtils.isEmpty(property) || i == -1) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, property);
            jSONObject.put("p", i);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
