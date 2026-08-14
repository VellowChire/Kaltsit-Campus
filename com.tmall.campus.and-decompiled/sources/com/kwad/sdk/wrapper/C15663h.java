package com.kwad.sdk.wrapper;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15663h extends ContextThemeWrapper {
    private final Context aDU;
    private final C15661f btZ;
    private ApplicationC15662g bua;
    private LayoutInflater mInflater;

    public C15663h(Context context, C15661f c15661f) {
        super(context, C15668m.getThemeResId(context));
        this.aDU = context;
        this.btZ = c15661f;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return super.getBaseContext();
    }

    @Override // android.view.ContextThemeWrapper
    public final void applyOverrideConfiguration(Configuration configuration) {
        super.applyOverrideConfiguration(configuration);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return this.btZ.getResources().getAssets();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.btZ.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createConfigurationContext(Configuration configuration) {
        return C15668m.wrapContextIfNeed(super.createConfigurationContext(configuration));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        ApplicationC15662g applicationC15662g = this.bua;
        if (applicationC15662g != null) {
            return applicationC15662g;
        }
        Context context = this.aDU;
        if (context instanceof ApplicationC15662g) {
            ApplicationC15662g applicationC15662g2 = (ApplicationC15662g) context;
            this.bua = applicationC15662g2;
            return applicationC15662g2;
        }
        if (context instanceof Application) {
            ApplicationC15662g applicationC15662g3 = (ApplicationC15662g) C15668m.wrapContextIfNeed(context);
            this.bua = applicationC15662g3;
            return applicationC15662g3;
        }
        return C15668m.wrapContextIfNeed(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ApplicationInfo getApplicationInfo() {
        return super.getApplicationInfo();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aDU.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aDU.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return this.btZ.getClassLoader();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.mInflater == null) {
                this.mInflater = C15668m.m71589a(this.aDU, this);
            }
            return this.mInflater;
        }
        return this.aDU.getSystemService(str);
    }
}
