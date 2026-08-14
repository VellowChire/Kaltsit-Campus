package com.kwad.components.p890ad.splashscreen.presenter;

import android.os.SystemClock;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.presenter.playcard.C13535b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13527j extends C13514e {
    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        findViewById(C14385R.id.splash_play_card_view).setVisibility(0);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.j.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13527j.this.m62545di();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: di */
    public void m62545di() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        m70402a(new C13511b(), true);
        m70402a(new C13512c(), true);
        if (C15132a.m68879bi(adInfoM69168eO)) {
            m70402a(new C13513d(), true);
            m70402a(new C13542u(), true);
        } else {
            m70402a(new C13525h(), true);
        }
        if (this.f57954HC.f57898GV) {
            m70402a(new C13541t(), true);
        } else {
            boolean zM69092ed = C15133b.m69092ed(adInfoM69168eO);
            boolean zM69101eh = C15133b.m69101eh(adInfoM69168eO);
            boolean zM69119eq = C15133b.m69119eq(adInfoM69168eO);
            if (C15133b.m69105ej(adInfoM69168eO)) {
                m70402a(new C13539r(), true);
            } else if (zM69092ed) {
                m70402a(new ViewOnClickListenerC13532o(), true);
            } else if (zM69101eh) {
                m70402a(new ViewOnClickListenerC13530m(), true);
            } else if (zM69119eq) {
                m70402a(new C13541t(), true);
            } else {
                m70402a(new C13541t(), true);
            }
        }
        if (C15132a.m68812aV(adInfoM69168eO)) {
            m70402a(new C13523f(), true);
        }
        if (!this.f57954HC.f57909bY) {
            m70402a(new C13535b(), true);
        }
        m70402a(new C13507a(), true);
        m70402a(new C13524g(), true);
        try {
            C13501h c13501h = this.f57954HC;
            if (c13501h.mStartRenderTime > 0) {
                C14478d.m66875b(C15136e.m69162eI(c13501h.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.f57954HC.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
