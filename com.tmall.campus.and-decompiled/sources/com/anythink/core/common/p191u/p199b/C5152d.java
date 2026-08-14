package com.anythink.core.common.p191u.p199b;

/* JADX INFO: renamed from: com.anythink.core.common.u.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5152d {

    /* JADX INFO: renamed from: a */
    private final C5154f f17356a;

    /* JADX INFO: renamed from: b */
    private volatile C5151c f17357b;

    /* JADX INFO: renamed from: c */
    private volatile C5150b f17358c;

    public C5152d(C5154f c5154f) {
        this.f17356a = c5154f;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5149a m14015a() {
        if (this.f17357b == null) {
            synchronized (this) {
                try {
                    if (this.f17357b == null) {
                        this.f17357b = new C5151c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f17357b;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5149a m14016b() {
        if (this.f17358c == null) {
            synchronized (this) {
                try {
                    if (this.f17358c == null) {
                        this.f17358c = new C5150b(this.f17356a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f17358c;
    }
}
