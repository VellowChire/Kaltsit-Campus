package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ag */
/* JADX INFO: loaded from: classes5.dex */
public class C12903ag {
    /* JADX INFO: renamed from: a */
    public static JSONObject m58067a(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (new File(context.getDataDir(), "xreplace").exists()) {
                jSONObject.put("xreplace", 1);
            }
            if (new File("/storage/emulated/0/xxsq").exists()) {
                jSONObject.put("xxsq", 1);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
