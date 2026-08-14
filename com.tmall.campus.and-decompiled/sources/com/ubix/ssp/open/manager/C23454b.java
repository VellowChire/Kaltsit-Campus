package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.icon.UBiXIconAdListener;
import com.ubix.ssp.open.icon.UBiXIconManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1564f.C23403b;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23454b implements UBiXIconManager {

    /* JADX INFO: renamed from: a */
    public static final String f73751a = "b";

    /* JADX INFO: renamed from: b */
    private C23403b f73752b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.b$a */
    public class a implements InterfaceC23405b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXIconAdListener f73753a;

        public a(UBiXIconAdListener uBiXIconAdListener) {
            this.f73753a = uBiXIconAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdClicked(View view) {
            if (this.f73753a != null) {
                C23329t.m80223e(C23454b.f73751a, "onAdClicked in");
                this.f73753a.onAdClicked();
            }
            C23329t.m80223e(C23454b.f73751a, "onAdClicked out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdClosed() {
            if (this.f73753a != null) {
                C23329t.m80223e(C23454b.f73751a, "onAdClosed in");
                this.f73753a.onAdClosed();
            }
            C23329t.m80223e(C23454b.f73751a, "onAdClosed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdExposeFailed(AdError adError) {
            if (this.f73753a != null) {
                C23329t.m80219c(C23454b.f73751a, "onAdExposeFailed in");
                this.f73753a.onAdExposeFailed(adError);
            }
            C23329t.m80219c(C23454b.f73751a, "onAdExposeFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdExposed() {
            if (this.f73753a != null) {
                C23329t.m80223e(C23454b.f73751a, "onAdExposed in");
                this.f73753a.onAdExposed();
            }
            C23329t.m80223e(C23454b.f73751a, "onAdExposed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdLoadFailed(AdError adError) {
            if (this.f73753a != null) {
                C23329t.m80219c(C23454b.f73751a, "onAdLoadFailed in");
                this.f73753a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23454b.f73751a, "onAdLoadFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b
        public void onAdLoadSucceed() {
            if (this.f73753a != null) {
                C23329t.m80223e(C23454b.f73751a, "onAdLoadSucceed in");
                this.f73753a.onAdLoadSucceed();
            }
            C23329t.m80223e(C23454b.f73751a, "onAdLoadSucceed out");
        }
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void destroy() {
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80529a();
            C23329t.m80223e(f73751a, "destroy");
        }
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public String getBiddingToken() {
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80535b();
            C23329t.m80223e(f73751a, "getBiddingToken:" + this.f73752b.m80535b());
        }
        C23329t.m80223e(f73751a, "getBiddingToken:null");
        return null;
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public View getIconView() {
        if (this.f73752b == null) {
            C23329t.m80223e(f73751a, "getIconView: return null");
            return null;
        }
        C23329t.m80223e(f73751a, "getIconView:" + this.f73752b.m80536c());
        return this.f73752b.m80536c();
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public ParamsReview getParamsReview() {
        if (this.f73752b == null) {
            C23329t.m80223e(f73751a, "getParamsReview: return null");
            return null;
        }
        C23329t.m80223e(f73751a, "getParamsReview:" + this.f73752b.m80537d());
        return this.f73752b.m80537d();
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public long getPrice() {
        if (this.f73752b == null) {
            C23329t.m80223e(f73751a, "getPrice: return 0");
            return 0L;
        }
        C23329t.m80223e(f73751a, "getPrice:" + this.f73752b.m80538e());
        return this.f73752b.m80538e();
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public boolean isValid() {
        if (this.f73752b == null) {
            C23329t.m80223e(f73751a, "isValid: return false");
            return false;
        }
        C23329t.m80223e(f73751a, "isValid:" + this.f73752b.m80539f());
        return this.f73752b.m80539f();
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void loadAd() {
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80540g();
            C23329t.m80223e(f73751a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void loadBiddingAd(String str) {
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80532a(str);
            C23329t.m80223e(f73751a, "loadBiddingAd adm:" + str);
        }
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void loadIconAd(Context context, String str, AdSize adSize, UBiXIconAdListener uBiXIconAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73751a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   AdSize:");
            sb.append(adSize);
            sb.append("   listener is null:");
            sb.append(uBiXIconAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        C23403b c23403b = new C23403b(context, str, adSize);
        this.f73752b = c23403b;
        c23403b.m80531a(new a(uBiXIconAdListener));
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        if (uBiXAdLossInfo == null) {
            C23329t.m80223e(f73751a, "lossInfo is empty");
            return;
        }
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80534a(uBiXAdLossInfo.getInfo());
            C23329t.m80223e(f73751a, "lossNotice");
        }
    }

    @Override // com.ubix.ssp.open.icon.UBiXIconManager
    public void winNotice(long j) {
        C23403b c23403b = this.f73752b;
        if (c23403b != null) {
            c23403b.m80530a(j);
            C23329t.m80223e(f73751a, "winNotice");
        }
    }
}
