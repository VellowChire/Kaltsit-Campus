package com.meishu.sdk.platform.p1179ms.splash;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.google.gson.Gson;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15936b;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16263b;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.b */
/* JADX INFO: compiled from: MeishuSplashAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16511b extends AbstractC15937c {

    /* JADX INFO: renamed from: a */
    public C16510a f61438a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16263b f61439b;

    /* JADX INFO: renamed from: c */
    public boolean f61440c;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.b$a */
    /* JADX INFO: compiled from: MeishuSplashAd.java */
    public class a extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16264c f61441a;

        public a(C16264c c16264c) {
            this.f61441a = c16264c;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            C16511b.m72295a(C16511b.this, this.f61441a, true);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.b$b */
    /* JADX INFO: compiled from: MeishuSplashAd.java */
    public class b extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16264c f61443a;

        public b(C16264c c16264c) {
            this.f61443a = c16264c;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            C16511b.m72295a(C16511b.this, this.f61443a, true);
            if (this.f61443a.getInteractionListener() != null && this.f61443a.f60813b.getCbc() == 0) {
                this.f61443a.getInteractionListener().onAdClicked();
            }
            this.f61443a.f60813b.setClkActType(1);
            C16078f.m71862a((InterfaceC16465c) this.f61443a, false);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.b$c */
    /* JADX INFO: compiled from: MeishuSplashAd.java */
    public class c extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16264c f61445a;

        public c(C16264c c16264c) {
            this.f61445a = c16264c;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16511b.m72295a(C16511b.this, this.f61445a, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C16511b(InterfaceC16263b interfaceC16263b, C16510a c16510a, C16516g c16516g, boolean z) {
        super(null, "MS");
        this.f61439b = interfaceC16263b;
        this.f61438a = c16510a;
        if (interfaceC16263b instanceof AbstractC15937c) {
            AbstractC15937c abstractC15937c = (AbstractC15937c) interfaceC16263b;
            setWidth(abstractC15937c.getWidth());
            setHeight(abstractC15937c.getHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72295a(C16511b c16511b, C16264c c16264c, boolean z) {
        c16511b.getClass();
        try {
            if (c16264c.f60813b.getAdPatternType() != 1 && c16264c.f60813b.getAdPatternType() != 12) {
                if (c16264c.f60813b.getAdPatternType() == 2) {
                    if (c16264c.f60818g || z) {
                        NormalMediaView normalMediaView = c16264c.f60815d;
                        if (normalMediaView != null) {
                            normalMediaView.m72092d();
                        }
                        c16511b.m72296c();
                        return;
                    }
                    return;
                }
                return;
            }
            c16511b.m72296c();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72296c() {
        try {
            View view = this.adView;
            if (view != null) {
                try {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        for (int i = 0; i < viewGroup.getChildCount(); i++) {
                            View childAt = viewGroup.getChildAt(i);
                            if (childAt instanceof MeishuSplashRootView) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 < ((MeishuSplashRootView) childAt).getChildCount()) {
                                        View childAt2 = ((MeishuSplashRootView) childAt).getChildAt(i);
                                        if (childAt2 instanceof GifImageView) {
                                            ((GifImageView) childAt2).clear();
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ViewParent parent = this.adView.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.adView);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        try {
            resultBean.setCid(((C16265d) this.f61438a.f61198a).getCid());
            resultBean.setCat(((C16265d) this.f61438a.f61198a).getCat());
            resultBean.setAderId(((C16265d) this.f61438a.f61198a).getAder_id());
            resultBean.setFromId(((C16265d) this.f61438a.f61198a).getFromId());
            resultBean.setDrawing(((C16265d) this.f61438a.f61198a).getDrawing());
            resultBean.setPid(((C16265d) this.f61438a.f61198a).getPosId());
            resultBean.setInteractionType(((C16265d) this.f61438a.f61198a).getInteractionType());
            resultBean.setReqId(((C16265d) this.f61438a.f61198a).getReq_id());
            resultBean.setPrice(((C16265d) this.f61438a.f61198a).getEcpm());
            resultBean.setEcpm(((C16265d) this.f61438a.f61198a).getEcpm() + "");
            resultBean.setS_ext(((C16265d) this.f61438a.f61198a).getS_ext());
            resultBean.setS_code(((C16265d) this.f61438a.f61198a).getS_code());
            resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61438a.f61198a));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        resultBean.setSdkName("MS");
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        try {
            int expire_timestamp = ((C16265d) this.f61438a.f61198a).getExpire_timestamp();
            return SystemClock.uptimeMillis() - ((C16265d) this.f61438a.f61198a).getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(this.f61438a.getContext(), ((C16265d) this.f61439b.mo72070a()).getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(this.f61438a.getContext(), ((C16265d) this.f61439b.mo72070a()).getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        super.setInteractionListener(interactionListener);
        this.f61439b.setInteractionListener(interactionListener);
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void setSplashFinishingTouchListener(InterfaceC15936b interfaceC15936b) {
        super.setSplashFinishingTouchListener(interfaceC15936b);
        View view = this.adView;
        if (view != null) {
            try {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof MeishuSplashRootView) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ((MeishuSplashRootView) childAt).getChildCount()) {
                                    View childAt2 = ((MeishuSplashRootView) childAt).getChildAt(i);
                                    if (childAt2 instanceof GifImageView) {
                                        ((GifImageView) childAt2).setCanClear(false);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        try {
            if (viewGroup == null) {
                try {
                    C16110p1.m71954b(((BaseAdSlot) this.f61439b.mo72070a()).getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adContainer 为空");
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            try {
                Gson gson = new Gson();
                HashMap map = new HashMap();
                map.put("stepNum", 1);
                map.put("msg", "showAd invoke");
                if (this.f61439b.mo72070a() instanceof C16265d) {
                    map.put("creativeType", Integer.valueOf(((C16265d) this.f61439b.mo72070a()).getAdPatternType()));
                }
                C16110p1.m71950a(((BaseAdSlot) this.f61439b.mo72070a()).getEventUrl(), gson.toJson(map));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (this.f61440c) {
                try {
                    C16110p1.m71954b(((BaseAdSlot) this.f61439b.mo72070a()).getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "重复调用showAd");
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            InterfaceC16263b interfaceC16263b = this.f61439b;
            if (!(interfaceC16263b instanceof C16264c)) {
                try {
                    C16110p1.m71954b(((BaseAdSlot) interfaceC16263b.mo72070a()).getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "nativeAd 不是SplashAdImpl实例");
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            }
            viewGroup.removeAllViews();
            ((C16264c) this.f61439b).showAd(viewGroup);
            C16110p1.m71953b(((C16264c) this.f61439b).f60813b.getEventUrl());
            C16110p1.m71946a(viewGroup, ((C16264c) this.f61439b).f60813b.getPosId(), ((C16264c) this.f61439b).f60813b.getLoadedTime());
            this.f61440c = true;
            return;
        } catch (Throwable th) {
            C16110p1.m71954b(((BaseAdSlot) this.f61439b.mo72070a()).getEventUrl(), ErrorCodeUtil.RENDER_AD_EXCEPTION, th.getMessage());
            th.printStackTrace();
        }
        try {
            C16110p1.m71954b(((BaseAdSlot) this.f61439b.mo72070a()).getEventUrl(), ErrorCodeUtil.RENDER_AD_EXCEPTION, th.getMessage());
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        th.printStackTrace();
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void splashAnimationFinish() {
        try {
            InterfaceC16263b interfaceC16263b = this.f61439b;
            if (interfaceC16263b == null || !(interfaceC16263b instanceof C16264c)) {
                return;
            }
            C16264c c16264c = (C16264c) interfaceC16263b;
            c16264c.f60819h = true;
            MeishuSplashRootView meishuSplashRootView = c16264c.f60816e;
            ImageView imageView = (ImageView) meishuSplashRootView.findViewById(C15841R.id.ms_click_eye_close);
            meishuSplashRootView.findViewById(C15841R.id.ms_skipView).setVisibility(8);
            imageView.setVisibility(0);
            imageView.setOnClickListener(new a(c16264c));
            meishuSplashRootView.setOnClickListener(new b(c16264c));
            new Handler(Looper.getMainLooper()).postDelayed(new c(c16264c), 5000L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
