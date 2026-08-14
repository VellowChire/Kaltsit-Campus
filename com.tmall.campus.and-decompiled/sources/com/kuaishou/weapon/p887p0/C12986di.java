package com.kuaishou.weapon.p887p0;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.di */
/* JADX INFO: loaded from: classes5.dex */
public class C12986di {
    /* JADX INFO: renamed from: a */
    public static JSONObject m58526a() {
        try {
            String str = System.getenv("LD_PRELOAD");
            String str2 = System.getenv("LD_LIBRARY_PATH");
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("0", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("1", str2);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m58527b() {
        try {
            String strM58263a = C12932bi.m58263a();
            if (TextUtils.isEmpty(strM58263a) || strM58263a.contains("arm64")) {
                return 0;
            }
            return !strM58263a.contains("64") ? 1 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
