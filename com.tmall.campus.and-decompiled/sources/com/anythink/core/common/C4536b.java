package com.anythink.core.common;

import android.text.TextUtils;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4536b {

    /* JADX INFO: renamed from: a */
    public static final String f11091a = "1";

    /* JADX INFO: renamed from: c */
    private static volatile C4536b f11092c;

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, List<a>> f11093b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.anythink.core.common.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7934a(Object obj);
    }

    private C4536b() {
    }

    /* JADX INFO: renamed from: a */
    public static C4536b m7930a() {
        if (f11092c == null) {
            synchronized (C4536b.class) {
                try {
                    if (f11092c == null) {
                        f11092c = new C4536b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11092c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7932a(final String str, final a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C4536b.this) {
                        try {
                            List<a> arrayList = C4536b.this.f11093b.get(str);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                C4536b.this.f11093b.put(str, arrayList);
                            }
                            arrayList.add(aVar);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m7933b(final String str, final a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C4536b.this) {
                        try {
                            List<a> list = C4536b.this.f11093b.get(str);
                            if (list != null) {
                                list.remove(aVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m7931a(final String str, final Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.b.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C4536b.this) {
                    try {
                        List<a> list = C4536b.this.f11093b.get(str);
                        if (list == null) {
                            return;
                        }
                        for (a aVar : list) {
                            if (aVar != null) {
                                aVar.mo7934a(obj);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 2);
    }
}
