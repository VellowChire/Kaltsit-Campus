package com.kwad.sdk.core.network.p1122b;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15079c {
    /* JADX INFO: renamed from: MD */
    public static InterfaceC15078b m68598MD() {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h != null && interfaceC15530h.mo70137FP()) {
            return new C15080d();
        }
        return new C15077a();
    }
}
