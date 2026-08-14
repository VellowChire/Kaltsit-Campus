package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cd */
/* JADX INFO: loaded from: classes5.dex */
public class C12954cd {

    /* JADX INFO: renamed from: a */
    private JSONObject f54355a;

    public C12954cd(Context context) {
        if (Engine.loadSuccess) {
            String strNop = Engine.getInstance(context).nop();
            if (TextUtils.isEmpty(strNop)) {
                return;
            }
            try {
                this.f54355a = new JSONObject(strNop);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58384a(String str) {
        JSONObject jSONObject = this.f54355a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONArray m58385b(String str) {
        JSONObject jSONObject = this.f54355a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            try {
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String strM58583a = C12994f.m58583a(jSONObject2.optString("1"));
                        String strM58583a2 = C12994f.m58583a(jSONObject2.optString("2"));
                        if (!TextUtils.isEmpty(strM58583a)) {
                            jSONObject2.put("1", strM58583a);
                        }
                        if (!TextUtils.isEmpty(strM58583a2)) {
                            jSONObject2.put("2", strM58583a2);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            return jSONArray;
        } catch (Exception unused2) {
            return null;
        }
    }
}
