package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.CpuChannelResponse;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.n */
/* JADX INFO: loaded from: classes2.dex */
public class C5803n {

    /* JADX INFO: renamed from: a */
    private int f21672a;

    /* JADX INFO: renamed from: b */
    private String f21673b;

    /* JADX INFO: renamed from: a */
    public static List<CpuChannelResponse> m18594a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    C5803n c5803nM18593a = m18593a(jSONArray.getJSONObject(i));
                    if (c5803nM18593a != null) {
                        arrayList.add(new CpuChannelResponse(c5803nM18593a));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static C5803n m18593a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("id", -1);
        String strOptString = jSONObject.optString("name", "");
        if (iOptInt == -1 || TextUtils.isEmpty(strOptString)) {
            return null;
        }
        C5803n c5803n = new C5803n();
        c5803n.f21672a = iOptInt;
        c5803n.f21673b = strOptString;
        return c5803n;
    }

    /* JADX INFO: renamed from: a */
    public int m18595a() {
        return this.f21672a;
    }

    /* JADX INFO: renamed from: b */
    public String m18596b() {
        return this.f21673b;
    }
}
