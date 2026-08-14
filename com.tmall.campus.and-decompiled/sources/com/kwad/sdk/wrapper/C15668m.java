package com.kwad.sdk.wrapper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15547ab;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C15668m {
    private static Application buj;

    /* JADX INFO: renamed from: E */
    public static void m71583E(Context context, boolean z) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putBoolean("useContextClassLoader", z).apply();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    public static int getThemeResId(Context context) {
        if (context instanceof ContextThemeWrapper) {
            Object objM70793a = C15547ab.m70793a((Object) context, "android.view.ContextThemeWrapper", "getThemeResId");
            if (objM70793a != null) {
                return ((Integer) objM70793a).intValue();
            }
            return 0;
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            return ((androidx.appcompat.view.ContextThemeWrapper) context).getThemeResId();
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ya */
    private static boolean m71584Ya() {
        if (C15661f.m71548XT().m71551Wn()) {
            return true;
        }
        ServiceProvider.reportSdkCaughtException(new RuntimeException("please init KSPlugin"));
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static View m71590a(Context context, @LayoutRes int i, @Nullable ViewGroup viewGroup, boolean z) {
        LayoutInflater layoutInflaterM71601eU;
        try {
            layoutInflaterM71601eU = m71601eU(context);
            try {
                return layoutInflaterM71601eU.inflate(i, viewGroup, z);
            } catch (RuntimeException e) {
                e = e;
                throw WrapperException.createFromInflater(layoutInflaterM71601eU, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            layoutInflaterM71601eU = null;
        }
    }

    public static View inflate(Context context, @LayoutRes int i, @Nullable ViewGroup viewGroup) {
        LayoutInflater layoutInflaterM71601eU;
        try {
            layoutInflaterM71601eU = m71601eU(context);
            try {
                return m71601eU(context).inflate(i, viewGroup);
            } catch (RuntimeException e) {
                e = e;
                throw WrapperException.createFromInflater(layoutInflaterM71601eU, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            layoutInflaterM71601eU = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m71594d(Application application) {
        if (buj == null) {
            buj = application;
        }
    }

    /* JADX INFO: renamed from: Yb */
    public static Application m71585Yb() {
        m71584Ya();
        Application applicationM71586Yc = m71586Yc();
        if (C15665j.m71556XY()) {
            buj = (Application) C15665j.wrapContextIfNeed(applicationM71586Yc);
        }
        return buj;
    }

    /* JADX INFO: renamed from: Yc */
    private static Application m71586Yc() {
        Context applicationContext;
        Application application = buj;
        if (application != null) {
            return application;
        }
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (contextM70651Ud instanceof Application) {
            Application application2 = (Application) contextM70651Ud;
            buj = application2;
            return application2;
        }
        Context applicationContext2 = contextM70651Ud.getApplicationContext();
        if (applicationContext2 instanceof Application) {
            Application application3 = (Application) applicationContext2;
            buj = application3;
            return application3;
        }
        if (m71593be(applicationContext2)) {
            applicationContext = C15665j.m71561eM(applicationContext2);
        } else if (C15666k.m71574be(applicationContext2)) {
            applicationContext = C15666k.m71575eM(applicationContext2);
        } else {
            applicationContext = contextM70651Ud.getApplicationContext();
        }
        if (applicationContext instanceof Application) {
            buj = (Application) applicationContext;
        } else {
            Application application4 = C14962b.m68046LW().getApplication();
            if (application4 != null) {
                buj = application4;
            } else if (applicationContext instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) applicationContext).getBaseContext();
                if (baseContext != null) {
                    baseContext = baseContext.getApplicationContext();
                }
                if (baseContext instanceof Application) {
                    buj = (Application) baseContext;
                }
            }
        }
        if (buj == null) {
            buj = m71587Yd();
        }
        Application applicationM71598eR = m71598eR(buj);
        buj = applicationM71598eR;
        return applicationM71598eR;
    }

    /* JADX INFO: renamed from: Yd */
    private static Application m71587Yd() {
        Application application = (Application) C15547ab.m70795a("android.app.ActivityThread", "currentApplication", new Object[0]);
        return application != null ? application : (Application) C15547ab.m70795a("android.app.AppGlobals", "getInitialApplication", new Object[0]);
    }

    @Nullable
    public static Activity getActivityFromContext(@Nullable Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        Context contextM71596eP = m71596eP(context);
        if (contextM71596eP instanceof Activity) {
            return (Activity) contextM71596eP;
        }
        C14962b.m68046LW();
        return C14962b.getCurrentActivity();
    }

    @NonNull
    public static Context wrapContextIfNeed(Context context) {
        Context contextWrapContextIfNeed;
        if (!m71584Ya() || !m71588Ye()) {
            return context;
        }
        if (C15665j.m71556XY()) {
            contextWrapContextIfNeed = C15665j.wrapContextIfNeed(context);
        } else {
            contextWrapContextIfNeed = C15666k.wrapContextIfNeed(context);
        }
        return m71595eO(contextWrapContextIfNeed);
    }

    /* JADX INFO: renamed from: Ye */
    public static boolean m71588Ye() {
        return ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu() || C15661f.m71548XT().m71552XU();
    }

    @NonNull
    /* JADX INFO: renamed from: eO */
    private static Context m71595eO(Context context) {
        if (C15665j.m71556XY() && !m71593be(context)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect KSContext in external --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx()));
        } else if (!C15665j.m71556XY() && !C15666k.m71574be(context)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect ResContext in external --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx()));
        }
        return context;
    }

    @NonNull
    /* JADX INFO: renamed from: eP */
    public static Context m71596eP(Context context) {
        Context contextUnwrapContextIfNeed;
        if (!m71584Ya() || !m71588Ye() || m71599eS(context)) {
            return context;
        }
        if (m71593be(context)) {
            contextUnwrapContextIfNeed = C15665j.m71560eL(context);
        } else {
            contextUnwrapContextIfNeed = C15666k.unwrapContextIfNeed(context);
        }
        return m71597eQ(contextUnwrapContextIfNeed);
    }

    /* JADX INFO: renamed from: eQ */
    private static Context m71597eQ(Context context) {
        if (C15666k.m71574be(context) || (context instanceof InterfaceC15657b)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect normalContext --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx()));
        }
        return context;
    }

    /* JADX INFO: renamed from: eR */
    private static Application m71598eR(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        ServiceProvider.reportSdkCaughtException(new RuntimeException("expect normalContext --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx() + "--isExternal:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu() + "--isInnerDex:" + C15661f.m71548XT().m71552XU()));
        return null;
    }

    /* JADX INFO: renamed from: eS */
    public static boolean m71599eS(Context context) {
        return (m71593be(context) || C15666k.m71574be(context)) ? false : true;
    }

    /* JADX INFO: renamed from: be */
    private static boolean m71593be(Context context) {
        return context instanceof InterfaceC15657b;
    }

    /* JADX INFO: renamed from: eT */
    public static Context m71600eT(Context context) {
        try {
            if (C15666k.m71574be(context)) {
                context = C15666k.m71573bd(context);
            }
            if (context instanceof InterfaceC15657b) {
                context = ((InterfaceC15657b) context).getDelegatedContext();
            }
            if (m71599eS(context)) {
                return context;
            }
            for (int i = 0; i < 5; i++) {
                if (C15666k.m71574be(context)) {
                    context = C15666k.m71573bd(context);
                }
                if (context instanceof InterfaceC15657b) {
                    context = ((InterfaceC15657b) context).getDelegatedContext();
                }
                if (m71599eS(context)) {
                    return context;
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return context;
    }

    /* JADX INFO: renamed from: eU */
    public static LayoutInflater m71601eU(Context context) {
        Context contextWrapContextIfNeed = wrapContextIfNeed(context);
        if (C15666k.m71574be(contextWrapContextIfNeed)) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextWrapContextIfNeed);
            m71591a(layoutInflaterFrom);
            return layoutInflaterFrom;
        }
        return LayoutInflater.from(contextWrapContextIfNeed);
    }

    /* JADX INFO: renamed from: a */
    public static LayoutInflater m71589a(Context context, Context context2) {
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(m71592bc(context)).cloneInContext(context2);
        m71591a(layoutInflaterCloneInContext);
        return layoutInflaterCloneInContext;
    }

    /* JADX INFO: renamed from: bc */
    private static Context m71592bc(Context context) {
        return context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    /* JADX INFO: renamed from: a */
    private static void m71591a(LayoutInflater layoutInflater) {
        C15547ab.m70798a(layoutInflater, "mFactory", (Object) null);
        C15547ab.m70798a(layoutInflater, "mFactory2", (Object) null);
    }

    /* JADX INFO: renamed from: u */
    public static void m71602u(Activity activity) {
        C15666k.onDestroy(activity);
    }
}
