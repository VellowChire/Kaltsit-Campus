package com.kwad.library.p1070b.p1073c;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.view.ContextThemeWrapper;
import com.kwad.sdk.utils.C15547ab;

/* JADX INFO: renamed from: com.kwad.library.b.c.f */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"RestrictedApi"})
final class C14347f extends ContextThemeWrapper implements InterfaceC14345d {
    private String aDT;
    private Resources.Theme aEc;
    private int aEd;
    private final ContextThemeWrapper aEe;

    public C14347f(ContextThemeWrapper contextThemeWrapper, String str) {
        super(contextThemeWrapper, contextThemeWrapper.getThemeResId());
        this.aEe = contextThemeWrapper;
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
        return this.aEe;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aEe.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.aEe.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return C14344c.m66119m(this.aEe.getApplicationContext(), this.aDT);
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.aEe;
    }

    @Override // androidx.appcompat.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return C14344c.m66106a(this.aEe.getResources(), this.aDT);
    }

    @Override // androidx.appcompat.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        this.aEd = i;
        super.setTheme(i);
    }

    @Override // androidx.appcompat.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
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

    @Override // androidx.appcompat.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return C14344c.wrapSystemService(this.aEe.getSystemService(str), str, this);
    }
}
