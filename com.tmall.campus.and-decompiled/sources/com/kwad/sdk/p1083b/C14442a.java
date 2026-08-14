package com.kwad.sdk.p1083b;

import android.content.Context;
import com.kuaishou.weapon.p887p0.WeaponHI;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14442a {
    public static void init(Context context) {
        if (C14250a.f59541Oz.booleanValue()) {
            try {
                WeaponHI.init(context, new C14443b());
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }
}
