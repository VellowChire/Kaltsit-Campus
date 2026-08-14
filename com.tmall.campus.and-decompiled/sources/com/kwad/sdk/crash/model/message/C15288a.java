package com.kwad.sdk.crash.model.message;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15266d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.model.message.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15288a {
    private JSONObject beP = new JSONObject();

    /* JADX INFO: renamed from: gs */
    public final void m69721gs(String str) {
        put(C15266d.bef, str);
    }

    public final void putInt(String str, int i) {
        put(str, Integer.valueOf(i));
    }

    public final void putString(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.length() > 100) {
            C14994c.m68247d("AnrAndNativeAdExceptionCollector", "string value to long ,max is 100");
        } else {
            put(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m69720b(String str, JSONObject jSONObject) {
        put(str, jSONObject);
    }

    private void put(String str, Object obj) {
        try {
            this.beP.put(str, obj);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    public final String toString() {
        return this.beP.toString();
    }
}
