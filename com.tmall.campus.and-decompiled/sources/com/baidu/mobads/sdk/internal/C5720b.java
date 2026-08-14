package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5720b {

    /* JADX INFO: renamed from: a */
    private int f21142a = 0;

    /* JADX INFO: renamed from: b */
    private List<C5688a> f21143b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static C5720b m18151a(String str) {
        C5720b c5720b = new C5720b();
        if (TextUtils.isEmpty(str)) {
            return c5720b;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c5720b.f21142a = jSONObject.optInt("n", 0);
            int iOptInt = jSONObject.optInt("enc", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad");
            if (iOptInt == 1) {
                String strOptString = jSONObject.optString("ad");
                if (!TextUtils.isEmpty(strOptString)) {
                    String strM18560b = C5798i.m18560b(strOptString);
                    if (!TextUtils.isEmpty(strM18560b)) {
                        jSONArrayOptJSONArray = new JSONArray(strM18560b);
                    }
                }
            }
            c5720b.f21143b = C5688a.m17813a(jSONArrayOptJSONArray);
            return c5720b;
        } catch (Throwable th) {
            th.printStackTrace();
            return c5720b;
        }
    }

    /* JADX INFO: renamed from: a */
    public List<C5688a> m18152a() {
        return this.f21143b;
    }
}
