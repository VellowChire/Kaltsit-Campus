package com.kwad.sdk.wrapper;

import android.app.Application;
import android.content.Context;
import com.kwad.sdk.api.core.ResContext;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.k */
/* JADX INFO: loaded from: classes5.dex */
final class C15666k {
    public static Context wrapContextIfNeed(Context context) {
        return Wrapper.wrapContextIfNeed(context);
    }

    public static Context unwrapContextIfNeed(Context context) {
        if (m71574be(context)) {
            context = m71573bd(context);
        }
        if (!m71574be(context)) {
            return context;
        }
        RuntimeException runtimeException = null;
        for (int i = 0; i < 10; i++) {
            if (runtimeException == null) {
                RuntimeException runtimeException2 = new RuntimeException("expect normalContext --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx());
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(runtimeException2);
                runtimeException = runtimeException2;
            }
            context = m71573bd(context);
            if (!m71574be(context)) {
                return context;
            }
        }
        return context;
    }

    /* JADX INFO: renamed from: eM */
    public static Context m71575eM(Context context) {
        Context applicationContext = unwrapContextIfNeed(context).getApplicationContext();
        if (applicationContext instanceof Application) {
            return applicationContext;
        }
        for (int i = 0; i < 10; i++) {
            applicationContext = applicationContext.getApplicationContext();
            if (applicationContext instanceof Application) {
                return applicationContext;
            }
            if (m71574be(applicationContext)) {
                applicationContext = m71573bd(applicationContext);
            }
        }
        return applicationContext;
    }

    /* JADX INFO: renamed from: be */
    public static boolean m71574be(Context context) {
        return context instanceof ResContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: bd */
    public static Context m71573bd(Context context) {
        return ((ResContext) context).getDelegatedContext();
    }

    public static void onDestroy(Context context) {
        Wrapper.onDestroy(context);
    }
}
