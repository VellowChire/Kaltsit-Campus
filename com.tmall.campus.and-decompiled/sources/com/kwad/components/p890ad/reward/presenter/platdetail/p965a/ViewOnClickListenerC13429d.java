package com.kwad.components.p890ad.reward.presenter.platdetail.p965a;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p953m.InterfaceC13340c;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15622j;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13429d extends C13385b implements View.OnClickListener {

    /* JADX INFO: renamed from: kE */
    private ImageView f57440kE;

    /* JADX INFO: renamed from: zN */
    private ImageView f57442zN;

    /* JADX INFO: renamed from: kF */
    private C15622j.a f57441kF = new C15622j.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.1
        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeReleased() {
        }

        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeOccupied() {
            if (ViewOnClickListenerC13429d.this.f57440kE == null || C13256b.m60898hO()) {
                return;
            }
            ViewOnClickListenerC13429d.this.f57440kE.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.1.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13429d.this.f57440kE.setSelected(false);
                    ViewOnClickListenerC13429d.this.f57143uj.f56633sz.setAudioEnabled(false, false);
                }
            });
        }
    };

    /* JADX INFO: renamed from: zO */
    private InterfaceC13340c f57443zO = new InterfaceC13340c() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.2
        @Override // com.kwad.components.p890ad.reward.p953m.InterfaceC13340c
        /* JADX INFO: renamed from: jN */
        public final void mo61266jN() {
            ViewOnClickListenerC13429d.this.m61933jL();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57440kE = (ImageView) findViewById(C14385R.id.ksad_video_sound_switch);
        this.f57442zN = (ImageView) findViewById(C14385R.id.ksad_reward_deep_task_sound_switch);
        m61934jM();
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.m61057a(this.f57443zO);
        this.f57143uj.f56633sz.m61282a(this.f57441kF);
        m61932ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61932ds() {
        ImageView imageView;
        int i = 8;
        if (m61538iN()) {
            this.f57440kE.setVisibility(8);
            imageView = this.f57442zN;
        } else {
            this.f57440kE.setVisibility(C13290g.m61016T(this.mAdTemplate) ? 8 : 0);
            imageView = this.f57442zN;
            if (C13290g.m61016T(this.mAdTemplate)) {
                i = 0;
            }
        }
        imageView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jL */
    public void m61933jL() {
        C13290g c13290g = this.f57143uj;
        KsVideoPlayConfig ksVideoPlayConfig = c13290g.mVideoPlayConfig;
        boolean zIsVideoSoundEnable = true;
        if (!c13290g.f56631sx && C13958a.m64675aO(getContext()).m64679wD()) {
            this.f57442zN.setSelected(true);
            this.f57143uj.m61080e(false, false);
            zIsVideoSoundEnable = false;
        } else if (ksVideoPlayConfig != null) {
            zIsVideoSoundEnable = ksVideoPlayConfig.isVideoSoundEnable();
            this.f57442zN.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.f57143uj.m61080e(ksVideoPlayConfig.isVideoSoundEnable(), ksVideoPlayConfig.isVideoSoundEnable());
        } else {
            this.f57442zN.setSelected(true);
            this.f57143uj.m61080e(true, true);
        }
        this.f57440kE.setSelected(zIsVideoSoundEnable);
        this.f57143uj.f56633sz.setAudioEnabled(zIsVideoSoundEnable, false);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61284b(this.f57441kF);
        this.f57143uj.m61073b(this.f57443zO);
    }

    /* JADX INFO: renamed from: jM */
    private void m61934jM() {
        this.f57440kE.setOnClickListener(this);
        this.f57442zN.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57440kE) {
            this.f57143uj.f56633sz.setAudioEnabled(!r0.isSelected(), true);
            this.f57440kE.setSelected(!r3.isSelected());
        } else {
            if (view == this.f57442zN) {
                this.f57143uj.f56633sz.setAudioEnabled(!r0.isSelected(), true);
                this.f57442zN.setSelected(!r3.isSelected());
            }
        }
    }
}
