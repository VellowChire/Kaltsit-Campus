package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ba */
/* JADX INFO: loaded from: classes5.dex */
public class C12924ba {

    /* JADX INFO: renamed from: a */
    private JSONObject f54243a;

    public C12924ba(Context context, String str, int i) {
        if (Engine.loadSuccess) {
            try {
                String strPqr = Engine.getInstance(context).pqr(i, 0, C12969cs.m58448a() ? 1 : 0, str);
                if (TextUtils.isEmpty(strPqr)) {
                    return;
                }
                this.f54243a = new JSONObject(strPqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58187a(String str) {
        JSONObject jSONObject = this.f54243a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
