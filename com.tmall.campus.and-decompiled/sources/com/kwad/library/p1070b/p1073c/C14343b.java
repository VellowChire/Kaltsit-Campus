package com.kwad.library.p1070b.p1073c;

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

/* JADX INFO: renamed from: com.kwad.library.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14343b extends ContextThemeWrapper {
    private String aDT;
    private final Context aDU;
    private ApplicationC14342a aDV;
    private LayoutInflater mInflater;

    public C14343b(Context context, String str) {
        super(context, C14344c.getThemeResId(context));
        this.aDU = context;
        this.aDT = str;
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
        return getResources().getAssets();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return C14344c.m66106a(this.aDU.getResources(), this.aDT);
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
        return C14344c.m66119m(super.createConfigurationContext(configuration), this.aDT);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        ApplicationC14342a applicationC14342a = this.aDV;
        if (applicationC14342a != null) {
            return applicationC14342a;
        }
        Context context = this.aDU;
        if (context instanceof ApplicationC14342a) {
            ApplicationC14342a applicationC14342a2 = (ApplicationC14342a) context;
            this.aDV = applicationC14342a2;
            return applicationC14342a2;
        }
        if (context instanceof Application) {
            Application applicationM66117c = C14344c.m66117c((Application) context, this.aDT);
            if (!(applicationM66117c instanceof ApplicationC14342a)) {
                return applicationM66117c;
            }
            ApplicationC14342a applicationC14342a3 = (ApplicationC14342a) applicationM66117c;
            this.aDV = applicationC14342a3;
            return applicationC14342a3;
        }
        return C14344c.m66119m(context, this.aDT);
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
        return C14344c.m66109a(super.getClassLoader(), this.aDT);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.mInflater == null) {
                this.mInflater = C14344c.m66107a(this.aDU, this);
            }
            return this.mInflater;
        }
        return this.aDU.getSystemService(str);
    }
}
