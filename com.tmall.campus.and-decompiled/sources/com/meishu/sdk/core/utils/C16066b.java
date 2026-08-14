package com.meishu.sdk.core.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.b */
/* JADX INFO: compiled from: BooleanWatcher.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16066b {

    /* JADX INFO: renamed from: a */
    public SoftReference<a<Boolean>> f60130a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f60131b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.b$a */
    /* JADX INFO: compiled from: BooleanWatcher.java */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo71832a(T t, T t2);
    }

    /* JADX INFO: renamed from: a */
    public void m71830a(boolean z) {
        boolean z2 = this.f60131b;
        this.f60131b = z;
        try {
            SoftReference<a<Boolean>> softReference = this.f60130a;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            this.f60130a.get().mo71832a(Boolean.valueOf(z2), Boolean.valueOf(z));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m71831a(a<Boolean> aVar) {
        if (aVar == null) {
            this.f60130a = null;
        } else {
            this.f60130a = new SoftReference<>(aVar);
        }
        return this.f60131b;
    }
}
