package com.meishu.sdk.meishu_ad;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.gson.Gson;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16098l1;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.meishu_ad.view.MeishuVideoCahceTextureView;
import com.meishu.sdk.meishu_ad.view.player.C16288c;
import com.meishu.sdk.platform.p1179ms.recycler.C16485b;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16185a0 implements InterfaceC15949h<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60467b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MeishuSplashRootView f60468c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC16262a f60469d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f60470e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f60471f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f60472g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f60473h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AtomicBoolean f60474i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ImageView f60475j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C15950i f60476k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C16276v f60477l;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a0$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a implements InterfaceC16228a {
        public a(C16185a0 c16185a0) {
        }

        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onADExposure() {
        }

        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public /* bridge */ /* synthetic */ void onADLoaded(List<InterfaceC16229b> list) {
        }

        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onAdRenderFail(String str, int i) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a0$b */
    /* JADX INFO: compiled from: AdNative.java */
    public class b implements RecyclerAdMediaListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NormalMediaView f60478a;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a0$b$a */
        /* JADX INFO: compiled from: AdNative.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                b.this.f60478a.m72092d();
                View adView = C16185a0.this.f60466a.getAdView();
                if (adView != null) {
                    ViewParent parent = adView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(adView);
                    }
                }
            }
        }

        public b(NormalMediaView normalMediaView) {
            this.f60478a = normalMediaView;
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onProgressUpdate(long j, long j2) {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoCompleted() {
            C16185a0 c16185a0 = C16185a0.this;
            C16264c c16264c = c16185a0.f60466a;
            c16264c.f60818g = true;
            if (c16185a0.f60467b.f60825H == 1 && c16264c.f60819h) {
                new Handler(Looper.getMainLooper()).postDelayed(new a(), 4000L);
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoError() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoLoaded() {
            C16185a0.this.f60474i.get();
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

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a0$c */
    /* JADX INFO: compiled from: AdNative.java */
    public class c extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f60481a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f60482b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CountDownLatch f60483c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ NormalMediaView f60484d;

        public c(Object obj, String str, CountDownLatch countDownLatch, NormalMediaView normalMediaView) {
            this.f60481a = obj;
            this.f60482b = str;
            this.f60483c = countDownLatch;
            this.f60484d = normalMediaView;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            Bitmap videoThumb = null;
            if (this.f60481a instanceof MediaPlayer) {
                String str = this.f60482b;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        File fileM71674a = C15948g.m71674a(str, (String) null);
                        File fileM71674a2 = C15948g.m71674a(str, "temp");
                        File fileM71674a3 = C15948g.m71674a(str, "last_meta_temp");
                        if (fileM71674a.exists()) {
                            videoThumb = C16079f0.m71886b(fileM71674a.getAbsolutePath());
                            StringBuilder sb = new StringBuilder();
                            sb.append("getFirstFramePicture :");
                            sb.append(videoThumb != null);
                            LogUtil.m71801d("CacheMediaPlayerHelper", sb.toString());
                        }
                        if (videoThumb == null && C16288c.m72189a(fileM71674a2) > 0 && C16288c.m72189a(fileM71674a3) == 0) {
                            videoThumb = C16079f0.m71886b(fileM71674a2.getAbsolutePath());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("getFirstFramePicture temp :");
                            sb2.append(videoThumb != null);
                            LogUtil.m71801d("CacheMediaPlayerHelper", sb2.toString());
                        }
                        if (videoThumb == null && C16288c.m72189a(fileM71674a2) > 0 && C16288c.m72189a(fileM71674a3) > 0) {
                            videoThumb = C16079f0.m71886b(str);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("getFirstFramePicture temp2 :");
                            sb3.append(videoThumb != null);
                            LogUtil.m71801d("CacheMediaPlayerHelper", sb3.toString());
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (videoThumb == null && !TextUtils.isEmpty(C16185a0.this.f60467b.getVideo_cover())) {
                    C16185a0.this.f60476k.m71670b(C15841R.id.ms_splash_image_bg).m71668a(C16185a0.this.f60467b.getVideo_cover(), true);
                    this.f60483c.countDown();
                    return;
                }
            }
            if (videoThumb == null) {
                videoThumb = this.f60484d.getVideoThumb();
            }
            C16185a0 c16185a0 = C16185a0.this;
            CountDownLatch countDownLatch = this.f60483c;
            c16185a0.getClass();
            if (videoThumb != null) {
                SdkHandler.getInstance().runOnUiThread(new C16187b0(c16185a0, videoThumb, countDownLatch));
            } else {
                countDownLatch.countDown();
            }
        }
    }

    public C16185a0(C16276v c16276v, C16264c c16264c, C16265d c16265d, MeishuSplashRootView meishuSplashRootView, InterfaceC16262a interfaceC16262a, View view, int i, int i2, boolean z, AtomicBoolean atomicBoolean, ImageView imageView, C15950i c15950i) {
        this.f60477l = c16276v;
        this.f60466a = c16264c;
        this.f60467b = c16265d;
        this.f60468c = meishuSplashRootView;
        this.f60469d = interfaceC16262a;
        this.f60470e = view;
        this.f60471f = i;
        this.f60472g = i2;
        this.f60473h = z;
        this.f60474i = atomicBoolean;
        this.f60475j = imageView;
        this.f60476k = c15950i;
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    /* JADX INFO: renamed from: a */
    public void mo71665a(String str, Object obj, boolean z) {
        boolean z2 = obj instanceof MediaPlayer;
        if (!z2 && !(obj instanceof File)) {
            try {
                C16110p1.m71954b(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "加载失败");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                C16110p1.m71955c(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "加载失败 cid:" + this.f60467b.getCid());
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        File file = obj instanceof File ? (File) obj : null;
        if (file != null && file.length() >= C16091j0.m71921a()) {
            try {
                C16110p1.m71954b(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "加载失败");
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                C16110p1.m71955c(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "加载失败 cid:" + this.f60467b.getCid());
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            this.f60477l.f60887u = 2;
            return;
        }
        try {
            C16110p1.m71955c(this.f60466a.f60813b.getEventUrl(), 200, "加载成功");
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        if (this.f60477l.f60877k) {
            return;
        }
        this.f60477l.f60882p = System.currentTimeMillis();
        this.f60477l.f60887u = 1;
        SplashSkipView splashSkipViewM72161a = this.f60477l.m72161a(this.f60466a, this.f60468c, this.f60469d, this.f60470e, true);
        NormalMediaView normalMediaView = new NormalMediaView(this.f60477l.f60867a, z2);
        if (z2) {
            if (!(normalMediaView.getMeishuVideoView() instanceof MeishuVideoCahceTextureView)) {
                LogUtil.m71802e("AdNative", "update MediaPlayer error.");
                this.f60477l.m72164a(this.f60469d, "splash video load error", ErrorCodeUtil.RES_LOAD_ERROR);
                return;
            } else {
                normalMediaView.setVideoPath(str);
                ((MeishuVideoCahceTextureView) normalMediaView.getMeishuVideoView()).setMediaPlayer((MediaPlayer) obj);
            }
        }
        C16098l1.m71928a(this.f60467b, 1, z);
        normalMediaView.setConfigWidth(this.f60467b.f60687a);
        normalMediaView.setConfigHeight(this.f60467b.f60688b);
        normalMediaView.setContainerWidth(this.f60471f);
        normalMediaView.setContainerHeight(this.f60472g);
        normalMediaView.setPlayOnce(true);
        normalMediaView.m72095g();
        if (!this.f60473h) {
            normalMediaView.m72098j();
        }
        normalMediaView.setIsEyes(this.f60467b.f60825H);
        normalMediaView.setUseTransform(false);
        if (AdSdk.adConfig().showLogo()) {
            normalMediaView.setFromLogo(this.f60467b.getFromLogo());
            normalMediaView.setFromLogoVisibility(0);
        } else {
            normalMediaView.setFromLogoVisibility(8);
            normalMediaView.setFromLogo(null);
        }
        normalMediaView.setAdListener(new a(this));
        RelativeLayout relativeLayout = (RelativeLayout) this.f60468c.findViewById(C15841R.id.ms_splash_video);
        relativeLayout.setVisibility(0);
        int scale_type = this.f60467b.getScale_type();
        if (scale_type != -1 && scale_type == 9) {
            normalMediaView.setDisplayMode(2);
            relativeLayout.addView(normalMediaView, -1, -1);
        } else {
            normalMediaView.setDisplayMode(1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13, -1);
            relativeLayout.addView(normalMediaView, layoutParams);
        }
        this.f60466a.f60815d = normalMediaView;
        long jMin = Math.min(normalMediaView.getDuration(), AdSdk.adConfig().getSplashShowTime());
        if (this.f60467b.f60825H != 1) {
            splashSkipViewM72161a.setTotalTime((int) jMin);
        }
        Context context = this.f60477l.f60867a;
        normalMediaView.setNativeAdMediaListener(new C16485b(this.f60467b, new b(normalMediaView)));
        if ((file != null && file.getAbsolutePath().endsWith("m3u8")) || str.contains("m3u8")) {
            normalMediaView.setVideoPath(str);
        } else if (file != null) {
            normalMediaView.setVideoPath(file.getAbsolutePath());
        }
        try {
            Gson gson = new Gson();
            HashMap map = new HashMap();
            map.put("stepNum", 3);
            map.put("msg", "video succ");
            map.put("creativeType", Integer.valueOf(this.f60467b.getAdPatternType()));
            C16110p1.m71950a(this.f60466a.f60813b.getErrorUrl(), gson.toJson(map));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f60475j.setVisibility(0);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new c(obj, str, countDownLatch, normalMediaView));
        if (z2) {
            try {
                countDownLatch.await(400L, TimeUnit.MILLISECONDS);
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        }
        C16276v.m72152a(this.f60477l.f60865A != 1, this.f60469d, this.f60466a);
        this.f60477l.f60874h = true;
        C16276v.m72144a(this.f60467b);
        C16276v c16276v = this.f60477l;
        if (c16276v.f60872f != 1 || c16276v.f60873g) {
            normalMediaView.start();
            this.f60477l.m72173a(this.f60466a, this.f60469d);
        }
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    public void onFail(int i, String str) {
        this.f60477l.f60887u = 2;
        LogUtil.m71801d("AdNative", "loadVideo onFail. errCode:" + i + ",errMsg:" + str);
        try {
            C16110p1.m71954b(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video 加载失败");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            C16110p1.m71955c(this.f60466a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video 加载失败 cid:" + this.f60467b.getCid());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (this.f60477l.f60888v == 2 && this.f60477l.f60889w == 2) {
            this.f60477l.m72164a(this.f60469d, "video error", ErrorCodeUtil.RES_LOAD_ERROR);
        } else {
            if (this.f60477l.f60877k) {
                return;
            }
            C16276v.m72149a(this.f60477l, this.f60466a, this.f60467b, this.f60471f, this.f60472g, this.f60469d, this.f60470e);
        }
    }
}
