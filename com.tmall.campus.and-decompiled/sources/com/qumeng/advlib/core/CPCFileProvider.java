package com.qumeng.advlib.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.core.content.FileProvider;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class CPCFileProvider extends FileProvider {

    /* JADX INFO: renamed from: c */
    private boolean f64909c;

    /* JADX INFO: renamed from: a */
    private final Handler f64907a = new Handler();

    /* JADX INFO: renamed from: b */
    private int f64908b = 0;

    /* JADX INFO: renamed from: d */
    private final Runnable f64910d = new RunnableC17420a();

    /* JADX INFO: renamed from: com.qumeng.advlib.core.CPCFileProvider$a */
    public class RunnableC17420a implements Runnable {
        public RunnableC17420a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CPCFileProvider.this.f64909c = true;
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.core.CPCFileProvider$b */
    public class C17421b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Application f64912a;

        public C17421b(Application application) {
            this.f64912a = application;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intent intent;
            Uri data;
            try {
                boolean z = CPCFileProvider.this.f64908b == 0 || CPCFileProvider.this.f64909c;
                CPCFileProvider.m76376c(CPCFileProvider.this);
                if (!z || (intent = activity.getIntent()) == null || (data = intent.getData()) == null) {
                    return;
                }
                Uri referrer = activity.getReferrer();
                String authority = referrer != null ? referrer.getAuthority() : null;
                String packageName = activity.getPackageName();
                if (TextUtils.equals(authority, packageName)) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(data);
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                if (authority == null) {
                    authority = "";
                }
                sb.append(authority);
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                sb.append(packageName);
                this.f64912a.getSharedPreferences("qk_app_fast", 0).edit().putString("sp_value0", sb.toString()).apply();
            } catch (Throwable unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (CPCFileProvider.this.f64908b > 0) {
                CPCFileProvider.m76377d(CPCFileProvider.this);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            CPCFileProvider.this.f64907a.removeCallbacks(CPCFileProvider.this.f64910d);
            CPCFileProvider.this.f64907a.postDelayed(CPCFileProvider.this.f64910d, 500L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            CPCFileProvider.this.f64909c = false;
            CPCFileProvider.this.f64907a.removeCallbacks(CPCFileProvider.this.f64910d);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m76376c(CPCFileProvider cPCFileProvider) {
        int i = cPCFileProvider.f64908b;
        cPCFileProvider.f64908b = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m76377d(CPCFileProvider cPCFileProvider) {
        int i = cPCFileProvider.f64908b;
        cPCFileProvider.f64908b = i - 1;
        return i;
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        m76372a();
        return super.onCreate();
    }

    @RequiresApi(api = 22)
    /* JADX INFO: renamed from: a */
    private void m76372a() {
        Context context = getContext();
        if (context != null && context.getSharedPreferences("qk_app_fast", 0).getBoolean("sp_value1", false)) {
            Application application = (Application) context.getApplicationContext();
            application.registerActivityLifecycleCallbacks(new C17421b(application));
        }
    }
}
