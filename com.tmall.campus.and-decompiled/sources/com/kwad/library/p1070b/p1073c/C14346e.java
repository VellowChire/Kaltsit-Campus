package com.kwad.library.p1070b.p1073c;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.kwad.sdk.utils.C15547ab;

/* JADX INFO: renamed from: com.kwad.library.b.c.e */
/* JADX INFO: loaded from: classes5.dex */
final class C14346e extends ContextThemeWrapper implements InterfaceC14345d {
    private String aDT;
    private final ContextThemeWrapper aEb;
    private Resources.Theme aEc;
    private int aEd;

    public C14346e(ContextThemeWrapper contextThemeWrapper, String str) {
        super(contextThemeWrapper, 0);
        this.aEb = contextThemeWrapper;
        this.aDT = str;
        try {
            Object objM70793a = C15547ab.m70793a((Object) contextThemeWrapper, "android.view.ContextThemeWrapper", "getThemeResId");
            if (objM70793a != null) {
                this.aEd = ((Integer) objM70793a).intValue();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.library.p1070b.p1073c.InterfaceC14345d
    public final Context getDelegatedContext() {
        return this.aEb;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aEb.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aEb.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return C14344c.m66119m(this.aEb.getApplicationContext(), this.aDT);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.aEb;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return C14344c.m66106a(this.aEb.getResources(), this.aDT);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        this.aEd = i;
        super.setTheme(i);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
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

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return C14344c.wrapSystemService(this.aEb.getSystemService(str), str, this);
    }
}
