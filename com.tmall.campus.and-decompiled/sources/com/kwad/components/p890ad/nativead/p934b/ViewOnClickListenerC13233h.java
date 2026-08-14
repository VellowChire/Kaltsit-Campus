package com.kwad.components.p890ad.nativead.p934b;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.components.p890ad.nativead.p933a.C13224b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15572b;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.h */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13233h extends C13223a implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: qp */
    private MotionEvent f56279qp;

    /* JADX INFO: renamed from: qu */
    private ViewGroup f56280qu;

    /* JADX INFO: renamed from: qv */
    private TextView f56281qv;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56280qu = (ViewGroup) findViewById(C14385R.id.ksad_video_complete_h5_container);
        this.f56281qv = (TextView) findViewById(C14385R.id.ksad_h5_open);
        C13223a.m60617a(this.f56280qu, "NativePlayEndH5Presenter: R.id.ksad_video_complete_h5_container is null");
        C13223a.m60617a(this.f56281qv, "NativePlayEndH5Presenter: R.id.ksad_h5_open is null");
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.h.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                ViewOnClickListenerC13233h.this.m60681fI();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                ViewOnClickListenerC13233h.this.m60682fJ();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
        ViewGroup viewGroup = this.f56280qu;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fI */
    public void m60681fI() {
        try {
            this.f56281qv.setText(C15132a.m68801aK(C15136e.m69168eO(this.f56229pW.mAdTemplate)));
            this.f56280qu.setOnClickListener(this);
            this.f56280qu.setOnTouchListener(this);
            this.f56280qu.setVisibility(0);
            this.f56281qv.setVisibility(0);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fJ */
    public void m60682fJ() {
        try {
            this.f56280qu.setVisibility(8);
            this.f56281qv.setVisibility(8);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f56229pW.f56235qd) {
            m60683fK();
            notifyAdClick();
        }
    }

    /* JADX INFO: renamed from: fK */
    private void m60683fK() {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.f56229pW.mAdTemplate).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.h.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13233h.this.f56229pW.mAdTemplate, 2, ViewOnClickListenerC13233h.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }

    private void notifyAdClick() {
        ViewGroup viewGroup = this.f56280qu;
        if (viewGroup != null) {
            this.f56229pW.f56230pD.mo60776l(viewGroup);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f56279qp = MotionEvent.obtain(motionEvent);
        } else if (action == 1 || action == 3) {
            if (C15572b.m71065a(this.f56279qp, motionEvent)) {
                C13224b c13224b = this.f56229pW;
                if (c13224b.f56234qc && (motionEvent2 = this.f56279qp) != null && C15572b.m71066a(motionEvent2, motionEvent, c13224b.mAdTemplate)) {
                    m60685m(view);
                }
                z = true;
            }
            this.f56279qp = null;
        }
        return z;
    }

    /* JADX INFO: renamed from: m */
    private void m60685m(View view) {
        if (view == this.f56280qu) {
            m60684fL();
            notifyAdClick();
        }
    }

    /* JADX INFO: renamed from: fL */
    private void m60684fL() {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.f56229pW.mAdTemplate).m63229b(this.f56229pW.mApkDownloadHelper).m63198D(this.f56229pW.f56232pX.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.h.3
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13233h.this.f56229pW.mAdTemplate, 153, ViewOnClickListenerC13233h.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }
}
