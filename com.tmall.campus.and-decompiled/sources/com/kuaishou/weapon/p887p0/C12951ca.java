package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ca */
/* JADX INFO: loaded from: classes5.dex */
public class C12951ca {

    /* JADX INFO: renamed from: a */
    private JSONObject f54352a;

    public C12951ca(Context context) {
        if (Engine.loadSuccess) {
            Engine.getInstance(context);
            String strBcd = Engine.bcd();
            if (TextUtils.isEmpty(strBcd) || strBcd.length() <= 2) {
                return;
            }
            try {
                this.f54352a = new JSONObject(strBcd);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58381a(String str) {
        JSONObject jSONObject = this.f54352a;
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
