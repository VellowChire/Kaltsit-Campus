package com.kuaishou.weapon.p887p0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cy */
/* JADX INFO: loaded from: classes5.dex */
public class C12975cy {

    /* JADX INFO: renamed from: b */
    private static volatile C12975cy f54458b;

    /* JADX INFO: renamed from: a */
    private Context f54459a;

    /* JADX INFO: renamed from: c */
    private Application.ActivityLifecycleCallbacks f54460c;

    /* JADX INFO: renamed from: d */
    private boolean f54461d;

    private C12975cy(Context context) {
        this.f54459a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12975cy m58469a(Context context) {
        if (f54458b == null) {
            synchronized (C12975cy.class) {
                try {
                    if (f54458b == null) {
                        f54458b = new C12975cy(context);
                    }
                } finally {
                }
            }
        }
        return f54458b;
    }

    /* JADX INFO: renamed from: a */
    public void m58475a() {
        try {
            C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C12996h c12996hM58591a = C12996h.m58591a(C12975cy.this.f54459a, "re_po_rt");
                        boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
                        boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
                        if ((zM58613e || zM58613e2) && !C12975cy.this.f54461d) {
                            C12975cy.this.f54461d = true;
                            C12975cy.this.m58471b();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m58471b() {
        try {
            Context context = this.f54459a;
            if (context == null) {
                return;
            }
            C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
            if (c12996hM58591a.m58601b(C12981dd.f54608w, 0) == 0) {
                return;
            }
            final int[] iArr = {0};
            final int[] iArr2 = {c12996hM58591a.m58601b(C12981dd.f54596k, 1)};
            if (this.f54459a instanceof Application) {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.kuaishou.weapon.p0.cy.2
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        try {
                            int[] iArr3 = iArr;
                            iArr3[0] = iArr3[0] + 1;
                            C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    if (iArr[0] < 20 && iArr2[0] <= 0) {
                                        ((Application) C12975cy.this.f54459a).unregisterActivityLifecycleCallbacks(C12975cy.this.f54460c);
                                        return;
                                    }
                                    iArr2[0] = r1[0] - 1;
                                    C12972cv.m58460a(C12975cy.this.f54459a).m58461a(106);
                                    C12979db.m58487a(C12975cy.this.f54459a).m58488a(106);
                                    C12976cz.m58477a(C12975cy.this.f54459a).m58478a(106, 0);
                                    C12974cx.m58466a(C12975cy.this.f54459a).m58467a(106);
                                    C12980dc.m58490a(C12975cy.this.f54459a).m58491a(106);
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }
                };
                this.f54460c = activityLifecycleCallbacks;
                ((Application) this.f54459a).registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        } catch (Throwable unused) {
        }
    }
}
