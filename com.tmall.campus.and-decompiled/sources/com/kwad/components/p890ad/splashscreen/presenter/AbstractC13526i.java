package com.kwad.components.p890ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Vibrator;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a;
import com.kwad.sdk.core.p1120j.InterfaceC15065a;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13526i extends C13514e implements InterfaceC15067c {

    /* JADX INFO: renamed from: oe */
    private static long f58022oe = 400;

    /* JADX INFO: renamed from: HV */
    private AbstractC13495a f58023HV;

    /* JADX INFO: renamed from: hw */
    private Vibrator f58024hw;

    /* JADX INFO: renamed from: fY */
    public abstract void mo62536fY();

    public abstract void initView();

    /* JADX INFO: renamed from: j */
    public abstract void mo62537j(int i, String str);

    /* JADX INFO: renamed from: mJ */
    public abstract void mo62538mJ();

    /* JADX INFO: renamed from: mK */
    public abstract void mo62539mK();

    /* JADX INFO: renamed from: mL */
    public abstract void mo62540mL();

    /* JADX INFO: renamed from: mM */
    public abstract void mo62541mM();

    /* JADX INFO: renamed from: mN */
    public abstract void mo62542mN();

    @Override // com.kwad.sdk.mvp.Presenter
    public void onCreate() {
        super.onCreate();
        initView();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        C13501h c13501h = this.f57954HC;
        if (c13501h == null) {
            return;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(c13501h.mAdTemplate);
        mo62540mL();
        mo62538mJ();
        if (C15132a.m68802aL(adInfoM69168eO)) {
            m62535mO();
        }
        mo62539mK();
        mo62536fY();
        this.f57954HC.f57892GP.mo65466a(this);
    }

    /* JADX INFO: renamed from: mO */
    private void m62535mO() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            AbstractC13495a abstractC13495a = this.f58023HV;
            if (abstractC13495a == null) {
                this.f58023HV = new AbstractC13495a(getContext(), this.f57954HC.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.i.1
                    {
                        super(adTemplate);
                    }

                    @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                    @SuppressLint({"SetTextI18n"})
                    /* JADX INFO: renamed from: k */
                    public final void mo62306k(int i, String str) {
                        AbstractC13526i.this.mo62537j(i, str);
                    }
                };
            } else {
                abstractC13495a.setAdTemplate(c13501h.mAdTemplate);
            }
            C13609d c13609d = this.f57954HC.mApkDownloadHelper;
            if (c13609d != null) {
                c13609d.m63299b(this.f58023HV);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        InterfaceC15065a interfaceC15065a;
        super.onUnbind();
        C13501h c13501h = this.f57954HC;
        if (c13501h != null && (interfaceC15065a = c13501h.f57892GP) != null) {
            interfaceC15065a.mo65467b(this);
        }
        mo62542mN();
        C15599by.m71277b(getContext(), this.f58024hw);
    }

    /* JADX INFO: renamed from: mP */
    public final void m62543mP() {
        Context context = getContext();
        if (context != null) {
            this.f58024hw = (Vibrator) context.getSystemService("vibrator");
        }
        C15599by.m71275a(getContext(), this.f58024hw);
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        if (this.f57954HC.f57895GS) {
            return;
        }
        mo62541mM();
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        mo62542mN();
    }
}
