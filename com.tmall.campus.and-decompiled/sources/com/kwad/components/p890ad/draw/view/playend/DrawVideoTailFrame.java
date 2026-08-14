package com.kwad.components.p890ad.draw.view.playend;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.p890ad.widget.AppScoreView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class DrawVideoTailFrame extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: dB */
    private KsDrawAd.AdInteractionListener f55343dB;

    /* JADX INFO: renamed from: en */
    @Nullable
    private KsAppDownloadListener f55344en;

    /* JADX INFO: renamed from: ev */
    private TextView f55345ev;

    /* JADX INFO: renamed from: gN */
    private AdBaseFrameLayout f55346gN;

    /* JADX INFO: renamed from: gO */
    private ImageView f55347gO;

    /* JADX INFO: renamed from: gP */
    private ViewGroup f55348gP;

    /* JADX INFO: renamed from: gQ */
    private ImageView f55349gQ;

    /* JADX INFO: renamed from: gR */
    private AppScoreView f55350gR;

    /* JADX INFO: renamed from: gS */
    private TextView f55351gS;

    /* JADX INFO: renamed from: gT */
    private TextView f55352gT;

    /* JADX INFO: renamed from: gU */
    private DrawDownloadProgressBar f55353gU;

    /* JADX INFO: renamed from: gV */
    private ViewGroup f55354gV;

    /* JADX INFO: renamed from: gW */
    private TextView f55355gW;

    /* JADX INFO: renamed from: gX */
    private TextView f55356gX;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;
    private KsLogoView mLogoView;

    public DrawVideoTailFrame(@NonNull Context context) {
        super(context);
        m59518B(context);
    }

    public DrawVideoTailFrame(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m59518B(context);
    }

    public DrawVideoTailFrame(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m59518B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59518B(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_draw_video_tailframe, this);
        this.f55347gO = (ImageView) findViewById(C14385R.id.ksad_video_cover);
        this.f55348gP = (ViewGroup) findViewById(C14385R.id.ksad_app_container);
        this.f55349gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f55345ev = (TextView) findViewById(C14385R.id.ksad_app_name);
        this.f55350gR = (AppScoreView) findViewById(C14385R.id.ksad_app_score);
        this.f55351gS = (TextView) findViewById(C14385R.id.ksad_app_download_count);
        this.f55352gT = (TextView) findViewById(C14385R.id.ksad_app_ad_desc);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(C14385R.id.ksad_app_download_btn);
        this.f55353gU = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(15);
        this.f55354gV = (ViewGroup) findViewById(C14385R.id.ksad_h5_container);
        this.f55355gW = (TextView) findViewById(C14385R.id.ksad_h5_ad_desc);
        this.f55356gX = (TextView) findViewById(C14385R.id.ksad_h5_open_btn);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_draw_tailframe_logo);
    }

    /* JADX INFO: renamed from: n */
    public final void m59525n(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = C15132a.m68872bb(adInfoM69168eO);
        String str = materialFeatureM68872bb.coverUrl;
        this.mLogoView.m65454bl(adTemplate);
        if (!TextUtils.isEmpty(str)) {
            int i = materialFeatureM68872bb.width;
            int i2 = materialFeatureM68872bb.height;
            if (i > 0 && i > i2) {
                int screenWidth = C14445a.getScreenWidth(getContext());
                if (getWidth() != 0) {
                    screenWidth = getWidth();
                }
                int i3 = (int) (screenWidth * (i2 / i));
                ViewGroup.LayoutParams layoutParams = this.f55347gO.getLayoutParams();
                layoutParams.width = screenWidth;
                layoutParams.height = i3;
            }
            KSImageLoader.loadImage(this.f55347gO, str, this.mAdTemplate);
        }
        if (C15132a.m68802aL(this.mAdInfo)) {
            KSImageLoader.loadAppIcon(this.f55349gQ, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, 11);
            this.f55345ev.setText(C15132a.m68792aB(this.mAdInfo));
            float fM68797aG = C15132a.m68797aG(this.mAdInfo);
            if (fM68797aG >= 3.0f) {
                this.f55350gR.setScore(fM68797aG);
                this.f55350gR.setVisibility(0);
            }
            this.f55351gS.setText(C15132a.m68796aF(this.mAdInfo));
            this.f55352gT.setText(C15132a.m68791aA(this.mAdInfo));
            this.f55348gP.setVisibility(0);
            this.f55354gV.setVisibility(8);
        } else {
            this.f55355gW.setText(C15132a.m68791aA(this.mAdInfo));
            this.f55356gX.setText(C15132a.m68801aK(this.mAdInfo));
            this.f55348gP.setVisibility(8);
            this.f55354gV.setVisibility(0);
        }
        this.f55353gU.setOnClickListener(this);
        setOnClickListener(this);
    }

    public void setApkDownloadHelper(@Nullable C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
    }

    public void setAdBaseFrameLayout(AdBaseFrameLayout adBaseFrameLayout) {
        this.f55346gN = adBaseFrameLayout;
    }

    /* JADX INFO: renamed from: cc */
    public final void m59524cc() {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            KsAppDownloadListener ksAppDownloadListener = this.f55344en;
            if (ksAppDownloadListener != null) {
                c13609d.m63304d(ksAppDownloadListener);
                return;
            }
            KsAppDownloadListener appDownloadListener = getAppDownloadListener();
            this.f55344en = appDownloadListener;
            this.mApkDownloadHelper.m63299b(appDownloadListener);
        }
    }

    public final void release() {
        KsAppDownloadListener ksAppDownloadListener;
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (ksAppDownloadListener = this.f55344en) == null) {
            return;
        }
        c13609d.m63302c(ksAppDownloadListener);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        return new AbstractC15004a() { // from class: com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                DrawVideoTailFrame.this.f55353gU.m59407e(C15132a.m68801aK(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.f55353gU.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                DrawVideoTailFrame.this.f55353gU.m59407e(i + "%", i);
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                super.onPaused(i);
                DrawVideoTailFrame.this.f55353gU.m59407e(C15132a.m68777Nx(), i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                DrawVideoTailFrame.this.f55353gU.m59407e(C15132a.m68907cK(DrawVideoTailFrame.this.mAdTemplate), DrawVideoTailFrame.this.f55353gU.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                DrawVideoTailFrame.this.f55353gU.m59407e(C15132a.m68801aK(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.f55353gU.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                DrawVideoTailFrame.this.f55353gU.m59407e(C15132a.m68822af(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.f55353gU.getMax());
            }
        };
    }

    public void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f55343dB = adInteractionListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(view == this.f55353gU ? 1 : 3).m63221as(view == this.f55353gU).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (DrawVideoTailFrame.this.f55343dB != null) {
                    DrawVideoTailFrame.this.f55343dB.onAdClicked();
                }
                C14552c.m67123a(DrawVideoTailFrame.this.mAdTemplate, 2, DrawVideoTailFrame.this.f55346gN.getTouchCoords());
            }
        }));
    }
}
