package com.meizu.cloud.pushsdk.p1182b;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.h */
/* JADX INFO: loaded from: classes5.dex */
public class C16579h<T> {

    /* JADX INFO: renamed from: a */
    public T f61597a;

    /* JADX INFO: renamed from: b */
    public T f61598b;

    public C16579h(T t) {
        if (t == null) {
            throw new RuntimeException("proxy must be has a default implementation");
        }
        this.f61598b = t;
    }

    /* JADX INFO: renamed from: c */
    public T m72444c() {
        T t = this.f61597a;
        return t != null ? t : this.f61598b;
    }
}
