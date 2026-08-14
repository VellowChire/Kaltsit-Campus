package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.content.Context;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.nativee.express.NativeExpressAd;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressAdListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23407d;
import com.ubix.ssp.p1504ad.p1569i.C23433d;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23456d implements UBiXNativeExpressManager {

    /* JADX INFO: renamed from: a */
    public static final String f73759a = "d";

    /* JADX INFO: renamed from: b */
    private C23433d f73760b;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.d$a */
    public class a implements InterfaceC23407d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeExpressAdListener f73761a;

        public a(UBiXNativeExpressAdListener uBiXNativeExpressAdListener) {
            this.f73761a = uBiXNativeExpressAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23407d
        public void onAdLoadFailed(AdError adError) {
            if (this.f73761a != null) {
                C23329t.m80219c(C23456d.f73759a, "onAdLoadFailed in");
                this.f73761a.onAdLoadFailed(adError);
            }
            C23329t.m80219c(C23456d.f73759a, "onAdLoadFailed out ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23407d
        public void onAdLoadSucceed(List<NativeExpressAd> list) {
            if (this.f73761a != null) {
                C23329t.m80223e(C23456d.f73759a, "onAdLoadSucceed in");
                this.f73761a.onAdLoadSucceed(list);
            }
            C23329t.m80223e(C23456d.f73759a, "onAdLoadSucceed out");
        }
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public String getBiddingToken() {
        if (this.f73760b == null) {
            C23329t.m80223e(f73759a, "getBiddingToken:null");
            return null;
        }
        C23329t.m80223e(f73759a, "getBiddingToken:" + this.f73760b.m80720a());
        return this.f73760b.m80720a();
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void loadAd() {
        C23433d c23433d = this.f73760b;
        if (c23433d != null) {
            c23433d.m80729b();
            C23329t.m80223e(f73759a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void loadAd(int i) {
        C23433d c23433d = this.f73760b;
        if (c23433d != null) {
            c23433d.m80730b(i);
            C23329t.m80223e(f73759a, "loadAd count:" + i);
        }
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void loadBiddingAd(String str) {
        C23433d c23433d = this.f73760b;
        if (c23433d != null) {
            c23433d.m80726a(str);
            C23329t.m80223e(f73759a, "loadBiddingAd adm:" + str);
        }
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void loadNativeExpressAd(Context context, String str, AdSize adSize, UBiXNativeExpressAdListener uBiXNativeExpressAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73759a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   AdSize:");
            sb.append(adSize);
            sb.append("   listener is null:");
            sb.append(uBiXNativeExpressAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        this.f73760b = new C23433d(context, str, adSize, new a(uBiXNativeExpressAdListener));
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void loadNativeExpressAd(Context context, String str, UBiXNativeExpressAdListener uBiXNativeExpressAdListener) {
        loadNativeExpressAd(context, str, new AdSize(-1, -2), uBiXNativeExpressAdListener);
    }

    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager
    public void setExtraInfo(HashMap<String, String> map) {
        C23433d c23433d = this.f73760b;
        if (c23433d != null) {
            c23433d.m80727a(map);
            C23329t.m80223e(f73759a, "setExtraInfo");
        }
    }
}
