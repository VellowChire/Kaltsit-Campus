package com.kwad.components.p890ad.fullscreen.p912c.p913a;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15622j;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13146c extends C13385b implements View.OnClickListener {

    /* JADX INFO: renamed from: kE */
    private ImageView f55703kE;

    /* JADX INFO: renamed from: kF */
    private C15622j.a f55704kF = new C15622j.a() { // from class: com.kwad.components.ad.fullscreen.c.a.c.1
        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeReleased() {
        }

        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeOccupied() {
            if (ViewOnClickListenerC13146c.this.f55703kE == null || C13256b.m60898hO()) {
                return;
            }
            ViewOnClickListenerC13146c.this.f55703kE.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.c.a.c.1.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13146c.this.f55703kE.setSelected(false);
                    ViewOnClickListenerC13146c.this.f57143uj.f56633sz.setAudioEnabled(false, false);
                }
            });
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_video_sound_switch);
        this.f55703kE = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m60008ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m60008ds() {
        this.f55703kE.setVisibility(0);
        C13290g c13290g = this.f57143uj;
        KsVideoPlayConfig ksVideoPlayConfig = c13290g.mVideoPlayConfig;
        if (!c13290g.f56631sx && C13958a.m64675aO(getContext()).m64679wD()) {
            this.f55703kE.setSelected(false);
            this.f57143uj.m61080e(false, false);
        } else if (ksVideoPlayConfig != null) {
            this.f55703kE.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.f57143uj.m61080e(ksVideoPlayConfig.isVideoSoundEnable(), ksVideoPlayConfig.isVideoSoundEnable());
        } else {
            this.f55703kE.setSelected(true);
            this.f57143uj.m61080e(true, true);
        }
        this.f57143uj.f56633sz.m61282a(this.f55704kF);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61284b(this.f55704kF);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f55703kE) {
            this.f57143uj.f56633sz.setAudioEnabled(!r0.isSelected(), true);
            this.f55703kE.setSelected(!r3.isSelected());
        }
    }
}
