package com.meishu.sdk.meishu_ad;

import android.animation.Animator;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.renderscript.RenderScript;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.gson.Gson;
import com.luck.picture.lib.config.PictureMimeType;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15942a;
import com.meishu.sdk.core.bquery.C15943b;
import com.meishu.sdk.core.bquery.C15944c;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.cache.C15955c;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.AbstractC15903b;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16070c0;
import com.meishu.sdk.core.utils.C16077e1;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16089i1;
import com.meishu.sdk.core.utils.C16092j1;
import com.meishu.sdk.core.utils.C16095k1;
import com.meishu.sdk.core.utils.C16098l1;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.C16105o;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.PackageBean;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.SwipeView;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.core.webview.C16162i;
import com.meishu.sdk.core.webview.C16178n;
import com.meishu.sdk.core.webview.C16179o;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.reward.C16258i;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.C16266e;
import com.meishu.sdk.meishu_ad.splash.C16269h;
import com.meishu.sdk.meishu_ad.splash.C16273l;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.meishu_ad.view.player.C16286a;
import com.meishu.sdk.platform.p1179ms.splash.C16510a;
import com.meishu.sdk.platform.p1179ms.splash.C16511b;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;
import com.meishu.sdk.platform.p1179ms.splash.C16517h;
import com.meishu.sdk.platform.p1179ms.splash.C16518i;
import com.meishu.sdk.platform.p1179ms.splash.C16519j;
import com.meishu.sdk.platform.p1179ms.splash.C16520k;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16276v {

    /* JADX INFO: renamed from: C */
    public static Handler f60864C = new Handler();

    /* JADX INFO: renamed from: a */
    public Context f60867a;

    /* JADX INFO: renamed from: b */
    public int f60868b;

    /* JADX INFO: renamed from: d */
    public String[] f60870d;

    /* JADX INFO: renamed from: f */
    public int f60872f;

    /* JADX INFO: renamed from: g */
    public boolean f60873g;

    /* JADX INFO: renamed from: h */
    public boolean f60874h;

    /* JADX INFO: renamed from: j */
    public boolean f60876j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f60877k;

    /* JADX INFO: renamed from: l */
    public long f60878l;

    /* JADX INFO: renamed from: m */
    public int f60879m;

    /* JADX INFO: renamed from: n */
    public long f60880n;

    /* JADX INFO: renamed from: o */
    public long f60881o;

    /* JADX INFO: renamed from: p */
    public long f60882p;

    /* JADX INFO: renamed from: q */
    public MeishuSplashRootView f60883q;

    /* JADX INFO: renamed from: r */
    public GifImageView f60884r;

    /* JADX INFO: renamed from: s */
    public boolean f60885s;

    /* JADX INFO: renamed from: t */
    public byte[] f60886t;

    /* JADX INFO: renamed from: x */
    public byte[] f60890x;

    /* JADX INFO: renamed from: c */
    public int f60869c = 1;

    /* JADX INFO: renamed from: e */
    public List<Animator> f60871e = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f60875i = false;

    /* JADX INFO: renamed from: u */
    public volatile int f60887u = 0;

    /* JADX INFO: renamed from: v */
    public volatile int f60888v = 0;

    /* JADX INFO: renamed from: w */
    public volatile int f60889w = 0;

    /* JADX INFO: renamed from: y */
    public volatile boolean f60891y = false;

    /* JADX INFO: renamed from: z */
    public volatile boolean f60892z = false;

    /* JADX INFO: renamed from: A */
    public int f60865A = 1;

    /* JADX INFO: renamed from: B */
    public final C16273l f60866B = new C16273l();

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SplashSkipView f60893a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16264c f60894b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16262a f60895c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f60896d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f60897e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MeishuSplashRootView f60898f;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdNative.java */
        public class C26190a implements SplashSkipView.InterfaceC16261b {
            public C26190a() {
            }

            @Override // com.meishu.sdk.meishu_ad.splash.SplashSkipView.InterfaceC16261b
            public void onSkip() {
                LogUtil.m71801d("AdNative", "onSkip: ");
                Handler handler = C16276v.f60864C;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                try {
                    a.this.f60894b.f60813b.getAppendInfo().setHasClickedSkip(true);
                } catch (Exception unused) {
                }
                C16276v.m72145a(C16276v.this);
                InterfaceC16262a interfaceC16262a = a.this.f60895c;
                if (interfaceC16262a != null) {
                    SdkHandler.getInstance().runOnUiThread(new C16517h((C16516g) interfaceC16262a));
                    ((C16516g) a.this.f60895c).m72302b();
                }
            }

            @Override // com.meishu.sdk.meishu_ad.splash.SplashSkipView.InterfaceC16261b
            public void onTick(long j) {
                View view;
                InterfaceC16262a interfaceC16262a = a.this.f60895c;
                if (interfaceC16262a != null) {
                    SdkHandler.getInstance().runOnUiThread(new C16519j((C16516g) interfaceC16262a, j));
                }
                if (((long) a.this.f60893a.getTotalTime()) - j <= a.this.f60893a.getShowTime() || (view = a.this.f60896d) == null) {
                    return;
                }
                view.setVisibility(0);
            }

            @Override // com.meishu.sdk.meishu_ad.splash.SplashSkipView.InterfaceC16261b
            public void onTimeOver() {
                LogUtil.m71801d("AdNative", "onTimeOver: ");
                Handler handler = C16276v.f60864C;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                try {
                    a.this.f60894b.f60813b.getAppendInfo().setHasTimeOver(true);
                } catch (Exception unused) {
                }
                C16276v.m72145a(C16276v.this);
                InterfaceC16262a interfaceC16262a = a.this.f60895c;
                if (interfaceC16262a != null) {
                    SdkHandler.getInstance().runOnUiThread(new C16518i((C16516g) interfaceC16262a));
                    ((C16516g) a.this.f60895c).m72302b();
                }
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$a$b */
        /* JADX INFO: compiled from: AdNative.java */
        public class b extends ViewOnClickListenerC16039o {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SplashSkipView.InterfaceC16261b f60901a;

            public b(a aVar, SplashSkipView.InterfaceC16261b interfaceC16261b) {
                this.f60901a = interfaceC16261b;
            }

            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view) {
                this.f60901a.onSkip();
            }
        }

        public a(SplashSkipView splashSkipView, C16264c c16264c, InterfaceC16262a interfaceC16262a, View view, boolean z, MeishuSplashRootView meishuSplashRootView) {
            this.f60893a = splashSkipView;
            this.f60894b = c16264c;
            this.f60895c = interfaceC16262a;
            this.f60896d = view;
            this.f60897e = z;
            this.f60898f = meishuSplashRootView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                this.f60893a.setTotalTime((int) AdSdk.adConfig().getSplashShowTime());
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f60893a.setShow(!((SplashAdLoader) this.f60894b.f60812a.getAdLoader()).getIsHideSkipBtn());
            C26190a c26190a = new C26190a();
            this.f60893a.setOnSkipListener(c26190a);
            View view = this.f60896d;
            if (view != null) {
                view.setOnClickListener(new b(this, c26190a));
                this.f60893a.setShow(false);
            }
            if (this.f60897e) {
                C16276v.m72148a(C16276v.this, this.f60894b, this.f60898f, this.f60895c, this.f60893a);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$b */
    /* JADX INFO: compiled from: AdNative.java */
    public class b implements C16264c.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16264c f60902a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16265d f60903b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16262a f60904c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C16510a f60905d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f60906e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f60907f;

        public b(C16264c c16264c, C16265d c16265d, InterfaceC16262a interfaceC16262a, C16510a c16510a, View view, boolean z) {
            this.f60902a = c16264c;
            this.f60903b = c16265d;
            this.f60904c = interfaceC16262a;
            this.f60905d = c16510a;
            this.f60906e = view;
            this.f60907f = z;
        }

        @Override // com.meishu.sdk.meishu_ad.splash.C16264c.b
        /* JADX INFO: renamed from: a */
        public void mo72132a(ViewGroup viewGroup) {
            NormalMediaView normalMediaView;
            try {
                C16276v.this.f60876j = true;
                C16276v.m72150a(C16276v.this, this.f60902a, this.f60903b, this.f60904c);
                C16276v c16276v = C16276v.this;
                C16264c c16264c = this.f60902a;
                InterfaceC16262a interfaceC16262a = this.f60904c;
                C16265d c16265d = this.f60903b;
                c16276v.getClass();
                if (c16264c.f60813b.getAdPatternType() != 2) {
                    new Timer().schedule(new C16202h0(c16276v, interfaceC16262a, c16265d), 5000L);
                }
                C16276v c16276v2 = C16276v.this;
                if (c16276v2.f60872f != 1) {
                    c16276v2.m72174a(this.f60902a, this.f60903b, this.f60904c, this.f60905d, this.f60906e, this.f60907f, viewGroup);
                } else {
                    c16276v2.f60873g = true;
                    C16276v c16276v3 = C16276v.this;
                    if (c16276v3.f60874h) {
                        c16276v3.m72173a(this.f60902a, this.f60904c);
                        if (this.f60903b.getAdPatternType() == 2 && (normalMediaView = this.f60902a.f60815d) != null) {
                            normalMediaView.start();
                        }
                    }
                }
                try {
                    PackageBean.AdBean adBean = C16115r0.f60278m;
                    if (adBean == null || adBean.getSplash() == null) {
                        return;
                    }
                    if (C16115r0.f60278m.getSplash().getIc() == 1) {
                        C16276v.this.m72173a(this.f60902a, this.f60904c);
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                th.printStackTrace();
                C16276v.this.m72164a(this.f60904c, "show渲染错误", Integer.valueOf(ErrorCodeUtil.RENDER_AD_EXCEPTION));
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$c */
    /* JADX INFO: compiled from: AdNative.java */
    public class c implements C16258i.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16231d f60909a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16183s[] f60910b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16228a f60911c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f60912d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList f60913e;

        public c(C16231d c16231d, C16183s[] c16183sArr, InterfaceC16228a interfaceC16228a, int i, ArrayList arrayList) {
            this.f60909a = c16231d;
            this.f60910b = c16183sArr;
            this.f60911c = interfaceC16228a;
            this.f60912d = i;
            this.f60913e = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$d */
    /* JADX INFO: compiled from: AdNative.java */
    public class d extends C16162i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16258i f60915a;

        public d(C16276v c16276v, C16258i c16258i) {
            this.f60915a = c16258i;
        }

        @Override // com.meishu.sdk.core.webview.listener.InterfaceC16172c
        /* JADX INFO: renamed from: a */
        public void mo72056a(boolean z) {
        }

        @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
        public boolean onPageFinished(String str, boolean z, boolean z2, int i) {
            LogUtil.dev("AdNative", "final h5 res:" + z2);
            this.f60915a.m72126d(z2);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$e */
    /* JADX INFO: compiled from: AdNative.java */
    public class e extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16258i f60916a;

        public e(C16276v c16276v, C16258i c16258i) {
            this.f60916a = c16258i;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            this.f60916a.m72124b(false);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$f */
    /* JADX INFO: compiled from: AdNative.java */
    public class f implements C16063a0.i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NormalMediaView f60917a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16233f f60918b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC15903b f60919c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C16258i f60920d;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$f$a */
        /* JADX INFO: compiled from: AdNative.java */
        public class a implements NormalMediaView.InterfaceC16227d {
            public a() {
            }
        }

        public f(NormalMediaView normalMediaView, C16233f c16233f, AbstractC15903b abstractC15903b, C16258i c16258i) {
            this.f60917a = normalMediaView;
            this.f60918b = c16233f;
            this.f60919c = abstractC15903b;
            this.f60920d = c16258i;
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        /* JADX INFO: renamed from: a */
        public void mo71827a() {
            this.f60920d.m72124b(false);
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        public void success() {
            this.f60917a.setVideoPath(this.f60918b.f60693g);
            this.f60917a.setPlayOnce(true);
            this.f60917a.setFromLogoVisibility(8);
            this.f60917a.setUseTransform(false);
            if (this.f60919c.getVideoIsMute()) {
                this.f60917a.m72095g();
            }
            this.f60917a.setOnPreparedListener(new a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$g */
    /* JADX INFO: compiled from: AdNative.java */
    public class g implements C16063a0.i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NormalMediaView f60923a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16228a f60924b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f60925c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C16233f f60926d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f60927e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f60928f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ float f60929g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f60930h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List f60931i;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$g$a */
        /* JADX INFO: compiled from: AdNative.java */
        public class a implements C16063a0.i {
            public a() {
            }

            @Override // com.meishu.sdk.core.utils.C16063a0.i
            /* JADX INFO: renamed from: a */
            public void mo71827a() {
                g gVar = g.this;
                C16276v c16276v = C16276v.this;
                InterfaceC16228a interfaceC16228a = gVar.f60924b;
                Integer num = ErrorCodeUtil.RES_LOAD_ERROR;
                Handler handler = C16276v.f60864C;
                c16276v.m72164a(interfaceC16228a, "视频资源错误", num);
            }

            @Override // com.meishu.sdk.core.utils.C16063a0.i
            public void success() {
                C16276v.this.f60882p = System.currentTimeMillis();
                g gVar = g.this;
                if (gVar.f60925c) {
                    C16233f c16233f = gVar.f60926d;
                    c16233f.setMonitorUrl(C16088i0.m71916b(c16233f.getMonitorUrl(), C16276v.this.m72162a()));
                }
                C16233f c16233f2 = g.this.f60926d;
                c16233f2.adPatternType = 1;
                c16233f2.getImageUrls()[0] = g.this.f60926d.getVideo_cover();
                C16088i0.m71914b(g.this.f60926d.getMonitorUrl());
                g gVar2 = g.this;
                C16276v.m72143a(gVar2.f60926d, gVar2.f60924b, gVar2.f60930h, gVar2.f60923a, gVar2.f60931i);
            }
        }

        public g(NormalMediaView normalMediaView, InterfaceC16228a interfaceC16228a, boolean z, C16233f c16233f, boolean z2, float f, float f2, boolean z3, List list) {
            this.f60923a = normalMediaView;
            this.f60924b = interfaceC16228a;
            this.f60925c = z;
            this.f60926d = c16233f;
            this.f60927e = z2;
            this.f60928f = f;
            this.f60929g = f2;
            this.f60930h = z3;
            this.f60931i = list;
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        /* JADX INFO: renamed from: a */
        public void mo71827a() {
            C16276v.this.f60881o = System.currentTimeMillis();
            if (TextUtils.isEmpty(this.f60926d.getVideo_cover()) || !this.f60925c) {
                C16276v.this.m72164a(this.f60924b, "视频资源错误", ErrorCodeUtil.RES_LOAD_ERROR);
            } else {
                C16063a0.m71817a(this.f60926d.getVideo_cover(), new a());
            }
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        public void success() {
            NormalMediaView normalMediaView = this.f60923a;
            InterfaceC16228a interfaceC16228a = this.f60924b;
            boolean z = this.f60925c;
            normalMediaView.f60617E = interfaceC16228a;
            normalMediaView.f60618F = z;
            normalMediaView.setRecycler(z);
            if (this.f60925c) {
                this.f60923a.setConfigWidth(this.f60926d.f60687a);
                this.f60923a.setConfigHeight(this.f60926d.f60688b);
                this.f60923a.setVideoEndCover(this.f60926d.f60694h);
                this.f60923a.setInitMute(true);
                this.f60923a.setVideoCover(this.f60926d.getVideo_cover());
                this.f60923a.setVideoEndCover(this.f60926d.f60694h);
                this.f60923a.setFromLogoVisibility(8);
                this.f60923a.setUseTransform(false);
                this.f60923a.setAutoStart(this.f60927e);
                this.f60923a.setContainerWidth(this.f60928f);
                this.f60923a.setContainerHeight(this.f60929g);
            } else {
                this.f60923a.setVideoPath(this.f60926d.f60693g);
                this.f60923a.setVideoCover(this.f60926d.getVideo_cover());
                this.f60923a.setVideoEndCover(this.f60926d.f60694h);
                this.f60923a.setPlayOnce(true);
                this.f60923a.setUseTransform(false);
                this.f60923a.setContainerWidth(this.f60928f);
                this.f60923a.setContainerHeight(this.f60929g);
                if (AdSdk.adConfig().showLogo()) {
                    this.f60923a.setFromLogo(this.f60926d.getFromLogo());
                } else {
                    this.f60923a.setFromLogo(null);
                    this.f60923a.setFromLogoVisibility(8);
                }
            }
            C16276v.m72143a(this.f60926d, this.f60924b, this.f60930h, this.f60923a, this.f60931i);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$h */
    /* JADX INFO: compiled from: AdNative.java */
    public class h implements C16063a0.i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16233f f60934a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16228a f60935b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f60936c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ NormalMediaView f60937d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f60938e;

        public h(C16233f c16233f, InterfaceC16228a interfaceC16228a, boolean z, NormalMediaView normalMediaView, List list) {
            this.f60934a = c16233f;
            this.f60935b = interfaceC16228a;
            this.f60936c = z;
            this.f60937d = normalMediaView;
            this.f60938e = list;
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        /* JADX INFO: renamed from: a */
        public void mo71827a() {
            C16276v.this.m72164a(this.f60935b, "视频资源错误", ErrorCodeUtil.RES_LOAD_ERROR);
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        public void success() {
            C16276v.m72143a(this.f60934a, this.f60935b, this.f60936c, this.f60937d, this.f60938e);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$i */
    /* JADX INFO: compiled from: AdNative.java */
    public class i extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15950i f60940a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16265d f60941b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C16264c f60942c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16262a f60943d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f60944e;

        public i(C15950i c15950i, C16265d c16265d, C16264c c16264c, InterfaceC16262a interfaceC16262a, View view) {
            this.f60940a = c15950i;
            this.f60941b = c16265d;
            this.f60942c = c16264c;
            this.f60943d = interfaceC16262a;
            this.f60944e = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m72176a(C16265d c16265d, C15950i c15950i, boolean z) {
            if (z) {
                return;
            }
            new DownloadView().handleDownloadView(C16276v.this.f60883q, c16265d);
            c15950i.m71670b(C15841R.id.ms_shakeRoot).m71672d(0);
            if (AdSdk.adConfig().showLogo()) {
                c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(0);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x02cf  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x02dc  */
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void safeRun() {
            C15950i c15950i;
            ImageView imageView;
            C16264c c16264c;
            C16265d c16265d;
            TextView textView;
            TextView textView2;
            SwipeView swipeView;
            SplashSkipView splashSkipView;
            long j;
            RelativeLayout relativeLayout;
            NormalMediaView normalMediaView;
            InterfaceC16262a interfaceC16262a;
            C16264c c16264c2;
            SplashSkipView splashSkipView2;
            this.f60940a.m71670b(C15841R.id.ms_shakeRoot).m71672d(8);
            this.f60940a.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
            C16273l c16273l = C16276v.this.f60866B;
            final C16265d c16265d2 = this.f60941b;
            final C15950i c15950i2 = this.f60940a;
            c16273l.m72141a(new C16273l.a() { // from class: com.meishu.sdk.meishu_ad.v$i$$ExternalSyntheticLambda0
                @Override // com.meishu.sdk.meishu_ad.splash.C16273l.a
                /* JADX INFO: renamed from: a */
                public final void mo72142a(boolean z) {
                    this.f$0.m72176a(c16265d2, c15950i2, z);
                }
            });
            AdType adType = AdType.SPLASH;
            adType.value();
            C16084h.m71895a();
            this.f60942c.f60813b.setAct_type(C16084h.m71894a(this.f60942c.f60813b.getAct_type(), adType.value()));
            C16276v c16276v = C16276v.this;
            C15950i c15950i3 = this.f60940a;
            MeishuSplashRootView meishuSplashRootView = c16276v.f60883q;
            C16265d c16265d3 = this.f60941b;
            C16264c c16264c3 = this.f60942c;
            InterfaceC16262a interfaceC16262a2 = this.f60943d;
            c16265d3.getAct_type();
            SplashSkipView splashSkipView3 = (SplashSkipView) meishuSplashRootView.findViewById(C15841R.id.ms_skipView);
            RelativeLayout relativeLayout2 = (RelativeLayout) meishuSplashRootView.findViewById(C15841R.id.ms_shake_img_container);
            ImageView imageView2 = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_shake_img);
            TextView textView3 = (TextView) meishuSplashRootView.findViewById(C15841R.id.ms_shake_text);
            TextView textView4 = (TextView) meishuSplashRootView.findViewById(C15841R.id.ms_shake_text_bottom);
            LinearLayout linearLayout = (LinearLayout) meishuSplashRootView.findViewById(C15841R.id.ms_shakeRoot);
            TextView textView5 = (TextView) meishuSplashRootView.findViewById(C15841R.id.ms_jump_btn);
            SwipeView swipeView2 = (SwipeView) meishuSplashRootView.findViewById(C15841R.id.ms_SwipeViewParent);
            RelativeLayout relativeLayout3 = (RelativeLayout) meishuSplashRootView.findViewById(C15841R.id.ms_up_move_container);
            ImageView imageView3 = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_up_move_iv);
            ImageView imageView4 = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_any_move_iv);
            meishuSplashRootView.post(new C16222n(c16276v, c16264c3, relativeLayout2, imageView4, imageView2, relativeLayout3, imageView3, textView3, textView4, textView5, (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_img_meishu_ad_tag)));
            String strM71935a = ((c16265d3.getAct_type() & 4) == 4 || (c16265d3.getAct_type() & 64) == 64) ? C16105o.m71935a("", "摇动手机") : "";
            if (C16084h.m71899e(c16265d3.getAct_type())) {
                strM71935a = TextUtils.isEmpty(strM71935a) ? C16105o.m71935a(strM71935a, "转动手机") : C16105o.m71935a(strM71935a, "或转动手机");
            }
            if ((c16265d3.getAct_type() & 128) == 128) {
                strM71935a = TextUtils.isEmpty(strM71935a) ? C16105o.m71935a(strM71935a, "滑动屏幕") : C16105o.m71935a(strM71935a, "或滑动屏幕");
            } else if ((c16265d3.getAct_type() & 32) == 32) {
                strM71935a = TextUtils.isEmpty(strM71935a) ? C16105o.m71935a(strM71935a, "上滑屏幕") : C16105o.m71935a(strM71935a, "或上滑屏幕");
            }
            if ((c16265d3.getAct_type() & 2) == 2) {
                strM71935a = TextUtils.isEmpty(strM71935a) ? C16105o.m71935a(strM71935a, "点击图标") : C16105o.m71935a(strM71935a, "或点击图标");
            }
            textView3.setText(strM71935a);
            textView4.setText("跳转详情页或第三方应用");
            int iM71930a = C16099m.m71930a(c16276v.f60867a);
            DisplayMetrics displayMetrics = c16276v.f60867a.getResources().getDisplayMetrics();
            double d = iM71930a;
            textView3.setTextSize(((float) (0.02d * d)) / displayMetrics.scaledDensity);
            textView4.setTextSize(((float) (0.018d * d)) / displayMetrics.scaledDensity);
            textView5.setTextSize(((float) (d * 0.019d)) / displayMetrics.scaledDensity);
            c15950i3.m71670b(C15841R.id.ms_jump_btn).m71672d(8);
            if (swipeView2.getVisibility() != 8) {
                swipeView2.setVisibility(8);
            }
            imageView2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC16197f(c16276v));
            if (C16084h.m71898d(c16265d3.getAct_type()) || C16084h.m71899e(c16265d3.getAct_type())) {
                textView3.setVisibility(0);
                textView4.setVisibility(0);
                linearLayout.post(new C16199g(c16276v, meishuSplashRootView, linearLayout));
                if ((c16265d3.getAct_type() & 32) != 32 || (c16265d3.getAct_type() & 128) == 128) {
                    c15950i = c15950i3;
                    imageView = imageView4;
                    c16264c = c16264c3;
                    c16265d = c16265d3;
                    textView = textView3;
                    textView2 = textView4;
                    swipeView = swipeView2;
                    splashSkipView = splashSkipView3;
                    j = 100;
                } else {
                    imageView = imageView4;
                    c15950i = c15950i3;
                    c16264c = c16264c3;
                    textView = textView3;
                    textView2 = textView4;
                    j = 100;
                    C16276v.f60864C.postDelayed(new C16246q(c16276v, imageView3, relativeLayout3, relativeLayout2, imageView2), 100L);
                    swipeView = swipeView2;
                    swipeView.setVisibility(0);
                    c16265d = c16265d3;
                    swipeView.setMoveDistance(c16265d3.getAct_type(), c16265d.f60823F);
                    splashSkipView = splashSkipView3;
                    swipeView.setOnSwipeListener(new C16201h(c16276v, interfaceC16262a2, c16264c, splashSkipView));
                    if ((c16265d.getAct_type() & 2) == 2) {
                        relativeLayout3.setOnClickListener(new C16203i(c16276v, interfaceC16262a2, c16264c, splashSkipView));
                    }
                }
                if ((c16265d.getAct_type() & 128) == 128) {
                    relativeLayout = relativeLayout2;
                    C16276v.f60864C.postDelayed(new C16245p(c16276v, imageView, imageView2, relativeLayout), j);
                    swipeView.setVisibility(0);
                    swipeView.setMoveDistance(c16265d.getAct_type(), c16265d.f60823F);
                    swipeView.setOnSwipeListener(new C16210j(c16276v, interfaceC16262a2, c16264c, splashSkipView));
                    if ((c16265d.getAct_type() & 2) == 2) {
                        imageView.setOnClickListener(new C16212k(c16276v, interfaceC16262a2, c16264c, splashSkipView));
                    }
                } else {
                    relativeLayout = relativeLayout2;
                    relativeLayout.setVisibility(0);
                    imageView2.setVisibility(0);
                    imageView2.post(new C16247r(c16276v, imageView2, -1));
                }
                if ((c16265d.getAct_type() & 2) == 2) {
                    relativeLayout.setOnClickListener(new C16214l(c16276v, interfaceC16262a2, c16264c, splashSkipView));
                }
            } else {
                if ((c16265d3.getAct_type() & 32) == 32 || (c16265d3.getAct_type() & 128) == 128) {
                    textView3.setVisibility(0);
                    textView4.setVisibility(0);
                    if ((c16265d3.getAct_type() & 32) != 32) {
                        interfaceC16262a = interfaceC16262a2;
                        c16264c2 = c16264c3;
                        splashSkipView2 = splashSkipView3;
                        if ((c16265d3.getAct_type() & 128) == 128) {
                            imageView4.setVisibility(0);
                            imageView4.post(new C16259s(c16276v, imageView4, -1));
                            if ((c16265d3.getAct_type() & 2) == 2) {
                                imageView4.setOnClickListener(new C16244o(c16276v, interfaceC16262a, c16264c2, splashSkipView2));
                            }
                        }
                        c16265d3.getAct_type();
                        if ((c16265d3.getAct_type() & 32) != 32 || (c16265d3.getAct_type() & 128) == 128) {
                            swipeView2.setVisibility(0);
                            swipeView2.setMoveDistance(c16265d3.getAct_type(), c16265d3.f60823F);
                            swipeView2.setOnSwipeListener(new C16220m(c16276v, interfaceC16262a, c16264c2, c16265d3, splashSkipView2));
                            c16265d = c16265d3;
                            c15950i = c15950i3;
                            textView = textView3;
                            textView2 = textView4;
                        }
                    } else {
                        if ((c16265d3.getAct_type() & 128) != 128) {
                            relativeLayout3.setVisibility(0);
                            imageView3.setVisibility(0);
                            imageView3.post(new C16274t(c16276v, relativeLayout3, imageView3, -1));
                        }
                        if ((c16265d3.getAct_type() & 2) == 2) {
                            interfaceC16262a = interfaceC16262a2;
                            c16264c2 = c16264c3;
                            splashSkipView2 = splashSkipView3;
                            relativeLayout3.setOnClickListener(new C16244o(c16276v, interfaceC16262a, c16264c2, splashSkipView2));
                        }
                        if ((c16265d3.getAct_type() & 128) == 128) {
                        }
                        c16265d3.getAct_type();
                        if ((c16265d3.getAct_type() & 32) != 32) {
                        }
                        swipeView2.setVisibility(0);
                        swipeView2.setMoveDistance(c16265d3.getAct_type(), c16265d3.f60823F);
                        swipeView2.setOnSwipeListener(new C16220m(c16276v, interfaceC16262a, c16264c2, c16265d3, splashSkipView2));
                        c16265d = c16265d3;
                        c15950i = c15950i3;
                        textView = textView3;
                        textView2 = textView4;
                    }
                } else if ((c16265d3.getAct_type() & 2) == 2) {
                    c15950i3.m71670b(C15841R.id.ms_jump_btn).m71672d(0);
                    if (!TextUtils.isEmpty(c16265d3.getClk_area())) {
                        c15950i3.m71670b(C15841R.id.ms_jump_btn).m71667a(c16265d3.getClk_area());
                    } else if (c16265d3.getInteractionType() == 1) {
                        View view = c15950i3.m71670b(C15841R.id.ms_jump_btn).f59810d;
                        if (view instanceof TextView) {
                            ((TextView) view).setText("点击按钮下载或跳转第三方应用");
                        }
                    } else {
                        View view2 = c15950i3.m71670b(C15841R.id.ms_jump_btn).f59810d;
                        if (view2 instanceof TextView) {
                            ((TextView) view2).setText("点击按钮查看详情或跳转第三方应用");
                        }
                    }
                }
                c15950i = c15950i3;
                textView = textView3;
                textView2 = textView4;
                c16265d = c16265d3;
            }
            if (!TextUtils.isEmpty(c16265d.getClk_area())) {
                textView.setText(c16265d.getClk_area());
            }
            if (!TextUtils.isEmpty(c16265d.getAction_desc())) {
                textView2.setText(c16265d.getAction_desc());
            }
            if (!AdSdk.adConfig().showLogo()) {
                c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
            } else if (!TextUtils.isEmpty(c16265d.getFromLogo())) {
                c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(c16265d.getFromLogo(), false);
            }
            try {
                C16276v c16276v2 = C16276v.this;
                C16264c c16264c4 = this.f60942c;
                c16276v2.m72161a(c16264c4, c16264c4.f60816e, this.f60943d, this.f60944e, true);
                if (this.f60941b.getAdPatternType() != 2 || (normalMediaView = this.f60942c.f60815d) == null) {
                    return;
                }
                normalMediaView.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.v$j */
    /* JADX INFO: compiled from: AdNative.java */
    public class j implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16265d f60946a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16264c f60947b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16262a f60948c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f60949d;

        public j(C16265d c16265d, C16264c c16264c, InterfaceC16262a interfaceC16262a, View view) {
            this.f60946a = c16265d;
            this.f60947b = c16264c;
            this.f60948c = interfaceC16262a;
            this.f60949d = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NormalMediaView normalMediaView;
            try {
                new DownloadView().handleDownloadView(C16276v.this.f60883q, this.f60946a);
                C16276v c16276v = C16276v.this;
                C16264c c16264c = this.f60947b;
                c16276v.m72161a(c16264c, c16264c.f60816e, this.f60948c, this.f60949d, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                if (this.f60946a.getAdPatternType() == 2 && (normalMediaView = this.f60947b.f60815d) != null) {
                    normalMediaView.start();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            C16276v c16276v2 = C16276v.this;
            C16265d c16265d = this.f60946a;
            MeishuSplashRootView meishuSplashRootView = c16276v2.f60883q;
            try {
                C15950i c15950i = new C15950i(meishuSplashRootView);
                LinearLayout linearLayout = (LinearLayout) meishuSplashRootView.findViewById(C15841R.id.ms_layout_native_splash_logo_ll);
                ImageView imageView = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_layout_native_splash_logo);
                TextView textView = (TextView) meishuSplashRootView.findViewById(C15841R.id.ms_layout_native_splash_cid);
                linearLayout.setBackground(c16276v2.f60867a.getResources().getDrawable(C15841R.drawable.ms_black_oval_gray));
                if (!TextUtils.isEmpty(c16265d.getCid())) {
                    textView.setText(c16265d.getCid());
                }
                if (TextUtils.isEmpty(c16265d.getFromLogo())) {
                    return;
                }
                c15950i.f59810d = imageView;
                c15950i.m71668a(c16265d.getFromLogo(), false);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public C16276v(Context context) {
        this.f60867a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m72170a(C16264c c16264c) {
        try {
            C16265d c16265d = c16264c.f60813b;
            if (c16265d != null && this.f60883q != null) {
                int skipBtnLocation = c16265d.getSkipBtnLocation();
                View viewFindViewById = this.f60883q.findViewById(C15841R.id.ms_skipView_container);
                if (viewFindViewById == null) {
                    return;
                }
                int iM72135b = C16266e.m72135b(this.f60867a);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                if (skipBtnLocation == 0) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    layoutParams.topMargin = C16266e.m72136c(this.f60867a);
                    layoutParams.rightMargin = iM72135b;
                } else if (skipBtnLocation == 1) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    layoutParams.rightMargin = iM72135b;
                    layoutParams.bottomMargin = C16266e.m72133a(this.f60867a);
                    if (Boolean.TRUE.equals(C16520k.m72303a(this.f60867a))) {
                        layoutParams.bottomMargin += (int) C16099m.m71929a(this.f60867a, 30.0f);
                    } else {
                        layoutParams.bottomMargin += (int) C16099m.m71929a(this.f60867a, 18.0f);
                    }
                    viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), layoutParams.bottomMargin);
                } else if (skipBtnLocation == 2) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    layoutParams.bottomMargin = C16266e.m72133a(this.f60867a);
                    layoutParams.leftMargin = iM72135b;
                    viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), layoutParams.bottomMargin);
                    View viewFindViewById2 = this.f60883q.findViewById(C15841R.id.ms_download_layer_textview);
                    if (viewFindViewById2 != null) {
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams2.bottomMargin = layoutParams.bottomMargin;
                        MeishuSplashRootView meishuSplashRootView = this.f60883q;
                        int iM72134a = C16266e.m72134a(meishuSplashRootView);
                        if (meishuSplashRootView != null) {
                            try {
                                iM72134a = (int) C16099m.m71929a(meishuSplashRootView.getContext(), iM72134a);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        layoutParams2.leftMargin = (int) (((((double) iM72135b) / 4.0d) * 3.0d) + ((double) iM72134a));
                        viewFindViewById2.setLayoutParams(layoutParams2);
                    }
                } else if (skipBtnLocation == 3) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    layoutParams.topMargin = C16266e.m72136c(this.f60867a);
                    layoutParams.leftMargin = iM72135b;
                }
                viewFindViewById.setLayoutParams(layoutParams);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap[] m72157b(Bitmap bitmap, int i2, int i3, int i4) {
        Bitmap[] bitmapArr = new Bitmap[2];
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = (i2 * 1.0f) / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        int height2 = bitmapCreateBitmap.getHeight();
        bitmapCreateBitmap.getWidth();
        if (height2 < i3) {
            try {
                AdSdk.getContext();
                bitmapArr[1] = C16079f0.m71880a(bitmapCreateBitmap, 10);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, (i4 == 3 || i4 == 2 || i4 == 1) ? (height2 - i3) / 2 : (i4 != 4 && i4 == 5) ? height2 - i3 : 0, i2, i3, (Matrix) null, false);
        }
        bitmapArr[0] = bitmapCreateBitmap;
        return bitmapArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m72147a(C16276v c16276v, SplashSkipView splashSkipView) {
        c16276v.getClass();
        if (!AdSdk.adConfig().isSplashClickToClosed() || splashSkipView == null) {
            return;
        }
        splashSkipView.m72128a(true);
    }

    /* JADX INFO: renamed from: a */
    public static void m72148a(C16276v c16276v, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, InterfaceC16262a interfaceC16262a, SplashSkipView splashSkipView) {
        TextView textView;
        c16276v.getClass();
        try {
            if ((c16264c.f60813b.getAct_type() & 1) == 1) {
                meishuSplashRootView.setOnClickListener(new C16302w(c16276v, c16264c, interfaceC16262a, splashSkipView));
            }
            if ((c16264c.f60813b.getAct_type() & 2) == 2 && (textView = (TextView) meishuSplashRootView.findViewById(C15841R.id.ms_jump_btn)) != null) {
                textView.setOnClickListener(new C16303x(c16276v, interfaceC16262a, c16264c, splashSkipView));
            }
            if (interfaceC16262a instanceof C16516g) {
                ((C16516g) interfaceC16262a).f61484k = new C16304y(c16276v, new boolean[]{false}, c16264c, interfaceC16262a, splashSkipView);
                if (!((C16516g) interfaceC16262a).f61478e || ((C16516g) interfaceC16262a).f61484k == null) {
                    return;
                }
                ((C16304y) ((C16516g) interfaceC16262a).f61484k).m72214a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72145a(C16276v c16276v) {
        c16276v.getClass();
        try {
            List<Animator> list = c16276v.f60871e;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (int i2 = 0; i2 < c16276v.f60871e.size(); i2++) {
                Animator animator = c16276v.f60871e.get(i2);
                if (animator != null) {
                    animator.cancel();
                }
            }
            c16276v.f60871e.clear();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72150a(C16276v c16276v, C16264c c16264c, C16265d c16265d, InterfaceC16262a interfaceC16262a) {
        c16276v.getClass();
        if (((c16265d == null || c16265d.getAd_type() == 0) ? AdType.SPLASH.value() : c16265d.getAd_type()) != AdType.SPLASH.value()) {
            return;
        }
        C16273l c16273l = c16276v.f60866B;
        Context context = c16276v.f60867a;
        MeishuSplashRootView meishuSplashRootView = c16276v.f60883q;
        C16200g0 c16200g0 = new C16200g0(c16276v, interfaceC16262a, c16264c);
        c16273l.getClass();
        try {
            if (c16265d.getWebTempId() <= 0 || TextUtils.isEmpty(c16265d.getWebTempUrl())) {
                return;
            }
            c16273l.f60845c = meishuSplashRootView;
            C16178n c16178n = new C16178n();
            c16178n.f60434a = 0;
            String webTempUrl = c16265d.getWebTempUrl();
            c16273l.f60844b = C16179o.m72063a(webTempUrl) ? C16179o.m72058a(context, webTempUrl, c16264c, c16178n, null, new C16269h(c16273l, context, c16265d, meishuSplashRootView, c16264c, c16200g0)) : null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final SplashSkipView m72161a(C16264c c16264c, MeishuSplashRootView meishuSplashRootView, InterfaceC16262a interfaceC16262a, View view, boolean z) {
        SplashSkipView splashSkipView = c16264c.f60814c;
        if (splashSkipView != null) {
            return splashSkipView;
        }
        SplashSkipView splashSkipView2 = (SplashSkipView) meishuSplashRootView.findViewById(C15841R.id.ms_skipView);
        meishuSplashRootView.post(new a(splashSkipView2, c16264c, interfaceC16262a, view, z, meishuSplashRootView));
        c16264c.f60814c = splashSkipView2;
        return splashSkipView2;
    }

    /* JADX INFO: renamed from: a */
    public final void m72164a(InterfaceC16221m0 interfaceC16221m0, String str, Integer num) {
        if (this.f60892z) {
            return;
        }
        this.f60892z = true;
        if (this.f60881o == 0) {
            this.f60881o = System.currentTimeMillis();
        }
        if (interfaceC16221m0 != null) {
            interfaceC16221m0.onAdRenderFail(str, num.intValue());
        }
        if (C16115r0.f60274i > 0) {
            C16110p1.m71954b(this.f60870d, num.intValue(), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m72175a(C16265d c16265d, InterfaceC16262a interfaceC16262a, C16510a c16510a, View view, boolean z) {
        long t1;
        int fetchDelay;
        try {
            this.f60870d = c16265d.getEventUrl();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C16264c c16264c = new C16264c(c16265d, c16510a, z);
        if (c16265d.getImageUrls() != null && c16265d.getImageUrls().length != 0) {
            this.f60872f = 0;
            PackageBean.AdBean adBean = C16115r0.f60278m;
            PackageBean.SplashConfigBean splash = (adBean == null || adBean.getSplash() == null) ? null : C16115r0.f60278m.getSplash();
            if (c16265d.getRs() != null) {
                this.f60865A = c16265d.getRs().intValue();
            } else if (splash != null) {
                this.f60865A = splash.getRs();
            }
            if (this.f60865A != 1) {
                this.f60872f = 1;
            } else if (splash != null) {
                this.f60872f = splash.getAr();
            }
            try {
                t1 = ((SplashAdLoader) c16510a.getAdLoader()).getT1();
            } catch (Exception unused) {
                t1 = 0;
            }
            this.f60878l = t1;
            try {
                fetchDelay = ((SplashAdLoader) c16510a.getAdLoader()).getFetchDelay();
            } catch (Exception unused2) {
                fetchDelay = 0;
            }
            this.f60879m = fetchDelay;
            c16264c.f60820i.add(new b(c16264c, c16265d, interfaceC16262a, c16510a, view, z));
            if (this.f60872f == 1) {
                m72174a(c16264c, c16265d, interfaceC16262a, c16510a, view, z, (ViewGroup) null);
            }
            m72152a(this.f60865A == 1, interfaceC16262a, c16264c);
            return;
        }
        LogUtil.m71804i("AdNative", "empty srcUrls");
        m72164a(interfaceC16262a, "图片url为空", ErrorCodeUtil.EMPTY_SRC_URL);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #1 {all -> 0x0075, blocks: (B:9:0x0040, B:12:0x0046, B:13:0x004e, B:15:0x006f, B:20:0x007a, B:23:0x0080, B:25:0x0090, B:28:0x009d, B:30:0x00a4, B:32:0x00ac, B:33:0x00b1, B:34:0x00bc, B:36:0x00c0, B:38:0x00c6, B:41:0x00d5, B:43:0x00e4, B:44:0x00e7, B:46:0x00ef, B:52:0x0103, B:40:0x00d2, B:48:0x00f3, B:51:0x0100, B:24:0x0088, B:27:0x009a), top: B:63:0x0040, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4 A[Catch: all -> 0x0075, TryCatch #1 {all -> 0x0075, blocks: (B:9:0x0040, B:12:0x0046, B:13:0x004e, B:15:0x006f, B:20:0x007a, B:23:0x0080, B:25:0x0090, B:28:0x009d, B:30:0x00a4, B:32:0x00ac, B:33:0x00b1, B:34:0x00bc, B:36:0x00c0, B:38:0x00c6, B:41:0x00d5, B:43:0x00e4, B:44:0x00e7, B:46:0x00ef, B:52:0x0103, B:40:0x00d2, B:48:0x00f3, B:51:0x0100, B:24:0x0088, B:27:0x009a), top: B:63:0x0040, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {all -> 0x0075, blocks: (B:9:0x0040, B:12:0x0046, B:13:0x004e, B:15:0x006f, B:20:0x007a, B:23:0x0080, B:25:0x0090, B:28:0x009d, B:30:0x00a4, B:32:0x00ac, B:33:0x00b1, B:34:0x00bc, B:36:0x00c0, B:38:0x00c6, B:41:0x00d5, B:43:0x00e4, B:44:0x00e7, B:46:0x00ef, B:52:0x0103, B:40:0x00d2, B:48:0x00f3, B:51:0x0100, B:24:0x0088, B:27:0x009a), top: B:63:0x0040, inners: #0, #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m72173a(C16264c c16264c, InterfaceC16262a interfaceC16262a) {
        C16511b c16511b;
        PackageBean.AdBean adBean;
        LogUtil.m71801d("AdNative", "adListener=" + interfaceC16262a + ",nativeAd.getAdView()=" + c16264c.getAdView() + ",isSplashStartRender=" + this.f60875i);
        if (interfaceC16262a == null || c16264c.getAdView() == null || this.f60875i) {
            return;
        }
        this.f60875i = true;
        C16516g c16516g = (C16516g) interfaceC16262a;
        try {
            if (c16516g.f61483j) {
                return;
            }
            c16516g.f61483j = true;
            c16516g.f61482i = c16264c.getAdView();
            try {
                Gson gson = new Gson();
                HashMap map = new HashMap();
                map.put("stepNum", 4);
                map.put("msg", "onAdReady add View");
                Integer numM72301a = c16516g.m72301a();
                if (numM72301a != null) {
                    map.put("creativeType", numM72301a);
                }
                if (c16516g.f61482i != null) {
                    map.put(IReward.AD_VIEW, 1);
                } else {
                    map.put(IReward.AD_VIEW, 0);
                }
                C16110p1.m71950a(c16516g.f61474a, gson.toJson(map));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            c16516g.onADExposure();
            View view = c16516g.f61482i;
            if (view != null) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(c16516g.f61482i);
                }
                TouchAdContainer touchAdContainer = new TouchAdContainer(c16516g.f61482i.getContext());
                try {
                    adBean = C16115r0.f60278m;
                } catch (Exception unused) {
                }
                if (adBean != null && adBean.getSplash() != null) {
                    if (C16115r0.f60278m.getSplash().getNie() != 1) {
                    }
                    touchAdContainer.setTouchPositionListener(new TouchPositionListener(c16264c));
                    touchAdContainer.addView(c16516g.f61482i);
                    if (viewGroup != null) {
                    }
                    c16516g.f61482i = touchAdContainer;
                    c16264c.adView = touchAdContainer;
                    c16511b = c16516g.f61477d;
                    if (c16511b != null) {
                    }
                } else {
                    touchAdContainer.setInterceptDownEvent();
                    touchAdContainer.setTouchPositionListener(new TouchPositionListener(c16264c));
                    touchAdContainer.addView(c16516g.f61482i);
                    if (viewGroup != null) {
                        viewGroup.addView(touchAdContainer);
                    }
                    c16516g.f61482i = touchAdContainer;
                    c16264c.adView = touchAdContainer;
                    c16511b = c16516g.f61477d;
                    if (c16511b != null) {
                        c16511b.setAdView(touchAdContainer);
                    }
                }
            } else {
                try {
                    C16110p1.m71954b(c16264c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adView 为null");
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            c16264c.m72131c();
        } catch (Throwable th) {
            try {
                C16110p1.m71954b(c16264c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "广告加载成功，加载到容器时发生异常");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m72174a(C16264c c16264c, C16265d c16265d, InterfaceC16262a interfaceC16262a, C16510a c16510a, View view, boolean z, ViewGroup viewGroup) {
        try {
            Gson gson = new Gson();
            HashMap map = new HashMap();
            map.put("stepNum", 2);
            map.put("msg", "start create layout");
            map.put("creativeType", Integer.valueOf(c16265d.getAdPatternType()));
            C16110p1.m71950a(c16264c.f60813b.getErrorUrl(), gson.toJson(map));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (viewGroup != null) {
            try {
                this.f60867a = viewGroup.getContext();
            } catch (Throwable th) {
                try {
                    C16110p1.m71954b(c16264c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_EXCEPTION, th.getMessage());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                th.printStackTrace();
                return;
            }
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f60867a);
        int iValue = (c16265d == null || c16265d.getAd_type() == 0) ? AdType.SPLASH.value() : c16265d.getAd_type();
        if (iValue == AdType.SPLASH.value()) {
            MeishuSplashRootView meishuSplashRootView = (MeishuSplashRootView) layoutInflaterFrom.inflate(C15841R.layout.ms_splash_ad_layout, (ViewGroup) null);
            this.f60883q = meishuSplashRootView;
            c16264c.f60816e = meishuSplashRootView;
            c16264c.adView = meishuSplashRootView;
            this.f60866B.f60845c = meishuSplashRootView;
            C15950i c15950i = new C15950i(this.f60883q);
            m72170a(c16264c);
            this.f60883q.post(new i(c15950i, c16265d, c16264c, interfaceC16262a, view));
            int iIntValue = ((SplashAdLoader) c16510a.getAdLoader()).getAccept_ad_width().intValue();
            int iIntValue2 = ((SplashAdLoader) c16510a.getAdLoader()).getAccept_ad_height().intValue();
            if (viewGroup != null) {
                if (iIntValue <= 0) {
                    iIntValue = viewGroup.getWidth();
                }
                if (iIntValue2 <= 0) {
                    iIntValue2 = viewGroup.getHeight();
                }
            }
            DisplayMetrics displayMetrics = this.f60867a.getResources().getDisplayMetrics();
            if (iIntValue <= 0 || iIntValue > displayMetrics.widthPixels) {
                iIntValue = displayMetrics.widthPixels;
            }
            int i2 = iIntValue;
            int i3 = (iIntValue2 <= 0 || iIntValue2 > displayMetrics.heightPixels) ? displayMetrics.heightPixels : iIntValue2;
            if (c16265d.getAdPatternType() == 2) {
                m72169a(interfaceC16262a, c16265d, c16264c, this.f60883q, c15950i, view, ((SplashAdLoader) c16510a.getAdLoader()).getVideoIsMute(), i2, i3);
                return;
            } else {
                m72168a(interfaceC16262a, c16265d, c16264c, this.f60883q, view, i2, i3);
                return;
            }
        }
        if (iValue == AdType.FEED.value()) {
            MeishuSplashRootView meishuSplashRootView2 = (MeishuSplashRootView) layoutInflaterFrom.inflate(C15841R.layout.ms_layout_native_splash, (ViewGroup) null);
            this.f60883q = meishuSplashRootView2;
            c16264c.f60816e = meishuSplashRootView2;
            c16264c.adView = meishuSplashRootView2;
            meishuSplashRootView2.post(new j(c16265d, c16264c, interfaceC16262a, view));
            m72167a(interfaceC16262a, c16265d, c16264c, this.f60883q, view);
            return;
        }
        m72164a(interfaceC16262a, "unsupported type", ErrorCodeUtil.UNSUPPORTED_TYPE);
    }

    /* JADX INFO: renamed from: a */
    public final void m72167a(InterfaceC16262a interfaceC16262a, C16265d c16265d, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, View view) {
        new DownloadView().handleDownloadView(meishuSplashRootView, c16265d);
        if (c16265d.getAdPatternType() == 2) {
            new C15950i(meishuSplashRootView).m71669a(c16265d.f60693g, 86400000, true, new C16195e(this, interfaceC16262a, c16265d, c16264c, meishuSplashRootView, view));
        } else {
            C15953a.m71680a(c16265d.getImageUrls()[0], new C16211j0(this, interfaceC16262a, c16265d, c16264c, meishuSplashRootView, view), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m72151a(C16276v c16276v, byte[] bArr, MeishuSplashRootView meishuSplashRootView, boolean z, BaseAdSlot baseAdSlot, C16264c c16264c, InterfaceC16262a interfaceC16262a, NormalMediaView normalMediaView) {
        int height;
        int videoWidth;
        Bitmap bitmapDecodeByteArray;
        boolean z2;
        View viewInflate;
        int i2;
        int i3;
        DisplayMetrics displayMetrics = c16276v.f60867a.getResources().getDisplayMetrics();
        ImageView imageView = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_layout_native_splash_bg);
        SplashSkipView splashSkipView = (SplashSkipView) meishuSplashRootView.findViewById(C15841R.id.ms_skipView);
        RelativeLayout relativeLayout = (RelativeLayout) meishuSplashRootView.findViewById(C15841R.id.ms_native_splash_ad_container);
        View viewInflate2 = View.inflate(c16276v.f60867a, C15841R.layout.ms_layout_native_splash_1, null);
        if (normalMediaView != null) {
            videoWidth = normalMediaView.getMeishuVideoView().getMediaPlayer().getVideoWidth();
            height = normalMediaView.getMeishuVideoView().getMediaPlayer().getVideoHeight();
        } else if (z) {
            GifImageView gifImageView = new GifImageView(c16276v.f60867a);
            gifImageView.setBytes(bArr);
            int gifWidth = gifImageView.getGifWidth();
            height = gifImageView.getGifHeight();
            videoWidth = gifWidth;
        } else {
            if (bArr != null && bArr.length > 0) {
                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                if (bitmapDecodeByteArray2 != null) {
                    int width = bitmapDecodeByteArray2.getWidth();
                    height = bitmapDecodeByteArray2.getHeight();
                    bitmapDecodeByteArray = bitmapDecodeByteArray2;
                    videoWidth = width;
                } else {
                    bitmapDecodeByteArray = bitmapDecodeByteArray2;
                    height = 0;
                    videoWidth = 0;
                }
                if ((videoWidth * 1.0f) / height >= 0.67d) {
                    try {
                    } catch (Exception e2) {
                        e = e2;
                    }
                    try {
                        z2 = true;
                        viewInflate = View.inflate(c16276v.f60867a, C15841R.layout.ms_layout_native_splash_2, null);
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        viewInflate = viewInflate2;
                        z2 = false;
                    }
                    int i4 = height;
                    int i5 = videoWidth;
                    View view = viewInflate;
                    view.post(new C16213k0(c16276v, c16264c, meishuSplashRootView, interfaceC16262a, splashSkipView));
                    relativeLayout.addView(view, -1, -1);
                    RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C15841R.id.activity_sdk_splash_mediaContainer);
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(C15841R.id.ms_layout_native_splash_ll);
                    GifImageView gifImageView2 = (GifImageView) view.findViewById(C15841R.id.layout_native_splash_imageview);
                    TextView textView = (TextView) view.findViewById(C15841R.id.layout_native_splash_title);
                    ImageView imageView2 = (ImageView) view.findViewById(C15841R.id.layout_native_splash_icon);
                    ImageView imageView3 = (ImageView) view.findViewById(C15841R.id.layout_native_splash_score);
                    TextView textView2 = (TextView) view.findViewById(C15841R.id.layout_native_splash_desc);
                    TextView textView3 = (TextView) view.findViewById(C15841R.id.ms_jump_btn);
                    if (normalMediaView != null) {
                        relativeLayout2.removeAllViews();
                        relativeLayout2.addView(normalMediaView, -1, -1);
                        ExecutorService executorService = C16085h0.f60202a;
                        C16085h0.b.f60206a.m71901a(new C16215l0(c16276v, normalMediaView, imageView));
                    } else if (z) {
                        if (!gifImageView2.isAnimating()) {
                            gifImageView2.setBytes(bArr);
                            c16264c.setWidth(Integer.valueOf(gifImageView2.getGifWidth()));
                            c16264c.setHeight(Integer.valueOf(gifImageView2.getGifHeight()));
                            gifImageView2.startAnimation();
                        }
                    } else {
                        if (bArr != null && bArr.length > 0) {
                            if (bitmapDecodeByteArray == null) {
                                i2 = 0;
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                            } else {
                                i2 = 0;
                            }
                            Bitmap bitmap = bitmapDecodeByteArray;
                            if (bitmap != null) {
                                gifImageView2.setImageBitmap(bitmap);
                            }
                            Bitmap bitmapDecodeByteArray3 = BitmapFactory.decodeByteArray(bArr, i2, bArr.length);
                            if (bitmapDecodeByteArray3 != null) {
                                c16276v.f60867a.getApplicationContext();
                                imageView.setImageBitmap(C16079f0.m71880a(bitmapDecodeByteArray3, 25));
                            }
                        }
                        boolean z3 = i2;
                        C15950i c15950i = new C15950i(meishuSplashRootView);
                        if (!z2) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                            double d2 = ((double) displayMetrics.widthPixels) * 0.86d;
                            layoutParams.width = (int) d2;
                            layoutParams.height = (int) ((d2 * ((double) i4)) / ((double) i5));
                            int i6 = (int) (((double) displayMetrics.heightPixels) * 0.07d);
                            layoutParams.topMargin = i6;
                            layoutParams.bottomMargin = i6;
                            linearLayout.setLayoutParams(layoutParams);
                            if (C16084h.m71898d(c16264c.f60813b.getAct_type()) || C16084h.m71899e(c16264c.f60813b.getAct_type())) {
                                Drawable drawable = c16276v.f60867a.getResources().getDrawable(C15841R.drawable.ms_shake_angle);
                                drawable.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, 100, 100);
                                textView3.setPadding(60, z3 ? 1 : 0, 60, z3 ? 1 : 0);
                                textView3.setCompoundDrawables(drawable, null, null, null);
                            }
                            textView.setVisibility(8);
                            textView2.setVisibility(8);
                            imageView3.setVisibility(8);
                            imageView2.setVisibility(8);
                        } else {
                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                            layoutParams2.width = (int) (((double) displayMetrics.widthPixels) * 0.86d);
                            layoutParams2.height = -2;
                            int i7 = (int) (((double) displayMetrics.heightPixels) * 0.07d);
                            layoutParams2.topMargin = i7;
                            layoutParams2.bottomMargin = i7;
                            linearLayout.setLayoutParams(layoutParams2);
                            if (C16084h.m71898d(c16264c.f60813b.getAct_type()) || C16084h.m71899e(c16264c.f60813b.getAct_type())) {
                                Drawable drawable2 = c16276v.f60867a.getResources().getDrawable(C15841R.drawable.ms_shake_angle);
                                drawable2.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, 100, 100);
                                textView3.setPadding(60, z3 ? 1 : 0, 60, z3 ? 1 : 0);
                                textView3.setCompoundDrawables(drawable2, null, null, null);
                            }
                            C16233f c16233f = (C16233f) baseAdSlot;
                            if (!TextUtils.isEmpty(c16233f.desc)) {
                                textView2.setVisibility(z3 ? 1 : 0);
                                textView2.setText(c16233f.title);
                                i3 = 8;
                            } else {
                                i3 = 8;
                                textView2.setVisibility(8);
                                imageView3.setVisibility(z3 ? 1 : 0);
                            }
                            if (!TextUtils.isEmpty(baseAdSlot.getAppName())) {
                                textView.setVisibility(z3 ? 1 : 0);
                                textView.setText(baseAdSlot.getAppName());
                            } else {
                                textView.setVisibility(i3);
                                imageView3.setVisibility(i3);
                            }
                            C16233f c16233f2 = (C16233f) baseAdSlot;
                            if (!TextUtils.isEmpty(c16233f2.iconUrl)) {
                                imageView2.setVisibility(z3 ? 1 : 0);
                                c15950i.f59810d = imageView2;
                                c15950i.m71668a(c16233f2.iconUrl, z3);
                            } else {
                                imageView2.setVisibility(i3);
                            }
                        }
                        if (baseAdSlot.getInteractionType() != 0) {
                            textView3.setText("点击跳转详情页或第三方应用");
                            if (C16084h.m71898d(c16264c.f60813b.getAct_type())) {
                                textView3.setText("点击/摇一摇跳转详情页");
                            } else if (C16084h.m71899e(c16264c.f60813b.getAct_type())) {
                                textView3.setText("点击/扭动手机跳转详情页");
                            }
                        } else {
                            textView3.setText("点击下载第三方应用");
                            if (C16084h.m71898d(c16264c.f60813b.getAct_type())) {
                                textView3.setText("点击/摇一摇下载第三方应用");
                            } else if (C16084h.m71899e(c16264c.f60813b.getAct_type())) {
                                textView3.setText("点击/扭动手机下载第三方应用");
                            }
                        }
                        textView3.setOnClickListener(new C16186b(c16276v, c16264c, interfaceC16262a, splashSkipView));
                    }
                    i2 = 0;
                    boolean z32 = i2;
                    C15950i c15950i2 = new C15950i(meishuSplashRootView);
                    if (!z2) {
                    }
                    if (baseAdSlot.getInteractionType() != 0) {
                    }
                    textView3.setOnClickListener(new C16186b(c16276v, c16264c, interfaceC16262a, splashSkipView));
                }
                viewInflate = viewInflate2;
                z2 = false;
                int i42 = height;
                int i52 = videoWidth;
                View view2 = viewInflate;
                view2.post(new C16213k0(c16276v, c16264c, meishuSplashRootView, interfaceC16262a, splashSkipView));
                relativeLayout.addView(view2, -1, -1);
                RelativeLayout relativeLayout22 = (RelativeLayout) view2.findViewById(C15841R.id.activity_sdk_splash_mediaContainer);
                LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(C15841R.id.ms_layout_native_splash_ll);
                GifImageView gifImageView22 = (GifImageView) view2.findViewById(C15841R.id.layout_native_splash_imageview);
                TextView textView4 = (TextView) view2.findViewById(C15841R.id.layout_native_splash_title);
                ImageView imageView22 = (ImageView) view2.findViewById(C15841R.id.layout_native_splash_icon);
                ImageView imageView32 = (ImageView) view2.findViewById(C15841R.id.layout_native_splash_score);
                TextView textView22 = (TextView) view2.findViewById(C15841R.id.layout_native_splash_desc);
                TextView textView32 = (TextView) view2.findViewById(C15841R.id.ms_jump_btn);
                if (normalMediaView != null) {
                }
                i2 = 0;
                boolean z322 = i2;
                C15950i c15950i22 = new C15950i(meishuSplashRootView);
                if (!z2) {
                }
                if (baseAdSlot.getInteractionType() != 0) {
                }
                textView32.setOnClickListener(new C16186b(c16276v, c16264c, interfaceC16262a, splashSkipView));
            }
            height = 0;
            videoWidth = 0;
        }
        bitmapDecodeByteArray = null;
        if ((videoWidth * 1.0f) / height >= 0.67d) {
        }
        viewInflate = viewInflate2;
        z2 = false;
        int i422 = height;
        int i522 = videoWidth;
        View view22 = viewInflate;
        view22.post(new C16213k0(c16276v, c16264c, meishuSplashRootView, interfaceC16262a, splashSkipView));
        relativeLayout.addView(view22, -1, -1);
        RelativeLayout relativeLayout222 = (RelativeLayout) view22.findViewById(C15841R.id.activity_sdk_splash_mediaContainer);
        LinearLayout linearLayout22 = (LinearLayout) view22.findViewById(C15841R.id.ms_layout_native_splash_ll);
        GifImageView gifImageView222 = (GifImageView) view22.findViewById(C15841R.id.layout_native_splash_imageview);
        TextView textView42 = (TextView) view22.findViewById(C15841R.id.layout_native_splash_title);
        ImageView imageView222 = (ImageView) view22.findViewById(C15841R.id.layout_native_splash_icon);
        ImageView imageView322 = (ImageView) view22.findViewById(C15841R.id.layout_native_splash_score);
        TextView textView222 = (TextView) view22.findViewById(C15841R.id.layout_native_splash_desc);
        TextView textView322 = (TextView) view22.findViewById(C15841R.id.ms_jump_btn);
        if (normalMediaView != null) {
        }
        i2 = 0;
        boolean z3222 = i2;
        C15950i c15950i222 = new C15950i(meishuSplashRootView);
        if (!z2) {
        }
        if (baseAdSlot.getInteractionType() != 0) {
        }
        textView322.setOnClickListener(new C16186b(c16276v, c16264c, interfaceC16262a, splashSkipView));
    }

    /* JADX INFO: renamed from: a */
    public final void m72168a(InterfaceC16262a interfaceC16262a, C16265d c16265d, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, View view, int i2, int i3) {
        ImageView imageView;
        C16276v c16276v;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C16092j1 c16092j1;
        ImageView imageView2 = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_splash_image_bg);
        this.f60884r = (GifImageView) meishuSplashRootView.findViewById(C15841R.id.ms_splash_image);
        int scale_type = c16265d.getScale_type();
        if (scale_type == -1) {
            scale_type = 2;
        }
        int i9 = scale_type;
        try {
            DisplayMetrics displayMetrics = this.f60867a.getResources().getDisplayMetrics();
            if (i2 <= 0) {
                try {
                    i6 = displayMetrics.widthPixels;
                } catch (Exception e2) {
                    e = e2;
                    i4 = i2;
                    i5 = i3;
                    c16276v = this;
                    imageView = imageView2;
                    GifImageView gifImageView = c16276v.f60884r;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    m72171a(c16264c, gifImageView, imageView, i9, c16265d, interfaceC16262a, i4, i5);
                    e.printStackTrace();
                }
            } else {
                i6 = i2;
            }
            if (i3 <= 0) {
                try {
                    i7 = displayMetrics.heightPixels;
                } catch (Exception e3) {
                    e = e3;
                    i5 = i3;
                    c16276v = this;
                    imageView = imageView2;
                    i4 = i6;
                    GifImageView gifImageView2 = c16276v.f60884r;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    m72171a(c16264c, gifImageView2, imageView, i9, c16265d, interfaceC16262a, i4, i5);
                    e.printStackTrace();
                }
            } else {
                i7 = i3;
            }
            try {
                this.f60884r.setVisibility(0);
                meishuSplashRootView.findViewById(C15841R.id.ms_splash_video).setVisibility(8);
                if (this.f60880n == 0) {
                    try {
                        this.f60880n = System.currentTimeMillis();
                    } catch (Exception e4) {
                        e = e4;
                        i5 = i7;
                        c16276v = this;
                        imageView = imageView2;
                        i4 = i6;
                        GifImageView gifImageView22 = c16276v.f60884r;
                        ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                        m72171a(c16264c, gifImageView22, imageView, i9, c16265d, interfaceC16262a, i4, i5);
                        e.printStackTrace();
                    }
                }
                C16095k1 c16095k1 = new C16095k1();
                String str = c16265d.getImageUrls()[0];
                int iM72160a = m72160a(c16265d.getMaterialTimeout(2000));
                imageView = imageView2;
                int i10 = i7;
                try {
                    c16095k1.f60217a = new C16275u(this, c16264c, meishuSplashRootView, interfaceC16262a, view, imageView2, i9, c16265d, i6, i10);
                    try {
                        new Timer().schedule(new C16089i1(c16095k1), iM72160a > 0 ? iM72160a : 2000L);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    c16092j1 = new C16092j1(c16095k1);
                    OkHttpClient okHttpClient = C16063a0.f60102a;
                    i8 = i10;
                } catch (Exception e5) {
                    e = e5;
                    i8 = i10;
                }
                try {
                    C15955c.m71685a(str, new C16070c0(c16092j1, i9, i6, i8));
                } catch (Exception e6) {
                    e = e6;
                    c16276v = this;
                    i5 = i8;
                    i4 = i6;
                    GifImageView gifImageView222 = c16276v.f60884r;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    m72171a(c16264c, gifImageView222, imageView, i9, c16265d, interfaceC16262a, i4, i5);
                    e.printStackTrace();
                }
            } catch (Exception e7) {
                e = e7;
                i8 = i7;
                imageView = imageView2;
            }
        } catch (Exception e8) {
            e = e8;
            imageView = imageView2;
            c16276v = this;
            i4 = i2;
            i5 = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72152a(boolean z, InterfaceC16262a interfaceC16262a, C16264c c16264c) {
        if (!z || interfaceC16262a == null) {
            return;
        }
        ((C16516g) interfaceC16262a).onADLoaded(c16264c);
    }

    /* JADX INFO: renamed from: a */
    public final void m72171a(C16264c c16264c, ImageView imageView, ImageView imageView2, int i2, C16265d c16265d, InterfaceC16262a interfaceC16262a, int i3, int i4) {
        this.f60885s = true;
        if (c16264c.f60813b.getAdPatternType() != 2) {
            try {
                C16110p1.m71955c(c16264c.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "加载失败 cid:" + c16265d.getCid());
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C16110p1.m71954b(c16265d.getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "加载失败,cid=" + c16265d.getCid());
        }
        try {
            byte[] bArrM71885a = C16079f0.m71885a(c16265d.getDefImage());
            if (bArrM71885a != null) {
                m72172a(c16264c, imageView, imageView2, i2, c16265d, interfaceC16262a, i3, i4, bArrM71885a, true);
                return;
            }
            String[] eventUrl = c16265d.getEventUrl();
            Integer num = ErrorCodeUtil.RES_LOAD_ERROR;
            C16110p1.m71954b(eventUrl, num.intValue(), "load res error defImage is null,cid=" + c16265d.getCid());
            m72164a(interfaceC16262a, "load res error defImage is null,cid=" + c16265d.getCid(), num);
        } catch (Throwable th2) {
            String[] eventUrl2 = c16265d.getEventUrl();
            Integer num2 = ErrorCodeUtil.RES_LOAD_ERROR;
            int iIntValue = num2.intValue();
            StringBuilder sbM71655a = C15897a.m71655a("load res error ,cid=");
            sbM71655a.append(c16265d.getCid());
            sbM71655a.append(",throwable=");
            sbM71655a.append(th2.getMessage());
            C16110p1.m71954b(eventUrl2, iIntValue, sbM71655a.toString());
            StringBuilder sbM71655a2 = C15897a.m71655a("load res error ,cid=");
            sbM71655a2.append(c16265d.getCid());
            sbM71655a2.append(",throwable=");
            sbM71655a2.append(th2.getMessage());
            m72164a(interfaceC16262a, sbM71655a2.toString(), num2);
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72172a(C16264c c16264c, ImageView imageView, ImageView imageView2, int i2, C16265d c16265d, InterfaceC16262a interfaceC16262a, int i3, int i4, byte[] bArr, boolean z) {
        try {
            imageView.setVisibility(0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            if (bitmapDecodeByteArray != null) {
                Bitmap[] bitmapArrM72154a = m72154a(i2, bitmapDecodeByteArray, i3, i4);
                if (bitmapArrM72154a.length == 2) {
                    bitmapDecodeByteArray = bitmapArrM72154a[0];
                    m72163a(i2, bitmapDecodeByteArray, imageView, imageView2, bitmapArrM72154a[1]);
                }
                C16098l1.m71928a(c16265d, z ? 3 : 2, z);
                c16264c.setWidth(Integer.valueOf(bitmapDecodeByteArray.getWidth()));
                c16264c.setHeight(Integer.valueOf(bitmapDecodeByteArray.getHeight()));
                this.f60882p = System.currentTimeMillis();
                m72152a(this.f60865A != 1, interfaceC16262a, c16264c);
                this.f60874h = true;
                try {
                    c16265d.getAppendInfo().getResLoadSuccess().m71830a(true);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (this.f60872f != 1 || this.f60873g) {
                    c16265d.setMonitorUrl(C16088i0.m71916b(c16265d.getMonitorUrl(), m72162a()));
                    if (c16265d.getAdPatternType() == 2) {
                        C16088i0.m71914b(c16265d.getMonitorUrl());
                    }
                    m72173a(c16264c, interfaceC16262a);
                    return;
                }
                return;
            }
            String[] eventUrl = c16265d.getEventUrl();
            Integer num = ErrorCodeUtil.RES_LOAD_ERROR;
            C16110p1.m71954b(eventUrl, num.intValue(), "load res error defImage bitmap is null,cid=" + c16265d.getCid());
            m72164a(interfaceC16262a, "load res error defImage bitmap is null,cid=" + c16265d.getCid(), num);
            if (z) {
                String defImage = c16265d.getDefImage();
                RenderScript renderScript = C16079f0.f60189a;
                try {
                    if (TextUtils.isEmpty(defImage)) {
                        return;
                    }
                    String strM71881a = C16079f0.m71881a(defImage, PictureMimeType.JPG);
                    File file = new File(C16079f0.m71887b(), strM71881a);
                    if (file.exists()) {
                        file.delete();
                    }
                    AdSdk.getSharedPreferences().edit().remove(strM71881a).apply();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            return;
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        e4.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap[] m72154a(int i2, Bitmap bitmap, int i3, int i4) {
        try {
            switch (i2) {
                case 1:
                    if ((bitmap.getHeight() * 1.0f) / i4 > (bitmap.getWidth() * 1.0f) / i3) {
                        return m72157b(bitmap, i3, i4, i2);
                    }
                    return m72155a(bitmap, i3, i4, i2);
                case 2:
                default:
                    if ((bitmap.getWidth() * 1.0f) / i3 > (bitmap.getHeight() * 1.0f) / i4) {
                        return m72157b(bitmap, i3, i4, i2);
                    }
                    return m72155a(bitmap, i3, i4, i2);
                case 3:
                case 4:
                case 5:
                    return m72157b(bitmap, i3, i4, i2);
                case 6:
                case 7:
                case 8:
                    return m72155a(bitmap, i3, i4, i2);
                case 9:
                    return new Bitmap[]{bitmap, null};
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return new Bitmap[]{bitmap, null};
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72163a(int i2, Bitmap bitmap, ImageView imageView, ImageView imageView2, Bitmap bitmap2) {
        try {
            if (bitmap2 != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER);
            } else {
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
            }
            if (i2 == 9) {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            imageView.setImageBitmap(bitmap);
        } catch (Throwable th) {
            th.printStackTrace();
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if (bitmap2 != null) {
            try {
                imageView2.setVisibility(0);
                imageView2.setImageBitmap(bitmap2);
                imageView2.setImageAlpha(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap[] m72155a(Bitmap bitmap, int i2, int i3, int i4) {
        int i5;
        int i6;
        Bitmap[] bitmapArr = new Bitmap[2];
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = (i3 * 1.0f) / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        bitmapCreateBitmap.getHeight();
        int width2 = bitmapCreateBitmap.getWidth();
        if (width2 < i2) {
            try {
                AdSdk.getContext();
                bitmapArr[1] = C16079f0.m71880a(bitmapCreateBitmap, 25);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            if (i4 == 6 || i4 == 2 || i4 == 1) {
                i5 = (width2 - i2) / 2;
            } else if (i4 != 7 && i4 == 8) {
                i5 = width2 - i2;
            } else {
                i6 = 0;
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i6, 0, i2, i3, (Matrix) null, false);
            }
            i6 = i5;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i6, 0, i2, i3, (Matrix) null, false);
        }
        bitmapArr[0] = bitmapCreateBitmap;
        return bitmapArr;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|91|3|4|89|5|12|(2:14|(1:18))(18:20|(1:22)(1:23)|(1:25)(1:26)|27|(1:29)|30|(0)(1:33)|93|34|(2:36|(1:38)(2:41|(1:45)))(1:46)|49|88|50|(1:55)|58|(1:68)(2:62|(1:67)(2:66|94))|69|(2:84|97)(2:80|(2:82|95)(2:83|96)))|19|93|34|(0)(0)|49|88|50|(2:52|55)|58|(2:60|68)(0)|69|(0)|84|97|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010d, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8 A[Catch: Exception -> 0x00f7, TryCatch #3 {Exception -> 0x00f7, blocks: (B:34:0x00dc, B:36:0x00e8, B:38:0x00ee, B:41:0x00f9, B:43:0x0100, B:45:0x0104, B:46:0x010a), top: B:93:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a A[Catch: Exception -> 0x00f7, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f7, blocks: (B:34:0x00dc, B:36:0x00e8, B:38:0x00ee, B:41:0x00f9, B:43:0x0100, B:45:0x0104, B:46:0x010a), top: B:93:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018b  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m72169a(InterfaceC16262a interfaceC16262a, C16265d c16265d, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, C15950i c15950i, View view, boolean z, int i2, int i3) {
        ImageView imageView;
        ?? r15;
        String str;
        C16185a0 c16185a0;
        File file;
        File fileM71673a;
        C15950i c15950i2;
        byte[] bArrM71885a;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        meishuSplashRootView.setVisibility(4);
        meishuSplashRootView.findViewById(C15841R.id.ms_splash_image).setVisibility(8);
        ImageView imageView2 = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_splash_image_bg);
        imageView2.setVisibility(0);
        try {
            imageView = imageView2;
            try {
                new Timer().schedule(new C16305z(this, c16265d, interfaceC16262a, c16264c, i2, i3, view), m72160a(c16265d.getMaterialTimeout(2500)));
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            imageView = imageView2;
        }
        this.f60880n = System.currentTimeMillis();
        String video_cover = c16265d.getVideo_cover();
        try {
            if (TextUtils.isEmpty(video_cover)) {
                this.f60888v = 2;
                if (this.f60887u == 2 && this.f60889w == 2) {
                    m72164a(interfaceC16262a, "video load error,def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
                }
            } else {
                c16265d.getScale_type();
                DisplayMetrics displayMetrics = this.f60867a.getResources().getDisplayMetrics();
                int i4 = i2 <= 0 ? displayMetrics.widthPixels : i2;
                int i5 = i3 <= 0 ? displayMetrics.heightPixels : i3;
                if (this.f60880n == 0) {
                    this.f60880n = System.currentTimeMillis();
                }
                if (!TextUtils.isEmpty(c16265d.getVideo_cover())) {
                    r15 = 1;
                    C15953a.m71680a(video_cover, new C16193d0(this, c16264c, c16265d, interfaceC16262a, i4, i5, view), true);
                }
                bArrM71885a = C16079f0.m71885a(c16265d.getDefImage());
                this.f60890x = bArrM71885a;
                if (bArrM71885a != null) {
                    String defImage = c16265d.getDefImage();
                    if (defImage != null) {
                        C16063a0.m71818a(defImage, new C16191c0(this, interfaceC16262a), (boolean) r15);
                    } else {
                        this.f60889w = 2;
                        if (this.f60887u == 2 && this.f60888v == 2) {
                            m72164a(interfaceC16262a, "video load error,def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
                        }
                    }
                } else {
                    this.f60889w = r15;
                }
                int i6 = this.f60872f;
                str = c16265d.f60693g;
                c16185a0 = new C16185a0(this, c16264c, c16265d, meishuSplashRootView, interfaceC16262a, view, i2, i3, z, atomicBoolean, imageView, c15950i);
                C15948g.m71675a(AdSdk.getContext());
                file = null;
                fileM71673a = C15948g.m71673a(C15948g.m71678b(AdSdk.getContext()), str, null);
                if (fileM71673a != null && fileM71673a.exists()) {
                    file = fileM71673a;
                }
                if (file == null && file.exists()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    if (file.length() > 0 && jCurrentTimeMillis < 86400000) {
                        SdkHandler.getInstance().runOnUiThread(new C15942a(c15950i, c16185a0, str, file));
                        return;
                    } else {
                        c15950i2 = c15950i;
                        file.delete();
                    }
                } else {
                    c15950i2 = c15950i;
                }
                if (C16115r0.m71967a() <= 0 && i6 == 0 && C16115r0.m71967a() > 0 && !TextUtils.isEmpty(str) && !str.trim().toLowerCase().contains("m3u8") && str.trim().toLowerCase().startsWith("http")) {
                    int iM71967a = C16115r0.m71967a();
                    C15943b c15943b = new C15943b(c15950i2, c16185a0);
                    if (TextUtils.isEmpty(str)) {
                        c15943b.m71663a();
                        return;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ExecutorService executorService = C16085h0.f60202a;
                    C16085h0.b.f60206a.m71901a(new C16286a(0, iM71967a, jCurrentTimeMillis2, c15943b, str));
                    return;
                }
                c15950i2.m71669a(str, 86400000, false, new C15944c(c15950i2, c16185a0));
                return;
            }
            C15948g.m71675a(AdSdk.getContext());
            file = null;
            fileM71673a = C15948g.m71673a(C15948g.m71678b(AdSdk.getContext()), str, null);
            if (fileM71673a != null) {
                file = fileM71673a;
            }
            if (file == null) {
                c15950i2 = c15950i;
            }
            if (C16115r0.m71967a() <= 0) {
            }
            c15950i2.m71669a(str, 86400000, false, new C15944c(c15950i2, c16185a0));
            return;
        } catch (Throwable th3) {
            th3.printStackTrace();
            c16185a0.onFail(0, "mediaPlayer loadVideo error");
            return;
        }
        r15 = 1;
        bArrM71885a = C16079f0.m71885a(c16265d.getDefImage());
        this.f60890x = bArrM71885a;
        if (bArrM71885a != null) {
        }
        int i62 = this.f60872f;
        str = c16265d.f60693g;
        c16185a0 = new C16185a0(this, c16264c, c16265d, meishuSplashRootView, interfaceC16262a, view, i2, i3, z, atomicBoolean, imageView, c15950i);
    }

    /* JADX INFO: renamed from: a */
    public static void m72144a(C16265d c16265d) {
        try {
            c16265d.getAppendInfo().getResLoadSuccess().m71830a(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72149a(C16276v c16276v, C16264c c16264c, C16265d c16265d, int i2, int i3, InterfaceC16262a interfaceC16262a, View view) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (c16276v.f60891y) {
            return;
        }
        c16276v.f60891y = true;
        if (c16276v.f60887u == 2 && c16276v.f60888v == 2 && c16276v.f60889w == 2) {
            StringBuilder sbM71655a = C15897a.m71655a("load res all error,cid=");
            sbM71655a.append(c16265d.getCid());
            c16276v.m72164a(interfaceC16262a, sbM71655a.toString(), ErrorCodeUtil.RES_LOAD_ERROR);
            return;
        }
        c16276v.f60881o = System.currentTimeMillis();
        int scale_type = c16265d.getScale_type();
        int i4 = scale_type == -1 ? 2 : scale_type;
        DisplayMetrics displayMetrics = c16276v.f60867a.getResources().getDisplayMetrics();
        int i5 = i2 <= 0 ? displayMetrics.widthPixels : i2;
        int i6 = i3 <= 0 ? displayMetrics.heightPixels : i3;
        GifImageView gifImageView = (GifImageView) c16276v.f60883q.findViewById(C15841R.id.ms_splash_image);
        c16276v.f60884r = gifImageView;
        gifImageView.setVisibility(0);
        c16276v.f60883q.findViewById(C15841R.id.ms_splash_video).setVisibility(8);
        c16276v.f60882p = System.currentTimeMillis();
        c16276v.m72161a(c16264c, c16276v.f60883q, interfaceC16262a, view, true);
        ImageView imageView = (ImageView) c16276v.f60883q.findViewById(C15841R.id.ms_splash_image_bg);
        if (c16276v.f60888v == 1 && (bArr3 = c16276v.f60886t) != null) {
            c16276v.m72172a(c16264c, c16276v.f60884r, imageView, i4, c16265d, interfaceC16262a, i5, i6, bArr3, false);
            return;
        }
        if (c16276v.f60877k) {
            if (c16276v.f60889w != 1 || (bArr2 = c16276v.f60890x) == null) {
                return;
            }
            c16276v.m72172a(c16264c, c16276v.f60884r, imageView, i4, c16265d, interfaceC16262a, i5, i6, bArr2, true);
            return;
        }
        if (c16276v.f60888v == 2 && c16276v.f60889w == 1 && (bArr = c16276v.f60890x) != null) {
            c16276v.m72172a(c16264c, c16276v.f60884r, imageView, i4, c16265d, interfaceC16262a, i5, i6, bArr, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72165a(C16233f c16233f, InterfaceC16228a interfaceC16228a, AbstractC15903b abstractC15903b) {
        int i2;
        PackageBean.AdBean adBean;
        try {
            this.f60870d = c16233f.getEventUrl();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        boolean z = abstractC15903b instanceof RewardVideoLoader;
        NormalMediaView normalMediaView = new NormalMediaView(new ContextWrapper(this.f60867a));
        normalMediaView.setAdListener(interfaceC16228a);
        ArrayList arrayList = new ArrayList();
        C16231d c16231d = new C16231d(c16233f);
        c16231d.f60673e = c16233f.title;
        c16231d.f60674f = c16233f.desc;
        c16231d.f60670b = c16233f.getAdPatternType();
        c16231d.f60671c = c16233f.iconUrl;
        c16231d.f60672d = c16233f.getImageUrls();
        c16231d.f60676h = normalMediaView;
        c16231d.f60679k = abstractC15903b.getVideoIsMute();
        c16233f.getCid();
        c16231d.f60669a = z ? AdType.REWARD.value() : 0;
        arrayList.add(c16231d);
        boolean z2 = abstractC15903b instanceof RewardVideoLoader;
        if (z2) {
            try {
                adBean = C16115r0.f60278m;
            } catch (Exception unused) {
            }
            int ar = (adBean == null || adBean.getReward() == null) ? 0 : C16115r0.f60278m.getReward().getAr();
            if (ar != 1 && C16077e1.m71848a(this.f60867a, c16233f) && c16233f.getRewardTmpId() == 1) {
                LogUtil.dev("AdNative", "rewardAr change 1. because rewardTmp 1");
                i2 = 1;
            } else {
                i2 = ar;
            }
        } else {
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("rewardAr: ");
        sb.append(i2);
        sb.append(" mainThread:");
        sb.append(Looper.myLooper() == Looper.getMainLooper());
        LogUtil.dev("AdNative", sb.toString());
        if (i2 == 1 && interfaceC16228a != null) {
            interfaceC16228a.onADLoaded(arrayList);
        }
        this.f60880n = System.currentTimeMillis();
        C16183s[] c16183sArr = new C16183s[1];
        C16258i c16258i = new C16258i(new c(c16231d, c16183sArr, interfaceC16228a, i2, arrayList));
        String h5Url = c16233f.getH5Url();
        if (!TextUtils.isEmpty(h5Url) && z2) {
            c16183sArr[0] = C16179o.m72058a(this.f60867a, h5Url, c16231d, null, new d(this, c16258i), null);
        } else {
            c16258i.m72126d(false);
        }
        if (c16233f.getAdPatternType() == 2) {
            SdkHandler.getInstance().postDelay(new e(this, c16258i), C3774b.f5560a);
            C16063a0.m71817a(c16233f.f60693g, new f(normalMediaView, c16233f, abstractC15903b, c16258i));
        } else {
            c16258i.m72124b(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72166a(C16233f c16233f, InterfaceC16228a interfaceC16228a, boolean z, boolean z2, boolean z3, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        NormalMediaView normalMediaView = new NormalMediaView(this.f60867a);
        if (c16233f.getAdPatternType() == 2) {
            this.f60880n = System.currentTimeMillis();
            C16063a0.m71817a(c16233f.f60693g, new g(normalMediaView, interfaceC16228a, z, c16233f, z3, f2, f3, z2, arrayList));
        } else {
            if (c16233f.getAdPatternType() != 11 && c16233f.getAdPatternType() != 12 && c16233f.getAdPatternType() != 13 && c16233f.getAdPatternType() != 1) {
                StringBuilder sbM71655a = C15897a.m71655a("unsupported type: ");
                sbM71655a.append(c16233f.getAdPatternType());
                LogUtil.m71804i("AdNative", sbM71655a.toString());
                m72164a(interfaceC16228a, "不支持的广告类型", ErrorCodeUtil.UNSUPPORTED_TYPE);
                return;
            }
            C16063a0.m71817a(c16233f.getImageUrls()[0], new h(c16233f, interfaceC16228a, z2, normalMediaView, arrayList));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72143a(C16233f c16233f, InterfaceC16228a interfaceC16228a, boolean z, NormalMediaView normalMediaView, List list) {
        normalMediaView.setOnVideoLoadedListener(new C16204i0(c16233f, z, list, interfaceC16228a));
        InterfaceC16223n0.c cVar = normalMediaView.f60613A;
        if (cVar != null) {
            cVar.onLoaded(normalMediaView);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m72162a() {
        return this.f60880n + "." + this.f60881o + "." + this.f60882p;
    }

    /* JADX INFO: renamed from: a */
    public final int m72160a(int i2) {
        try {
            if (this.f60879m > 0 && this.f60878l > 0) {
                return Math.max(Math.min(this.f60879m - ((int) (System.currentTimeMillis() - this.f60878l)), Math.max(i2, 0)), 0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return Math.max(i2, 0);
    }
}
