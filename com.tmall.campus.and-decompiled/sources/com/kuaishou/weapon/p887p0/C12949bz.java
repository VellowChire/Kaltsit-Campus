package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bz */
/* JADX INFO: loaded from: classes5.dex */
public class C12949bz {

    /* JADX INFO: renamed from: a */
    private JSONObject f54323a;

    public C12949bz(Context context) {
        if (Engine.loadSuccess) {
            String strGhi = Engine.getInstance(context).ghi();
            if (TextUtils.isEmpty(strGhi)) {
                return;
            }
            try {
                this.f54323a = new JSONObject(strGhi);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58367a(String str) {
        JSONObject jSONObject = this.f54323a;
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
