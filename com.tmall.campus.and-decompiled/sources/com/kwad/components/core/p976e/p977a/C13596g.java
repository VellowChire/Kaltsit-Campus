package com.kwad.components.core.p976e.p977a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.core.e.a.g */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C13596g extends KSFrameLayout {

    /* JADX INFO: renamed from: Qa */
    private final InterfaceC13593d f58621Qa;

    /* JADX INFO: renamed from: Qj */
    private C13590a f58622Qj;

    /* JADX INFO: renamed from: Ql */
    private final InterfaceC13593d f58623Ql;

    /* JADX INFO: renamed from: fx */
    private final C14205c f58624fx;
    private final AdTemplate mAdTemplate;
    private Presenter mPresenter;

    /* JADX INFO: renamed from: rN */
    private boolean f58625rN;

    public C13596g(@NonNull Context context, AdTemplate adTemplate, InterfaceC13593d interfaceC13593d) {
        super(context);
        this.f58623Ql = new InterfaceC13593d() { // from class: com.kwad.components.core.e.a.g.1
            @Override // com.kwad.components.core.p976e.p977a.InterfaceC13593d
            /* JADX INFO: renamed from: pt */
            public final void mo63091pt() {
                C13596g.this.m63115eS();
            }
        };
        this.mAdTemplate = adTemplate;
        this.f58621Qa = interfaceC13593d;
        this.f58624fx = new C14205c(this, 70);
        initMVP();
    }

    private void initMVP() {
        this.f58622Qj = m63116pA();
        Presenter presenterOnCreatePresenter = onCreatePresenter();
        this.mPresenter = presenterOnCreatePresenter;
        presenterOnCreatePresenter.m70398N(this);
        this.mPresenter.m70404q(this.f58622Qj);
    }

    /* JADX INFO: renamed from: pA */
    private C13590a m63116pA() {
        C13590a c13590a = new C13590a();
        c13590a.f58599PY = this;
        c13590a.mAdTemplate = this.mAdTemplate;
        c13590a.f58600PZ = this.f58624fx;
        c13590a.f58601Qa = this.f58623Ql;
        return c13590a;
    }

    private static Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13595f());
        return presenter;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        C14994c.m68247d("InstalledActivateView", "onViewAttached");
        this.f58624fx.m65462Aa();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        C14994c.m68247d("InstalledActivateView", "onViewDetached");
        this.f58624fx.release();
        this.mPresenter.destroy();
        this.f58622Qj.release();
        m63115eS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eS */
    public void m63115eS() {
        if (this.f58625rN) {
            return;
        }
        this.f58625rN = true;
        this.f58621Qa.mo63091pt();
    }
}
