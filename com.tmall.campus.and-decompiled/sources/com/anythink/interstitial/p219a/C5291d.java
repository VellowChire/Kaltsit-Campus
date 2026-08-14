package com.anythink.interstitial.p219a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p181p.InterfaceC5068b;
import com.anythink.core.common.p181p.InterfaceC5070d;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.interstitial.api.ATInterstitialAutoEventListener;
import com.anythink.interstitial.api.ATInterstitialAutoLoadListener;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.interstitial.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5291d implements InterfaceC5068b {

    /* JADX INFO: renamed from: c */
    private static volatile C5291d f18935c;

    /* JADX INFO: renamed from: a */
    String f18936a = "InterstitialAuto";

    /* JADX INFO: renamed from: b */
    ATInterstitialAutoLoadListener f18937b = new ATInterstitialAutoLoadListener() { // from class: com.anythink.interstitial.a.d.1
        @Override // com.anythink.interstitial.api.ATInterstitialAutoLoadListener
        public final void onInterstitialAutoLoaded(final String str) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.interstitial.a.d.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C5291d.this.f18938d != null) {
                        C5291d.this.f18938d.onInterstitialAutoLoaded(str);
                    }
                }
            });
        }

        @Override // com.anythink.interstitial.api.ATInterstitialAutoLoadListener
        public final void onInterstitialAutoLoadFail(final String str, final AdError adError) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.interstitial.a.d.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C5291d.this.f18938d != null) {
                        C5291d.this.f18938d.onInterstitialAutoLoadFail(str, adError);
                    }
                }
            });
        }
    };

    /* JADX INFO: renamed from: d */
    private ATInterstitialAutoLoadListener f18938d;

    /* JADX INFO: renamed from: e */
    private ATNativeAdCustomRender f18939e;

    /* JADX INFO: renamed from: a */
    public static C5291d m15882a() {
        if (f18935c == null) {
            synchronized (C5291d.class) {
                try {
                    if (f18935c == null) {
                        f18935c = new C5291d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18935c;
    }

    /* JADX INFO: renamed from: a */
    public final void m15892a(Context context, String[] strArr, ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener, ATAdRequest aTAdRequest) {
        if (context == null) {
            Log.e("anythink", this.f18936a + " init failed: context = null");
            return;
        }
        if (context instanceof Activity) {
            C4569s.m8182b().m8253a((Activity) context);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    if (ATAdxSetting.getInstance().isAdxNetworkMode(str)) {
                        Log.w("anythink", "Forbidden placement, this placement is in adx network mode");
                    } else if (C5162v.m14189a().m14240a(str)) {
                        Log.w("anythink", "Forbidden placement");
                    } else if (!C5125t.m13864a().m13884e(str)) {
                        C5125t.m13864a().m13877a(str, true);
                        InterfaceC5070d interfaceC5070dM8434a = m15890f(str).m8434a();
                        if (interfaceC5070dM8434a != null) {
                            interfaceC5070dM8434a.mo13326a(this);
                            interfaceC5070dM8434a.mo13324a(context, aTAdRequest, 3);
                        }
                    }
                }
            }
        }
        this.f18938d = aTInterstitialAutoLoadListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m15893a(ATAdRequest aTAdRequest, String... strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                if (ATAdxSetting.getInstance().isAdxNetworkMode(str)) {
                    Log.w("anythink", "Forbidden placement, this placement is in adx network mode");
                } else if (C5162v.m14189a().m14240a(str)) {
                    Log.w("anythink", "Forbidden placement");
                } else if (!C5125t.m13864a().m13884e(str)) {
                    C5125t.m13864a().m13877a(str, true);
                    InterfaceC5070d interfaceC5070dM8434a = m15890f(str).m8434a();
                    if (interfaceC5070dM8434a != null) {
                        interfaceC5070dM8434a.mo13326a(this);
                        interfaceC5070dM8434a.mo13324a(C4569s.m8182b().m8237O(), aTAdRequest, 3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15886a(String... strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                C5125t.m13864a().m13877a(str, false);
                InterfaceC5070d interfaceC5070dM8434a = m15890f(str).m8434a();
                if (interfaceC5070dM8434a != null) {
                    interfaceC5070dM8434a.mo13326a((InterfaceC5068b) null);
                    interfaceC5070dM8434a.mo13330d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15885a(String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5125t.m13864a().m13875a(str, map);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15896b(String str) {
        boolean zIsReady = false;
        if (!TextUtils.isEmpty(str)) {
            ATAdStatusInfo aTAdStatusInfoM15889e = m15889e(str);
            if (aTAdStatusInfoM15889e == null) {
                return false;
            }
            zIsReady = aTAdStatusInfoM15889e.isReady();
        }
        C5170aa.m14285b(str, C4559i.s.f11505v, C4559i.s.f11479B, String.valueOf(zIsReady), "");
        return zIsReady;
    }

    /* JADX INFO: renamed from: c */
    public final ATAdStatusInfo m15897c(String str) {
        ATAdStatusInfo aTAdStatusInfo;
        if (TextUtils.isEmpty(str) || (aTAdStatusInfo = m15889e(str)) == null) {
            aTAdStatusInfo = new ATAdStatusInfo(false, false, null);
        }
        C5170aa.m14285b(str, C4559i.s.f11505v, C4559i.s.f11480C, aTAdStatusInfo.toString(), "");
        return aTAdStatusInfo;
    }

    /* JADX INFO: renamed from: d */
    public static List<ATAdInfo> m15888d(String str) {
        C4575f c4575fM15890f = m15890f(str);
        if (c4575fM15890f != null) {
            return c4575fM15890f.m8435a(C4569s.m8182b().m8237O());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m15884a(String str, String str2, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4569s.m8182b().m8268a(str, str2, "3", map);
    }

    /* JADX INFO: renamed from: e */
    private ATAdStatusInfo m15889e(String str) {
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.f18936a, "SDK init error!");
            return null;
        }
        C4575f c4575fM15890f = m15890f(str);
        if (c4575fM15890f != null) {
            return c4575fM15890f.m8432a(C4569s.m8182b().m8237O(), (Map<String, Object>) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private ATInterstitialAutoLoadListener m15887b() {
        return this.f18937b;
    }

    /* JADX INFO: renamed from: f */
    private static C4575f m15890f(String str) {
        return C4575f.m8382a(C4569s.m8182b().m8317g(), str, "3");
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5068b
    /* JADX INFO: renamed from: a */
    public final void mo13331a(String str) {
        ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener = m15882a().f18937b;
        if (aTInterstitialAutoLoadListener != null) {
            aTInterstitialAutoLoadListener.onInterstitialAutoLoaded(str);
        }
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5068b
    /* JADX INFO: renamed from: a */
    public final void mo13332a(String str, AdError adError) {
        ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener = m15882a().f18937b;
        if (aTInterstitialAutoLoadListener != null) {
            aTInterstitialAutoLoadListener.onInterstitialAutoLoadFail(str, adError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15894a(ATNativeAdCustomRender aTNativeAdCustomRender) {
        this.f18939e = aTNativeAdCustomRender;
    }

    /* JADX INFO: renamed from: a */
    public final void m15891a(Activity activity, String str, ATShowConfig aTShowConfig, ATInterstitialAutoEventListener aTInterstitialAutoEventListener, ATAdRevenueListener aTAdRevenueListener) {
        C5170aa.m14285b(str, C4559i.s.f11505v, C4559i.s.f11478A, C4559i.s.f11498o, "");
        if (TextUtils.isEmpty(str)) {
            Log.e(this.f18936a, "PlacementId is Empty!");
            AdError errorCode = ErrorCode.getErrorCode("9999", "", "placementId is empty.");
            if (aTInterstitialAutoEventListener != null) {
                aTInterstitialAutoEventListener.onInterstitialAdVideoError(errorCode);
                return;
            }
            return;
        }
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.f18936a, "Show error: SDK init error!");
            AdError errorCode2 = ErrorCode.getErrorCode("9999", "", "sdk init error");
            if (aTInterstitialAutoEventListener != null) {
                aTInterstitialAutoEventListener.onInterstitialAdVideoError(errorCode2);
                return;
            }
            return;
        }
        if (activity == null) {
            Log.e(this.f18936a, "Interstitial Show Activity is null.");
        }
        C5289b c5289bM15860a = C5289b.m15860a(activity, str);
        if (c5289bM15860a != null) {
            c5289bM15860a.m15879a(activity, aTShowConfig, new C5292e(aTInterstitialAutoEventListener, aTAdRevenueListener), null, null, this.f18939e);
        } else if (aTInterstitialAutoEventListener != null) {
            aTInterstitialAutoEventListener.onInterstitialAdVideoError(ErrorCode.getErrorCode("9999", "", "adLoadManager is null"));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15895a(ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener) {
        this.f18938d = aTInterstitialAutoLoadListener;
    }
}
