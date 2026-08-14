package com.kwad.components.core.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.InterfaceC15177c;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.video.f */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C14005f extends ViewOnClickListenerC13995a implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: JA */
    private boolean f59418JA;
    private boolean anw;
    private boolean anx;

    /* JADX INFO: renamed from: bZ */
    private View f59419bZ;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f59420ca;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f59421cb;

    /* JADX INFO: renamed from: com.kwad.components.core.video.f$a */
    public interface a extends ViewOnClickListenerC13995a.c {
        void onVideoPlayError(int i, int i2);
    }

    public C14005f(Context context, AdTemplate adTemplate, @NonNull InterfaceC15177c interfaceC15177c) {
        super(context, adTemplate, interfaceC15177c);
        this.f59420ca = new HandlerC15610cc(this);
        this.f59421cb = new AtomicBoolean(true);
        this.f59418JA = false;
        this.anw = false;
        this.anx = false;
        this.f59419bZ = this;
    }

    public final void setShowLandingPage(boolean z) {
        this.anx = z;
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    /* JADX INFO: renamed from: xd */
    public final void mo64802xd() {
        super.mo64802xd();
        ImageView imageView = this.f59404qf;
        if (imageView != null) {
            imageView.setImageResource(C14385R.drawable.ksad_interstitial_video_play);
        }
        TextView textView = this.f59405qg;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    /* JADX INFO: renamed from: fI */
    public final void mo64800fI() {
        if (this.anw) {
            super.mo64800fI();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C14994c.m68254i("InterstitialVideoPlayerController", "onAttachedToWindow");
        m64889xI();
        m64887ae();
    }

    /* JADX INFO: renamed from: xI */
    private void m64889xI() {
        this.f59418JA = false;
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C14994c.m68254i("InterstitialVideoPlayerController", "onFinishTemporaryDetach");
        m64887ae();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C14994c.m68254i("InterstitialVideoPlayerController", "onStartTemporaryDetach");
        m64888af();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C14994c.m68254i("InterstitialVideoPlayerController", "onDetachedFromWindow");
        m64888af();
    }

    /* JADX INFO: renamed from: ae */
    private void m64887ae() {
        if (this.f59421cb.getAndSet(false)) {
            C14994c.m68254i("InterstitialVideoPlayerController", "onViewAttached");
            this.f59420ca.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: renamed from: af */
    private void m64888af() {
        if (this.f59421cb.getAndSet(true)) {
            return;
        }
        C14994c.m68254i("InterstitialVideoPlayerController", "onViewDetached");
        this.f59420ca.removeCallbacksAndMessages(null);
        release();
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    public final void release() {
        super.release();
        this.f59418JA = true;
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    public final void startPlay() {
        super.startPlay();
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    /* JADX INFO: renamed from: xj */
    public final void mo64807xj() {
        super.mo64807xj();
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (!this.f59418JA && message.what == 1) {
            if (this.anx) {
                this.f59420ca.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            if (C15609cb.m71322r(this.f59419bZ, 70)) {
                startPlay();
            } else {
                mo64807xj();
            }
            this.f59420ca.sendEmptyMessageDelayed(1, 500L);
        }
    }
}
