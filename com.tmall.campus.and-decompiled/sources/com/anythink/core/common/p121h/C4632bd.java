package com.anythink.core.common.p121h;

import com.anythink.core.api.ATAdConst;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bd */
/* JADX INFO: loaded from: classes2.dex */
public final class C4632bd {

    /* JADX INFO: renamed from: a */
    int f12688a;

    /* JADX INFO: renamed from: b */
    boolean f12689b;

    /* JADX INFO: renamed from: c */
    String f12690c;

    /* JADX INFO: renamed from: d */
    boolean f12691d;

    /* JADX INFO: renamed from: e */
    String f12692e;

    /* JADX INFO: renamed from: f */
    String f12693f;

    private C4632bd() {
    }

    /* JADX INFO: renamed from: a */
    public static C4632bd m9220a(boolean z, String str, boolean z2, Map<String, Object> map) {
        C4632bd c4632bd = new C4632bd();
        c4632bd.f12688a = 1;
        c4632bd.f12689b = z;
        c4632bd.f12690c = str;
        c4632bd.f12691d = z2;
        if (map != null) {
            try {
                Object obj = map.get(ATAdConst.REWARD_EXTRA.REWARD_INFO);
                if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    c4632bd.f12692e = String.valueOf(map2.get(ATAdConst.REWARD_EXTRA.REWARD_INFO_ERROR_CODE));
                    c4632bd.f12693f = String.valueOf(map2.get(ATAdConst.REWARD_EXTRA.REWARD_INFO_ERROR_MSG));
                }
            } catch (Throwable unused) {
            }
        }
        return c4632bd;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m9221a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", this.f12688a);
            jSONObject.put("is_playend", this.f12689b ? 1 : 2);
            jSONObject.put("url", this.f12690c);
            jSONObject.put("status", this.f12691d ? 1 : 2);
            jSONObject.put("e_code", this.f12692e);
            jSONObject.put("e_reason", this.f12693f);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public final String m9222b() {
        return this.f12692e;
    }

    /* JADX INFO: renamed from: c */
    public final String m9223c() {
        return this.f12693f;
    }
}
