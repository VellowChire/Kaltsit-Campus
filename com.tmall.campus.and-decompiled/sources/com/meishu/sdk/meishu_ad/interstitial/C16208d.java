package com.meishu.sdk.meishu_ad.interstitial;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.p1179ms.interstitial.C16478a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.d */
/* JADX INFO: compiled from: NativeInterstitialAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16208d extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f60556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16207c f60557b;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.d$a */
    /* JADX INFO: compiled from: NativeInterstitialAd.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Bitmap f60558a;

        public a(Bitmap bitmap) {
            this.f60558a = bitmap;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                C16208d.this.f60557b.f60549e = this.f60558a.getHeight();
                C16208d.this.f60557b.f60550f = this.f60558a.getWidth();
                C16208d c16208d = C16208d.this;
                C16207c c16207c = c16208d.f60557b;
                if (c16207c.f60549e > c16207c.f60550f) {
                    c16207c.f60548d = 2;
                }
                C16207c.m72069a(c16207c, c16208d.f60556a, c16207c.mo72070a().getAct_type());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C16208d(C16207c c16207c, Activity activity) {
        this.f60557b = c16207c;
        this.f60556a = activity;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.f60557b.mo72070a().getImageUrls()[0], new HashMap());
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (frameAtTime == null || jCurrentTimeMillis2 >= 1000) {
                C16207c c16207c = this.f60557b;
                C16207c.m72069a(c16207c, this.f60556a, c16207c.mo72070a().getAct_type());
            } else {
                SdkHandler.getInstance().runOnUiThread(new a(frameAtTime));
            }
        } catch (Throwable th) {
            InterfaceC16205a interfaceC16205a = this.f60557b.f60546b;
            if (interfaceC16205a != null) {
                ((C16478a) interfaceC16205a).onAdRenderFail("插屏视频渲染失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
            }
            th.printStackTrace();
        }
    }
}
