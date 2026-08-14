package com.anythink.core.common.p191u.p199b;

import android.os.Handler;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u.b.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5154f {

    /* JADX INFO: renamed from: a */
    private static final String f17368a = "anythink_" + C5154f.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final Handler f17369b;

    /* JADX INFO: renamed from: c */
    private final Map<String, Runnable> f17370c = new ConcurrentHashMap();

    public C5154f(Handler handler) {
        this.f17369b = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m14020a(String str, Runnable runnable) {
        m14019a(str);
        this.f17370c.put(str, runnable);
        this.f17369b.postDelayed(runnable, C3774b.f5560a);
    }

    /* JADX INFO: renamed from: a */
    public final void m14019a(String str) {
        Runnable runnableRemove = this.f17370c.remove(str);
        if (runnableRemove != null) {
            this.f17369b.removeCallbacks(runnableRemove);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14018a() {
        Iterator<Runnable> it = this.f17370c.values().iterator();
        while (it.hasNext()) {
            this.f17369b.removeCallbacks(it.next());
        }
        this.f17370c.clear();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14021b(String str) {
        return this.f17370c.containsKey(str);
    }
}
