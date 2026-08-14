package com.meishu.sdk.meishu_ad.splash;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.Gson;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16111q;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.splash.C16510a;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.c */
/* JADX INFO: compiled from: SplashAdImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16264c extends AbstractC15937c implements InterfaceC16263b {

    /* JADX INFO: renamed from: a */
    public C16510a f60812a;

    /* JADX INFO: renamed from: b */
    public C16265d f60813b;

    /* JADX INFO: renamed from: c */
    public SplashSkipView f60814c;

    /* JADX INFO: renamed from: d */
    public NormalMediaView f60815d;

    /* JADX INFO: renamed from: e */
    public MeishuSplashRootView f60816e;

    /* JADX INFO: renamed from: f */
    public boolean f60817f;

    /* JADX INFO: renamed from: g */
    public boolean f60818g;

    /* JADX INFO: renamed from: h */
    public boolean f60819h;

    /* JADX INFO: renamed from: i */
    public List<b> f60820i;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.c$a */
    /* JADX INFO: compiled from: SplashAdImpl.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            SplashSkipView splashSkipView = C16264c.this.f60814c;
            if (splashSkipView != null) {
                splashSkipView.m72130c();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.c$b */
    /* JADX INFO: compiled from: SplashAdImpl.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo72132a(ViewGroup viewGroup);
    }

    public C16264c(C16265d c16265d, C16510a c16510a, boolean z) {
        super(null, "MS");
        this.f60820i = new ArrayList();
        this.f60813b = c16265d;
        this.f60812a = c16510a;
    }

    @Override // com.meishu.sdk.meishu_ad.splash.InterfaceC16263b, com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    public AdSlot mo72070a() {
        return this.f60813b;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: b */
    public AdType mo72072b() {
        return AdType.SPLASH;
    }

    /* JADX INFO: renamed from: c */
    public void m72131c() {
        if (this.adContainer == null) {
            SdkHandler.getInstance().runOnUiThread(new C16111q(this.f60813b.getErrorUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "开屏容器为空"));
        }
        if (this.f60817f || this.adContainer == null) {
            try {
                C16110p1.m71954b(this.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_INTERRUPTED, "广告重复展示");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        View view = this.adView;
        if (view != null && view.getParent() != null && (this.adView.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.adView.getParent()).removeView(this.adView);
        }
        this.adContainer.addView(this.adView);
        this.f60816e.setVisibility(0);
        try {
            Gson gson = new Gson();
            HashMap map = new HashMap();
            map.put("stepNum", 5);
            map.put("msg", "attach to the container");
            map.put("creativeType", Integer.valueOf(this.f60813b.getAdPatternType()));
            if (this.adView != null) {
                map.put(IReward.AD_VIEW, 1);
            } else {
                map.put(IReward.AD_VIEW, 0);
            }
            C16110p1.m71950a(this.f60813b.getErrorUrl(), gson.toJson(map));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f60816e.post(new a());
        this.f60817f = true;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public Context getContext() {
        return this.adView.getContext();
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public int getInteractionType() {
        return this.f60813b.getInteractionType();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setAdView(View view) {
        this.adView = view;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        setAdContainer(viewGroup);
        LogUtil.m71801d("c", "开屏容器 width=" + viewGroup.getWidth() + ",开屏容器 height=" + viewGroup.getHeight());
        List<b> list = this.f60820i;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<b> it = this.f60820i.iterator();
        while (it.hasNext()) {
            it.next().mo72132a(viewGroup);
        }
        this.f60820i.clear();
    }
}
