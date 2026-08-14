package com.meishu.sdk.platform.p1179ms.draw;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.draw.IDrawAd;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.draw.MeishuDrawRootView;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;
import com.meishu.sdk.platform.p1179ms.C16466d;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.io.IOException;
import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g */
/* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16473g extends AbstractC16477g<C16233f, DrawAdLoader, InterfaceC15908a> {

    /* JADX INFO: renamed from: b */
    public C16276v f61180b;

    /* JADX INFO: renamed from: c */
    public boolean f61181c;

    /* JADX INFO: renamed from: d */
    public boolean f61182d;

    /* JADX INFO: renamed from: e */
    public C16467a f61183e;

    /* JADX INFO: renamed from: f */
    public long f61184f;

    /* JADX INFO: renamed from: g */
    public long f61185g;

    /* JADX INFO: renamed from: h */
    public RecyclerAdMediaListener f61186h;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$a */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class a implements InterfaceC15908a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MeishuDrawRootView f61187a;

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
        public class C26194a extends RunnableC16036l {
            public C26194a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                C16127v0.m71994a(((C16233f) C16473g.this.f61198a).getPosId(), 3);
                String[] strArrM71916b = C16088i0.m71916b(((C16233f) C16473g.this.f61198a).getMonitorUrl(), C16473g.this.m72223b());
                C16088i0.m71911a(strArrM71916b, C16473g.this.f61183e.getAdView(), (View) null);
                if (strArrM71916b != null) {
                    LogUtil.m71801d("MeishuDrawAdWrapper", "send onAdExposure");
                    for (String str : strArrM71916b) {
                        if (!TextUtils.isEmpty(str)) {
                            C15973a.m71710a(C16473g.this.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, ((C16233f) C16473g.this.f61198a).getAct_type(), AdType.DRAW)));
                        }
                    }
                }
                C16467a c16467a = C16473g.this.f61183e;
                if (c16467a != null && c16467a.getInteractionListener() != null) {
                    C16473g.this.f61183e.getInteractionListener().onAdExposure();
                }
                if (C16473g.this.getLoaderListener() != 0) {
                    ((InterfaceC15908a) C16473g.this.getLoaderListener()).onAdExposure();
                }
                C16473g.this.f61181c = true;
            }
        }

        public a(MeishuDrawRootView meishuDrawRootView) {
            this.f61187a = meishuDrawRootView;
        }

        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public void onAdClosed() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public void onAdError() {
            if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                C16063a0.m71819a(((C16233f) C16473g.this.f61198a).getErrorUrl()[0], (Integer) (-1), "图片加载失败");
            }
            new C16466d("图片加载失败", -1).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
        }

        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public void onAdExposure() {
            MeishuDrawRootView meishuDrawRootView;
            if (C16473g.this.f61181c || (meishuDrawRootView = this.f61187a) == null) {
                return;
            }
            meishuDrawRootView.post(new C26194a());
        }

        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(IDrawAd iDrawAd) {
        }

        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public void onAdPlatformError(AdPlatformError adPlatformError) {
        }

        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public /* bridge */ /* synthetic */ void onAdReady(IDrawAd iDrawAd) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.loader.IAdLoadListener
        public void onAdRenderFail(String str, int i) {
            if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                C16063a0.m71819a(((C16233f) C16473g.this.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
            }
            new C16466d(str, Integer.valueOf(i)).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$b */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class b extends ViewOnClickListenerC16039o {
        public b() {
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            if (C16473g.this.f61183e.getInteractionListener() != null) {
                C16473g.this.f61183e.getInteractionListener().onAdClosed();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$c */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class c implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GifImageView f61191a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MeishuDrawRootView f61192b;

        public c(GifImageView gifImageView, MeishuDrawRootView meishuDrawRootView) {
            this.f61191a = gifImageView;
            this.f61192b = meishuDrawRootView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            new C16466d("图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            try {
                if (!httpResponse.isSuccessful()) {
                    if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                        C16110p1.m71954b(((C16233f) C16473g.this.f61198a).getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片资源加载错误");
                    }
                    new C16466d("图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
                    return;
                }
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                        C16110p1.m71954b(((C16233f) C16473g.this.f61198a).getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片资源加载错误");
                    }
                    new C16466d("图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
                    return;
                }
                C16473g.this.getClass();
                byte[] bArr = new byte[4];
                System.arraycopy(responseBody, 0, bArr, 0, 4);
                if (new BigInteger(1, bArr).toString(16).startsWith("47494638")) {
                    GifImageView gifImageView = this.f61191a;
                    if (gifImageView != null) {
                        gifImageView.setBytes(responseBody);
                        this.f61191a.startAnimation();
                    }
                } else {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                    if (bitmapDecodeByteArray == null) {
                        if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                            C16110p1.m71954b(((C16233f) C16473g.this.f61198a).getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片资源加载错误");
                        }
                        new C16466d("图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
                        return;
                    }
                    this.f61191a.setImageBitmap(bitmapDecodeByteArray);
                }
                C16473g.this.f61185g = System.currentTimeMillis();
                if (C16473g.this.getLoaderListener() != 0) {
                    TouchAdContainer touchAdContainer = new TouchAdContainer(C16473g.this.context);
                    touchAdContainer.setTouchPositionListener(new TouchPositionListener(C16473g.this.f61183e));
                    touchAdContainer.addView(this.f61192b);
                    C16473g.this.f61183e.setAdView(touchAdContainer);
                    ((InterfaceC15908a) C16473g.this.getLoaderListener()).onAdLoaded(C16473g.this.f61183e);
                    ((InterfaceC15908a) C16473g.this.getLoaderListener()).onAdReady(C16473g.this.f61183e);
                }
            } catch (Throwable th) {
                if (((C16233f) C16473g.this.f61198a).getErrorUrl() != null) {
                    C16110p1.m71954b(((C16233f) C16473g.this.f61198a).getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片资源加载错误");
                }
                new C16466d("图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR).post(((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener());
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$d */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class d extends ViewOnClickListenerC16039o {
        public d() {
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            C16473g c16473g = C16473g.this;
            if (c16473g.f61181c) {
                T t = c16473g.f61198a;
                if (t != 0 && ((C16233f) t).getCbc() == 0 && C16473g.this.f61183e.getInteractionListener() != null) {
                    C16473g.this.f61183e.getInteractionListener().onAdClicked();
                }
                AdSlot adSlot = C16473g.this.f61183e.f61169a;
                if (adSlot instanceof BaseAdSlot) {
                    ((BaseAdSlot) adSlot).setClkActType(2);
                }
                C16078f.m71862a((InterfaceC16465c) C16473g.this.f61183e, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$e */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class e extends ViewOnClickListenerC16039o {
        public e() {
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            C16473g c16473g = C16473g.this;
            if (c16473g.f61181c) {
                T t = c16473g.f61198a;
                if (t != 0 && ((C16233f) t).getCbc() == 0 && C16473g.this.f61183e.getInteractionListener() != null) {
                    C16473g.this.f61183e.getInteractionListener().onAdClicked();
                }
                AdSlot adSlot = C16473g.this.f61183e.f61169a;
                if (adSlot instanceof BaseAdSlot) {
                    ((BaseAdSlot) adSlot).setClkActType(1);
                }
                C16078f.m71862a((InterfaceC16465c) C16473g.this.f61183e, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.g$f */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class f implements RecyclerAdMediaListener {
        public f() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onProgressUpdate(long j, long j2) {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoCompleted() {
            C16467a c16467a = C16473g.this.f61183e;
            if (c16467a == null || c16467a.getInteractionListener() == null) {
                return;
            }
            C16473g.this.f61183e.getDrawVideoListener().playCompletion();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoError() {
            if (((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener() != null) {
                ((DrawAdLoader) C16473g.this.getAdLoader()).getLoaderListener().onAdRenderFail("视频加载失败", -1);
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoLoaded() {
            C16473g c16473g = C16473g.this;
            if (c16473g.f61182d) {
                return;
            }
            c16473g.f61182d = true;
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

    public C16473g(DrawAdLoader drawAdLoader, C16233f c16233f) {
        super(drawAdLoader, c16233f);
        this.f61181c = false;
        this.f61182d = false;
        this.f61186h = new f();
        this.f61180b = new C16276v(drawAdLoader.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m72224c() {
        MeishuDrawRootView meishuDrawRootView = (MeishuDrawRootView) LayoutInflater.from(this.context).inflate(C15841R.layout.ms_draw_ad_layout, (ViewGroup) null).findViewById(C15841R.id.ms_draw_rootView);
        meishuDrawRootView.setAdListener(new a(meishuDrawRootView));
        C15950i c15950i = new C15950i(meishuDrawRootView);
        this.f61183e = new C16467a(this.f61198a, null);
        GifImageView gifImageView = (GifImageView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_image);
        TextView textView = (TextView) meishuDrawRootView.findViewById(C15841R.id.draw_ad_detail_title);
        TextView textView2 = (TextView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_detail_desc);
        ImageView imageView = (ImageView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_close_button);
        textView.setText(((C16233f) this.f61198a).title);
        textView2.setText(((C16233f) this.f61198a).f60689c);
        imageView.setOnClickListener(new b());
        if (((C16233f) this.f61198a).getImageUrls() == null || ((C16233f) this.f61198a).getImageUrls().length == 0) {
            LogUtil.m71804i("MeishuDrawAdWrapper", "empty srcUrls");
            new C16466d("empty srcUrls", ErrorCodeUtil.EMPTY_SRC_URL).post(((DrawAdLoader) getAdLoader()).getLoaderListener());
            return;
        }
        if (((C16233f) this.f61198a).getAdPatternType() != 1 && ((C16233f) this.f61198a).getAdPatternType() != 12) {
            StringBuilder sbM71655a = C15897a.m71655a("unsupported type: ");
            sbM71655a.append(((C16233f) this.f61198a).getAdPatternType());
            LogUtil.m71804i("MeishuDrawAdWrapper", sbM71655a.toString());
            if (((C16233f) this.f61198a).getErrorUrl() != null) {
                C16110p1.m71954b(((C16233f) this.f61198a).getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片资源加载错误");
            }
            new C16466d("unsupported type", ErrorCodeUtil.UNSUPPORTED_TYPE).post(((DrawAdLoader) getAdLoader()).getLoaderListener());
            return;
        }
        if (!AdSdk.adConfig().showLogo()) {
            c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
        } else if (!TextUtils.isEmpty(((C16233f) this.f61198a).getFromLogo())) {
            c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(((C16233f) this.f61198a).getFromLogo(), false);
        }
        C15953a.m71680a(((C16233f) this.f61198a).getImageUrls()[0], new c(gifImageView, meishuDrawRootView), true);
        TextView textView3 = (TextView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_detail_btn);
        boolean z = (((C16233f) this.f61198a).getAct_type() & 1) == 1;
        if (!z && (((C16233f) this.f61198a).getAct_type() & 2) == 2) {
            textView3.setOnClickListener(new d());
        }
        if (z) {
            meishuDrawRootView.setOnClickListener(new e());
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f61184f = jCurrentTimeMillis;
            T t = this.f61198a;
            ((C16233f) t).f60685C = jCurrentTimeMillis;
            int act_type = ((C16233f) t).getAct_type();
            if ((act_type & 1) != 1 && (act_type & 2) != 2) {
                ((C16233f) this.f61198a).setAct_type(act_type | 1);
            }
            if (((C16233f) this.f61198a).getAdPatternType() == 2) {
                C16063a0.m71817a(((C16233f) this.f61198a).getImageUrls()[0], new C16472f(this));
            } else {
                m72224c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public String m72223b() {
        return this.f61184f + ".0." + this.f61185g;
    }
}
