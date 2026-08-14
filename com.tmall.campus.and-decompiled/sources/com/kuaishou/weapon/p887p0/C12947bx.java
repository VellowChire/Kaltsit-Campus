package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bx */
/* JADX INFO: loaded from: classes5.dex */
public class C12947bx {

    /* JADX INFO: renamed from: a */
    private JSONObject f54321a;

    public C12947bx(Context context) {
        if (Engine.loadSuccess) {
            String strFgh = Engine.getInstance(context).fgh();
            if (TextUtils.isEmpty(strFgh)) {
                return;
            }
            try {
                this.f54321a = new JSONObject(strFgh);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58365a(String str) {
        JSONObject jSONObject = this.f54321a;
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
