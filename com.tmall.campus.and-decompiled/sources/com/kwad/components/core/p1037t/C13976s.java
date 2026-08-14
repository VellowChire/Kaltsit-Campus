package com.kwad.components.core.p1037t;

import android.content.Intent;
import android.os.Bundle;
import com.kwad.sdk.api.loader.Loader;

/* JADX INFO: renamed from: com.kwad.components.core.t.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C13976s {
    /* JADX INFO: renamed from: c */
    public static void m64737c(Intent intent) {
        if (intent == null) {
            return;
        }
        ClassLoader externalClassLoader = Loader.get().getExternalClassLoader();
        Bundle extras = intent.getExtras();
        if (externalClassLoader == null || extras == null) {
            return;
        }
        extras.setClassLoader(externalClassLoader);
    }
}
