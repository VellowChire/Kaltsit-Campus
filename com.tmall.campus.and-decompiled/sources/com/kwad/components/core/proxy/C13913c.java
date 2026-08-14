package com.kwad.components.core.proxy;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.kwad.components.core.proxy.launchdialog.C13926d;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13913c implements InterfaceC13908a {
    private final WeakReference<Activity> aiL;
    private C13926d aiM;
    private C13926d aiN;

    public C13913c(Activity activity) {
        this.aiL = new WeakReference<>(activity);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m64523d(Activity activity) {
        WeakReference<Activity> weakReference;
        if (activity == null || (weakReference = this.aiL) == null || weakReference.get() == null) {
            return false;
        }
        return this.aiL.get().equals(activity);
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13908a
    public final String getPageName() {
        WeakReference<Activity> weakReference = this.aiL;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.aiL.get().toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m64522a(Lifecycle.Event event) {
        this.aiM = this.aiN;
        this.aiN = new C13926d(event);
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13908a
    /* JADX INFO: renamed from: vA */
    public final C13926d mo64514vA() {
        return this.aiM;
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13908a
    /* JADX INFO: renamed from: vB */
    public final C13926d mo64515vB() {
        return this.aiN;
    }
}
