package com.baidu.oauth.sdkbqt.p233a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.TypedValue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5836i {
    /* JADX INFO: renamed from: a */
    public static int m18748a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public static Intent m18750a(int i, String str) {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("msg", str);
            }
        } catch (JSONException e) {
            C5832d.m18730a(e);
        }
        intent.putExtra("extra_oauth_result_json", jSONObject.toString());
        return intent;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m18749a(int i) {
        return m18750a(i, "");
    }
}
