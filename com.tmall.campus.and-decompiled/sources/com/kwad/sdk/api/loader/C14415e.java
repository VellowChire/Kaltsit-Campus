package com.kwad.sdk.api.loader;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14415e {
    /* JADX INFO: renamed from: bm */
    public static Context m66459bm(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return context;
        }
        if (!applicationContext.getClassLoader().equals(context.getClassLoader())) {
            return new a(context);
        }
        return context.getApplicationContext();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.e$a */
    public static class a extends Application {
        private final Context aHW;

        public a(Context context) {
            this.aHW = context;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final ApplicationInfo getApplicationInfo() {
            return this.aHW.getApplicationInfo();
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final Context getApplicationContext() {
            return this.aHW;
        }
    }
}
