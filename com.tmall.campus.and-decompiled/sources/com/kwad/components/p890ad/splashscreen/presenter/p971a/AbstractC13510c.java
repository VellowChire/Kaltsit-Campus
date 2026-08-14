package com.kwad.components.p890ad.splashscreen.presenter.p971a;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.a.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13510c extends C13514e implements InterfaceC14178j {

    /* JADX INFO: renamed from: KM */
    private C13509b f57938KM;

    /* JADX INFO: renamed from: a */
    public void mo59188a(C14059az c14059az) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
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
    public final void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59191a(WebCloseStatus webCloseStatus) {
    }

    /* JADX INFO: renamed from: a */
    public void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getRegisterViewKey() {
        return null;
    }

    /* JADX INFO: renamed from: nL */
    public int mo62435nL() {
        return 1000;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        int iMo62435nL = mo62435nL();
        C13509b c13509b = new C13509b(getContext(), iMo62435nL, iMo62435nL);
        this.f57938KM = c13509b;
        c13509b.mo61195a((Activity) null, this.f57954HC.mAdResultData, this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        this.f57938KM.mo61203kV();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public InterfaceC15648g getTouchCoordsView() {
        return this.f57954HC.mRootContainer;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
        String str = aVar.aps;
        str.hashCode();
        switch (str) {
            case "adShowCallback":
                this.f57954HC.m62342mf();
                break;
            case "adDownloadConfirmTipCancel":
                this.f57954HC.m62347mk();
                break;
            case "adCloseCallback":
                this.f57954HC.m62344mh();
                break;
            case "adDownloadConfirmTipShow":
                this.f57954HC.m62346mj();
                break;
            case "adDownloadConfirmTipDismiss":
                this.f57954HC.m62348ml();
                break;
            case "adAutoCloseCallback":
                this.f57954HC.m62343mg();
                break;
            case "adShowErrorCallback":
                this.f57954HC.m62341me();
                break;
            case "adClickCallback":
                this.f57954HC.m62345mi();
                break;
        }
    }
}
