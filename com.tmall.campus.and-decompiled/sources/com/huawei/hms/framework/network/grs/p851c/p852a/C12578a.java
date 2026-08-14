package com.huawei.hms.framework.network.grs.p851c.p852a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12583d;
import com.huawei.hms.framework.network.grs.p854d.C12601c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12578a {

    /* JADX INFO: renamed from: a */
    private static final String f53158a = "a";

    /* JADX INFO: renamed from: b */
    private static C12583d f53159b;

    /* JADX INFO: renamed from: a */
    public static synchronized C12583d m56531a(Context context) {
        try {
            C12583d c12583d = f53159b;
            if (c12583d != null) {
                return c12583d;
            }
            String strM56646a = C12601c.m56646a("grs_sdk_server_config.json", context);
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(strM56646a)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM56646a).getJSONObject("grs_server");
                JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                if (jSONArray != null && jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(jSONArray.get(i).toString());
                    }
                }
                C12583d c12583d2 = new C12583d();
                f53159b = c12583d2;
                c12583d2.m56553a(arrayList);
                f53159b.m56555b(jSONObject.getString("grs_query_endpoint_1.0"));
                f53159b.m56552a(jSONObject.getString("grs_query_endpoint_2.0"));
                f53159b.m56551a(jSONObject.getInt("grs_query_timeout"));
            } catch (JSONException e) {
                Logger.m56462w(f53158a, "getGrsServerBean catch JSONException", e);
            }
            return f53159b;
        } catch (Throwable th) {
            throw th;
        }
    }
}
