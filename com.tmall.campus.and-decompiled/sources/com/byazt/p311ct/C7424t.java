package com.byazt.p311ct;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ct.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 447, 15})
public final class C7424t {

    /* JADX INFO: renamed from: a */
    public C7421a f31265a;

    /* JADX INFO: renamed from: dt */
    public C7425vf f31266dt;

    /* JADX INFO: renamed from: g */
    public boolean f31268g;

    /* JADX INFO: renamed from: i */
    public View f31270i;

    /* JADX INFO: renamed from: lg */
    public Application f31273lg;

    /* JADX INFO: renamed from: mj */
    public boolean f31274mj;

    /* JADX INFO: renamed from: t */
    public C7423i f31276t;

    /* JADX INFO: renamed from: vf */
    public final Context f31277vf;

    /* JADX INFO: renamed from: w */
    public boolean f31278w;

    /* JADX INFO: renamed from: y */
    public boolean f31279y = true;

    /* JADX INFO: renamed from: fo */
    public final Rect f31267fo = new Rect();

    /* JADX INFO: renamed from: z */
    public final View.OnLayoutChangeListener f31280z = new View.OnLayoutChangeListener() { // from class: com.byazt.ct.t.1
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (C7424t.this.f31266dt != null) {
                C7424t.this.f31266dt.setBounds(0, 0, i3 - i, i4 - i2);
            }
            C7424t.this.m31307y();
        }
    };

    /* JADX INFO: renamed from: l */
    public final ViewTreeObserver.OnScrollChangedListener f31272l = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.ct.t.2
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            C7424t.this.m31307y();
        }
    };

    /* JADX INFO: renamed from: ju */
    public final ViewTreeObserver.OnWindowFocusChangeListener f31271ju = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.byazt.ct.t.3
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z) {
            C7424t.this.m31307y();
        }
    };

    /* JADX INFO: renamed from: h */
    public final View.OnAttachStateChangeListener f31269h = new View.OnAttachStateChangeListener() { // from class: com.byazt.ct.t.4
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C7424t.this.m31294i();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C7424t.this.m31306w();
        }
    };

    /* JADX INFO: renamed from: qa */
    public final Application.ActivityLifecycleCallbacks f31275qa = new vf() { // from class: com.byazt.ct.t.5
        @Override // com.byazt.p311ct.C7424t.vf, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity == C7424t.this.m31300qa()) {
                C7424t.this.f31279y = true;
                C7424t.this.m31307y();
            }
        }

        @Override // com.byazt.p311ct.C7424t.vf, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity == C7424t.this.m31300qa()) {
                C7424t.this.f31279y = false;
                C7424t.this.m31307y();
            }
        }
    };

    /* JADX INFO: renamed from: com.byazt.ct.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 447, 77})
    public static abstract class vf implements Application.ActivityLifecycleCallbacks {
        private vf() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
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
    }

    /* JADX INFO: renamed from: lg */
    private static boolean m31298lg() {
        return true;
    }

    public C7424t(Context context) {
        this.f31277vf = context != null ? context.getApplicationContext() : null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31313vf(String str) {
        C7421a c7421aM31243vf = C7421a.m31243vf(this.f31277vf, str);
        if (c7421aM31243vf == null || !c7421aM31243vf.m31247t()) {
            if (this.f31265a != null) {
                m31296ju();
                m31292h();
                this.f31265a = null;
                return;
            }
            return;
        }
        if (this.f31265a == c7421aM31243vf) {
            return;
        }
        m31296ju();
        m31292h();
        this.f31265a = c7421aM31243vf;
        if (!this.f31278w || this.f31270i == null) {
            return;
        }
        m31297l();
        boolean z = this.f31274mj;
        this.f31274mj = false;
        m31304vf(z || m31299mj());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31314vf() {
        return this.f31265a != null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31312vf(View view) {
        if (this.f31270i == view) {
            return;
        }
        m31309a();
        this.f31270i = view;
        if (view == null || this.f31265a == null || !m31298lg()) {
            return;
        }
        m31290fo();
        if (this.f31270i.getWindowToken() != null) {
            m31294i();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31309a() {
        m31306w();
        this.f31270i = null;
        m31292h();
    }

    /* JADX INFO: renamed from: t */
    public void m31311t() {
        m31294i();
    }

    /* JADX INFO: renamed from: dt */
    public void m31310dt() {
        m31306w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m31294i() {
        if (this.f31278w || this.f31270i == null || this.f31265a == null || !m31298lg()) {
            return;
        }
        m31290fo();
        this.f31278w = true;
        m31297l();
        ViewTreeObserver viewTreeObserver = this.f31270i.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnScrollChangedListener(this.f31272l);
            ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = this.f31271ju;
            if (onWindowFocusChangeListener != null) {
                viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
            }
        }
        m31288cz();
        m31307y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m31306w() {
        View view = this.f31270i;
        if (view == null) {
            this.f31278w = false;
            this.f31274mj = false;
            m31295jq();
            this.f31268g = false;
            return;
        }
        if (this.f31278w) {
            this.f31278w = false;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.f31272l);
                ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = this.f31271ju;
                if (onWindowFocusChangeListener != null) {
                    viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                }
            }
            m31304vf(false);
            m31296ju();
        }
        m31308z();
        m31295jq();
    }

    /* JADX INFO: renamed from: mj */
    private boolean m31299mj() {
        View view;
        return this.f31278w && (view = this.f31270i) != null && this.f31279y && view.getVisibility() == 0 && this.f31270i.getWindowVisibility() == 0 && this.f31270i.getWidth() > 0 && this.f31270i.getHeight() > 0 && this.f31270i.getAlpha() > 0.0f && this.f31270i.getGlobalVisibleRect(this.f31267fo) && this.f31267fo.width() > 1 && this.f31267fo.height() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m31307y() {
        m31304vf(m31299mj());
    }

    /* JADX INFO: renamed from: vf */
    private void m31304vf(boolean z) {
        if (this.f31274mj == z) {
            return;
        }
        this.f31274mj = z;
        if (z) {
            m31291g();
            C7423i c7423i = this.f31276t;
            if (c7423i != null) {
                c7423i.m31281dt();
            }
            C7425vf c7425vf = this.f31266dt;
            if (c7425vf != null) {
                c7425vf.m31322vf();
                return;
            }
            return;
        }
        C7425vf c7425vf2 = this.f31266dt;
        if (c7425vf2 != null) {
            c7425vf2.m31321a();
        }
        C7423i c7423i2 = this.f31276t;
        if (c7423i2 != null) {
            c7423i2.m31282i();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31291g() {
        C7421a c7421a = this.f31265a;
        if (c7421a == null) {
            return;
        }
        if (this.f31276t == null) {
            this.f31276t = new C7423i(c7421a);
        }
        View view = this.f31270i;
        if (view != null) {
            this.f31276t.m31285vf(view.getWidth(), this.f31270i.getHeight());
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m31290fo() {
        View view = this.f31270i;
        if (view == null || this.f31268g) {
            return;
        }
        view.addOnLayoutChangeListener(this.f31280z);
        this.f31270i.addOnAttachStateChangeListener(this.f31269h);
        this.f31268g = true;
    }

    /* JADX INFO: renamed from: z */
    private void m31308z() {
        View view = this.f31270i;
        if (view == null || !this.f31268g) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f31280z);
        this.f31270i.removeOnAttachStateChangeListener(this.f31269h);
        this.f31268g = false;
    }

    /* JADX INFO: renamed from: l */
    private void m31297l() {
        if (this.f31270i == null || this.f31265a == null || !m31298lg()) {
            return;
        }
        m31291g();
        if (this.f31266dt == null) {
            this.f31266dt = new C7425vf(this.f31276t);
        }
        int width = this.f31270i.getWidth();
        int height = this.f31270i.getHeight();
        if (width > 0 && height > 0) {
            this.f31266dt.setBounds(0, 0, width, height);
        }
        this.f31270i.getOverlay().add(this.f31266dt);
    }

    /* JADX INFO: renamed from: ju */
    private void m31296ju() {
        if (this.f31270i == null || this.f31266dt == null || !m31298lg()) {
            return;
        }
        this.f31270i.getOverlay().remove(this.f31266dt);
    }

    /* JADX INFO: renamed from: h */
    private void m31292h() {
        C7425vf c7425vf = this.f31266dt;
        if (c7425vf != null) {
            c7425vf.m31321a();
        }
        C7423i c7423i = this.f31276t;
        if (c7423i != null) {
            c7423i.m31286w();
            this.f31276t = null;
        }
        this.f31266dt = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public Activity m31300qa() {
        View view = this.f31270i;
        if (view == null) {
            return null;
        }
        return m31302vf(view.getContext());
    }

    /* JADX INFO: renamed from: vf */
    private static Activity m31302vf(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext == context) {
                return null;
            }
            context = baseContext;
        }
        return null;
    }

    /* JADX INFO: renamed from: cz */
    private void m31288cz() {
        Activity activityM31300qa;
        Application application;
        if (this.f31273lg != null || (activityM31300qa = m31300qa()) == null || (application = activityM31300qa.getApplication()) == null) {
            return;
        }
        this.f31273lg = application;
        application.registerActivityLifecycleCallbacks(this.f31275qa);
    }

    /* JADX INFO: renamed from: jq */
    private void m31295jq() {
        Application application = this.f31273lg;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.f31275qa);
            this.f31273lg = null;
        }
    }
}
