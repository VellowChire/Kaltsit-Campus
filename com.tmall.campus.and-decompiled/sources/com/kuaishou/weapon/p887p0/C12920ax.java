package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ax */
/* JADX INFO: loaded from: classes5.dex */
public class C12920ax {

    /* JADX INFO: renamed from: a */
    private JSONObject f54234a;

    public C12920ax(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String strPqr = Engine.getInstance(context).pqr(Integer.valueOf(C12959ci.f54366d).intValue(), 2, i, "");
                if (TextUtils.isEmpty(strPqr)) {
                    return;
                }
                this.f54234a = new JSONObject(strPqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58171a(String str) {
        JSONObject jSONObject = this.f54234a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58172a() {
        return this.f54234a;
    }
}
