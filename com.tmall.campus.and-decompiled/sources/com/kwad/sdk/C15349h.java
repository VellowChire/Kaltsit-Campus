package com.kwad.sdk;

import androidx.annotation.NonNull;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.network.p1121a.C15074c;
import com.kwad.sdk.core.network.p1123c.C15082a;
import com.kwad.sdk.core.network.p1123c.C15083b;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import java.util.Random;

/* JADX INFO: renamed from: com.kwad.sdk.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15349h {
    private static AdHttpProxy aFY;

    @NonNull
    /* JADX INFO: renamed from: EG */
    public static AdHttpProxy m69943EG() {
        AdHttpProxy adHttpProxy = aFY;
        if (adHttpProxy != null) {
            return adHttpProxy;
        }
        if (C14250a.f59543pe.booleanValue()) {
            return m69944EH();
        }
        try {
            if (C15074c.m68570Mm() != null) {
                aFY = new C15083b();
            } else {
                aFY = new C15082a();
            }
        } catch (Throwable unused) {
            aFY = new C15082a();
        }
        return aFY;
    }

    /* JADX INFO: renamed from: EH */
    private static AdHttpProxy m69944EH() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return new Random().nextInt(5) != 0 ? new C15083b() : new C15082a();
    }
}
