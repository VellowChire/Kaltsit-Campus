package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ar */
/* JADX INFO: loaded from: classes5.dex */
public class C12914ar {

    /* JADX INFO: renamed from: a */
    private JSONObject f54225a;

    public C12914ar(Context context) {
        if (Engine.loadSuccess) {
            try {
                String strKlm = Engine.getInstance(context).klm(56, context.getPackageName());
                if (TextUtils.isEmpty(strKlm)) {
                    return;
                }
                this.f54225a = new JSONObject(strKlm);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58147a(String str) {
        JSONObject jSONObject = this.f54225a;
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
