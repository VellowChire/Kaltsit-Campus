package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.splash.UBiXSplashAdListener;
import com.ubix.ssp.open.splash.UBiXSplashManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f;
import com.ubix.ssp.p1504ad.p1571j.C23447b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23459g implements UBiXSplashManager {

    /* JADX INFO: renamed from: a */
    public static final String f73776a = "g";

    /* JADX INFO: renamed from: b */
    private transient C23447b f73777b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.g$a */
    public class a implements InterfaceC23409f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXSplashAdListener f73778a;

        public a(UBiXSplashAdListener uBiXSplashAdListener) {
            this.f73778a = uBiXSplashAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdClicked(View view) {
            if (this.f73778a != null) {
                C23329t.m80223e(C23459g.f73776a, "onAdClicked in");
                this.f73778a.onAdClicked();
            }
            C23329t.m80223e(C23459g.f73776a, "onAdClicked out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdClosed() {
            if (this.f73778a != null) {
                C23329t.m80223e(C23459g.f73776a, "onAdClosed in");
                this.f73778a.onAdClosed();
            }
            C23329t.m80223e(C23459g.f73776a, "onAdClosed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdExposeFailed(AdError adError) {
            if (this.f73778a != null) {
                C23329t.m80219c(C23459g.f73776a, "onAdExposeFailed in");
                this.f73778a.onAdExposeFailed(adError);
            }
            C23329t.m80219c(C23459g.f73776a, "onAdExposeFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdExposed() {
            if (this.f73778a != null) {
                C23329t.m80223e(C23459g.f73776a, "onAdExposed in");
                this.f73778a.onAdExposed();
            }
            C23329t.m80223e(C23459g.f73776a, "onAdExposed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdLoadFailed(AdError adError) {
            if (this.f73778a != null) {
                C23329t.m80219c(C23459g.f73776a, "onAdLoadFailed in");
                this.f73778a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23459g.f73776a, "onAdLoadFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdLoadSucceed() {
            if (this.f73778a != null) {
                C23329t.m80223e(C23459g.f73776a, "onAdLoadSucceed in");
                this.f73778a.onAdLoadSucceed();
            }
            C23329t.m80223e(C23459g.f73776a, "onAdLoadSucceed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f
        public void onAdSkipped() {
            if (this.f73778a != null) {
                C23329t.m80223e(C23459g.f73776a, "onAdSkipped in");
                this.f73778a.onAdSkipped();
            }
            C23329t.m80223e(C23459g.f73776a, "onAdSkipped out");
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void destroy() {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo78734d();
        }
        C23329t.m80223e(f73776a, "destroy");
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public String getBiddingToken() {
        if (this.f73777b == null) {
            C23329t.m80223e(f73776a, "getBiddingToken:null");
            return null;
        }
        C23329t.m80223e(f73776a, "getBiddingToken:" + this.f73777b.mo80875u());
        return this.f73777b.mo80875u();
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public ParamsReview getParamsReview() {
        if (this.f73777b == null) {
            return null;
        }
        C23329t.m80223e(f73776a, "getParamsReview:" + this.f73777b.mo80876v());
        return this.f73777b.mo80876v();
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public long getPrice() {
        if (this.f73777b == null) {
            C23329t.m80223e(f73776a, "getPrice: return 0");
            return 0L;
        }
        C23329t.m80223e(f73776a, "getPrice:" + this.f73777b.mo80877w());
        return this.f73777b.mo80877w();
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public String getRequestId() {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            return c23447b.mo80878x();
        }
        return null;
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public boolean isValid() {
        if (this.f73777b == null) {
            C23329t.m80223e(f73776a, "isValid: return false");
            return false;
        }
        C23329t.m80223e(f73776a, "isValid:" + this.f73777b.mo80877w());
        return this.f73777b.m80959D();
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void loadAd() {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo80863F();
            C23329t.m80223e(f73776a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void loadBiddingAd(String str) {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo80871f(str);
            C23329t.m80223e(f73776a, "loadBiddingAd adm:" + str);
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void loadSplashAd(Context context, String str, UBiXSplashAdListener uBiXSplashAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73776a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   listener is null:");
            sb.append(uBiXSplashAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        C23447b c23447b = new C23447b(context, str);
        this.f73777b = c23447b;
        c23447b.m80867a((InterfaceC23409f) new a(uBiXSplashAdListener));
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        if (uBiXAdLossInfo == null) {
            C23329t.m80223e(f73776a, "lossInfo is empty");
            return;
        }
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo80869b(uBiXAdLossInfo.getInfo());
            C23329t.m80223e(f73776a, "lossNotice");
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void setExtraInfo(HashMap<String, String> map) {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo78711a(map);
            C23329t.m80223e(f73776a, "setExtraInfo");
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void setMaxTimeout(int i) {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.m80874o(i * 1000);
        }
        C23329t.m80223e(f73776a, "setMaxTimeout:" + i);
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void showAd(ViewGroup viewGroup) {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.m80866a(viewGroup);
            C23329t.m80223e(f73776a, "showAd");
        }
    }

    @Override // com.ubix.ssp.open.splash.UBiXSplashManager
    public void winNotice(long j) {
        C23447b c23447b = this.f73777b;
        if (c23447b != null) {
            c23447b.mo80865a(j);
            C23329t.m80223e(f73776a, "winNotice");
        }
    }
}
