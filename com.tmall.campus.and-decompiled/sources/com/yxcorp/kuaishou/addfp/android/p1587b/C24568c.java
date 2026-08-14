package com.yxcorp.kuaishou.addfp.android.p1587b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.b.c */
/* JADX INFO: loaded from: classes8.dex */
class C24568c {

    /* JADX INFO: renamed from: a */
    boolean f78202a;

    /* JADX INFO: renamed from: b */
    int f78203b;

    /* JADX INFO: renamed from: c */
    boolean f78204c;

    /* JADX INFO: renamed from: d */
    String f78205d;

    public C24568c(String str) {
        this.f78202a = true;
        if (TextUtils.isEmpty(str)) {
            this.f78202a = false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f78203b = jSONObject.optInt("errorCode", 2);
            this.f78204c = jSONObject.optBoolean("userSet", true);
            this.f78205d = jSONObject.optString("value", "KWE_OTHER");
        } catch (JSONException e) {
            this.f78202a = false;
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m86402a(boolean z) {
        if (!this.f78202a) {
            return "KWE_OTHER";
        }
        if (z != this.f78204c) {
            return "KWE_NPN";
        }
        int i = this.f78203b;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "KWE_OTHER" : "KWE_NS" : "KWE_N" : "KWE_PE" : "KWE_PN" : !TextUtils.isEmpty(this.f78205d) ? this.f78205d : "KWE_N";
    }
}
