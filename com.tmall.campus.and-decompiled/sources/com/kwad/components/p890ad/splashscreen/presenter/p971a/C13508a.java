package com.kwad.components.p890ad.splashscreen.presenter.p971a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14117m;
import com.kwad.components.core.webview.tachikoma.p1043b.C14125u;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13499f;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13508a extends AbstractC13510c implements InterfaceC15067c {

    /* JADX INFO: renamed from: KD */
    private C14117m f57923KD;

    /* JADX INFO: renamed from: dm */
    private FrameLayout f57925dm;

    /* JADX INFO: renamed from: do */
    private C14059az f57926do;

    /* JADX INFO: renamed from: KG */
    private boolean f57924KG = false;

    /* JADX INFO: renamed from: JZ */
    InterfaceC13499f f57922JZ = new InterfaceC13499f() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.4
        @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13499f
        /* JADX INFO: renamed from: lY */
        public final void mo62318lY() {
            C13508a.this.f57925dm.postDelayed(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    C13508a.this.f57925dm.setVisibility(8);
                }
            }, 500L);
            if (C13508a.this.f57926do != null) {
                C13508a.this.f57926do.m65094yz();
                C13508a.this.f57926do.m65089yA();
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57925dm = (FrameLayout) findViewById(C14385R.id.splash_full_tk_play_card_view);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m68993cQ(this.f57954HC.mAdTemplate).splashPlayCardTKInfo.templateId;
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
        return (int) (C15133b.m69041dX(c13501h.mAdTemplate) - (jElapsedRealtime - c13501h.f57899GW));
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f57925dm;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13505b.m62406mv();
        C13501h c13501h = this.f57954HC;
        C13505b.m62393b(c13501h.mAdTemplate, c13501h.f57891GO);
        this.f57954HC.f57892GP.mo65466a(this);
        this.f57954HC.m62330a(this.f57922JZ);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C14059az c14059az = this.f57926do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57926do.m65089yA();
        }
        super.onUnbind();
        this.f57954HC.f57892GP.mo65467b(this);
        this.f57954HC.m62336b(this.f57922JZ);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14059az c14059az = this.f57926do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57926do.m65089yA();
        }
        this.f57925dm.setVisibility(8);
        m62432nN();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14059az c14059az;
        if (this.f57954HC.f57909bY) {
            return;
        }
        C14059az c14059az2 = this.f57926do;
        if (c14059az2 != null) {
            c14059az2.m65092yx();
            this.f57926do.m65093yy();
        }
        if (this.f57924KG && (c14059az = this.f57926do) != null) {
            c14059az.m65090yB();
        }
        this.f57925dm.setVisibility(0);
    }

    /* JADX INFO: renamed from: nN */
    private void m62432nN() {
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.m62303nQ();
        }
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
        this.f57926do = c14059az;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.p971a.AbstractC13510c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(m62417a(c15229b));
        interfaceC14529t.mo65540c(m62431nM());
        interfaceC14529t.mo65540c(m62433nO());
        interfaceC14529t.mo65540c(new C14079j(new InterfaceC14085p() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.1
            @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
            /* JADX INFO: renamed from: a */
            public final void mo60733a(C14079j c14079j, String str) {
                if (TextUtils.equals(str, "getSplashShowStartTime")) {
                    c14079j.m65120V(C13508a.this.f57954HC.mAdTemplate.showTime);
                }
            }
        }));
    }

    @NonNull
    /* JADX INFO: renamed from: nM */
    private C14117m m62431nM() {
        C14117m c14117m = new C14117m();
        this.f57923KD = c14117m;
        return c14117m;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C14095z m62417a(C15229b c15229b) {
        return new C14095z(c15229b, this.f57954HC.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.2
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a != null) {
                    C13508a.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13508a.this.f57954HC.m62333ab();
                        }
                    });
                }
            }
        });
    }

    @NonNull
    /* JADX INFO: renamed from: nO */
    private C14125u m62433nO() {
        C14125u c14125u = new C14125u();
        c14125u.m65187a(new C14125u.a() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14125u.a
            /* JADX INFO: renamed from: a */
            public final void mo62436a(final C14125u.b bVar) {
                int i = bVar.status;
                if (i == 1) {
                    C13508a.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            if (AlertDialogC13602b.m63143pG()) {
                                C13508a.this.f57954HC.mRootContainer.postDelayed(this, 1000L);
                            } else {
                                C13508a.this.f57954HC.m62349mm();
                            }
                        }
                    });
                    return;
                }
                if (i == 2) {
                    C13508a.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.2
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13504a.m62360mt().m62365ao(C13508a.this.f57954HC.mAdTemplate);
                            C13508a.this.f57954HC.m62351mo();
                        }
                    });
                } else if (i == 3) {
                    C13508a.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.3
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13508a.this.f57954HC.m62340md();
                        }
                    });
                } else if (i == 4) {
                    C13508a.this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.4
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13501h c13501h = C13508a.this.f57954HC;
                            C14125u.b bVar2 = bVar;
                            c13501h.m62339c(bVar2.errorCode, bVar2.errorMsg);
                        }
                    });
                }
            }
        });
        return c14125u;
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        if (this.f57954HC.f57909bY) {
            return;
        }
        C14059az c14059az = this.f57926do;
        if (c14059az != null) {
            c14059az.m65090yB();
        } else {
            this.f57924KG = true;
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14059az c14059az;
        if (this.f57954HC.f57909bY || (c14059az = this.f57926do) == null) {
            return;
        }
        c14059az.m65091yC();
    }
}
