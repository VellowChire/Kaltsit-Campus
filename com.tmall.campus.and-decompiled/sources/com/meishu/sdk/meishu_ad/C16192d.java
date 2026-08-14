package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.d */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16192d implements RecyclerAdMediaListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SplashSkipView f60501b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16195e f60502c;

    public C16192d(C16195e c16195e, NormalMediaView normalMediaView, SplashSkipView splashSkipView) {
        this.f60502c = c16195e;
        this.f60500a = normalMediaView;
        this.f60501b = splashSkipView;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onProgressUpdate(long j, long j2) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoCompleted() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoError() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoLoaded() {
        C16195e c16195e = this.f60502c;
        C16276v.m72151a(c16195e.f60517f, (byte[]) null, c16195e.f60515d, false, (BaseAdSlot) c16195e.f60513b, c16195e.f60514c, c16195e.f60512a, this.f60500a);
        C16195e c16195e2 = this.f60502c;
        C16264c c16264c = c16195e2.f60514c;
        NormalMediaView normalMediaView = this.f60500a;
        c16264c.f60815d = normalMediaView;
        if (c16195e2.f60512a != null) {
            c16264c.setWidth(Integer.valueOf(normalMediaView.getMeishuVideoView().getMediaPlayer().getVideoWidth()));
            this.f60502c.f60514c.setHeight(Integer.valueOf(this.f60500a.getMeishuVideoView().getMediaPlayer().getVideoHeight()));
        }
        long jMin = Math.min(this.f60500a.getDuration(), AdSdk.adConfig().getSplashShowTime());
        if (this.f60502c.f60513b.f60825H != 1) {
            this.f60501b.setTotalTime((int) jMin);
        }
        if (this.f60502c.f60517f.f60876j) {
            try {
                this.f60500a.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoPause() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoResume() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoStart() {
    }
}
