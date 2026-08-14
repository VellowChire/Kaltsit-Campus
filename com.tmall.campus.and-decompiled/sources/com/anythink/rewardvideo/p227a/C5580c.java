package com.anythink.rewardvideo.p227a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p181p.InterfaceC5068b;
import com.anythink.core.common.p181p.InterfaceC5070d;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.rewardvideo.api.ATRewardVideoAutoEventListener;
import com.anythink.rewardvideo.api.ATRewardVideoAutoLoadListener;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.rewardvideo.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5580c implements InterfaceC5068b {

    /* JADX INFO: renamed from: c */
    private static volatile C5580c f20379c;

    /* JADX INFO: renamed from: a */
    String f20380a = "RewardVideoAuto";

    /* JADX INFO: renamed from: b */
    ATRewardVideoAutoLoadListener f20381b = new ATRewardVideoAutoLoadListener() { // from class: com.anythink.rewardvideo.a.c.1
        @Override // com.anythink.rewardvideo.api.ATRewardVideoAutoLoadListener
        public final void onRewardVideoAutoLoaded(final String str) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.rewardvideo.a.c.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C5580c.this.f20382d != null) {
                        C5580c.this.f20382d.onRewardVideoAutoLoaded(str);
                    }
                }
            });
        }

        @Override // com.anythink.rewardvideo.api.ATRewardVideoAutoLoadListener
        public final void onRewardVideoAutoLoadFail(final String str, final AdError adError) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.rewardvideo.a.c.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C5580c.this.f20382d != null) {
                        C5580c.this.f20382d.onRewardVideoAutoLoadFail(str, adError);
                    }
                }
            });
        }
    };

    /* JADX INFO: renamed from: d */
    private ATRewardVideoAutoLoadListener f20382d;

    /* JADX INFO: renamed from: e */
    private ATNativeAdCustomRender f20383e;

    /* JADX INFO: renamed from: a */
    public static C5580c m17174a() {
        if (f20379c == null) {
            synchronized (C5580c.class) {
                try {
                    if (f20379c == null) {
                        f20379c = new C5580c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20379c;
    }

    /* JADX INFO: renamed from: a */
    public final void m17183a(Context context, String[] strArr, ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener, ATAdRequest aTAdRequest) {
        if (context == null) {
            Log.e("anythink", this.f20380a + " init failed: context = null");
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
                        InterfaceC5070d interfaceC5070dM8434a = m17181f(str).m8434a();
                        if (interfaceC5070dM8434a != null) {
                            interfaceC5070dM8434a.mo13326a(this);
                            interfaceC5070dM8434a.mo13324a(context, aTAdRequest, 3);
                        }
                    }
                }
            }
        }
        this.f20382d = aTRewardVideoAutoLoadListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m17184a(ATAdRequest aTAdRequest, String... strArr) {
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
                    InterfaceC5070d interfaceC5070dM8434a = m17181f(str).m8434a();
                    if (interfaceC5070dM8434a != null) {
                        interfaceC5070dM8434a.mo13326a(this);
                        interfaceC5070dM8434a.mo13324a(C4569s.m8182b().m8237O(), aTAdRequest, 3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17178a(String... strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                C5125t.m13864a().m13877a(str, false);
                InterfaceC5070d interfaceC5070dM8434a = m17181f(str).m8434a();
                if (interfaceC5070dM8434a != null) {
                    interfaceC5070dM8434a.mo13326a((InterfaceC5068b) null);
                    interfaceC5070dM8434a.mo13330d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17177a(String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5125t.m13864a().m13875a(str, map);
    }

    /* JADX INFO: renamed from: a */
    public final void m17182a(Activity activity, String str, ATShowConfig aTShowConfig, ATRewardVideoAutoEventListener aTRewardVideoAutoEventListener, ATAdRevenueListener aTAdRevenueListener) {
        C5170aa.m14285b(str, C4559i.s.f11506w, C4559i.s.f11478A, C4559i.s.f11498o, "");
        if (TextUtils.isEmpty(str)) {
            AdError errorCode = ErrorCode.getErrorCode("9999", "", "placementId is empty.");
            if (aTRewardVideoAutoEventListener != null) {
                aTRewardVideoAutoEventListener.onRewardedVideoAdPlayFailed(errorCode, C4561k.m8130a((ATBaseAdAdapter) null));
            }
            Log.e(this.f20380a, "PlacementId is Empty!");
            return;
        }
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            AdError errorCode2 = ErrorCode.getErrorCode("9999", "", "sdk init error");
            if (aTRewardVideoAutoEventListener != null) {
                aTRewardVideoAutoEventListener.onRewardedVideoAdPlayFailed(errorCode2, C4561k.m8130a((ATBaseAdAdapter) null));
            }
            Log.e(this.f20380a, "SDK init error!");
            return;
        }
        if (activity == null) {
            Log.e(this.f20380a, "RewardedVideo Show Activity is null.");
        }
        C5578a c5578aM17160a = C5578a.m17160a(activity, str);
        if (c5578aM17160a != null) {
            c5578aM17160a.m17172a(activity, aTShowConfig, new C5579b(aTRewardVideoAutoEventListener, aTAdRevenueListener), (ATEventInterface) null, (Map<String, Object>) null, this.f20383e);
        } else if (aTRewardVideoAutoEventListener != null) {
            aTRewardVideoAutoEventListener.onRewardedVideoAdPlayFailed(ErrorCode.getErrorCode("9999", "", "adLoadManager is null"), C4561k.m8130a((ATBaseAdAdapter) null));
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17187b(String str) {
        boolean zIsReady = false;
        if (!TextUtils.isEmpty(str)) {
            ATAdStatusInfo aTAdStatusInfoM17180e = m17180e(str);
            if (aTAdStatusInfoM17180e == null) {
                return false;
            }
            zIsReady = aTAdStatusInfoM17180e.isReady();
        }
        C5170aa.m14285b(str, C4559i.s.f11506w, C4559i.s.f11479B, String.valueOf(zIsReady), "");
        return zIsReady;
    }

    /* JADX INFO: renamed from: c */
    public final ATAdStatusInfo m17188c(String str) {
        ATAdStatusInfo aTAdStatusInfo;
        if (TextUtils.isEmpty(str) || (aTAdStatusInfo = m17180e(str)) == null) {
            aTAdStatusInfo = new ATAdStatusInfo(false, false, null);
        }
        C5170aa.m14285b(str, C4559i.s.f11506w, C4559i.s.f11480C, aTAdStatusInfo.toString(), "");
        return aTAdStatusInfo;
    }

    /* JADX INFO: renamed from: d */
    public final List<ATAdInfo> m17189d(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(this.f20380a, "PlacementId is empty.");
            return null;
        }
        C4575f c4575fM17181f = m17181f(str);
        if (c4575fM17181f != null) {
            return c4575fM17181f.m8435a(C4569s.m8182b().m8237O());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m17176a(String str, String str2, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4569s.m8182b().m8268a(str, str2, "1", map);
    }

    /* JADX INFO: renamed from: e */
    private ATAdStatusInfo m17180e(String str) {
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.f20380a, "SDK init error!");
            return null;
        }
        C4575f c4575fM17181f = m17181f(str);
        if (c4575fM17181f != null) {
            return c4575fM17181f.m8432a(C4569s.m8182b().m8237O(), (Map<String, Object>) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private ATRewardVideoAutoLoadListener m17179b() {
        return this.f20381b;
    }

    /* JADX INFO: renamed from: f */
    private static C4575f m17181f(String str) {
        return C4575f.m8382a(C4569s.m8182b().m8317g(), str, "1");
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5068b
    /* JADX INFO: renamed from: a */
    public final void mo13331a(String str) {
        ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener = m17174a().f20381b;
        if (aTRewardVideoAutoLoadListener != null) {
            aTRewardVideoAutoLoadListener.onRewardVideoAutoLoaded(str);
        }
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5068b
    /* JADX INFO: renamed from: a */
    public final void mo13332a(String str, AdError adError) {
        ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener = m17174a().f20381b;
        if (aTRewardVideoAutoLoadListener != null) {
            aTRewardVideoAutoLoadListener.onRewardVideoAutoLoadFail(str, adError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17186a(ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener) {
        this.f20382d = aTRewardVideoAutoLoadListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m17185a(ATNativeAdCustomRender aTNativeAdCustomRender) {
        this.f20383e = aTNativeAdCustomRender;
    }
}
