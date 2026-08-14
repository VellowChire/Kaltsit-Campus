package com.anythink.core.common.p121h;

import com.anythink.core.api.ATAdInfo;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.p202v.C5202p;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bo */
/* JADX INFO: loaded from: classes2.dex */
public final class C4643bo {

    /* JADX INFO: renamed from: b */
    private Map<String, Object> f12841b;

    /* JADX INFO: renamed from: c */
    private C4667i f12842c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f12843d;

    /* JADX INFO: renamed from: f */
    private boolean f12845f;

    /* JADX INFO: renamed from: h */
    private Map<String, String> f12847h;

    /* JADX INFO: renamed from: g */
    private String f12846g = "";

    /* JADX INFO: renamed from: a */
    final Object f12840a = new Object();

    /* JADX INFO: renamed from: i */
    private JSONObject f12848i = null;

    /* JADX INFO: renamed from: j */
    private C4620as f12849j = null;

    /* JADX INFO: renamed from: e */
    private Map<String, C4575f> f12844e = new ConcurrentHashMap(1);

    /* JADX INFO: renamed from: a */
    public final Object m9439a() {
        return this.f12840a;
    }

    /* JADX INFO: renamed from: a */
    public final C4575f m9438a(String str) {
        return this.f12844e.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m9441a(String str, C4575f c4575f) {
        this.f12844e.put(str, c4575f);
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, Object> m9451b() {
        return this.f12841b;
    }

    /* JADX INFO: renamed from: a */
    public final void m9446a(Map<String, Object> map) {
        this.f12841b = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m9442a(String str, Object obj) {
        if (this.f12841b == null) {
            this.f12841b = new ConcurrentHashMap(2);
        }
        this.f12841b.put(str, obj);
    }

    /* JADX INFO: renamed from: c */
    public final C4667i m9453c() {
        return this.f12842c;
    }

    /* JADX INFO: renamed from: a */
    public final void m9440a(ATAdInfo aTAdInfo) {
        if (aTAdInfo != null) {
            this.f12842c = new C4667i(aTAdInfo.getAdsourceId(), aTAdInfo.getShowId(), aTAdInfo.getNetworkFirmId());
        } else {
            this.f12842c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m9450b(String str) {
        Map<String, String> map = this.f12843d;
        if (map == null) {
            return "";
        }
        return map.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m9443a(String str, String str2) {
        synchronized (this) {
            try {
                if (this.f12843d == null) {
                    this.f12843d = new ConcurrentHashMap(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12843d.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m9448a(boolean z) {
        this.f12845f = z;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9455d() {
        return this.f12845f;
    }

    /* JADX INFO: renamed from: e */
    public final String m9456e() {
        return this.f12846g;
    }

    /* JADX INFO: renamed from: a */
    public final void m9449a(Object[] objArr) {
        this.f12846g = C5202p.m14647a(objArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m9452b(String str, String str2) {
        if (this.f12847h == null) {
            this.f12847h = new ConcurrentHashMap(2);
        }
        this.f12847h.put(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public final String m9454c(String str) {
        Map<String, String> map = this.f12847h;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m9457f() {
        return this.f12848i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9447a(JSONObject jSONObject) {
        this.f12848i = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m9445a(String str, List<C4655c> list) {
        if (this.f12849j == null) {
            this.f12849j = new C4620as();
        }
        this.f12849j.m9084a(str, list);
    }

    /* JADX INFO: renamed from: a */
    public final void m9444a(String str, String str2, String str3) {
        C4620as c4620as = this.f12849j;
        if (c4620as != null) {
            c4620as.m9083a(str, str2, str3);
        }
    }
}
