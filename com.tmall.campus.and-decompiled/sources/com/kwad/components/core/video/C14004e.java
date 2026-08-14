package com.kwad.components.core.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.p1038a.AbstractC13996a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.InterfaceC15177c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import com.kwad.sdk.wrapper.C15668m;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.video.e */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C14004e extends ViewOnClickListenerC13995a implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: bZ */
    private View f59412bZ;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f59413ca;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f59414cb;

    /* JADX INFO: renamed from: cc */
    private boolean f59415cc;

    /* JADX INFO: renamed from: cd */
    private boolean f59416cd;

    /* JADX INFO: renamed from: ce */
    private final KsAdVideoPlayConfig f59417ce;

    public C14004e(Context context, AdTemplate adTemplate, @NonNull InterfaceC15177c interfaceC15177c, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(context, adTemplate, interfaceC15177c);
        this.f59413ca = new HandlerC15610cc(this);
        this.f59414cb = new AtomicBoolean(true);
        this.f59416cd = true;
        this.f59412bZ = this;
        this.f59417ce = ksAdVideoPlayConfig;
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
        C14994c.m68254i("FeedVideoPlayerController", "onAttachedToWindow");
        m64879ae();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C14994c.m68254i("FeedVideoPlayerController", "onFinishTemporaryDetach");
        m64879ae();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C14994c.m68254i("FeedVideoPlayerController", "onStartTemporaryDetach");
        m64882af();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C14994c.m68254i("FeedVideoPlayerController", "onDetachedFromWindow");
        m64882af();
    }

    /* JADX INFO: renamed from: ae */
    private void m64879ae() {
        if (this.f59414cb.getAndSet(false)) {
            C14994c.m68254i("FeedVideoPlayerController", "onViewAttached");
            this.f59413ca.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: renamed from: af */
    public final void m64882af() {
        if (this.f59414cb.getAndSet(true)) {
            return;
        }
        C14994c.m68254i("FeedVideoPlayerController", "onViewDetached");
        this.f59413ca.removeCallbacksAndMessages(null);
        if (this.f59416cd) {
            release();
        } else {
            this.aZI.pause();
        }
    }

    /* JADX INFO: renamed from: xD */
    public final void m64883xD() {
        this.f59413ca.removeCallbacksAndMessages(null);
        if (this.f59416cd) {
            release();
        } else {
            this.aZI.pause();
        }
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (!this.amd && message.what == 1) {
            if (C15609cb.m71322r(this.f59412bZ, 30)) {
                if (!this.f59415cc) {
                    startPlay();
                }
            } else {
                mo64807xj();
            }
            this.f59413ca.sendEmptyMessageDelayed(1, 500L);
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
            } else if (m64880ag()) {
                m64806xi();
                this.aZI.start();
                return;
            } else if (this.amb) {
                m64806xi();
                this.aZI.start();
                return;
            } else {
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
    private boolean m64880ag() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f59417ce;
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
        if (C15132a.m68936cj(this.mAdInfo)) {
            return C15562aq.isNetworkConnected(this.mContext);
        }
        if (C15132a.m68937ck(this.mAdInfo)) {
            return C15562aq.isWifiConnected(this.mContext);
        }
        return false;
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a
    /* JADX INFO: renamed from: fI */
    public final void mo64800fI() {
        try {
            View viewInflate = C15668m.inflate(this.mContext, C14385R.layout.ksad_feed_video_palyer_controller, null);
            this.amt = viewInflate;
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C14385R.id.ksad_video_complete_app_container);
            this.f59400ED = (ImageView) this.amt.findViewById(C14385R.id.ksad_video_complete_app_icon);
            this.f59401EE = (TextView) this.amt.findViewById(C14385R.id.ksad_app_name);
            this.amp = (TextView) this.amt.findViewById(C14385R.id.ksad_app_download);
            KSImageLoader.loadAppIcon(this.f59400ED, C15136e.m69173eT(this.mAdTemplate), this.mAdTemplate, 12);
            this.f59401EE.setText(C15132a.m68945cs(this.mAdInfo));
            this.amp.setText(C15132a.m68801aK(this.mAdInfo));
            this.amo = linearLayout;
            this.f59400ED.setOnClickListener(this);
            this.f59401EE.setOnClickListener(this);
            this.amp.setOnClickListener(this);
            C13609d c13609d = new C13609d(this.mAdTemplate);
            this.mApkDownloadHelper = c13609d;
            c13609d.m63299b(this.amu);
            if (m64881xE()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f59400ED.getLayoutParams();
                layoutParams.width = C14445a.m66635a(this.mContext, 67.0f);
                layoutParams.height = C14445a.m66635a(this.mContext, 67.0f);
                this.f59400ED.setLayoutParams(layoutParams);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f59401EE.getLayoutParams();
                layoutParams2.topMargin = C14445a.m66635a(this.mContext, 10.0f);
                this.f59401EE.setLayoutParams(layoutParams2);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.amp.getLayoutParams();
                layoutParams3.topMargin = C14445a.m66635a(this.mContext, 26.0f);
                layoutParams3.height = C14445a.m66635a(this.mContext, 32.0f);
                layoutParams3.width = C14445a.m66635a(this.mContext, 72.0f);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#FE3666"));
                gradientDrawable.setCornerRadius(C14445a.m66635a(this.mContext, 8.0f));
                gradientDrawable.setShape(0);
                this.amp.setTextSize(2, 12.0f);
                this.amp.setLayoutParams(layoutParams3);
                this.amp.setBackground(gradientDrawable);
            }
            this.amo.setOnClickListener(this);
            this.amo.setVisibility(0);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: xE */
    private boolean m64881xE() {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.type != 21) {
            return false;
        }
        int i = adTemplate.defaultType;
        return i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: xF */
    public final void m64884xF() {
        this.aZI.pause();
        this.f59415cc = true;
    }

    /* JADX INFO: renamed from: xG */
    public final void m64885xG() {
        startPlay();
        this.f59415cc = false;
    }

    /* JADX INFO: renamed from: xH */
    public final void m64886xH() {
        this.f59415cc = false;
    }

    public final void setAutoRelease(boolean z) {
        this.f59416cd = z;
    }
}
