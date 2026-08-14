package com.kwad.components.p890ad.splashscreen.presenter;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15609cb;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13528k extends C13514e implements InterfaceC15067c {

    /* JADX INFO: renamed from: HZ */
    private View f58028HZ;

    /* JADX INFO: renamed from: Ia */
    private View f58029Ia;

    /* JADX INFO: renamed from: qE */
    private ViewTreeObserver.OnGlobalLayoutListener f58031qE;

    /* JADX INFO: renamed from: HY */
    private boolean f58027HY = false;

    /* JADX INFO: renamed from: Ib */
    private boolean f58030Ib = false;

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62547a(C13528k c13528k, View view) {
        return m62552u(view);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62548a(C13528k c13528k, boolean z) {
        c13528k.f58027HY = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57954HC.mAdTemplate.addStartTime = SystemClock.elapsedRealtime();
        this.f57954HC.f57892GP.mo65466a(this);
        C13505b.m62406mv();
        C13505b.m62402f(this.f57954HC.mAdTemplate, SystemClock.elapsedRealtime() - this.f57954HC.mAdTemplate.showStartTime);
        C13505b.m62406mv();
        C13505b.m62388aw(this.f57954HC.mAdTemplate);
        if (C15132a.m68912cM(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            this.f57954HC.m62328U(getContext());
        }
        try {
            this.f58029Ia = getRootView();
            this.f58031qE = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.ad.splashscreen.presenter.k.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        if (C13528k.this.f58028HZ == null || C13528k.this.f58029Ia == null || C13528k.this.f58028HZ.getVisibility() != 0 || C13528k.this.f58027HY) {
                            return;
                        }
                        C13528k.m62548a(C13528k.this, true);
                        C13505b.m62406mv();
                        C13505b.m62382aq(C13528k.this.f57954HC.mAdTemplate);
                        C13528k.this.f58029Ia.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.k.1.1
                            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                            public final void doTask() {
                                if (C13528k.this.f58029Ia.getVisibility() == 0) {
                                    if (C13528k.this.f57954HC.mAdTemplate.mPvReported) {
                                        C13505b.m62406mv();
                                        C13505b.m62383ar(C13528k.this.f57954HC.mAdTemplate);
                                        return;
                                    }
                                    if (!C13528k.this.f57954HC.f57892GP.mo65465Ae()) {
                                        C13528k c13528k = C13528k.this;
                                        boolean zM62547a = C13528k.m62547a(c13528k, c13528k.f58029Ia);
                                        boolean z = false;
                                        if (C13528k.this.f58028HZ != null && C13528k.this.f58028HZ.getVisibility() == 0) {
                                            z = true;
                                        }
                                        C13505b.m62406mv();
                                        C13528k c13528k2 = C13528k.this;
                                        C13505b.m62379a(c13528k2.f57954HC.mAdTemplate, zM62547a, z, c13528k2.f58030Ib);
                                        return;
                                    }
                                    C13505b.m62406mv();
                                    C13505b.m62384as(C13528k.this.f57954HC.mAdTemplate);
                                    return;
                                }
                                C13505b.m62406mv();
                                C13505b.m62385at(C13528k.this.f57954HC.mAdTemplate);
                            }
                        }, 1000L);
                    } catch (Throwable unused) {
                    }
                }
            };
            if (this.f58029Ia != null && getRootView().getParent() != null && (getRootView().getParent() instanceof View)) {
                View view = (View) getRootView().getParent();
                this.f58028HZ = view;
                if (view.getViewTreeObserver() != null) {
                    this.f58028HZ.getViewTreeObserver().addOnGlobalLayoutListener(this.f58031qE);
                    return;
                }
                return;
            }
            if (this.f58029Ia == null) {
                C13505b.m62406mv();
                C13505b.m62386au(this.f57954HC.mAdTemplate);
            } else {
                C13505b.m62406mv();
                C13505b.m62387av(this.f57954HC.mAdTemplate);
            }
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f58030Ib = true;
        this.f57954HC.f57892GP.mo65467b(this);
        View view = this.f58028HZ;
        if (view != null && view.getViewTreeObserver() != null && this.f58031qE != null) {
            this.f58028HZ.getViewTreeObserver().removeOnGlobalLayoutListener(this.f58031qE);
        }
        this.f58028HZ = null;
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        this.f57954HC.m62328U(getContext());
    }

    /* JADX INFO: renamed from: u */
    private static boolean m62552u(View view) {
        if (view == null) {
            return false;
        }
        C14962b.m68046LW();
        if (C14962b.isEnable()) {
            C14962b.m68046LW();
            return C14962b.isAppOnForeground() && C15609cb.m71318a(view, 70, true);
        }
        return C15609cb.m71318a(view, 70, true);
    }
}
