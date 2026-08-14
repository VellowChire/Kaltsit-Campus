package com.smartdigimkt.p1344i4;

import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.i4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18084b {

    /* JADX INFO: renamed from: a */
    public int f67093a;

    /* JADX INFO: renamed from: a */
    public static C18084b m77170a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C18084b c18084b = new C18084b();
        c18084b.f67093a = jSONObject.optInt(HiAnalyticsConstant.BI_KEY_NET_TYPE, 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("net_d");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.optLong("s_timeout", 500L);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("s_i");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("srv");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int[] iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null && !TextUtils.isEmpty(jSONObjectOptJSONObject2.optString(TbAuthConstants.f4322IP))) {
                        jSONObjectOptJSONObject2.optInt("port", 57);
                        jSONObjectOptJSONObject2.optLong("timeout", 500L);
                        arrayList.add(new C18083a());
                    }
                }
            }
            if (!arrayList.isEmpty()) {
            }
        }
        return c18084b;
    }
}
