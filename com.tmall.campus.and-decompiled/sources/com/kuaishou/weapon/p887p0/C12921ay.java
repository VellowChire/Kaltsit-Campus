package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ay */
/* JADX INFO: loaded from: classes5.dex */
public class C12921ay {

    /* JADX INFO: renamed from: a */
    private JSONObject f54235a;

    public C12921ay(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String strPqr = Engine.getInstance(context).pqr(Integer.valueOf(C12959ci.f54366d).intValue(), 2, i < 10 ? 10 : i, "");
                if (TextUtils.isEmpty(strPqr)) {
                    return;
                }
                this.f54235a = new JSONObject(strPqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String m58173b(String str) {
        JSONObject jSONObject = this.f54235a;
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
    public JSONObject m58174a(String str) {
        try {
            String strM58173b = m58173b(str);
            if (TextUtils.isEmpty(strM58173b)) {
                return null;
            }
            return new JSONObject(strM58173b);
        } catch (Exception unused) {
            return null;
        }
    }
}
