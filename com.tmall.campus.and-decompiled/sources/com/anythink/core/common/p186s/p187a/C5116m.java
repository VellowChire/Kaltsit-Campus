package com.anythink.core.common.p186s.p187a;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.m */
/* JADX INFO: loaded from: classes2.dex */
final class C5116m {

    /* JADX INFO: renamed from: a */
    private final Map<String, a> f17164a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final ReferenceQueue<Object> f17165b = new ReferenceQueue<>();

    /* JADX INFO: renamed from: a */
    public final synchronized Object m13820a(String str) {
        m13819b();
        a aVar = this.f17164a.get(str);
        if (aVar == null) {
            return null;
        }
        return aVar.get();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13822a(String str, Object obj) {
        a aVar;
        try {
            m13819b();
            if (obj != null && ((aVar = this.f17164a.get(str)) == null || aVar.get() != obj)) {
                this.f17164a.put(str, new a(str, obj, this.f17165b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m13823b(String str) {
        this.f17164a.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13821a() {
        this.f17164a.clear();
        m13819b();
    }

    /* JADX INFO: renamed from: b */
    private void m13819b() {
        a aVar = (a) this.f17165b.poll();
        while (aVar != null) {
            a aVar2 = this.f17164a.get(aVar.f17166a);
            if (aVar2 != null && aVar2.get() == null) {
                this.f17164a.remove(aVar.f17166a);
            }
            aVar = (a) this.f17165b.poll();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.m$a */
    public static class a extends WeakReference<Object> {

        /* JADX INFO: renamed from: a */
        private final String f17166a;

        public a(String str, Object obj, ReferenceQueue<Object> referenceQueue) {
            super(obj, referenceQueue);
            this.f17166a = str;
        }
    }
}
