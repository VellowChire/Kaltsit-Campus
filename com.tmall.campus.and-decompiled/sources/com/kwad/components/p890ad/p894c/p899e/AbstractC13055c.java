package com.kwad.components.p890ad.p894c.p899e;

import android.app.Activity;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.p890ad.p894c.p897c.C13047c;
import com.kwad.components.p890ad.p894c.p898d.C13049a;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.ad.c.e.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13055c extends C13049a implements InterfaceC14178j {

    /* JADX INFO: renamed from: ds */
    private C13054b f55059ds;

    /* JADX INFO: renamed from: dt */
    private boolean f55060dt = false;

    /* JADX INFO: renamed from: a */
    public void mo59188a(C14059az c14059az) {
    }

    /* JADX INFO: renamed from: a */
    public void mo59190a(C14119o c14119o) {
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
    public String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public InterfaceC15648g getTouchCoordsView() {
        return null;
    }

    @Override // com.kwad.components.p890ad.p894c.p898d.C13049a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        C13054b c13054b = new C13054b(getContext(), -1, -1);
        this.f55059ds = c13054b;
        c13054b.mo61195a((Activity) null, this.f55015cS.mAdResultData, this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        this.f55059ds.mo61203kV();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
        String str = aVar.aps;
        str.hashCode();
        if (!str.equals("adShowCallback")) {
            if (str.equals("adShowErrorCallback")) {
                this.f55015cS.m59062c(0, "onMediaPlayError");
            }
        } else {
            this.f55015cS.m59058aa();
            C13047c.m59119b(this.f55015cS.mAdTemplate, 2, 2);
            if (this.f55060dt) {
                return;
            }
            this.f55060dt = true;
            C13047c.m59109a(this.f55015cS.mAdTemplate, SystemClock.elapsedRealtime() - this.f55015cS.f54979bU, 2, 2);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
        this.f55015cS.m59061b(adTemplate);
    }
}
