package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXNativeAdListener;
import com.ubix.ssp.open.nativee.UBiXNativeManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e;
import com.ubix.ssp.p1504ad.p1569i.C23432c;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23457e implements UBiXNativeManager {

    /* JADX INFO: renamed from: a */
    public static final String f73763a = "e";

    /* JADX INFO: renamed from: b */
    private C23432c f73764b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.e$a */
    public class a implements InterfaceC23408e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeAdListener f73765a;

        public a(UBiXNativeAdListener uBiXNativeAdListener) {
            this.f73765a = uBiXNativeAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
        /* JADX INFO: renamed from: a */
        public void mo80533a(ArrayList<NativeAd> arrayList) {
            if (this.f73765a != null) {
                C23329t.m80223e(C23457e.f73763a, "onAdLoadSucceed in");
                this.f73765a.onAdLoadSucceed(arrayList);
            }
            C23329t.m80223e(C23457e.f73763a, "onAdLoadSucceed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
        public void onAdLoadFailed(AdError adError) {
            if (this.f73765a != null) {
                C23329t.m80219c(C23457e.f73763a, "onAdLoadFailed: ErrorCode in");
                this.f73765a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23457e.f73763a, "onAdLoadFailed out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.e$b */
    public class b implements InterfaceC23408e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeAdListener f73767a;

        public b(UBiXNativeAdListener uBiXNativeAdListener) {
            this.f73767a = uBiXNativeAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
        /* JADX INFO: renamed from: a */
        public void mo80533a(ArrayList<NativeAd> arrayList) {
            UBiXNativeAdListener uBiXNativeAdListener = this.f73767a;
            if (uBiXNativeAdListener != null) {
                uBiXNativeAdListener.onAdLoadSucceed(arrayList);
                C23329t.m80223e(C23457e.f73763a, "[ADD adType]onAdLoadSucceed ");
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
        public void onAdLoadFailed(AdError adError) {
            UBiXNativeAdListener uBiXNativeAdListener = this.f73767a;
            if (uBiXNativeAdListener != null) {
                uBiXNativeAdListener.onAdLoadFailed(adError);
                C23329t.m80219c(C23457e.f73763a, "[ADD adType]onAdLoadFailed: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
            }
        }
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public String getBiddingToken() {
        if (this.f73764b == null) {
            C23329t.m80223e(f73763a, "getBiddingToken:null");
            return null;
        }
        C23329t.m80223e(f73763a, "getBiddingToken:" + this.f73764b.m80714u());
        return this.f73764b.m80714u();
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void loadAd() {
        C23432c c23432c = this.f73764b;
        if (c23432c != null) {
            c23432c.m80715v();
            C23329t.m80223e(f73763a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void loadAd(int i) {
        C23432c c23432c = this.f73764b;
        if (c23432c != null) {
            c23432c.mo78749l(i);
            C23329t.m80223e(f73763a, "loadAd count:" + i);
        }
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void loadBiddingAd(String str) {
        C23432c c23432c = this.f73764b;
        if (c23432c != null) {
            c23432c.m80706f(str);
            C23329t.m80223e(f73763a, "loadBiddingAd adm:" + str);
        }
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void loadNativeAd(Context context, String str, int i, UBiXNativeAdListener uBiXNativeAdListener) {
        String str2 = f73763a;
        StringBuilder sb = new StringBuilder();
        sb.append("slot id:");
        sb.append(str);
        sb.append("   adType:");
        sb.append(i);
        sb.append("   listener is null:");
        sb.append(uBiXNativeAdListener == null);
        sb.append("   context is null:");
        sb.append(context == null);
        C23329t.m80223e(str2, sb.toString());
        if (context != null) {
            C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
        }
        this.f73764b = new C23432c(context, str, i, new b(uBiXNativeAdListener));
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void loadNativeAd(Context context, String str, UBiXNativeAdListener uBiXNativeAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73763a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   listener is null:");
            sb.append(uBiXNativeAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        this.f73764b = new C23432c(context, str, 2, new a(uBiXNativeAdListener));
    }

    @Override // com.ubix.ssp.open.nativee.UBiXNativeManager
    public void setExtraInfo(HashMap<String, String> map) {
        C23432c c23432c = this.f73764b;
        if (c23432c != null) {
            c23432c.mo78711a(map);
            C23329t.m80223e(f73763a, "setExtraInfo");
        }
    }
}
