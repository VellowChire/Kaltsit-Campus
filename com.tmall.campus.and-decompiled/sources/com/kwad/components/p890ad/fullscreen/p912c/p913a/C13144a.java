package com.kwad.components.p890ad.fullscreen.p912c.p913a;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.HandlerC15610cc;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13144a extends C13385b implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: ca */
    private HandlerC15610cc f55690ca;

    /* JADX INFO: renamed from: kf */
    private C14012m f55691kf = new C14012m() { // from class: com.kwad.components.ad.fullscreen.c.a.a.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (C13144a.this.f55694kx) {
                return;
            }
            C13144a.this.f55690ca.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            if (!C13144a.this.f57143uj.f56633sz.m61287ls()) {
                C13144a.this.m59989a(j, j2);
                C13144a.this.f55695ky = j2;
            } else if (j2 > 800) {
                C13144a.this.f55695ky = j2;
                if (C13144a.this.f55695ky > j) {
                    C13144a.this.f55692kv.setVisibility(8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) C13144a.this.f55693kw.getLayoutParams();
                    marginLayoutParams.leftMargin = C14445a.m66635a(C13144a.this.getContext(), 0.0f);
                    C13144a.this.f55693kw.setLayoutParams(marginLayoutParams);
                }
                C13144a.this.m59989a(j, j2);
                C13144a.m59992a(C13144a.this, true);
            }
        }
    };

    /* JADX INFO: renamed from: kv */
    private TextView f55692kv;

    /* JADX INFO: renamed from: kw */
    private View f55693kw;

    /* JADX INFO: renamed from: kx */
    private boolean f55694kx;

    /* JADX INFO: renamed from: ky */
    private long f55695ky;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m59992a(C13144a c13144a, boolean z) {
        c13144a.f55694kx = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55692kv = (TextView) findViewById(C14385R.id.ksad_video_count_down);
        this.f55693kw = findViewById(C14385R.id.ksad_video_sound_switch);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f55690ca = new HandlerC15610cc(this);
        m59996ds();
        if (this.f57143uj.f56633sz.m61287ls()) {
            m59987R(30);
        }
    }

    /* JADX INFO: renamed from: ds */
    private void m59996ds() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f55692kv.setText(String.valueOf(C15132a.m68776N(adInfoM69168eO)));
        this.f55692kv.setVisibility(0);
        this.f57143uj.f56633sz.m61281a(this.f55691kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f55691kf);
        this.f55694kx = false;
        this.f55690ca.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m59989a(long j, long j2) {
        int i = (int) (((j - j2) / 1000.0f) + 0.5f);
        if (i <= 0) {
            i = 1;
        }
        m59987R(i);
    }

    /* JADX INFO: renamed from: R */
    private void m59987R(int i) {
        this.f55692kv.setText(String.valueOf(i));
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (message.what == 1) {
            if (this.f57143uj.m61096hh() || this.f57143uj.m61095hg()) {
                this.f55690ca.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            long j = this.f55695ky + 500;
            this.f55695ky = j;
            if (j > 30000) {
                this.f55692kv.setVisibility(8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f55693kw.getLayoutParams();
                marginLayoutParams.leftMargin = C14445a.m66635a(getContext(), 0.0f);
                this.f55693kw.setLayoutParams(marginLayoutParams);
                return;
            }
            m59989a(30000L, j);
            this.f55690ca.sendEmptyMessageDelayed(1, 500L);
        }
    }
}
