package com.kwad.sdk.p1148f.p1149a;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1148f.p1149a.p1150a.C15339a;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15554ai;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.f.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15338a {
    private static volatile C15338a bgv;
    private Activity mActivity;
    private int bgw = 3;
    private int bgx = 3;
    private int bgy = 3;
    private int bgz = 3;
    private AtomicBoolean bgA = new AtomicBoolean(false);
    private boolean bgB = false;
    private AtomicBoolean bgC = new AtomicBoolean(false);
    private AtomicBoolean mHasInit = new AtomicBoolean(false);

    /* JADX INFO: renamed from: eY */
    private static boolean m69929eY(int i) {
        return (i & 1) != 0;
    }

    /* JADX INFO: renamed from: eZ */
    private static boolean m69930eZ(int i) {
        return (i & 2) != 0;
    }

    /* JADX INFO: renamed from: fa */
    private static boolean m69931fa(int i) {
        return i == 1;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m69927b(C15338a c15338a, Activity activity) {
        return m69933p(activity);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m69928c(C15338a c15338a, Activity activity) {
        return m69932o(activity);
    }

    /* JADX INFO: renamed from: Ra */
    public static C15338a m69920Ra() {
        if (bgv == null) {
            synchronized (C15338a.class) {
                try {
                    if (bgv == null) {
                        bgv = new C15338a();
                    }
                } finally {
                }
            }
        }
        return bgv;
    }

    public final void init(int i) {
        if (this.mHasInit.get() || i == 0) {
            return;
        }
        m69921Rb();
        if (m69929eY(i)) {
            this.bgB = true;
        }
        if (m69930eZ(i)) {
            this.bgA.set(true);
        }
        this.mHasInit.set(true);
    }

    /* JADX INFO: renamed from: Rb */
    private void m69921Rb() {
        this.bgw = Build.VERSION.SDK_INT;
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.f.a.a.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityCreated */
            public final void mo63425a(Activity activity, Bundle bundle) {
                super.mo63425a(activity, bundle);
                try {
                    C15338a.this.mActivity = activity;
                    if (C15338a.this.bgC.get()) {
                        return;
                    }
                    C15338a c15338a = C15338a.this;
                    c15338a.bgy = C15338a.m69927b(c15338a, activity);
                    C15338a c15338a2 = C15338a.this;
                    c15338a2.bgx = C15338a.m69928c(c15338a2, activity);
                    C15338a.this.m69934Rc();
                } catch (Throwable th) {
                    C14994c.m68250e("HdrHelper", "collectHdrAbility error", th);
                }
            }

            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(Activity activity) {
                C15338a.this.mActivity = null;
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
                super.mo59445b(activity);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private static int m69932o(Activity activity) {
        try {
            int colorMode = activity.getWindow().getColorMode();
            activity.getWindow().setColorMode(2);
            int colorMode2 = activity.getWindow().getColorMode();
            activity.getWindow().setColorMode(colorMode);
            return colorMode2 == 2 ? 1 : 2;
        } catch (Throwable th) {
            C14994c.m68250e("HdrHelper", "getColorModeSupport error", th);
            return 3;
        }
    }

    /* JADX INFO: renamed from: p */
    private static int m69933p(Activity activity) {
        try {
            if (Build.VERSION.SDK_INT < 34) {
                return 3;
            }
            Display display = activity.getDisplay();
            if (display != null) {
                return ((Boolean) C15547ab.m70807f(display, "isHdrSdrRatioAvailable", new Object[0])).booleanValue() ? 1 : 2;
            }
            return 2;
        } catch (Throwable th) {
            C14994c.m68250e("HdrHelper", "getScreenHdrAvailable error", th);
            return 3;
        }
    }

    /* JADX INFO: renamed from: Rc */
    public final void m69934Rc() {
        if (!this.bgB || m69922Rd()) {
            return;
        }
        report();
        C15554ai.m70956l("ksadsdk_pref", "hdr_has_reported", true);
        this.bgC.set(true);
    }

    /* JADX INFO: renamed from: Rd */
    private boolean m69922Rd() {
        if (this.bgC.get()) {
            return true;
        }
        this.bgC.set(C15554ai.m70958m("ksadsdk_pref", "hdr_has_reported", false));
        return this.bgC.get();
    }

    private void report() {
        this.bgz = m69919F(this.bgx, this.bgy);
        this.bgw = Build.VERSION.SDK_INT;
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(1.0d).m66886Q("ad_sdk_hdr", "stats_ranger").m66885A(new C15339a(this.bgw, this.bgx, this.bgy, this.bgz)).m66888a(C15673a.buA));
    }

    /* JADX INFO: renamed from: F */
    private static int m69919F(int i, int i2) {
        return (Build.VERSION.SDK_INT >= 34 && m69931fa(i) && m69931fa(i2)) ? 1 : 2;
    }
}
