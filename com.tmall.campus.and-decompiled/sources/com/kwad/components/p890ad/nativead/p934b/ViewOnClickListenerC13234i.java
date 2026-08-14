package com.kwad.components.p890ad.nativead.p934b;

import android.view.MotionEvent;
import android.view.View;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.components.p890ad.nativead.p933a.C13224b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.utils.C15572b;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.i */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13234i extends C13223a implements View.OnClickListener, View.OnTouchListener {
    private DetailVideoView mDetailVideoView;

    /* JADX INFO: renamed from: qp */
    private MotionEvent f56285qp;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mDetailVideoView = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.i.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setOnClickListener(this);
            this.mDetailVideoView.setOnTouchListener(this);
        }
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setOnClickListener(null);
            this.mDetailVideoView.setOnTouchListener(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f56229pW.f56235qd && view == this.mDetailVideoView) {
            m60690fK();
            notifyAdClick();
        }
    }

    /* JADX INFO: renamed from: fK */
    private void m60690fK() {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.f56229pW.mAdTemplate).m63229b(this.f56229pW.mApkDownloadHelper).m63198D(this.f56229pW.f56232pX.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.i.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13234i.this.f56229pW.mAdTemplate, 2, ViewOnClickListenerC13234i.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }

    private void notifyAdClick() {
        this.f56229pW.f56230pD.mo60776l(this.mDetailVideoView);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f56285qp = MotionEvent.obtain(motionEvent);
        } else if (action == 1 || action == 3) {
            if (C15572b.m71065a(this.f56285qp, motionEvent)) {
                C13224b c13224b = this.f56229pW;
                if (c13224b.f56234qc && (motionEvent2 = this.f56285qp) != null && C15572b.m71066a(motionEvent2, motionEvent, c13224b.mAdTemplate)) {
                    m60692m(view);
                }
                z = true;
            }
            this.f56285qp = null;
        }
        return z;
    }

    /* JADX INFO: renamed from: m */
    private void m60692m(View view) {
        if (view == this.mDetailVideoView) {
            m60691fL();
            notifyAdClick();
        }
    }

    /* JADX INFO: renamed from: fL */
    private void m60691fL() {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.f56229pW.mAdTemplate).m63229b(this.f56229pW.mApkDownloadHelper).m63198D(this.f56229pW.f56232pX.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.b.i.3
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13234i.this.f56229pW.mAdTemplate, 153, ViewOnClickListenerC13234i.this.f56229pW.f56231pR.getTouchCoords());
            }
        }));
    }
}
