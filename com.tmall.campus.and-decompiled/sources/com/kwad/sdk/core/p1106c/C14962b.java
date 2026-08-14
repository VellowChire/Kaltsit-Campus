package com.kwad.sdk.core.p1106c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.core.KSLifecycleListener;
import com.kwad.sdk.api.core.KSLifecycleObserver;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15600bz;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.core.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14962b implements InterfaceC14963c<Activity> {
    private static volatile C14962b aSJ;
    private static final List<InterfaceC14963c> mListeners = new CopyOnWriteArrayList();

    @Nullable
    private Application mApplication;
    private final AtomicBoolean mHasInit = new AtomicBoolean(false);

    private C14962b() {
    }

    /* JADX INFO: renamed from: LW */
    public static C14962b m68046LW() {
        if (aSJ == null) {
            synchronized (C14962b.class) {
                try {
                    if (aSJ == null) {
                        aSJ = new C14962b();
                    }
                } finally {
                }
            }
        }
        return aSJ;
    }

    public final void init(Context context) {
        if (this.mHasInit.get() || context == null) {
            return;
        }
        this.mHasInit.set(true);
        try {
            if (C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "3.3.26")) {
                this.mApplication = KSLifecycleObserver.getInstance().getApplication();
                KSLifecycleObserver.getInstance().registerLifecycleListener(new KSLifecycleListener() { // from class: com.kwad.sdk.core.c.b.1
                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.1
                            /* JADX INFO: Access modifiers changed from: private */
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                            public void accept(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.mo63425a(activity, bundle);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityResumed(final Activity activity) {
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.2
                            /* JADX INFO: Access modifiers changed from: private */
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                            public void accept(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.mo60123d(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityPaused(final Activity activity) {
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.3
                            /* JADX INFO: Access modifiers changed from: private */
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                            public void accept(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.mo60122c(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityStopped(final Activity activity) {
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.4
                            /* JADX INFO: Access modifiers changed from: private */
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                            public void accept(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.mo63426f(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityDestroyed(final Activity activity) {
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.5
                            /* JADX INFO: Access modifiers changed from: private */
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                            public void accept(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.mo59445b(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onBackToForeground() {
                        C14994c.m68243W("LifecycleHolder", "onBackToForeground");
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.6
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            public final /* synthetic */ void accept(InterfaceC14963c interfaceC14963c) {
                                m68057c(interfaceC14963c);
                            }

                            /* JADX INFO: renamed from: c */
                            private static void m68057c(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.onBackToForeground();
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onBackToBackground() {
                        C14994c.m68243W("LifecycleHolder", "onBackToBackground");
                        C14962b c14962b = C14962b.this;
                        C14962b.m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.1.7
                            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                            public final /* synthetic */ void accept(InterfaceC14963c interfaceC14963c) {
                                m68058c(interfaceC14963c);
                            }

                            /* JADX INFO: renamed from: c */
                            private static void m68058c(InterfaceC14963c interfaceC14963c) {
                                interfaceC14963c.onBackToBackground();
                            }
                        });
                    }
                });
            } else {
                C14994c.m68243W("LifecycleHolder", "init KSLifecycleObserver not support");
            }
        } catch (Throwable unused) {
        }
        Application applicationM71585Yb = C15668m.m71585Yb();
        if (applicationM71585Yb != null) {
            this.mApplication = applicationM71585Yb;
            C14961a.m68041LU().init(this.mApplication);
            C14961a.m68041LU().m68045a(this);
        }
    }

    @Nullable
    public final Application getApplication() {
        return this.mApplication;
    }

    public static boolean isEnable() {
        return m68047LX() || C14961a.m68041LU().isEnable();
    }

    public static boolean isAppOnForeground() {
        if (m68047LX()) {
            return KSLifecycleObserver.getInstance().isAppOnForeground();
        }
        if (C14961a.m68041LU().isEnable()) {
            return C14961a.m68041LU().isAppOnForeground();
        }
        return false;
    }

    /* JADX INFO: renamed from: LX */
    public static boolean m68047LX() {
        try {
            if (C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "3.3.26")) {
                return KSLifecycleObserver.getInstance().isEnable();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Nullable
    public static Activity getCurrentActivity() {
        if (m68047LX()) {
            return KSLifecycleObserver.getInstance().getCurrentActivity();
        }
        if (C14961a.m68041LU().isEnable()) {
            return C14961a.m68041LU().getCurrentActivity();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m68049a(InterfaceC14963c interfaceC14963c) {
        mListeners.add(interfaceC14963c);
    }

    /* JADX INFO: renamed from: b */
    public static void m68050b(InterfaceC14963c interfaceC14963c) {
        mListeners.remove(interfaceC14963c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    /* JADX INFO: renamed from: onActivityCreated, reason: merged with bridge method [inline-methods] */
    public void mo63425a(final Activity activity, final Bundle bundle) {
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.mo63425a(activity, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    /* JADX INFO: renamed from: onActivityResumed, reason: merged with bridge method [inline-methods] */
    public void mo60123d(final Activity activity) {
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.mo60123d(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    /* JADX INFO: renamed from: onActivityPaused, reason: merged with bridge method [inline-methods] */
    public void mo60122c(final Activity activity) {
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.4
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.mo60122c(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    /* JADX INFO: renamed from: onActivityStopped, reason: merged with bridge method [inline-methods] */
    public void mo63426f(final Activity activity) {
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.mo63426f(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    /* JADX INFO: renamed from: onActivityDestroyed, reason: merged with bridge method [inline-methods] */
    public void mo59445b(final Activity activity) {
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.6
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.mo59445b(activity);
            }
        });
    }

    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    public final void onBackToForeground() {
        C14994c.m68243W("LifecycleHolder", "onBackToForeground old");
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.7
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC14963c interfaceC14963c) {
                m68064c(interfaceC14963c);
            }

            /* JADX INFO: renamed from: c */
            private static void m68064c(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.onBackToForeground();
            }
        });
    }

    @Override // com.kwad.sdk.core.p1106c.InterfaceC14963c
    public final void onBackToBackground() {
        C14994c.m68243W("LifecycleHolder", "onBackToBackground old");
        m68051d(new InterfaceC15341a<InterfaceC14963c>() { // from class: com.kwad.sdk.core.c.b.8
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC14963c interfaceC14963c) {
                m68065c(interfaceC14963c);
            }

            /* JADX INFO: renamed from: c */
            private static void m68065c(InterfaceC14963c interfaceC14963c) {
                interfaceC14963c.onBackToBackground();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static <T> void m68051d(InterfaceC15341a<InterfaceC14963c> interfaceC15341a) {
        for (InterfaceC14963c interfaceC14963c : mListeners) {
            if (interfaceC14963c != null) {
                interfaceC15341a.accept(interfaceC14963c);
            }
        }
    }
}
