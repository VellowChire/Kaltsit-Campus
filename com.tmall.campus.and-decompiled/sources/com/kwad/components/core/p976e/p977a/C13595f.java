package com.kwad.components.core.p976e.p977a;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.core.e.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13595f extends Presenter implements InterfaceC14178j, InterfaceC15067c {

    /* JADX INFO: renamed from: PZ */
    private C14205c f58615PZ;

    /* JADX INFO: renamed from: Qj */
    private C13590a f58616Qj;

    /* JADX INFO: renamed from: fk */
    private C14059az f58617fk;

    /* JADX INFO: renamed from: go */
    private C14177i f58618go;
    private AdTemplate mAdTemplate;

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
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
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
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
    public final String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13590a c13590a = (C13590a) m70400SB();
        this.f58616Qj = c13590a;
        this.mAdTemplate = c13590a.mAdTemplate;
        this.f58615PZ = c13590a.f58600PZ;
        this.f58618go = new C14177i(getContext()) { // from class: com.kwad.components.core.e.a.f.1
            @Override // com.kwad.components.core.webview.tachikoma.C14177i
            /* JADX INFO: renamed from: pz */
            public final boolean mo63113pz() {
                return true;
            }
        };
        this.f58618go.mo61195a((Activity) null, C15134c.m69144ez(this.mAdTemplate), this);
        this.f58615PZ.mo65466a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f58618go.mo61203kV();
        this.f58615PZ.mo65467b(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m68993cQ(this.mAdTemplate).installedActivateInfo.templateId;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_installed_activate";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return this.f58616Qj.f58599PY;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f58616Qj.f58599PY;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14994c.m68247d("InstalledActivatePresenter", "onTkLoadFailed");
        m63112am(true);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14994c.m68247d("InstalledActivatePresenter", "onTkLoadSuccess");
        this.f58616Qj.m63088aa();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        C14994c.m68247d("InstalledActivatePresenter", "onAdClicked");
        m63112am(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        float screenHeight = C14445a.getScreenHeight(getContext());
        aVar.width = (int) ((C14445a.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((screenHeight / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        m63112am(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        this.f58617fk = c14059az;
        this.f58616Qj.f58602fk = c14059az;
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C14994c.m68247d("InstalledActivatePresenter", "onPageVisible");
        C14059az c14059az = this.f58617fk;
        if (c14059az != null) {
            c14059az.m65090yB();
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14994c.m68247d("InstalledActivatePresenter", "onPageInvisible");
        C14059az c14059az = this.f58617fk;
        if (c14059az != null) {
            c14059az.m65091yC();
        }
    }

    /* JADX INFO: renamed from: am */
    private void m63112am(boolean z) {
        if (!z) {
            this.f58616Qj.m63089ac();
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.a.f.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13595f.this.f58616Qj.f58601Qa.mo63091pt();
            }
        });
    }
}
