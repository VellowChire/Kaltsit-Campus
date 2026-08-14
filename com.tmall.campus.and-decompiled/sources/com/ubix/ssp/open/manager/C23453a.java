package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.banner.UBiXBannerAdListener;
import com.ubix.ssp.open.banner.UBiXBannerManager;
import com.ubix.ssp.p1504ad.p1505c.C23139b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23453a implements UBiXBannerManager {

    /* JADX INFO: renamed from: a */
    public static final String f73747a = "a";

    /* JADX INFO: renamed from: b */
    private C23139b f73748b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.a$a */
    public class a implements InterfaceC23404a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXBannerAdListener f73749a;

        public a(UBiXBannerAdListener uBiXBannerAdListener) {
            this.f73749a = uBiXBannerAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdClicked() {
            if (this.f73749a != null) {
                C23329t.m80223e(C23453a.f73747a, "onAdClicked in");
                this.f73749a.onAdClicked();
            }
            C23329t.m80223e(C23453a.f73747a, "onAdClicked out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdClosed() {
            if (this.f73749a != null) {
                C23329t.m80223e(C23453a.f73747a, "onAdClosed in");
                this.f73749a.onAdClosed();
            }
            C23329t.m80223e(C23453a.f73747a, "onAdClosed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdExposeFailed(AdError adError) {
            if (this.f73749a != null) {
                C23329t.m80219c(C23453a.f73747a, "onAdExposeFailed in");
                this.f73749a.onAdExposeFailed(adError);
            }
            C23329t.m80219c(C23453a.f73747a, "onAdExposeFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdExposed() {
            if (this.f73749a != null) {
                C23329t.m80223e(C23453a.f73747a, "onAdExposed in");
                this.f73749a.onAdExposed();
            }
            C23329t.m80223e(C23453a.f73747a, "onAdExposed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdLoadFailed(AdError adError) {
            if (this.f73749a != null) {
                C23329t.m80219c(C23453a.f73747a, "onAdLoadFailed in");
                this.f73749a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23453a.f73747a, "onAdLoadFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a
        public void onAdLoadSucceed() {
            if (this.f73749a != null) {
                C23329t.m80223e(C23453a.f73747a, "onAdLoadSucceed in");
                this.f73749a.onAdLoadSucceed();
            }
            C23329t.m80223e(C23453a.f73747a, "onAdLoadSucceed out");
        }
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void destroy() {
        C23139b c23139b = this.f73748b;
        if (c23139b != null) {
            c23139b.m78844E();
            C23329t.m80223e(f73747a, "destroy");
        }
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public View getBannerView() {
        if (this.f73748b == null) {
            C23329t.m80223e(f73747a, "getBannerView: return null");
            return null;
        }
        C23329t.m80223e(f73747a, "getBannerView:" + this.f73748b.m78856v());
        return this.f73748b.m78856v();
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public ParamsReview getParamsReview() {
        if (this.f73748b == null) {
            C23329t.m80223e(f73747a, "getParamsReview: return null");
            return null;
        }
        C23329t.m80223e(f73747a, "getParamsReview:" + this.f73748b.m78857w());
        return this.f73748b.m78857w();
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public long getPrice() {
        if (this.f73748b == null) {
            C23329t.m80223e(f73747a, "getPrice: return 0");
            return 0L;
        }
        C23329t.m80223e(f73747a, "getPrice:" + this.f73748b.m78858x());
        return this.f73748b.m78858x();
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public boolean isValid() {
        if (this.f73748b == null) {
            C23329t.m80223e(f73747a, "isValid: return false");
            return false;
        }
        C23329t.m80223e(f73747a, "isValid:" + this.f73748b.m78842A());
        return this.f73748b.m78842A();
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void loadAd() {
        C23139b c23139b = this.f73748b;
        if (c23139b != null) {
            c23139b.m78843B();
            C23329t.m80223e(f73747a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void loadAd(int i) {
        C23139b c23139b = this.f73748b;
        if (c23139b != null) {
            c23139b.mo78749l(-1);
            C23329t.m80223e(f73747a, "loadAd with refreshTime: " + i);
        }
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void loadBannerAd(Context context, String str, AdSize adSize, UBiXBannerAdListener uBiXBannerAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73747a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   AdSize:");
            sb.append(adSize);
            sb.append("   listener is null:");
            sb.append(uBiXBannerAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        C23139b c23139b = new C23139b(context, str, adSize);
        this.f73748b = c23139b;
        c23139b.m78849a((InterfaceC23404a) new a(uBiXBannerAdListener));
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void loadBannerAd(Context context, String str, UBiXBannerAdListener uBiXBannerAdListener) {
        loadBannerAd(context, str, null, uBiXBannerAdListener);
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        if (uBiXAdLossInfo == null) {
            C23329t.m80223e(f73747a, "lossInfo is empty");
            return;
        }
        C23139b c23139b = this.f73748b;
        if (c23139b != null) {
            c23139b.m78851b(uBiXAdLossInfo.getInfo());
            C23329t.m80223e(f73747a, "lossNotice");
        }
    }

    @Override // com.ubix.ssp.open.banner.UBiXBannerManager
    public void winNotice(long j) {
        C23139b c23139b = this.f73748b;
        if (c23139b != null) {
            c23139b.m78848a(j);
            C23329t.m80223e(f73747a, "winNotice");
        }
    }
}
