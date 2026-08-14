package com.kwad.components.core.pfmonitor.model;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.model.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13902b extends C15131a {
    public int aio;
    public List<C13901a> aip;

    /* JADX INFO: renamed from: bf */
    public static C13902b m64478bf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            C13902b c13902b = new C13902b();
            c13902b.parseJson(new JSONObject(str));
            return c13902b;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vs */
    public final List<C13901a> m64479vs() {
        return this.aip;
    }
}
