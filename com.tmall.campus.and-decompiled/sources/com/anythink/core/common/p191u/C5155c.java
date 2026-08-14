package com.anythink.core.common.p191u;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5155c {

    /* JADX INFO: renamed from: a */
    private static volatile C5155c f17371a;

    /* JADX INFO: renamed from: b */
    private final Map<String, a> f17372b = new ConcurrentHashMap(2);

    /* JADX INFO: renamed from: com.anythink.core.common.u.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10906a(String str);
    }

    private C5155c() {
    }

    /* JADX INFO: renamed from: a */
    public static C5155c m14022a() {
        if (f17371a == null) {
            synchronized (C5155c.class) {
                try {
                    if (f17371a == null) {
                        f17371a = new C5155c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17371a;
    }

    /* JADX INFO: renamed from: a */
    public final void m14024a(String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17372b.put(str, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m14023a(String str) {
        a aVarRemove;
        if (TextUtils.isEmpty(str) || (aVarRemove = this.f17372b.remove(str)) == null) {
            return;
        }
        aVarRemove.mo10906a(str);
    }
}
