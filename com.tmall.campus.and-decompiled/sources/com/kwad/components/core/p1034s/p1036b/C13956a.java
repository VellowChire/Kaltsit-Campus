package com.kwad.components.core.p1034s.p1036b;

import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p1034s.p1035a.C13955b;
import com.kwad.components.core.proxy.AbstractC13916f;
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
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14523n;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.core.s.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13956a extends Presenter implements InterfaceC14178j {
    private FrameLayout akX;
    private C14059az akY;
    protected boolean akZ;
    protected C13955b ala;
    private InterfaceC13772a alb = new InterfaceC13772a() { // from class: com.kwad.components.core.s.b.a.1
        @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: hk */
        public final void mo61101hk() {
        }

        @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: c */
        public final void mo61099c(AbstractC13916f abstractC13916f) {
            C13956a.this.m64670wy();
        }

        @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: d */
        public final void mo61100d(AbstractC13916f abstractC13916f) {
            C13956a.this.m64671wz();
        }

        @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: hl */
        public final void mo61102hl() {
            C13956a.this.m64668wA();
        }
    };

    /* JADX INFO: renamed from: go */
    private C14177i f59388go;

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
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
    public final String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.ala = (C13955b) m70400SB();
        this.akX = (FrameLayout) findViewById(C14385R.id.ksad_js_container);
        C14177i c14177i = new C14177i(getContext(), 1000, 0);
        this.f59388go = c14177i;
        c14177i.m65370a(this.ala.akN);
        InterfaceC14523n interfaceC14523n = this.ala.akQ;
        if (interfaceC14523n != null) {
            interfaceC14523n.mo65533a(this.f59388go);
            this.f59388go.m65371a(new InterfaceC15246g() { // from class: com.kwad.components.core.s.b.a.2
                @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15246g
                public final void callTKBridge(String str) {
                    InterfaceC14523n interfaceC14523n2 = C13956a.this.ala.akQ;
                    if (interfaceC14523n2 != null) {
                        interfaceC14523n2.callTKBridge(str);
                    }
                }
            });
            this.f59388go.m65372a("hasTKBridge", Boolean.TRUE);
        }
        this.f59388go.mo61195a(getActivity(), this.ala.mAdResultData, this);
        this.ala.abk.add(this.alb);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m64668wA();
        this.f59388go.mo61203kV();
        this.ala.abk.remove(this.alb);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return this.ala.akN.templateId;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_activity";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return this.ala.mRootContainer;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.akX;
    }

    /* JADX INFO: renamed from: wx */
    private void m64669wx() {
        C14059az c14059az = this.akY;
        if (c14059az == null) {
            return;
        }
        if (!this.akZ) {
            c14059az.m65092yx();
            this.akY.m65093yy();
            this.akZ = true;
            return;
        }
        c14059az.m65090yB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wy */
    public void m64670wy() {
        m64669wx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wz */
    public void m64671wz() {
        C14059az c14059az = this.akY;
        if (c14059az == null || !this.akZ) {
            return;
        }
        c14059az.m65091yC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wA */
    public void m64668wA() {
        C14059az c14059az = this.akY;
        if (c14059az == null || !this.akZ) {
            return;
        }
        c14059az.m65094yz();
        this.akY.m65089yA();
        InterfaceC14523n interfaceC14523n = this.ala.akQ;
        if (interfaceC14523n != null) {
            interfaceC14523n.callbackDismiss();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        m64669wx();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        aVar.width = (int) ((C15594bt.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((C15594bt.getScreenHeight(getContext()) / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        getActivity().finish();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        this.akY = c14059az;
    }
}
