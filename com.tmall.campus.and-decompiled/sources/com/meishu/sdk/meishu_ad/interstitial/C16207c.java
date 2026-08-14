package com.meishu.sdk.meishu_ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.SdkInterstitialActivity;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.interstitial.C16478a;
import com.meishu.sdk.platform.p1179ms.interstitial.C16479b;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.c */
/* JADX INFO: compiled from: NativeInterstitialAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16207c extends AbstractC15902a implements InterfaceC16465c {

    /* JADX INFO: renamed from: a */
    public C16479b f60545a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16205a f60546b;

    /* JADX INFO: renamed from: c */
    public boolean f60547c;

    /* JADX INFO: renamed from: d */
    public int f60548d;

    /* JADX INFO: renamed from: e */
    public int f60549e;

    /* JADX INFO: renamed from: f */
    public int f60550f;

    /* JADX INFO: renamed from: g */
    public long f60551g;

    /* JADX INFO: renamed from: h */
    public long f60552h;

    /* JADX INFO: renamed from: i */
    public long f60553i;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.c$a */
    /* JADX INFO: compiled from: NativeInterstitialAd.java */
    public class a implements C16063a0.i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f60554a;

        public a(Activity activity) {
            this.f60554a = activity;
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        /* JADX INFO: renamed from: a */
        public void mo71827a() {
            LogUtil.m71801d("NativeInterstitialAd", "videoLinkValid=false");
            C16207c.this.f60552h = System.currentTimeMillis();
            try {
                if (!TextUtils.isEmpty(C16207c.this.mo72070a().getVideo_cover())) {
                    C16207c.this.mo72070a().setAdPatternType(1);
                    C16207c.this.mo72070a().getImageUrls()[0] = C16207c.this.mo72070a().getVideo_cover();
                    C16088i0.m71914b(C16207c.this.mo72070a().getMonitorUrl());
                    C16207c c16207c = C16207c.this;
                    C15953a.m71680a(c16207c.mo72070a().getVideo_cover(), new C16209e(c16207c, this.f60554a), true);
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            InterfaceC16205a interfaceC16205a = C16207c.this.f60546b;
            if (interfaceC16205a != null) {
                ((C16478a) interfaceC16205a).onAdRenderFail("插屏视频渲染失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
            }
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        public void success() {
            LogUtil.m71801d("NativeInterstitialAd", "videoLinkValid=true");
            C16207c c16207c = C16207c.this;
            Activity activity = this.f60554a;
            c16207c.getClass();
            ExecutorService executorService = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new C16208d(c16207c, activity));
        }
    }

    public C16207c(C16479b c16479b, InterfaceC16205a interfaceC16205a) {
        super(null, "MS");
        this.f60548d = 1;
        this.f60545a = c16479b;
        this.f60546b = interfaceC16205a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m72069a(C16207c c16207c, Context context, int i) {
        c16207c.getClass();
        LogUtil.m71801d("NativeInterstitialAd", "actType=" + c16207c.mo72070a().getAct_type());
        SdkInterstitialActivity.setSdkAd(c16207c);
        SdkInterstitialActivity.setAdWrapper(c16207c.f60545a);
        SdkInterstitialActivity.setMsAd(c16207c);
        Intent intent = new Intent(context, (Class<?>) SdkInterstitialActivity.class);
        intent.putExtra("isVideoAutoPlay", ((InterstitialAdLoader) c16207c.f60545a.getAdLoader()).getIsVideoAutoPlay());
        intent.putExtra("isClickToClose", ((InterstitialAdLoader) c16207c.f60545a.getAdLoader()).getIsClickToClose());
        intent.putExtra("act_type", c16207c.mo72070a().getAct_type());
        intent.putExtra("layout_type", c16207c.f60548d);
        intent.putExtra("layout_width", c16207c.f60550f);
        intent.putExtra("layout_height", c16207c.f60549e);
        context.startActivity(intent);
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: b */
    public AdType mo72072b() {
        return AdType.INTERSTITIAL;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C16206b mo72070a() {
        return (C16206b) this.f60545a.f61198a;
    }

    /* JADX INFO: renamed from: d */
    public void m72074d() {
        C16479b c16479b = this.f60545a;
        if (c16479b == null || c16479b.getLoaderListener() == 0 || this.f60547c) {
            return;
        }
        this.f60547c = true;
        C16127v0.m71994a(((C16206b) this.f60545a.f61198a).getPosId(), 3);
        mo72070a().getMonitorUrl();
        String[] strArrM71916b = C16088i0.m71916b(mo72070a().getMonitorUrl(), this.f60551g + "." + this.f60552h + "." + this.f60553i);
        try {
            C16088i0.m71911a(strArrM71916b, this.adView.findViewById(C15841R.id.ms_activity_sdk_interstitial_mediaContainer), (View) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (strArrM71916b != null) {
            for (String str : strArrM71916b) {
                if (!TextUtils.isEmpty(str)) {
                    int act_type = mo72070a().getAct_type();
                    if ((act_type & 2) == 2) {
                        act_type = (act_type - 2) | 1;
                    }
                    C15973a.m71710a(this.f60545a.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, act_type, AdType.INTERSTITIAL)));
                }
            }
        }
        try {
            this.f60545a.getConCurrentListener().onAdExposure();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (getInteractionListener() != null) {
            getInteractionListener().onAdExposure();
        }
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public Context getContext() {
        if (getAdView() != null) {
            getAdView().getContext();
        }
        return this.f60545a.getContext();
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public int getInteractionType() {
        return ((C16206b) this.f60545a.f61198a).getInteractionType();
    }

    /* JADX INFO: renamed from: a */
    public final void m72071a(Activity activity) {
        if (this.f60545a == null || activity == null) {
            return;
        }
        if (mo72070a().getAdPatternType() != 2) {
            C15953a.m71680a(mo72070a().getImageUrls()[0], new C16209e(this, activity), true);
        } else {
            this.f60551g = System.currentTimeMillis();
            C16063a0.m71817a(mo72070a().getImageUrls()[0], new a(activity));
        }
    }
}
