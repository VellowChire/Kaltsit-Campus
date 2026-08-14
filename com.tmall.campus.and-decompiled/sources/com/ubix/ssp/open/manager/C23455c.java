package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener;
import com.ubix.ssp.open.interstitial.UBiXInterstitialManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c;
import com.ubix.ssp.p1504ad.p1567h.C23422b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23455c implements UBiXInterstitialManager {

    /* JADX INFO: renamed from: a */
    public static final String f73755a = "c";

    /* JADX INFO: renamed from: b */
    private transient C23422b f73756b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.c$a */
    public class a implements InterfaceC23406c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXInterstitialAdListener f73757a;

        public a(UBiXInterstitialAdListener uBiXInterstitialAdListener) {
            this.f73757a = uBiXInterstitialAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdClicked() {
            if (this.f73757a != null) {
                C23329t.m80223e(C23455c.f73755a, "onAdClicked in");
                this.f73757a.onAdClicked();
            }
            C23329t.m80223e(C23455c.f73755a, "onAdClicked out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdClosed() {
            if (this.f73757a != null) {
                C23329t.m80223e(C23455c.f73755a, "onAdClosed in");
                this.f73757a.onAdClosed();
            }
            C23329t.m80223e(C23455c.f73755a, "onAdClosed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdExposeFailed(AdError adError) {
            if (this.f73757a != null) {
                C23329t.m80219c(C23455c.f73755a, "onAdExposeFailed in");
                this.f73757a.onAdExposeFailed(adError);
            }
            C23329t.m80219c(C23455c.f73755a, "onAdExposeFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdExposed() {
            if (this.f73757a != null) {
                C23329t.m80223e(C23455c.f73755a, "onAdExposed in");
                this.f73757a.onAdExposed();
            }
            C23329t.m80223e(C23455c.f73755a, "onAdExposed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdLoadFailed(AdError adError) {
            if (this.f73757a != null) {
                C23329t.m80219c(C23455c.f73755a, "onAdLoadFailed in");
                this.f73757a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23455c.f73755a, "onAdLoadFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c
        public void onAdLoadSucceed() {
            if (this.f73757a != null) {
                C23329t.m80223e(C23455c.f73755a, "onAdLoadSucceed in");
                this.f73757a.onAdLoadSucceed();
            }
            C23329t.m80223e(C23455c.f73755a, "onAdLoadSucceed out");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void destroy() {
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.mo78734d();
            C23329t.m80223e(f73755a, "destroy");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public String getBiddingToken() {
        if (this.f73756b == null) {
            C23329t.m80223e(f73755a, "getBiddingToken:null");
            return null;
        }
        C23329t.m80223e(f73755a, "getBiddingToken:" + this.f73756b.m80610u());
        return this.f73756b.m80610u();
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public ParamsReview getParamsReview() {
        if (this.f73756b == null) {
            C23329t.m80223e(f73755a, "getParamsReview: return null");
            return null;
        }
        C23329t.m80223e(f73755a, "getParamsReview:" + this.f73756b.m80611v());
        return this.f73756b.m80611v();
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public long getPrice() {
        if (this.f73756b == null) {
            C23329t.m80223e(f73755a, "getPrice: return 0");
            return 0L;
        }
        C23329t.m80223e(f73755a, "getPrice:" + this.f73756b.m80612w());
        return this.f73756b.m80612w();
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public boolean isValid() {
        if (this.f73756b == null) {
            C23329t.m80223e(f73755a, "isValid: return false");
            return false;
        }
        C23329t.m80223e(f73755a, "isValid:" + this.f73756b.m80599A());
        return this.f73756b.m80599A();
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public boolean isVideoAd() {
        if (this.f73756b == null) {
            C23329t.m80223e(f73755a, "isVideoAd: return false");
            return false;
        }
        C23329t.m80223e(f73755a, "isVideoAd:" + this.f73756b.m80600B());
        return this.f73756b.m80600B();
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void loadAd() {
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.m80601C();
            C23329t.m80223e(f73755a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void loadBiddingAd(String str) {
        if (this.f73756b != null) {
            C23329t.m80223e(f73755a, "loadBiddingAd adm:" + str);
            this.f73756b.m80607f(str);
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void loadInterstitialAd(Context context, String str, UBiXInterstitialAdListener uBiXInterstitialAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73755a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   listener is null:");
            sb.append(uBiXInterstitialAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        C23422b c23422b = new C23422b(context, str);
        this.f73756b = c23422b;
        c23422b.m80604a((InterfaceC23406c) new a(uBiXInterstitialAdListener));
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        if (uBiXAdLossInfo == null) {
            C23329t.m80223e(f73755a, "lossInfo is empty");
            return;
        }
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.m80606b(uBiXAdLossInfo.getInfo());
            C23329t.m80223e(f73755a, "lossNotice");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void setExtraInfo(HashMap<String, String> map) {
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.mo78711a(map);
            C23329t.m80223e(f73755a, "setExtraInfo");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void showAd(Context context) {
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.m80605b(context);
            C23329t.m80223e(f73755a, "showAd");
        }
    }

    @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialManager
    public void winNotice(long j) {
        C23422b c23422b = this.f73756b;
        if (c23422b != null) {
            c23422b.m80603a(j);
            C23329t.m80223e(f73755a, "winNotice");
        }
    }
}
