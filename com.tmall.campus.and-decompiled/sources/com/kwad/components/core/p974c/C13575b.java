package com.kwad.components.core.p974c;

import com.kwad.sdk.C15472o;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15550ae;

/* JADX INFO: renamed from: com.kwad.components.core.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13575b {
    /* JADX INFO: renamed from: b */
    public static void m63003b(C13578e c13578e) {
        m63002ai("使用缓存策略: " + c13578e.m63019oQ());
    }

    /* JADX INFO: renamed from: ai */
    private static void m63002ai(String str) {
        if (m63004oL() && C15472o.m70427Gs().m70448Fx()) {
            C15550ae.m70825V(ServiceProvider.getContext(), str);
        }
    }

    /* JADX INFO: renamed from: oL */
    public static boolean m63004oL() {
        return false;
    }
}
