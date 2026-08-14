package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cc */
/* JADX INFO: loaded from: classes5.dex */
public class C12953cc {

    /* JADX INFO: renamed from: a */
    private JSONObject f54354a;

    public C12953cc(Context context) {
        if (Engine.loadSuccess) {
            Engine.getInstance(context);
            String strAbc = Engine.abc();
            if (TextUtils.isEmpty(strAbc)) {
                return;
            }
            try {
                this.f54354a = new JSONObject(strAbc);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58383a(String str) {
        JSONObject jSONObject = this.f54354a;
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
