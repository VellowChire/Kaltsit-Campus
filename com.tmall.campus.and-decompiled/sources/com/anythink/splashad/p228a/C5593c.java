package com.anythink.splashad.p228a;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C4595g;
import com.anythink.core.common.inner.mixad.p129b.C4709b;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4826b;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4828a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p152e.AbstractC4836a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4842f;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5203q;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.splashad.api.ATSplashSkipAdListener;
import com.anythink.splashad.api.ATSplashSkipInfo;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.splashad.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5593c {

    /* JADX INFO: renamed from: d */
    private static Map<String, C5593c> f20418d = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: a */
    private Context f20419a;

    /* JADX INFO: renamed from: b */
    private String f20420b;

    /* JADX INFO: renamed from: c */
    private C4575f f20421c;

    /* JADX INFO: renamed from: a */
    public static C5593c m17207a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5593c c5593c = f20418d.get(str);
        if (c5593c == null) {
            synchronized (C5593c.class) {
                if (c5593c == null) {
                    try {
                        c5593c = new C5593c(context, str);
                        f20418d.put(str, c5593c);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c5593c;
    }

    private C5593c(Context context, String str) {
        this.f20419a = context.getApplicationContext();
        this.f20420b = str;
        C4575f c4575fM8382a = C4575f.m8382a(context, str, "4");
        this.f20421c = c4575fM8382a;
        c4575fM8382a.m8442a(new C5594d());
    }

    /* JADX INFO: renamed from: a */
    public final void m17223a(Context context, AbstractC5592b abstractC5592b, ATAdMultipleLoadedListener aTAdMultipleLoadedListener, int i, boolean z, int i2, C4553c c4553c, Map<String, Object> map, ATAdRequest aTAdRequest, long j, long j2) {
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(context);
        c4619ar.m9077a(aTAdRequest);
        c4619ar.f12595n = j;
        c4619ar.f12596o = j2;
        c4619ar.f12589h = i;
        c4619ar.f12591j = z;
        c4619ar.f12584c = i2;
        c4619ar.f12585d = c4553c;
        c4619ar.f12587f = aTAdMultipleLoadedListener;
        if (map != null) {
            try {
                c4619ar.f12588g = new HashMap(map);
            } catch (Throwable unused) {
            }
        }
        if (aTAdRequest != null) {
            c4619ar.f12593l = aTAdRequest.getATAdxBidFloorInfo();
        }
        C4575f c4575f = this.f20421c;
        if (c4575f != null) {
            c4575f.m8450b(this.f20419a, "4", this.f20420b, c4619ar, abstractC5592b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17221a() {
        C4575f c4575f = this.f20421c;
        if (c4575f != null) {
            c4575f.m8460j();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m17219a(Map<String, Object> map) {
        C4606ae c4606aeM17206a = m17206a((ATShowConfig) null, map);
        C4575f c4575f = this.f20421c;
        if (c4575f != null) {
            return c4575f.m8447b(this.f20419a, false, false, c4606aeM17206a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m17222a(final Activity activity, final ViewGroup viewGroup, final AbstractC5591a abstractC5591a, final ATEventInterface aTEventInterface, final ATSplashSkipInfo aTSplashSkipInfo, final ATShowConfig aTShowConfig, final Map<String, Object> map, final ATNativeAdCustomRender aTNativeAdCustomRender) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final C4655c c4655cM8447b = this.f20421c.m8447b((Context) activity, false, true, m17206a(aTShowConfig, map));
        if (c4655cM8447b == null) {
            Log.e("anythink", "Splash No Cache.");
            return;
        }
        if (c4655cM8447b.m9859e() instanceof CustomSplashAdapter) {
            this.f20421c.m8441a(c4655cM8447b);
            c4655cM8447b.m9848a(c4655cM8447b.m9856c() + 1);
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.splashad.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    String scenarioId;
                    String showCustomExt;
                    final CustomSplashAdapter customSplashAdapter = (CustomSplashAdapter) c4655cM8447b.m9859e();
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        customSplashAdapter.refreshActivityContext(activity2);
                    }
                    final C4672n trackingInfo = c4655cM8447b.m9859e().getTrackingInfo();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ATShowConfig aTShowConfig2 = aTShowConfig;
                    if (aTShowConfig2 == null) {
                        scenarioId = "";
                        showCustomExt = "";
                    } else {
                        scenarioId = aTShowConfig2.getScenarioId();
                        showCustomExt = aTShowConfig.getShowCustomExt();
                        C5203q.m14687a(aTShowConfig.getATCustomContentResult(), trackingInfo);
                    }
                    if (trackingInfo != null) {
                        C5177ah.m14333a(C5593c.this.f20421c.m8459i(), trackingInfo);
                        trackingInfo.f13475z = C5593c.this.f20421c.m8458h();
                        trackingInfo.f13306H = scenarioId;
                        trackingInfo.m10360z(showCustomExt);
                        trackingInfo.m10311n(C5201o.m14609a(trackingInfo.m9533aP(), trackingInfo.m10150M(), jCurrentTimeMillis));
                        C5177ah.m14332a(C5593c.this.f20419a, trackingInfo);
                        C5177ah.m14343a((Map<String, Object>) map, trackingInfo);
                        C5177ah.m14341a(C5593c.this.f20420b, trackingInfo);
                    }
                    C4520a.m7776a().m7798a(C5593c.this.f20419a, c4655cM8447b);
                    C5159e.m14054a(C5593c.this.f20419a);
                    C5159e.m14057a(13, trackingInfo, customSplashAdapter.getUnitGroupInfo(), jCurrentTimeMillis);
                    C5190d.m14431a().m14441a(trackingInfo, customSplashAdapter.getUnitGroupInfo(), C5190d.f17645b);
                    C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.a.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                            if (c4568rM8298c != null) {
                                CustomSplashAdapter customSplashAdapter2 = customSplashAdapter;
                                customSplashAdapter2.setAdDownloadListener(c4568rM8298c.createDataFetchListener(customSplashAdapter2, null, aTEventInterface));
                            }
                            ATSplashSkipInfo aTSplashSkipInfo2 = aTSplashSkipInfo;
                            boolean z = aTSplashSkipInfo2 != null && aTSplashSkipInfo2.canUseCustomSkipView();
                            boolean zIsSupportCustomSkipView = customSplashAdapter.isSupportCustomSkipView();
                            if (z && zIsSupportCustomSkipView) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                aTSplashSkipInfo.setContainer(viewGroup);
                                customSplashAdapter.setSplashSkipInfo(aTSplashSkipInfo);
                            }
                            final C5596f c5596f = new C5596f(customSplashAdapter, abstractC5591a);
                            if (customSplashAdapter.isMixNative()) {
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                C5593c.m17208a(C5593c.this, customSplashAdapter, activity, viewGroup, c5596f, z, c4655cM8447b, trackingInfo, aTNativeAdCustomRender);
                            } else if (customSplashAdapter.isMixBanner()) {
                                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                C5593c.m17209a(C5593c.this, customSplashAdapter, activity, viewGroup, c5596f, z, trackingInfo);
                            } else {
                                CustomSplashAdapter customSplashAdapter3 = customSplashAdapter;
                                AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                customSplashAdapter3.internalShow(activity, viewGroup, new C5595e(c5596f));
                            }
                            C4672n trackingInfo2 = customSplashAdapter.getTrackingInfo();
                            C5160f.m14137a("4", trackingInfo2, trackingInfo2.m9533aP(), trackingInfo2.m9532aO(), trackingInfo2.m10150M(), trackingInfo2.m10173Y(), 4, SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (z) {
                                ATSplashSkipAdListener aTSplashSkipAdListener = aTSplashSkipInfo.getATSplashSkipAdListener();
                                if (aTSplashSkipAdListener != null) {
                                    aTSplashSkipAdListener.isSupportCustomSkipView(zIsSupportCustomSkipView);
                                }
                                if (zIsSupportCustomSkipView) {
                                    aTSplashSkipInfo.getSkipView().setOnClickListener(new View.OnClickListener() { // from class: com.anythink.splashad.a.c.1.1.1
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            C5596f c5596f2 = c5596f;
                                            if (c5596f2 != null) {
                                                c5596f2.m17231a(2);
                                                c5596f.onSplashAdDismiss();
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            if (aTSplashSkipInfo != null) {
                                Log.e("anythink", "This AdSource does't support 'Custom SkipView' or 'SkipView' is null.");
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private C4606ae m17206a(ATShowConfig aTShowConfig, Map<String, Object> map) {
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        if (aTShowConfig != null) {
            c4606ae.m8889a(aTShowConfig.getATAdInfo());
        }
        C4575f c4575f = this.f20421c;
        if (c4575f != null) {
            c4606ae.m8890a(c4575f.m8459i());
        }
        return c4606ae;
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m17220a(Context context) {
        return this.f20421c.m8435a(context);
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m17216a(Context context, Map<String, Object> map) {
        return this.f20421c.m8432a(context, map);
    }

    /* JADX INFO: renamed from: a */
    private boolean m17213a(ATAdStatusInfo aTAdStatusInfo, int i) {
        return this.f20421c.m8445a(aTAdStatusInfo, i);
    }

    /* JADX INFO: renamed from: a */
    public final C4595g m17217a(String str) {
        return this.f20421c.m8446b(str);
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m17218a(Context context, C4606ae c4606ae) {
        return this.f20421c.m8447b(context, false, false, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    private void m17211a(CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, C5596f c5596f, boolean z, C4655c c4655c, C4672n c4672n, ATNativeAdCustomRender aTNativeAdCustomRender) {
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            if (c5596f != null) {
                c5596f.m17231a(99);
                c5596f.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "showThirdPartyNativeSplash fail, no ad cache."));
                c5596f.onSplashAdDismiss();
                return;
            }
            return;
        }
        try {
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customSplashAdapter, new C4834a.a().m11478a(activity).m11481a(c4672n).m11480a(baseAdM9860f).m11484a(z).m11479a(aTNativeAdCustomRender).m11483a(new AnonymousClass2(c4655c, c5596f, new boolean[]{false})).m11485a());
            if (!(interfaceC4828aM10932a instanceof InterfaceC4833f)) {
                m17210a(c5596f, null, "", "Failed to show mixed native splash ad：create splash bridge with an unknown error.");
                return;
            }
            Object objMo10943a = ((InterfaceC4833f) interfaceC4828aM10932a).mo10943a();
            if (!(objMo10943a instanceof View)) {
                m17210a(c5596f, null, "", "Failed to show mixed native splash ad: failed to create splash view.");
                return;
            }
            View view = (View) objMo10943a;
            C5180ak.m14359a(view);
            ViewGroup customAdContainer = baseAdM9860f.getCustomAdContainer();
            ViewGroup viewGroup2 = view;
            if (customAdContainer != null) {
                C5180ak.m14359a((View) customAdContainer);
                customAdContainer.addView(view);
                viewGroup2 = customAdContainer;
            }
            viewGroup.addView(viewGroup2);
            if (objMo10943a instanceof InterfaceC4842f) {
                ((InterfaceC4842f) objMo10943a).registerNativeAdContainer(viewGroup);
                ((InterfaceC4842f) objMo10943a).handleFullScreenClick(customAdContainer);
            }
        } catch (Throwable th) {
            m17210a(c5596f, null, "", "Failed to show mixed native splash ad： ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: renamed from: com.anythink.splashad.a.c$2, reason: invalid class name */
    public class AnonymousClass2 extends AbstractC4836a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5596f f20438a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean[] f20439b;

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoEnd() {
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoStart() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C4655c c4655c, C5596f c5596f, boolean[] zArr) {
            super(c4655c);
            this.f20438a = c5596f;
            this.f20439b = zArr;
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onClose() {
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.onSplashAdDismiss();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdImpressed() {
            boolean[] zArr = this.f20439b;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.onSplashAdShow();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdClicked(View view) {
            super.onAdClicked(view);
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.onSplashAdClicked();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onVideoError(String str, String str2) {
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.m17231a(99);
                this.f20438a.onSplashAdShowFail(ErrorCode.getErrorCode("", str, str2));
                this.f20438a.onSplashAdDismiss();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onDeeplinkCallback(boolean z) {
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.onDeeplinkCallback(z);
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            C5596f c5596f = this.f20438a;
            if (c5596f != null) {
                c5596f.onDownloadConfirm(context, aTNetworkConfirmInfo);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17212a(CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, C5596f c5596f, boolean z, C4672n c4672n) {
        C5595e c5595e = new C5595e(c5596f);
        try {
            customSplashAdapter.internalShow(activity, viewGroup, c5595e);
            C4834a c4834aM11485a = new C4834a.a().m11478a(activity.getApplicationContext()).m11481a(c4672n).m11484a(z).m11482a(new AnonymousClass3(c5595e)).m11485a();
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customSplashAdapter, c4834aM11485a);
            if (!(interfaceC4828aM10932a instanceof InterfaceC4833f)) {
                m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: create splash bridge with unknow error.");
                return;
            }
            Object objMo10945b = ((InterfaceC4833f) interfaceC4828aM10932a).mo10945b();
            if (!(objMo10945b instanceof View)) {
                m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: failed to get banner view.");
                return;
            }
            View view = (View) objMo10945b;
            C5180ak.m14359a(view);
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            IATBaseAdAdapter iATBaseAdAdapterM11471f = c4834aM11485a.m11471f();
            if (iATBaseAdAdapterM11471f == null || iATBaseAdAdapterM11471f.supportImpressionCallback()) {
                return;
            }
            view.post(new AnonymousClass4(c5595e));
        } catch (Throwable th) {
            m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: renamed from: com.anythink.splashad.a.c$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC4826b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5595e f20441a;

        public AnonymousClass3(C5595e c5595e) {
            this.f20441a = c5595e;
        }

        @Override // com.anythink.core.common.p145l.p147b.p148a.InterfaceC4826b
        /* JADX INFO: renamed from: a */
        public final void mo11453a(int i) {
            this.f20441a.m17224a(i);
            this.f20441a.onAdDismiss();
        }
    }

    /* JADX INFO: renamed from: com.anythink.splashad.a.c$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5595e f20443a;

        public AnonymousClass4(C5595e c5595e) {
            this.f20443a = c5595e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f20443a.onAdImpression();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17210a(C5596f c5596f, C5595e c5595e, String str, String str2) {
        if (c5596f != null) {
            c5596f.m17231a(99);
            c5596f.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2));
            c5596f.onSplashAdDismiss();
        }
        if (c5595e != null) {
            c5595e.m17224a(99);
            c5595e.onAdShowFail(str, str2);
            c5595e.onAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17208a(C5593c c5593c, CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, C5596f c5596f, boolean z, C4655c c4655c, C4672n c4672n, ATNativeAdCustomRender aTNativeAdCustomRender) {
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            c5596f.m17231a(99);
            c5596f.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "showThirdPartyNativeSplash fail, no ad cache."));
            c5596f.onSplashAdDismiss();
            return;
        }
        try {
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customSplashAdapter, new C4834a.a().m11478a(activity).m11481a(c4672n).m11480a(baseAdM9860f).m11484a(z).m11479a(aTNativeAdCustomRender).m11483a(c5593c.new AnonymousClass2(c4655c, c5596f, new boolean[]{false})).m11485a());
            if (!(interfaceC4828aM10932a instanceof InterfaceC4833f)) {
                m17210a(c5596f, null, "", "Failed to show mixed native splash ad：create splash bridge with an unknown error.");
                return;
            }
            Object objMo10943a = ((InterfaceC4833f) interfaceC4828aM10932a).mo10943a();
            if (!(objMo10943a instanceof View)) {
                m17210a(c5596f, null, "", "Failed to show mixed native splash ad: failed to create splash view.");
                return;
            }
            View view = (View) objMo10943a;
            C5180ak.m14359a(view);
            ViewGroup customAdContainer = baseAdM9860f.getCustomAdContainer();
            ViewGroup viewGroup2 = view;
            if (customAdContainer != null) {
                C5180ak.m14359a((View) customAdContainer);
                customAdContainer.addView(view);
                viewGroup2 = customAdContainer;
            }
            viewGroup.addView(viewGroup2);
            if (objMo10943a instanceof InterfaceC4842f) {
                ((InterfaceC4842f) objMo10943a).registerNativeAdContainer(viewGroup);
                ((InterfaceC4842f) objMo10943a).handleFullScreenClick(customAdContainer);
            }
        } catch (Throwable th) {
            m17210a(c5596f, null, "", "Failed to show mixed native splash ad： ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17209a(C5593c c5593c, CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, C5596f c5596f, boolean z, C4672n c4672n) {
        C5595e c5595e = new C5595e(c5596f);
        try {
            customSplashAdapter.internalShow(activity, viewGroup, c5595e);
            C4834a c4834aM11485a = new C4834a.a().m11478a(activity.getApplicationContext()).m11481a(c4672n).m11484a(z).m11482a(c5593c.new AnonymousClass3(c5595e)).m11485a();
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customSplashAdapter, c4834aM11485a);
            if (!(interfaceC4828aM10932a instanceof InterfaceC4833f)) {
                m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: create splash bridge with unknow error.");
                return;
            }
            Object objMo10945b = ((InterfaceC4833f) interfaceC4828aM10932a).mo10945b();
            if (!(objMo10945b instanceof View)) {
                m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: failed to get banner view.");
                return;
            }
            View view = (View) objMo10945b;
            C5180ak.m14359a(view);
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            IATBaseAdAdapter iATBaseAdAdapterM11471f = c4834aM11485a.m11471f();
            if (iATBaseAdAdapterM11471f == null || iATBaseAdAdapterM11471f.supportImpressionCallback()) {
                return;
            }
            view.post(c5593c.new AnonymousClass4(c5595e));
        } catch (Throwable th) {
            m17210a(null, c5595e, "", "Failed to show mixed banner splash ad: ".concat(String.valueOf(th)));
        }
    }
}
