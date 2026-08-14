package com.kwad.components.core.p976e.p977a;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.core.e.a.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13597h implements InterfaceC13593d {

    /* JADX INFO: renamed from: Qq */
    private static WeakReference<Window> f58627Qq;

    /* JADX INFO: renamed from: Bq */
    private final InterfaceC14963c<Activity> f58628Bq = new AbstractC14964d() { // from class: com.kwad.components.core.e.a.h.1
        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityDestroyed */
        public final void mo59445b(Activity activity) {
            super.mo59445b(activity);
            C14962b.m68046LW();
            C14962b.m68050b((InterfaceC14963c) this);
            if (activity.equals((Activity) C13597h.this.f58631Qp.get())) {
                C13597h.this.m63120gl();
            }
        }
    };

    /* JADX INFO: renamed from: Qn */
    private C13596g f58629Qn;

    /* JADX INFO: renamed from: Qo */
    private InterfaceC13591b f58630Qo;

    /* JADX INFO: renamed from: Qp */
    private WeakReference<Activity> f58631Qp;

    /* JADX INFO: renamed from: rM */
    private ViewGroup f58632rM;

    /* JADX INFO: renamed from: rN */
    private boolean f58633rN;

    /* JADX INFO: renamed from: a */
    public static void m63118a(Window window) {
        f58627Qq = new WeakReference<>(window);
    }

    /* JADX INFO: renamed from: pB */
    public static void m63121pB() {
        WeakReference<Window> weakReference = f58627Qq;
        if (weakReference != null) {
            weakReference.clear();
        }
        f58627Qq = null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m63122b(AdTemplate adTemplate, InterfaceC13591b interfaceC13591b) {
        Window window;
        try {
            this.f58630Qo = interfaceC13591b;
            C14962b.m68046LW();
            Activity currentActivity = C14962b.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                WeakReference<Window> weakReference = f58627Qq;
                if (weakReference != null) {
                    window = weakReference.get();
                } else {
                    window = currentActivity.getWindow();
                }
                View viewFindViewById = window.getDecorView().findViewById(R.id.content);
                if (!(viewFindViewById instanceof ViewGroup)) {
                    return false;
                }
                this.f58631Qp = new WeakReference<>(currentActivity);
                this.f58629Qn = new C13596g(C15668m.wrapContextIfNeed(currentActivity), adTemplate, this);
                C14962b.m68046LW();
                C14962b.m68049a(this.f58628Bq);
                this.f58632rM = (ViewGroup) viewFindViewById;
                this.f58632rM.addView(this.f58629Qn, new ViewGroup.LayoutParams(-1, -1));
                interfaceC13591b.mo63090ps();
                return true;
            }
            C14994c.m68247d("InstalledActivateViewHelper", "showInWindow fail activity:" + currentActivity);
            return false;
        } catch (Throwable th) {
            C14994c.m68247d("InstalledActivateViewHelper", "showInWindow fail error:" + th);
            C14994c.printStackTrace(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gl */
    public void m63120gl() {
        C13596g c13596g;
        if (this.f58633rN) {
            return;
        }
        this.f58633rN = true;
        this.f58630Qo.mo60132gk();
        ViewGroup viewGroup = this.f58632rM;
        if (viewGroup != null && (c13596g = this.f58629Qn) != null) {
            viewGroup.removeView(c13596g);
        }
        C14962b.m68046LW();
        C14962b.m68050b((InterfaceC14963c) this.f58628Bq);
    }

    @Override // com.kwad.components.core.p976e.p977a.InterfaceC13593d
    /* JADX INFO: renamed from: pt */
    public final void mo63091pt() {
        m63120gl();
    }
}
