package com.anythink.core.common.p121h;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4677s {

    /* JADX INFO: renamed from: a */
    private List<a> f13493a;

    private C4677s() {
    }

    /* JADX INFO: renamed from: a */
    public static C4677s m10373a(JSONObject jSONObject) {
        a aVar;
        C4677s c4677s = new C4677s();
        try {
            c4677s.f13493a = new ArrayList();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    if (TextUtils.isEmpty(strOptString)) {
                        aVar = null;
                    } else {
                        aVar = new a();
                        aVar.f13494a = strOptString;
                    }
                    if (aVar != null) {
                        c4677s.f13493a.add(aVar);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return c4677s;
    }

    /* JADX INFO: renamed from: b */
    private static a m10374b(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("name");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        a aVar = new a();
        aVar.f13494a = strOptString;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public final List<a> m10375a() {
        return this.f13493a;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h.s$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f13494a;

        /* JADX INFO: renamed from: a */
        public final String m10378a() {
            return this.f13494a;
        }

        /* JADX INFO: renamed from: a */
        private void m10377a(String str) {
            this.f13494a = str;
        }
    }
}
