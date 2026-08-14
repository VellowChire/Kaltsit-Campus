package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.ExpressAdData;
import com.baidu.mobads.sdk.api.ExpressResponse;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bs */
/* JADX INFO: loaded from: classes2.dex */
public class C5740bs implements ExpressResponse {

    /* JADX INFO: renamed from: a */
    private Context f21324a;

    /* JADX INFO: renamed from: b */
    private int f21325b = 1;

    /* JADX INFO: renamed from: c */
    private ExpressResponse.ExpressInteractionListener f21326c;

    /* JADX INFO: renamed from: d */
    private ExpressResponse.ExpressAdDownloadWindowListener f21327d;

    /* JADX INFO: renamed from: e */
    private ExpressResponse.ExpressDislikeListener f21328e;

    /* JADX INFO: renamed from: f */
    private ExpressResponse.ExpressCloseListener f21329f;

    /* JADX INFO: renamed from: g */
    private final C5788dg f21330g;

    /* JADX INFO: renamed from: h */
    private final C5688a f21331h;

    /* JADX INFO: renamed from: i */
    private ViewGroup f21332i;

    /* JADX INFO: renamed from: j */
    private ExpressAdData f21333j;

    /* JADX INFO: renamed from: k */
    private String f21334k;

    public C5740bs(Context context, C5788dg c5788dg, C5688a c5688a) {
        this.f21324a = context;
        this.f21330g = c5788dg;
        this.f21331h = c5688a;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public View getExpressAdView() {
        C5688a c5688a;
        if (this.f21332i == null && (c5688a = this.f21331h) != null) {
            this.f21332i = this.f21330g.m18479a(c5688a);
        }
        return this.f21332i;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void setExpectedSizePixel(int i, int i2) {
        C5788dg c5788dg = this.f21330g;
        if (c5788dg != null) {
            c5788dg.m18481a(i, i2);
        }
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void setInteractionListener(ExpressResponse.ExpressInteractionListener expressInteractionListener) {
        this.f21326c = expressInteractionListener;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void setAdPrivacyListener(ExpressResponse.ExpressAdDownloadWindowListener expressAdDownloadWindowListener) {
        this.f21327d = expressAdDownloadWindowListener;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void setAdDislikeListener(ExpressResponse.ExpressDislikeListener expressDislikeListener) {
        this.f21328e = expressDislikeListener;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void setAdCloseListener(ExpressResponse.ExpressCloseListener expressCloseListener) {
        this.f21329f = expressCloseListener;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public boolean switchTheme(int i) {
        C5788dg c5788dg = this.f21330g;
        if (c5788dg != null) {
            return c5788dg.m18488a(this.f21332i, this.f21331h, i);
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void bindInteractionActivity(Activity activity) {
        C5788dg c5788dg = this.f21330g;
        if (c5788dg != null) {
            c5788dg.m18489b(activity);
        }
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void render() {
        C5688a c5688a;
        C5788dg c5788dg = this.f21330g;
        if (c5788dg == null || (c5688a = this.f21331h) == null) {
            return;
        }
        if (this.f21332i == null) {
            this.f21332i = c5788dg.m18479a(c5688a);
        }
        this.f21330g.m18482a(this.f21332i, this.f21331h);
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void destroy() {
        C5688a c5688a;
        ViewGroup viewGroup;
        C5788dg c5788dg = this.f21330g;
        if (c5788dg == null || (c5688a = this.f21331h) == null || (viewGroup = this.f21332i) == null) {
            return;
        }
        c5788dg.m18490b(viewGroup, c5688a);
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public int getAdActionType() {
        return this.f21325b;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public int getStyleType() {
        C5688a c5688a = this.f21331h;
        if (c5688a != null) {
            return c5688a.m17867w();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public boolean isReady(Context context) {
        return this.f21331h != null && System.currentTimeMillis() - this.f21331h.m17870z() <= this.f21331h.m17825K();
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public boolean isAdAvailable() {
        return this.f21331h != null && System.currentTimeMillis() - this.f21331h.m17870z() <= this.f21331h.m17825K();
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public String getECPMLevel() {
        C5688a c5688a = this.f21331h;
        if (c5688a != null) {
            return c5688a.m17815A();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public String getPECPM() {
        C5688a c5688a = this.f21331h;
        if (c5688a != null) {
            return c5688a.m17816B();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void biddingSuccess(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5788dg c5788dg;
        C5688a c5688a = this.f21331h;
        if (c5688a == null || (c5788dg = this.f21330g) == null) {
            return;
        }
        c5788dg.m18189a(c5688a.m17827M(), true, linkedHashMap, biddingListener);
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public void biddingFail(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        if (this.f21330g != null) {
            String strM17827M = this.f21334k;
            C5688a c5688a = this.f21331h;
            if (c5688a != null) {
                strM17827M = c5688a.m17827M();
            }
            this.f21330g.m18189a(strM17827M, false, linkedHashMap, biddingListener);
        }
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public ExpressAdData getAdData() {
        return this.f21333j;
    }

    @Override // com.baidu.mobads.sdk.api.ExpressResponse
    public Object getAdDataForKey(String str) {
        if (this.f21331h == null) {
            return null;
        }
        if ("request_id".equals(str)) {
            return this.f21331h.m17840Z();
        }
        return this.f21331h.m17842a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m18261a(int i) {
        this.f21325b = i;
    }

    /* JADX INFO: renamed from: a */
    public void m18265a(String str) {
        this.f21334k = str;
    }

    /* JADX INFO: renamed from: a */
    public String m18260a() {
        C5688a c5688a = this.f21331h;
        if (c5688a != null) {
            return c5688a.m17827M();
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public void m18267b() {
        ExpressResponse.ExpressInteractionListener expressInteractionListener = this.f21326c;
        if (expressInteractionListener != null) {
            expressInteractionListener.onAdClick();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18270c() {
        ExpressResponse.ExpressInteractionListener expressInteractionListener = this.f21326c;
        if (expressInteractionListener != null) {
            expressInteractionListener.onAdExposed();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18262a(View view, int i, int i2) {
        ExpressResponse.ExpressInteractionListener expressInteractionListener = this.f21326c;
        if (expressInteractionListener != null) {
            expressInteractionListener.onAdRenderSuccess(view, i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18263a(View view, String str, int i) {
        ExpressResponse.ExpressInteractionListener expressInteractionListener = this.f21326c;
        if (expressInteractionListener != null) {
            expressInteractionListener.onAdRenderFail(view, str, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18271d() {
        ExpressResponse.ExpressDislikeListener expressDislikeListener = this.f21328e;
        if (expressDislikeListener != null) {
            expressDislikeListener.onDislikeWindowShow();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18264a(ExpressResponse expressResponse) {
        ExpressResponse.ExpressCloseListener expressCloseListener = this.f21329f;
        if (expressCloseListener != null) {
            expressCloseListener.onAdClose(expressResponse);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18268b(String str) {
        C5788dg c5788dg;
        C5688a c5688a = this.f21331h;
        if (c5688a != null && (c5788dg = this.f21330g) != null) {
            this.f21333j = new ExpressAdData(c5688a, c5788dg.m18497g());
        }
        ExpressResponse.ExpressDislikeListener expressDislikeListener = this.f21328e;
        if (expressDislikeListener != null) {
            expressDislikeListener.onDislikeItemClick(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m18272e() {
        ExpressResponse.ExpressDislikeListener expressDislikeListener = this.f21328e;
        if (expressDislikeListener != null) {
            expressDislikeListener.onDislikeWindowClose();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m18273f() {
        ExpressResponse.ExpressInteractionListener expressInteractionListener = this.f21326c;
        if (expressInteractionListener != null) {
            expressInteractionListener.onAdUnionClick();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18266a(boolean z) {
        ExpressResponse.ExpressAdDownloadWindowListener expressAdDownloadWindowListener = this.f21327d;
        if (expressAdDownloadWindowListener != null) {
            if (z) {
                expressAdDownloadWindowListener.onADPermissionShow();
            } else {
                expressAdDownloadWindowListener.onADPermissionClose();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18269b(boolean z) {
        ExpressResponse.ExpressAdDownloadWindowListener expressAdDownloadWindowListener = this.f21327d;
        if (expressAdDownloadWindowListener != null) {
            if (z) {
                expressAdDownloadWindowListener.adDownloadWindowShow();
            } else {
                expressAdDownloadWindowListener.adDownloadWindowClose();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m18274g() {
        ExpressResponse.ExpressAdDownloadWindowListener expressAdDownloadWindowListener = this.f21327d;
        if (expressAdDownloadWindowListener != null) {
            expressAdDownloadWindowListener.onADPrivacyClick();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m18275h() {
        ExpressResponse.ExpressAdDownloadWindowListener expressAdDownloadWindowListener = this.f21327d;
        if (expressAdDownloadWindowListener != null) {
            expressAdDownloadWindowListener.onADFunctionClick();
        }
    }
}
