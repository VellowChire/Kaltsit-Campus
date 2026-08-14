package com.kwad.library.p1070b.p1073c;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* JADX INFO: renamed from: com.kwad.library.b.c.g */
/* JADX INFO: loaded from: classes5.dex */
final class C14348g extends ContextWrapper implements InterfaceC14345d {
    private String aDT;
    private Resources.Theme aEc;
    private int aEd;
    private final Context mContext;

    public C14348g(Context context, String str) {
        super(context);
        this.aEd = -1;
        this.mContext = context;
        this.aDT = str;
        this.aEd = C14344c.getThemeResId(context);
    }

    @Override // com.kwad.library.p1070b.p1073c.InterfaceC14345d
    public final Context getDelegatedContext() {
        return this.mContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.mContext.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.mContext.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return C14344c.m66119m(this.mContext.getApplicationContext(), this.aDT);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.mContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return C14344c.m66106a(this.mContext.getResources(), this.aDT);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        this.aEd = i;
        super.setTheme(i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme;
        try {
            theme = super.getTheme();
        } catch (Exception e) {
            e.printStackTrace();
            theme = null;
        }
        Resources.Theme theme2 = this.aEc;
        if (theme2 == null || theme2 == theme) {
            this.aEc = C14344c.m66105a(theme, theme2, this.aEd, this.aDT);
        }
        return this.aEc;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return C14344c.m66109a(super.getClassLoader(), this.aDT);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return C14344c.wrapSystemService(super.getSystemService(str), str, this);
    }
}
