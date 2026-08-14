package com.kwad.components.core.webview.tachikoma.p1045d;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14158a extends Presenter implements InterfaceC14178j {
    protected C14159b auC;

    /* JADX INFO: renamed from: go */
    protected C14177i f59498go;

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59200a(C14151u c14151u) {
    }

    /* JADX INFO: renamed from: a */
    public void mo65199a(C14159b c14159b) {
    }

    /* JADX INFO: renamed from: a */
    public void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
    }

    /* JADX INFO: renamed from: a */
    public void mo59201a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        C14159b c14159b = (C14159b) m70400SB();
        this.auC = c14159b;
        mo65199a(c14159b);
        if (this.f59498go == null) {
            this.f59498go = mo61194jk();
        }
        StyleTemplate styleTemplate = this.auC.akN;
        if (styleTemplate != null) {
            this.f59498go.m65370a(styleTemplate);
        }
        C14177i c14177i = this.f59498go;
        C14159b c14159b2 = this.auC;
        c14177i.mo61195a(c14159b2.mActivity, c14159b2.mAdResultData, this);
    }

    /* JADX INFO: renamed from: jk */
    public C14177i mo61194jk() {
        return new C14177i(this.auC.f59500Cj, getContext());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f59498go.mo61203kV();
        this.f59498go = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo59191a(WebCloseStatus webCloseStatus) {
        DialogFragmentC14162e dialogFragmentC14162e = this.auC.asx;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.dismiss();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public InterfaceC15648g getTouchCoordsView() {
        return this.auC.auD;
    }
}
