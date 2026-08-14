package com.anythink.core.common.p183r;

/* JADX INFO: renamed from: com.anythink.core.common.r.f */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC5083f implements Runnable {

    /* JADX INFO: renamed from: a */
    private final int f16814a = 16;

    /* JADX INFO: renamed from: b */
    private final C5085h f16815b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5078a f16816c;

    public RunnableC5083f(C5085h c5085h, InterfaceC5078a interfaceC5078a) {
        this.f16815b = c5085h;
        this.f16816c = interfaceC5078a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5078a interfaceC5078a = this.f16816c;
        if (interfaceC5078a != null) {
            interfaceC5078a.mo13372a(this.f16814a, this.f16815b);
        }
    }
}
