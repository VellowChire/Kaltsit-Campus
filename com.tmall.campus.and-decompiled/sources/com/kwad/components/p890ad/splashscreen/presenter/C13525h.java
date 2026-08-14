package com.kwad.components.p890ad.splashscreen.presenter;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.SplashPreloadManager;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.components.p890ad.splashscreen.presenter.playcard.SplashPlayDefaultInfoView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13525h extends C13514e {

    /* JADX INFO: renamed from: HE */
    private ImageView f57997HE;

    /* JADX INFO: renamed from: HF */
    private ImageView f57998HF;

    /* JADX INFO: renamed from: HI */
    private int f58001HI;

    /* JADX INFO: renamed from: HK */
    private long f58003HK;

    /* JADX INFO: renamed from: HL */
    private View f58004HL;

    /* JADX INFO: renamed from: HM */
    private ViewGroup f58005HM;

    /* JADX INFO: renamed from: HN */
    private SplashPlayDefaultInfoView f58006HN;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: HG */
    private boolean f57999HG = false;

    /* JADX INFO: renamed from: HH */
    private boolean f58000HH = false;

    /* JADX INFO: renamed from: HJ */
    private int f58002HJ = 1;

    /* JADX INFO: renamed from: HO */
    Runnable f58007HO = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.5
        @Override // java.lang.Runnable
        public final void run() {
            C13525h.this.m62533mH();
        }
    };

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f58004HL = findViewById(C14385R.id.ksad_splash_root_container);
        this.f57998HF = (ImageView) findViewById(C14385R.id.ksad_splash_background);
        this.f57997HE = (ImageView) findViewById(C14385R.id.ksad_splash_foreground);
        this.mAdInfo = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        this.f58005HM = (ViewGroup) findViewById(C14385R.id.ksad_splash_default_image_view_container);
        this.f58006HN = (SplashPlayDefaultInfoView) findViewById(C14385R.id.ksad_splash_default_image_view);
        this.f58001HI = C13501h.m62321aj(this.f57954HC.mAdTemplate) ? 2 : 1;
        String string = C15132a.m68871ba(this.mAdInfo).materialUrl;
        this.f57998HF.setVisibility(0);
        int i = C15132a.m68871ba(this.mAdInfo).source;
        m62532mG();
        if (getContext() != null) {
            SplashPreloadManager.m62243lZ();
            File fileM62240ae = SplashPreloadManager.m62240ae(this.mAdInfo.adPreloadInfo.preloadId);
            if (fileM62240ae != null && fileM62240ae.exists() && fileM62240ae.length() > 0) {
                this.f58002HJ = 2;
                string = Uri.fromFile(fileM62240ae).toString();
            }
            m62531l(string, i);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m62531l(String str, int i) {
        if (i == 0) {
            this.f57997HE.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f57997HE.setVisibility(0);
            KSImageLoader.loadImage(this.f57997HE, str, this.f57954HC.mAdTemplate, new AnonymousClass1());
        } else {
            this.f57998HF.setVisibility(0);
            if (C14969e.m68210a(C13488a.f57854Hm)) {
                m62519a(this.f57998HF, this.mAdInfo);
            } else {
                m62518a(this.f57998HF);
            }
            KSImageLoader.loadImage(this.f57998HF, str, this.f57954HC.mAdTemplate, new ImageLoadingListener() { // from class: com.kwad.components.ad.splashscreen.presenter.h.2
                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                    return false;
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingCancelled(String str2, View view) {
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingStarted(String str2, View view) {
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingFailed(String str2, View view, FailReason failReason) {
                    C13525h.this.m62533mH();
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
                    if (C14969e.m68210a(C13488a.f57855Hn)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C13505b.m62406mv();
                        C13525h c13525h = C13525h.this;
                        C13505b.m62371a(c13525h.f57954HC.mAdTemplate, 2, c13525h.f58001HI, C13525h.this.f58002HJ, jElapsedRealtime - C13525h.this.f58003HK, jElapsedRealtime - C13525h.this.f57954HC.mAdTemplate.showTime);
                    }
                    C13525h.this.m62534mI();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.h$1, reason: invalid class name */
    public class AnonymousClass1 implements ImageLoadingListener {
        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
            return false;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingCancelled(String str, View view) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingStarted(String str, View view) {
        }

        public AnonymousClass1() {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
            C13525h.this.m62533mH();
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, final DecodedResult decodedResult) {
            if (C14969e.m68210a(C13488a.f57855Hn)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C13505b.m62406mv();
                C13525h c13525h = C13525h.this;
                C13505b.m62371a(c13525h.f57954HC.mAdTemplate, 2, c13525h.f58001HI, C13525h.this.f58002HJ, jElapsedRealtime - C13525h.this.f58003HK, jElapsedRealtime - C13525h.this.f57954HC.mAdTemplate.showTime);
            }
            C13525h.this.m62534mI();
            C13525h.this.f57998HF.setVisibility(0);
            GlobalThreadPools.m69216NY().submit(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    final Bitmap bitmapStackBlur = BlurUtils.stackBlur(decodedResult.mBitmap, 20, false);
                    C13525h.this.f57998HF.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.1.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13525h.this.f57998HF.setImageDrawable(new BitmapDrawable(C13525h.this.getContext().getResources(), bitmapStackBlur));
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62519a(final ImageView imageView, final AdInfo adInfo) {
        ((FrameLayout) this.f57954HC.mRootContainer.findViewById(C14385R.id.splash_play_card_view)).setClipChildren(false);
        final AdInfo.CutRuleInfo cutRuleInfoM68897cA = C15132a.m68897cA(adInfo);
        imageView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int height = imageView.getHeight();
                int width = imageView.getWidth();
                double d = C15132a.m68871ba(adInfo).width;
                AdInfo.CutRuleInfo cutRuleInfo = cutRuleInfoM68897cA;
                double d2 = cutRuleInfo.picHeight;
                double d3 = cutRuleInfo.viewTopMargin;
                double d4 = cutRuleInfo.safeAreaHeight;
                if (d2 <= 0.0d || d4 <= 0.0d) {
                    return;
                }
                double d5 = ((double) width) / d;
                double d6 = d3 / (d2 - d4);
                double d7 = d3 * d5;
                double d8 = (d2 * d5) - ((double) height);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                marginLayoutParams.topMargin = (int) (((d8 / 2.0d) - (d7 - (d7 - (d6 * d8)))) * 2.0d);
                imageView.setLayoutParams(marginLayoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m62518a(final ImageView imageView) {
        ((FrameLayout) this.f57954HC.mRootContainer.findViewById(C14385R.id.splash_play_card_view)).setClipChildren(false);
        imageView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                float width = imageView.getWidth() / 1080.0f;
                float f = ((width * 880.0f) * 1152.0f) / 880.0f;
                float f2 = width * 2340.0f;
                float height = imageView.getHeight();
                float f3 = (f2 - height) / 2.0f;
                float f4 = f2 - f;
                float f5 = (0.44107744f * f4) - f3;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                marginLayoutParams.topMargin = (int) (((((f4 * 0.5589225f) - f3) - f5) / 2.0f) - (height * 0.03f));
                imageView.setLayoutParams(marginLayoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: mG */
    private void m62532mG() {
        if (C14969e.m68210a(C13488a.f57855Hn)) {
            this.f58003HK = SystemClock.elapsedRealtime();
            C13505b.m62406mv();
            C13505b.m62405k(this.f57954HC.mAdTemplate, 2, this.f58001HI);
            C15599by.runOnUiThreadDelay(this.f58007HO, C14969e.m68205a(C13488a.f57856Ho));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mH */
    public void m62533mH() {
        if (this.f57999HG) {
            return;
        }
        if (C14969e.m68210a(C13488a.f57855Hn)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C13505b.m62406mv();
            AdTemplate adTemplate = this.f57954HC.mAdTemplate;
            C13505b.m62390b(adTemplate, 2, this.f58001HI, this.f58002HJ, jElapsedRealtime - this.f58003HK, jElapsedRealtime - adTemplate.showTime);
        }
        this.f57999HG = true;
        this.f58004HL.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.6
            @Override // java.lang.Runnable
            public final void run() {
                C13525h.this.f58005HM.setVisibility(0);
                C13525h.this.f58006HN.m62660a(C13525h.this.f57954HC.mAdTemplate, C14445a.px2dip(C13525h.this.getContext(), C13525h.this.f58004HL.getHeight()) / 414.0f);
            }
        });
        this.f57997HE.setVisibility(8);
        this.f57998HF.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m62534mI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mI */
    public void m62534mI() {
        if (this.f58000HH) {
            return;
        }
        this.f58000HH = true;
        if (C14969e.m68210a(C13488a.f57855Hn)) {
            C15599by.m71278b(this.f58007HO);
        }
    }
}
