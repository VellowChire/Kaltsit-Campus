package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.SplashAd;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.df */
/* JADX INFO: loaded from: classes2.dex */
public class C5787df extends AbstractC5731bj {

    /* JADX INFO: renamed from: A */
    private ExpressInterstitialListener f21555A;

    /* JADX INFO: renamed from: B */
    private ExpressInterstitialAd.InterAdDownloadWindowListener f21556B;

    /* JADX INFO: renamed from: C */
    private ExpressInterstitialAd.InterstitialAdDislikeListener f21557C;

    /* JADX INFO: renamed from: D */
    private C5688a f21558D;

    /* JADX INFO: renamed from: E */
    private boolean f21559E;

    /* JADX INFO: renamed from: F */
    private boolean f21560F;

    /* JADX INFO: renamed from: a */
    RelativeLayout f21561a;

    /* JADX INFO: renamed from: t */
    public boolean f21562t;

    /* JADX INFO: renamed from: u */
    public boolean f21563u;

    /* JADX INFO: renamed from: v */
    private int f21564v;

    /* JADX INFO: renamed from: w */
    private String f21565w;

    /* JADX INFO: renamed from: x */
    private String f21566x;

    /* JADX INFO: renamed from: y */
    private int f21567y;

    /* JADX INFO: renamed from: z */
    private int f21568z;

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo18203d(String str) {
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: f */
    public void mo18207f(String str) {
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: v */
    public void mo18231v() {
    }

    public C5787df(Context context, RelativeLayout relativeLayout, String str) {
        super(context);
        this.f21564v = 8000;
        this.f21565w = IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL;
        this.f21567y = 600;
        this.f21568z = 500;
        this.f21559E = false;
        this.f21561a = relativeLayout;
        this.f21566x = str;
    }

    /* JADX INFO: renamed from: a */
    public void m18468a(ExpressInterstitialAd.InterAdDownloadWindowListener interAdDownloadWindowListener) {
        this.f21556B = interAdDownloadWindowListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18469a(ExpressInterstitialAd.InterstitialAdDislikeListener interstitialAdDislikeListener) {
        this.f21557C = interstitialAdDislikeListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18466a(int i) {
        this.f21564v = i;
    }

    /* JADX INFO: renamed from: a */
    public void m18470a(ExpressInterstitialListener expressInterstitialListener) {
        this.f21555A = expressInterstitialListener;
    }

    /* JADX INFO: renamed from: e */
    public String m18475e() {
        return this.f21565w;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18476f() {
        return this.f21563u;
    }

    /* JADX INFO: renamed from: b */
    public void m18473b(boolean z) {
        this.f21559E = z;
    }

    /* JADX INFO: renamed from: c */
    public void m18474c(boolean z) {
        this.f21560F = z;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener == null) {
            this.f21279n = false;
            return;
        }
        this.f21563u = false;
        this.f21279n = true;
        iAdInterListener.loadAd(mo18216j(), mo18218k());
    }

    /* JADX INFO: renamed from: a */
    public void m18471a(RequestParameters requestParameters) {
        int width = requestParameters.getWidth();
        int height = requestParameters.getHeight();
        if (width > 0 && height > 0) {
            this.f21567y = width;
            this.f21568z = height;
        }
        mo18190a(requestParameters.getExt());
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: j */
    public JSONObject mo18216j() {
        this.f21284s = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, this.f21565w);
            this.f21278m.createProdHandler(jSONObject2);
            this.f21278m.setAdContainer(this.f21561a);
            m18222m();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, this.f21565w);
            jSONObject.put(IAdInterListener.AdReqParam.APID, this.f21566x);
            jSONObject.put("n", "1");
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            if (C5773cs.m18423a().m18431b()) {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML");
            } else {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML,CLICK2VIDEO");
            }
            jSONObject.put("at", "10");
            jSONObject.put("w", "" + C5723bb.m18160b(this.f21274i));
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, "" + C5723bb.m18163c(this.f21274i));
            jSONObject.put("msa", 159);
            jSONObject.put("opt", 1);
            jSONObject = C5802m.m18592a(jSONObject, m18196b(this.f21280o));
            m18201b(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: k */
    public JSONObject mo18218k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("onlyLoadAd", this.f21562t);
            jSONObject.put(SplashAd.KEY_POPDIALOG_DOWNLOAD, this.f21559E);
            jSONObject.put("use_dialog_container", this.f21560F);
            jSONObject.put("timeout", this.f21564v);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onAdFailed(i, str);
        }
        super.mo17931a(str, i, str2);
    }

    /* JADX INFO: renamed from: g */
    public void m18477g() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.showAd();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onNoAd(i, str);
        }
        super.mo17926a(i, str, str2);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
        this.f21563u = false;
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onADExposed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: f */
    public void mo18206f(IOAdEvent iOAdEvent) {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onADExposureFailed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onAdClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17936d() {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onLpClosed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17932b() {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onAdCacheSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17934c() {
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onAdCacheFailed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18208g(IOAdEvent iOAdEvent) {
        super.mo18208g(iOAdEvent);
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onAdClose();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18188a(String str, boolean z) {
        ExpressInterstitialAd.InterAdDownloadWindowListener interAdDownloadWindowListener = this.f21556B;
        if (interAdDownloadWindowListener != null) {
            if (z) {
                interAdDownloadWindowListener.onADPermissionShow();
            } else {
                interAdDownloadWindowListener.onADPermissionClose();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo18200b(String str, boolean z) {
        ExpressInterstitialAd.InterAdDownloadWindowListener interAdDownloadWindowListener = this.f21556B;
        if (interAdDownloadWindowListener != null) {
            if (z) {
                interAdDownloadWindowListener.adDownloadWindowShow();
            } else {
                interAdDownloadWindowListener.adDownloadWindowClose();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: u */
    public void mo18230u() {
        ExpressInterstitialAd.InterAdDownloadWindowListener interAdDownloadWindowListener = this.f21556B;
        if (interAdDownloadWindowListener != null) {
            interAdDownloadWindowListener.onADPrivacyClose();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18205e(String str) {
        ExpressInterstitialAd.InterAdDownloadWindowListener interAdDownloadWindowListener = this.f21556B;
        if (interAdDownloadWindowListener != null) {
            interAdDownloadWindowListener.onADPrivacyClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17935c(IOAdEvent iOAdEvent) {
        ExpressInterstitialAd.InterstitialAdDislikeListener interstitialAdDislikeListener = this.f21557C;
        if (interstitialAdDislikeListener == null || iOAdEvent == null) {
            return;
        }
        interstitialAdDislikeListener.interstitialAdDislikeClick();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
        List<C5688a> listM18152a;
        if (iOAdEvent != null && (listM18152a = C5720b.m18151a(iOAdEvent.getMessage()).m18152a()) != null && listM18152a.size() > 0) {
            this.f21558D = listM18152a.get(0);
        }
        this.f21563u = true;
        ExpressInterstitialListener expressInterstitialListener = this.f21555A;
        if (expressInterstitialListener != null) {
            expressInterstitialListener.onADLoaded();
        }
    }

    /* JADX INFO: renamed from: x */
    public C5688a m18478x() {
        return this.f21558D;
    }

    /* JADX INFO: renamed from: a */
    public void m18467a(MotionEvent motionEvent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e_d_t", motionEvent.getDownTime());
            jSONObject.put("e_e_t", motionEvent.getEventTime());
            jSONObject.put("e_a", motionEvent.getAction());
            jSONObject.put("e_x", motionEvent.getX());
            jSONObject.put("e_y", motionEvent.getY());
            jSONObject.put("e_m_s", motionEvent.getMetaState());
            jSONObject.put(C4576a.a.f11990b, "x_event");
            m18191a(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18472a(boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5688a c5688a = this.f21558D;
        if (c5688a != null) {
            m18189a(c5688a.m17827M(), z, linkedHashMap, biddingListener);
        } else {
            m18189a(this.f21275j, z, linkedHashMap, biddingListener);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18190a(Map<String, String> map) {
        try {
            this.f21280o = C5802m.m18587a(map);
        } catch (Throwable unused) {
            this.f21280o = new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m18465a(String str) {
        if (this.f21558D == null) {
            return null;
        }
        if ("request_id".equals(str)) {
            return this.f21558D.m17840Z();
        }
        return this.f21558D.m17842a(str);
    }
}
