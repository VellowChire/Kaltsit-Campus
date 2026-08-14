package com.anythink.core.common;

import com.anythink.core.api.ATAdInfo;
import com.anythink.core.common.p121h.C4643bo;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p202v.C5195i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.t */
/* JADX INFO: loaded from: classes2.dex */
public class C5125t {

    /* JADX INFO: renamed from: a */
    private static volatile C5125t f17199a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, C4643bo> f17200b = new ConcurrentHashMap<>(4);

    private C5125t() {
    }

    /* JADX INFO: renamed from: a */
    public static C5125t m13864a() {
        if (f17199a == null) {
            synchronized (C5125t.class) {
                try {
                    if (f17199a == null) {
                        f17199a = new C5125t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17199a;
    }

    /* JADX INFO: renamed from: h */
    private synchronized C4643bo m13866h(String str) {
        C4643bo c4643bo;
        c4643bo = this.f17200b.get(str);
        if (c4643bo == null) {
            c4643bo = new C4643bo();
            this.f17200b.put(str, c4643bo);
        }
        return c4643bo;
    }

    /* JADX INFO: renamed from: a */
    public final Object m13868a(String str) {
        return m13866h(str).m9439a();
    }

    /* JADX INFO: renamed from: a */
    public final C4575f m13867a(String str, String str2) {
        return m13866h(str).m9438a(str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m13872a(String str, String str2, C4575f c4575f) {
        m13866h(str).m9441a(str2, c4575f);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13875a(String str, Map<String, Object> map) {
        m13866h(str).m9446a(C5195i.m14465a(map));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Map<String, Object> m13880b(String str) {
        HashMap map;
        map = new HashMap(2);
        Map<String, Object> mapM9451b = m13866h(str).m9451b();
        if (mapM9451b != null) {
            map.putAll(mapM9451b);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13865a(String str, String str2, Object obj) {
        m13866h(str).m9442a(str2, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m13871a(String str, ATAdInfo aTAdInfo) {
        m13866h(str).m9440a(aTAdInfo);
    }

    /* JADX INFO: renamed from: c */
    public final C4667i m13882c(String str) {
        return m13866h(str).m9453c();
    }

    /* JADX INFO: renamed from: d */
    public final void m13883d(String str) {
        m13866h(str).m9440a((ATAdInfo) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m13873a(String str, String str2, String str3) {
        m13866h(str).m9443a(str2, str3);
    }

    /* JADX INFO: renamed from: b */
    public final String m13879b(String str, String str2) {
        return m13866h(str).m9450b(str2);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13884e(String str) {
        return m13866h(str).m9455d();
    }

    /* JADX INFO: renamed from: a */
    public final void m13877a(String str, boolean z) {
        m13866h(str).m9448a(z);
    }

    /* JADX INFO: renamed from: a */
    public final void m13878a(String str, Object[] objArr) {
        m13866h(str).m9449a(objArr);
    }

    /* JADX INFO: renamed from: f */
    public final String m13885f(String str) {
        return m13866h(str).m9456e();
    }

    /* JADX INFO: renamed from: a */
    public final void m13870a(String str, int i, String str2) {
        m13866h(str).m9452b(String.valueOf(i), str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m13869a(String str, int i) {
        return m13866h(str).m9454c(String.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public final void m13876a(String str, JSONObject jSONObject) {
        m13866h(str).m9447a(jSONObject);
    }

    /* JADX INFO: renamed from: g */
    public final JSONObject m13886g(String str) {
        return m13866h(str).m9457f();
    }

    /* JADX INFO: renamed from: a */
    public final void m13874a(String str, String str2, List<C4655c> list) {
        m13866h(str).m9445a(str2, list);
    }

    /* JADX INFO: renamed from: b */
    public final void m13881b(String str, String str2, String str3) {
        m13866h(str).m9444a(str, str2, str3);
    }
}
