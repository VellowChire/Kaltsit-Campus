package com.kwad.components.core.p973b;

import android.graphics.Color;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.b.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13572b extends C15131a {

    /* JADX INFO: renamed from: Pc */
    public String f58538Pc = null;

    /* JADX INFO: renamed from: Pd */
    public String f58539Pd = null;
    public String title;

    /* JADX INFO: renamed from: c */
    public static C13572b m62987c(JSONObject jSONObject) {
        C13572b c13572b = new C13572b();
        c13572b.parseJson(jSONObject);
        return c13572b;
    }

    public C13572b() {
    }

    public C13572b(String str) {
        this.title = str;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: oG */
    public final int m62988oG() {
        try {
            String str = this.f58538Pc;
            if (str != null) {
                return Color.parseColor(str);
            }
            return -1;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return -1;
        }
    }

    /* JADX INFO: renamed from: oH */
    public final int m62989oH() {
        try {
            String str = this.f58539Pd;
            if (str != null) {
                return Color.parseColor(str);
            }
            return -1;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return -1;
        }
    }
}
