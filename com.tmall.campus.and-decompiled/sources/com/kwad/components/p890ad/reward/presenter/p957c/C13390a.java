package com.kwad.components.p890ad.reward.presenter.p957c;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.video.C14009j;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13337m;
import com.kwad.components.p890ad.reward.model.EcOrderCardStyle;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13390a extends C13385b {

    /* JADX INFO: renamed from: cv */
    private List<Integer> f57162cv;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: wO */
    private C14012m f57167wO;

    /* JADX INFO: renamed from: yn */
    private final C14009j f57169yn = new C14009j();

    /* JADX INFO: renamed from: te */
    private long f57166te = 0;

    /* JADX INFO: renamed from: jk */
    private Handler f57164jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: yo */
    private boolean f57170yo = true;

    /* JADX INFO: renamed from: eV */
    private volatile boolean f57163eV = false;

    /* JADX INFO: renamed from: yp */
    private Runnable f57171yp = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C13390a.this.f57169yn.m64908xS()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - C13390a.this.f57169yn.m64910xU();
                int iM64911xV = C13390a.this.f57169yn.m64909xT().m64911xV();
                C13390a.this.f57143uj.m61049a(jElapsedRealtime, C13390a.this.f57169yn.m64909xT().m64912xW(), iM64911xV);
            } else if (C13390a.this.f57170yo) {
                C13390a.this.f57143uj.m61049a(5000L, 5000L, 1);
            }
            C13823a.m64115vL().m64129bf(C13390a.this.mAdTemplate);
        }
    };

    /* JADX INFO: renamed from: wP */
    private C14012m f57168wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.c.a.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            C13390a.this.m61608iT();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13390a.this.m61586c(j2);
            C13390a.this.f57166te = j2;
            C13390a.this.f57169yn.m64907xR();
            C13390a.m61582a(C13390a.this, false);
            C13390a.this.f57143uj.f56638te = j2;
            if (C13390a.this.f57163eV) {
                return;
            }
            C13390a.m61585b(C13390a.this, true);
            C13823a.m64115vL().m64118a(C13390a.this.mAdTemplate, System.currentTimeMillis(), 1);
            C13350d.m61353b(C13390a.this.f57143uj.f56619sO, C13390a.this.mAdTemplate, C13390a.this.f57143uj.mPageEnterTime);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13390a.this.m61609jn();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            C13390a.this.f57169yn.m64907xR();
        }
    };

    /* JADX INFO: renamed from: kf */
    private C14012m f57165kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.c.a.3
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13390a.this.m61609jn();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13390a.this.m61586c(j2);
            C13390a.this.f57166te = j2;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            C13390a.this.f57169yn.m64907xR();
            C13390a.m61582a(C13390a.this, false);
            if (C13390a.this.f57163eV) {
                return;
            }
            C13390a.m61585b(C13390a.this, true);
            C13823a.m64115vL().m64118a(C13390a.this.mAdTemplate, System.currentTimeMillis(), 1);
            C13350d.m61353b(C13390a.this.f57143uj.f56619sO, C13390a.this.mAdTemplate, C13390a.this.f57143uj.mPageEnterTime);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            super.onMediaPlayError(i, i2);
            C13350d.m61344a(C13390a.this.f57143uj.f56619sO, C13390a.this.f57143uj.mAdTemplate, C13390a.this.f57143uj.f56647tn, i, i2);
            C13349c.m61331c(C13390a.this.f57143uj.f56619sO, C13390a.this.mAdTemplate);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            C13390a.this.f57169yn.m64907xR();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
        public final void onVideoPlayBufferingPaused() {
            super.onVideoPlayBufferingPaused();
            C13390a.this.f57169yn.m64906xQ();
            C13390a.this.f57164jk.removeCallbacks(C13390a.this.f57171yp);
            C13390a.this.f57164jk.postDelayed(C13390a.this.f57171yp, 5000L);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
        public final void onVideoPlayBufferingPlaying() {
            super.onVideoPlayBufferingPlaying();
            C13390a.this.f57169yn.m64906xQ();
            C13390a.this.f57164jk.removeCallbacks(C13390a.this.f57171yp);
            C13390a.this.f57164jk.postDelayed(C13390a.this.f57171yp, 5000L);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            C13390a.this.m61608iT();
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61582a(C13390a c13390a, boolean z) {
        c13390a.f57170yo = false;
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m61585b(C13390a c13390a, boolean z) {
        c13390a.f57163eV = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f57162cv = C15132a.m68892bv(adInfoM69168eO);
        if (this.f57143uj.f56633sz.m61287ls()) {
            this.f57167wO = this.f57168wP;
        } else {
            this.f57167wO = this.f57165kf;
        }
        this.f57143uj.f56633sz.m61281a(this.f57167wO);
        this.f57164jk.postDelayed(this.f57171yp, 5000L);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57164jk.removeCallbacksAndMessages(null);
        this.f57143uj.f56633sz.m61283b(this.f57167wO);
        C14009j.a aVarM64909xT = this.f57169yn.m64909xT();
        C13823a.m64115vL().m64119a(this.f57143uj.mAdTemplate, this.f57166te, aVarM64909xT.m64912xW(), aVarM64909xT.m64911xV());
    }

    /* JADX INFO: renamed from: iT */
    public final void m61608iT() {
        C13290g c13290g = this.f57143uj;
        if (!c13290g.f56619sO || !c13290g.f56624sT) {
            C14552c.m67175g(this.mAdTemplate, c13290g.mReportExtData);
        }
        this.f57169yn.m64907xR();
    }

    /* JADX INFO: renamed from: jn */
    public final void m61609jn() {
        this.f57163eV = false;
        EcOrderCardStyle ecOrderCardStyleCreateFromAdInfo = EcOrderCardStyle.createFromAdInfo(this.mAdInfo);
        C14554b c14554b = new C14554b();
        if (ecOrderCardStyleCreateFromAdInfo != null) {
            C14543a.a aVar = new C14543a.a();
            aVar.aLl = String.valueOf(ecOrderCardStyleCreateFromAdInfo.getValue());
            c14554b.m67223b(aVar);
        }
        if (!this.mAdTemplate.mPvReported) {
            checkExposure();
        }
        C13302b.m61172a(true, this.mAdTemplate, null, c14554b);
        C14552c.m67174f(this.mAdTemplate, this.f57143uj.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m61586c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f57162cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.f57162cv) {
            if (iCeil >= num.intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, this.f57143uj.mReportExtData);
                this.f57162cv.remove(num);
                return;
            }
        }
    }

    private void checkExposure() {
        AdInfo adInfo = this.mAdInfo;
        long j = adInfo.adRewardInfo.callBackStrategyInfo.impressionCheckMs;
        if (j <= 0 || C15132a.m68827ak(adInfo) <= 5000) {
            return;
        }
        this.f57164jk.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.4
            @Override // java.lang.Runnable
            public final void run() {
                C13337m.m61251a(1, C13390a.this.f57143uj);
            }
        }, j);
    }
}
