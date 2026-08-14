package com.kwad.sdk.service;

import com.kwad.sdk.service.p1169a.InterfaceC15525c;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.service.p1169a.InterfaceC15529g;

/* JADX INFO: renamed from: com.kwad.sdk.service.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15535d {
    public static void gatherException(Throwable th) {
        InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
        if (interfaceC15527e != null) {
            interfaceC15527e.gatherException(th);
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m70665J(String str, String str2) {
        InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
        if (interfaceC15527e != null) {
            interfaceC15527e.mo70094J(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m70667b(InterfaceC15525c interfaceC15525c) {
        InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
        if (interfaceC15527e != null) {
            interfaceC15527e.mo70095a(interfaceC15525c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m70666a(InterfaceC15529g interfaceC15529g) {
        InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
        if (interfaceC15527e != null) {
            interfaceC15527e.mo70096a(interfaceC15529g);
        }
    }
}
