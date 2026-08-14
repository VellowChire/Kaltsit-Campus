package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15598bx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13522h extends AbstractC13510c implements InterfaceC15067c {

    /* JADX INFO: renamed from: dm */
    private FrameLayout f57991dm;

    /* JADX INFO: renamed from: do */
    private C14059az f57992do;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57991dm = (FrameLayout) findViewById(C14385R.id.splash_end_card_view);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69112en(this.f57954HC.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_splash_end_card";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f57991dm;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57954HC.f57892GP.mo65466a(this);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C14059az c14059az = this.f57992do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57992do.m65089yA();
        }
        super.onUnbind();
        this.f57954HC.f57892GP.mo65467b(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14059az c14059az = this.f57992do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57992do.m65089yA();
        }
        m62512nD();
        this.f57991dm.setVisibility(8);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14059az c14059az = this.f57992do;
        if (c14059az != null) {
            c14059az.m65092yx();
            this.f57992do.m65093yy();
        }
        m62512nD();
        this.f57991dm.setVisibility(0);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        super.mo59191a(webCloseStatus);
        m62510az(webCloseStatus.closeType);
        if (webCloseStatus.closeType == 2) {
            this.f57954HC.m62352ms();
        } else {
            C13504a.m62360mt().m62365ao(this.f57954HC.mAdTemplate);
            this.f57954HC.m62351mo();
        }
    }

    /* JADX INFO: renamed from: az */
    private void m62510az(int i) {
        C14543a.a aVar = new C14543a.a();
        C15598bx c15598bx = this.f57954HC.mTimerHelper;
        if (c15598bx != null) {
            aVar.duration = c15598bx.getTime();
        }
        C14554b c14554bM67223b = new C14554b().m67238el(6).m67223b(aVar);
        if (i == 2) {
            c14554bM67223b.m67227ed(14);
        } else {
            c14554bM67223b.m67227ed(1);
        }
        C14552c.m67143b(this.f57954HC.mAdTemplate, c14554bM67223b, (JSONObject) null);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        aVar.width = C14445a.px2dip(getContext(), this.f57954HC.mRootContainer.getWidth());
        aVar.height = C14445a.px2dip(getContext(), this.f57954HC.mRootContainer.getHeight());
    }

    /* JADX INFO: renamed from: nD */
    private void m62512nD() {
        try {
            this.f57954HC.mRootContainer.findViewById(C14385R.id.splash_play_card_view).setVisibility(8);
        } catch (NullPointerException e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f57992do = c14059az;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(m62509a(c15229b));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C14095z m62509a(C15229b c15229b) {
        return new C14095z(c15229b, this.f57954HC.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.h.1
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a != null) {
                    C13522h.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.h.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13522h.this.f57954HC.m62333ab();
                        }
                    });
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C14059az c14059az = this.f57992do;
        if (c14059az != null) {
            c14059az.m65090yB();
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14059az c14059az = this.f57992do;
        if (c14059az != null) {
            c14059az.m65091yC();
        }
    }
}
