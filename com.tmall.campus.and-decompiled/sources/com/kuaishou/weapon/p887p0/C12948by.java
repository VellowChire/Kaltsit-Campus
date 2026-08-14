package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.by */
/* JADX INFO: loaded from: classes5.dex */
public class C12948by {

    /* JADX INFO: renamed from: a */
    private JSONObject f54322a;

    public C12948by(Context context) {
        if (Engine.loadSuccess) {
            String strEfg = Engine.getInstance(context).efg();
            if (TextUtils.isEmpty(strEfg)) {
                return;
            }
            try {
                this.f54322a = new JSONObject(strEfg);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58366a(String str) {
        JSONObject jSONObject = this.f54322a;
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
