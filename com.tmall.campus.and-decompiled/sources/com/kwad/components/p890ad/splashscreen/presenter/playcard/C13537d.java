package com.kwad.components.p890ad.splashscreen.presenter.playcard;

import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14117m;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13499f;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.playcard.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13537d extends AbstractC13510c implements InterfaceC13500g, InterfaceC15067c {

    /* JADX INFO: renamed from: JZ */
    InterfaceC13499f f58185JZ = new InterfaceC13499f() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.d.2
        @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13499f
        /* JADX INFO: renamed from: lY */
        public final void mo62318lY() {
            C13537d.this.f58187dm.setVisibility(8);
            if (C13537d.this.f58188do != null) {
                C13537d.this.f58188do.m65094yz();
                C13537d.this.f58188do.m65089yA();
            }
        }
    };

    /* JADX INFO: renamed from: KD */
    private C14117m f58186KD;

    /* JADX INFO: renamed from: dm */
    private FrameLayout f58187dm;

    /* JADX INFO: renamed from: do */
    private C14059az f58188do;

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f58187dm = (FrameLayout) findViewById(C14385R.id.splash_tk_play_card_view);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69110em(this.f57954HC.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_splash";
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c
    /* JADX INFO: renamed from: nL */
    public final int mo62435nL() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C13501h c13501h = this.f57954HC;
        return (int) (C15133b.m69033dT(C15136e.m69168eO(c13501h.mAdTemplate)) - (jElapsedRealtime - c13501h.f57899GW));
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f58187dm;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13505b.m62406mv();
        C13501h c13501h = this.f57954HC;
        C13505b.m62393b(c13501h.mAdTemplate, c13501h.f57891GO);
        this.f57954HC.f57892GP.mo65466a(this);
        this.f57954HC.m62331a(this);
        this.f57954HC.m62330a(this.f58185JZ);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C14059az c14059az = this.f58188do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f58188do.m65089yA();
        }
        super.onUnbind();
        this.f57954HC.f57892GP.mo65467b(this);
        this.f57954HC.m62336b(this.f58185JZ);
        this.f57954HC.m62337b(this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14059az c14059az = this.f58188do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f58188do.m65089yA();
        }
        this.f58187dm.setVisibility(8);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        if (this.f57954HC.f57909bY) {
            return;
        }
        C14059az c14059az = this.f58188do;
        if (c14059az != null) {
            c14059az.m65092yx();
            this.f58188do.m65093yy();
        }
        this.f58187dm.setVisibility(0);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        aVar.width = C14445a.px2dip(getContext(), this.f57954HC.mRootContainer.getWidth());
        aVar.height = C14445a.px2dip(getContext(), this.f57954HC.mRootContainer.getHeight());
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f58188do = c14059az;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(m62734a(c15229b));
        interfaceC14529t.mo65540c(m62738nM());
    }

    @NonNull
    /* JADX INFO: renamed from: nM */
    private C14117m m62738nM() {
        C14117m c14117m = new C14117m();
        this.f58186KD = c14117m;
        return c14117m;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C14095z m62734a(C15229b c15229b) {
        return new C14095z(c15229b, this.f57954HC.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.d.1
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a != null) {
                    C13537d.this.f57954HC.mRootContainer.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.d.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C13537d.this.f57954HC.m62333ab();
                        }
                    });
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C14059az c14059az;
        if (this.f57954HC.f57909bY || (c14059az = this.f58188do) == null) {
            return;
        }
        c14059az.m65090yB();
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14059az c14059az;
        if (this.f57954HC.f57909bY || (c14059az = this.f58188do) == null) {
            return;
        }
        c14059az.m65091yC();
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
        C14117m c14117m = this.f58186KD;
        if (c14117m != null) {
            c14117m.m65179ci(i);
        }
    }
}
