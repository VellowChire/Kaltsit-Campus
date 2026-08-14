package com.anythink.core.common.p164n.p165a;

import java.net.InetAddress;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4935m {

    /* JADX INFO: renamed from: a */
    private final InetAddress[] f15479a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4931i f15480b;

    public C4935m(InetAddress[] inetAddressArr, InterfaceC4931i interfaceC4931i) {
        this.f15479a = inetAddressArr;
        this.f15480b = interfaceC4931i;
    }

    /* JADX INFO: renamed from: a */
    public final InetAddress[] m11872a() {
        return this.f15479a;
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC4931i m11871c() {
        return this.f15480b;
    }

    /* JADX INFO: renamed from: b */
    public final C4928f m11873b() {
        InterfaceC4931i interfaceC4931i = this.f15480b;
        if (interfaceC4931i != null) {
            return interfaceC4931i.mo11832a();
        }
        return null;
    }
}
