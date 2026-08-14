package com.kwad.components.core.proxy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13912b implements Application.ActivityLifecycleCallbacks {
    private InterfaceC13921k aiJ;
    private Set<C13913c> aiK = new HashSet();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    public C13912b(InterfaceC13921k interfaceC13921k) {
        this.aiJ = interfaceC13921k;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        this.aiK.add(new C13913c(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            c13913cM64521c.m64522a(Lifecycle.Event.ON_CREATE);
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64526a(c13913cM64521c);
            }
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityCreated : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            c13913cM64521c.m64522a(Lifecycle.Event.ON_START);
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64527b(c13913cM64521c);
            }
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityStarted : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            c13913cM64521c.m64522a(Lifecycle.Event.ON_RESUME);
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64528c(c13913cM64521c);
            }
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityResumed : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            c13913cM64521c.m64522a(Lifecycle.Event.ON_PAUSE);
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64529d(c13913cM64521c);
            }
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityPaused : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            c13913cM64521c.m64522a(Lifecycle.Event.ON_STOP);
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64530e(c13913cM64521c);
            }
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityStopped : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
        C13913c c13913cM64521c = m64521c(activity);
        if (c13913cM64521c != null) {
            InterfaceC13921k interfaceC13921k = this.aiJ;
            if (interfaceC13921k != null) {
                interfaceC13921k.mo64531f(c13913cM64521c);
            }
            this.aiK.remove(c13913cM64521c);
        }
        C14994c.m68247d("ActivityLifecycleAdapter", "onActivityDestroyed : " + activity);
    }

    /* JADX INFO: renamed from: c */
    private C13913c m64521c(Activity activity) {
        for (C13913c c13913c : this.aiK) {
            if (c13913c.m64523d(activity)) {
                return c13913c;
            }
        }
        return null;
    }
}
