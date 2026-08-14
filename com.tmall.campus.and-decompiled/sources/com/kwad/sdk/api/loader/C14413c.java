package com.kwad.sdk.api.loader;

import android.app.Application;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14413c {
    /* JADX INFO: renamed from: HD */
    public static Application m66452HD() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
