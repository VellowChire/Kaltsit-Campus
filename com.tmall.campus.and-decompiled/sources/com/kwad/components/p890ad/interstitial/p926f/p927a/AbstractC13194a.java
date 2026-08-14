package com.kwad.components.p890ad.interstitial.p926f.p927a;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14113i;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.p890ad.interstitial.p926f.C13196b;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13194a extends C13196b implements InterfaceC14178j {

    /* JADX INFO: renamed from: go */
    private C14177i f55962go;

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59188a(C14059az c14059az) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59191a(WebCloseStatus webCloseStatus) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onCreate() {
        super.onCreate();
        this.f55962go = new C14177i(-1L, getContext());
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        this.f55962go.mo61195a(getActivity(), this.f55998mN.mAdResultData, this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        C14177i c14177i = this.f55962go;
        if (c14177i != null) {
            c14177i.mo61203kV();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public InterfaceC15648g getTouchCoordsView() {
        return this.f55998mN.f56001gp;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        interfaceC14529t.mo65540c(new C14113i(new C14113i.a() { // from class: com.kwad.components.ad.interstitial.f.a.a.1
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14113i.a
            /* JADX INFO: renamed from: a */
            public final void mo60244a(C15252a c15252a) {
                C13209a.m60492eV().m60495a(AbstractC13194a.this.f55998mN.mAdTemplate, 1L, 177L);
                AbstractC13194a.this.mo59201a(c15252a);
            }
        }));
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
        C13197c c13197c = this.f55998mN;
        if (c13197c == null || c13197c.f56004ls == null) {
            return;
        }
        String str = aVar.aps;
        str.hashCode();
        switch (str) {
            case "adSkipCallback":
                this.f55998mN.f56004ls.onSkippedAd();
                break;
            case "adShowCallback":
                this.f55998mN.f56004ls.onAdShow();
                break;
            case "adCloseCallback":
                this.f55998mN.f56004ls.onAdClosed();
                break;
            case "adAutoCloseCallback":
                this.f55998mN.f56004ls.onPageDismiss();
                break;
            case "adClickCallback":
                this.f55998mN.f56004ls.onAdClicked();
                break;
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        C13197c c13197c = this.f55998mN;
        c13197c.f56007mP = true;
        c13197c.m60345c(c15252a.bdh, c15252a.f59666nm);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
        C14144n c14144n = new C14144n();
        c14144n.aut = !this.f55998mN.f56000ce.isVideoSoundEnable();
        c14119o.m65181c(c14144n);
    }
}
