package com.kwad.components.p890ad.p894c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.video.p1038a.AbstractC13996a;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.InterfaceC15177c;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.ad.c.e */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C13052e extends ViewOnClickListenerC13995a implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: bZ */
    private View f55044bZ;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f55045ca;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f55046cb;

    /* JADX INFO: renamed from: cc */
    private boolean f55047cc;

    /* JADX INFO: renamed from: cd */
    private boolean f55048cd;

    /* JADX INFO: renamed from: ce */
    private final KsAdVideoPlayConfig f55049ce;

    public C13052e(Context context, AdTemplate adTemplate, @NonNull InterfaceC15177c interfaceC15177c, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(context, adTemplate, interfaceC15177c);
        this.f55045ca = new HandlerC15610cc(this);
        this.f55046cb = new AtomicBoolean(true);
        this.f55048cd = true;
        this.f55044bZ = this;
        this.f55049ce = ksAdVideoPlayConfig;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C14994c.m68254i("BannerVideoPlayerController", "onAttachedToWindow");
        m59162ae();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C14994c.m68254i("BannerVideoPlayerController", "onFinishTemporaryDetach");
        m59162ae();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C14994c.m68254i("BannerVideoPlayerController", "onStartTemporaryDetach");
        m59163af();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C14994c.m68254i("BannerVideoPlayerController", "onDetachedFromWindow");
        m59163af();
    }

    /* JADX INFO: renamed from: ae */
    private void m59162ae() {
        if (this.f55046cb.getAndSet(false)) {
            C14994c.m68254i("BannerVideoPlayerController", "onViewAttached");
            this.f55045ca.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: renamed from: af */
    private void m59163af() {
        if (this.f55046cb.getAndSet(true)) {
            return;
        }
        C14994c.m68254i("BannerVideoPlayerController", "onViewDetached");
        this.f55045ca.removeCallbacksAndMessages(null);
        if (this.f55048cd) {
            release();
        } else {
            this.aZI.pause();
        }
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (!this.amd && message.what == 1) {
            if (C15609cb.m71322r(this.f55044bZ, 30)) {
                if (!this.f55047cc) {
                    startPlay();
                }
            } else {
                mo64807xj();
            }
            this.f55045ca.sendEmptyMessageDelayed(1, 500L);
        }
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    public final void startPlay() {
        if (this.aZI.isIdle()) {
            AbstractC13996a abstractC13996a = this.ams;
            if (abstractC13996a != null) {
                abstractC13996a.onStart();
            }
            if (!C15562aq.isNetworkConnected(this.mContext)) {
                m64803xe();
                return;
            }
            m64804xf();
            if (this.amd) {
                m64806xi();
                this.aZI.start();
                return;
            }
            if (m59164ag()) {
                m64806xi();
                this.aZI.start();
                return;
            } else {
                if (this.amb) {
                    m64806xi();
                    this.aZI.start();
                    return;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(60, 60);
                layoutParams.addRule(13, -1);
                this.f59405qg.setVisibility(8);
                this.f59404qf.setLayoutParams(layoutParams);
                m64805xg();
                return;
            }
        }
        if (this.aZI.isPaused() || this.aZI.mo69322OO()) {
            m64806xi();
            this.aZI.restart();
        }
    }

    /* JADX INFO: renamed from: ag */
    private boolean m59164ag() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f55049ce;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return C15562aq.isNetworkConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return C15562aq.isWifiConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                if (kSAdVideoPlayConfigImpl.isDataFlowAutoStart()) {
                    return C15562aq.isNetworkConnected(this.mContext);
                }
                return C15562aq.isWifiConnected(this.mContext);
            }
        }
        if (C15132a.m68932cf(this.mAdInfo)) {
            return C15562aq.isNetworkConnected(this.mContext);
        }
        if (C15132a.m68933cg(this.mAdInfo)) {
            return C15562aq.isWifiConnected(this.mContext);
        }
        return false;
    }
}
