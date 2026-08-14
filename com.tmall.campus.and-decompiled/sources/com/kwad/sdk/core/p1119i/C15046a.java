package com.kwad.sdk.core.p1119i;

import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.i.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15046a {
    private static InterfaceC15048c aZb;
    private static InterfaceC15048c aZc;

    /* JADX INFO: renamed from: k */
    public static InterfaceC15048c m68528k(boolean z, boolean z2) {
        InterfaceC15048c interfaceC15048c;
        C14994c.m68247d("KSUserAgentManager", "obtainUAGetter useKwaiUA: " + z + ", unionUAMark: " + z2);
        if (z) {
            if (aZb == null) {
                aZb = new C15047b();
            }
            interfaceC15048c = aZb;
        } else {
            if (aZc == null) {
                aZc = new C15049d();
            }
            interfaceC15048c = aZc;
        }
        interfaceC15048c.mo68540bJ(z2);
        C14994c.m68247d("KSUserAgentManager", "obtainUAGetter result: " + interfaceC15048c);
        return interfaceC15048c;
    }
}
