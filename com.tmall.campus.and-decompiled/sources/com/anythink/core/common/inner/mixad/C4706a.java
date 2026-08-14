package com.anythink.core.common.inner.mixad;

import android.text.TextUtils;
import com.anythink.core.common.inner.mixad.p130c.p131a.C4716a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4706a {

    /* JADX INFO: renamed from: a */
    private static volatile C4706a f13944a;

    /* JADX INFO: renamed from: b */
    private final Map<String, C4716a> f13945b = new HashMap(2);

    /* JADX INFO: renamed from: c */
    private final Map<String, InterfaceC4844a.a> f13946c = new HashMap(2);

    /* JADX INFO: renamed from: d */
    private final Map<String, InterfaceC4837a.a> f13947d = new HashMap(2);

    private C4706a() {
    }

    /* JADX INFO: renamed from: a */
    public static C4706a m10917a() {
        if (f13944a == null) {
            synchronized (C4706a.class) {
                try {
                    if (f13944a == null) {
                        f13944a = new C4706a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13944a;
    }

    /* JADX INFO: renamed from: a */
    public final void m10919a(String str, C4716a c4716a) {
        if (c4716a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f13945b.put(str, c4716a);
    }

    /* JADX INFO: renamed from: a */
    public final C4716a m10918a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f13945b.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m10920a(String str, InterfaceC4837a.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f13947d.put(str, aVar);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC4837a.a m10922b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f13947d.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m10921a(String str, InterfaceC4844a.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f13946c.put(str, aVar);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC4844a.a m10923c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f13946c.remove(str);
    }
}
