package com.kwad.components.p890ad.nativead.p934b;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.components.p890ad.nativead.p933a.C13224b;
import com.kwad.components.p890ad.nativead.p936d.C13240a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15572b;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.f */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13231f extends C13223a implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: ev */
    private TextView f56267ev;

    /* JADX INFO: renamed from: gQ */
    private ImageView f56268gQ;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: qn */
    private ViewGroup f56269qn;

    /* JADX INFO: renamed from: qo */
    private TextView f56270qo;

    /* JADX INFO: renamed from: qp */
    private MotionEvent f56271qp;

    /* JADX INFO: renamed from: qq */
    private KsAppDownloadListener f56272qq = new AbstractC15004a() { // from class: com.kwad.components.ad.nativead.b.f.2
        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            ViewOnClickListenerC13231f.this.f56270qo.setText(C15132a.m68801aK(ViewOnClickListenerC13231f.this.mAdInfo));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            ViewOnClickListenerC13231f.this.f56270qo.setText(C15132a.m68907cK(ViewOnClickListenerC13231f.this.mAdTemplate));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            ViewOnClickListenerC13231f.this.f56270qo.setText(C15132a.m68801aK(ViewOnClickListenerC13231f.this.mAdInfo));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            ViewOnClickListenerC13231f.this.f56270qo.setText(C15132a.m68822af(ViewOnClickListenerC13231f.this.mAdInfo));
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56269qn = (ViewGroup) findViewById(C14385R.id.ksad_video_complete_app_container);
        this.f56268gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f56267ev = (TextView) findViewById(C14385R.id.ksad_app_name);
        this.f56270qo = (TextView) findViewById(C14385R.id.ksad_app_download);
        C13223a.m60617a(this.f56269qn, "NativePlayEndAppPresenter: R.id.ksad_video_complete_app_container is null");
        C13223a.m60617a(this.f56268gQ, "NativePlayEndAppPresenter: R.id.ksad_app_icon is null");
        C13223a.m60617a(this.f56267ev, "NativePlayEndAppPresenter: R.id.ksad_app_name is null");
        C13223a.m60617a(this.f56270qo, "NativePlayEndAppPresenter: R.id.ksad_app_download is null");
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f56229pW.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.mApkDownloadHelper = this.f56229pW.mApkDownloadHelper;
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.f.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                try {
                    ViewOnClickListenerC13231f.this.m60664fI();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    C13589a.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                ViewOnClickListenerC13231f.this.m60665fJ();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
        ViewGroup viewGroup = this.f56269qn;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this.f56272qq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fI */
    public void m60664fI() {
        KSImageLoader.loadAppIcon(this.f56268gQ, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, 12);
        this.f56267ev.setText(C15132a.m68792aB(this.mAdInfo));
        this.f56270qo.setText(C15132a.m68801aK(this.mAdInfo));
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63299b(this.f56272qq);
        }
        this.f56269qn.setOnClickListener(this);
        this.f56269qn.setOnTouchListener(this);
        this.f56269qn.setVisibility(0);
        this.f56267ev.setVisibility(0);
        this.f56270qo.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fJ */
    public void m60665fJ() {
        try {
            this.f56267ev.setVisibility(8);
            this.f56270qo.setVisibility(8);
            this.f56269qn.setVisibility(8);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f56229pW.f56235qd) {
            if (view == this.f56269qn) {
                m60666fK();
                notifyAdClick();
            } else if (view == this.f56270qo) {
                m60666fK();
                notifyAdClick();
            }
        }
    }

    /* JADX INFO: renamed from: fK */
    private void m60666fK() {
        C13240a c13240a;
        C13606a.a aVarM63229b = new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper);
        C13224b c13224b = this.f56229pW;
        C13606a.m63178a(aVarM63229b.m63198D((c13224b == null || (c13240a = c13224b.f56232pX) == null) ? 0L : c13240a.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.f.3
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13231f.this.mAdTemplate, 2, ViewOnClickListenerC13231f.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }

    private void notifyAdClick() {
        ViewGroup viewGroup = this.f56269qn;
        if (viewGroup != null) {
            this.f56229pW.f56230pD.mo60776l(viewGroup);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f56271qp = MotionEvent.obtain(motionEvent);
        } else if (action == 1 || action == 3) {
            if (C15572b.m71065a(this.f56271qp, motionEvent)) {
                if (this.f56229pW.f56234qc && C15572b.m71066a(this.f56271qp, motionEvent, this.mAdTemplate)) {
                    m60670m(view);
                }
                z = true;
            }
            this.f56271qp = null;
        }
        return z;
    }

    /* JADX INFO: renamed from: m */
    private void m60670m(View view) {
        if (view == this.f56269qn) {
            m60667fL();
            notifyAdClick();
        }
    }

    /* JADX INFO: renamed from: fL */
    private void m60667fL() {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.f56229pW.mAdTemplate).m63229b(this.f56229pW.mApkDownloadHelper).m63198D(this.f56229pW.f56232pX.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.f.4
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13231f.this.f56229pW.mAdTemplate, 153, ViewOnClickListenerC13231f.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }
}
