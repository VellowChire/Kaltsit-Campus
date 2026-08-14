package com.meizu.cloud.pushsdk.p1180a.p1181a;

import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16561c {

    /* JADX INFO: renamed from: a */
    public final int f61514a;

    /* JADX INFO: renamed from: b */
    public final String f61515b;

    public C16561c(int i, String str) {
        this.f61514a = i;
        this.f61515b = str;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.f61514a);
            jSONObject.put(AgooConstants.MESSAGE_BODY, this.f61515b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return "[NetResponse] " + jSONObject.toString();
    }
}
