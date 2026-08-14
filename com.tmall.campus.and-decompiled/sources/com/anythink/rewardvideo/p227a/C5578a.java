package com.anythink.rewardvideo.p227a;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.inner.mixad.p129b.C4709b;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4828a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p152e.AbstractC4836a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5203q;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.rewardvideo.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5578a {

    /* JADX INFO: renamed from: a */
    public static final String f20315a = "a";

    /* JADX INFO: renamed from: e */
    private static Map<String, C5578a> f20316e = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: b */
    private Context f20317b;

    /* JADX INFO: renamed from: c */
    private String f20318c;

    /* JADX INFO: renamed from: d */
    private final C4575f f20319d;

    /* JADX INFO: renamed from: a */
    public static C5578a m17160a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5578a c5578a = f20316e.get(str);
        if (c5578a == null) {
            synchronized (C5578a.class) {
                if (c5578a == null) {
                    try {
                        c5578a = new C5578a(context, str);
                        f20316e.put(str, c5578a);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c5578a;
    }

    private C5578a(Context context, String str) {
        this.f20317b = context.getApplicationContext();
        this.f20318c = str;
        this.f20319d = C4575f.m8382a(context, str, "1");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m17172a(final Activity activity, final ATShowConfig aTShowConfig, final ATRewardVideoListener aTRewardVideoListener, final ATEventInterface aTEventInterface, final Map<String, Object> map, final ATNativeAdCustomRender aTNativeAdCustomRender) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final C4655c c4655cM8447b = this.f20319d.m8447b((Context) activity, false, true, m17159a(aTShowConfig, map));
        if (c4655cM8447b != null && (c4655cM8447b.m9859e() instanceof CustomRewardVideoAdapter)) {
            this.f20319d.m8441a(c4655cM8447b);
            c4655cM8447b.m9848a(c4655cM8447b.m9856c() + 1);
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.rewardvideo.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    final String scenarioId;
                    String showCustomExt;
                    C4672n trackingInfo = c4655cM8447b.m9859e().getTrackingInfo();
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
                        C5177ah.m14333a(C5578a.this.f20319d.m8459i(), trackingInfo);
                        trackingInfo.f13475z = C5578a.this.f20319d.m8458h();
                        trackingInfo.f13306H = scenarioId;
                        trackingInfo.m10360z(showCustomExt);
                        trackingInfo.m10311n(C5201o.m14609a(trackingInfo.m9533aP(), trackingInfo.m10150M(), jCurrentTimeMillis));
                        C5177ah.m14332a(C5578a.this.f20317b, trackingInfo);
                        C5177ah.m14343a((Map<String, Object>) map, trackingInfo);
                        C5177ah.m14341a(C5578a.this.f20318c, trackingInfo);
                    }
                    C4520a.m7776a().m7798a(C5578a.this.f20317b, c4655cM8447b);
                    C5159e.m14054a(C5578a.this.f20317b);
                    C5159e.m14057a(13, trackingInfo, c4655cM8447b.m9859e().getUnitGroupInfo(), jCurrentTimeMillis);
                    C5190d.m14431a().m14441a(trackingInfo, c4655cM8447b.m9859e().getUnitGroupInfo(), C5190d.f17645b);
                    final CustomRewardVideoAdapter customRewardVideoAdapter = (CustomRewardVideoAdapter) c4655cM8447b.m9859e();
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        customRewardVideoAdapter.refreshActivityContext(activity2);
                    }
                    C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.rewardvideo.a.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            customRewardVideoAdapter.setScenario(scenarioId);
                            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                            if (c4568rM8298c != null) {
                                CustomRewardVideoAdapter customRewardVideoAdapter2 = customRewardVideoAdapter;
                                customRewardVideoAdapter2.setAdDownloadListener(c4568rM8298c.createDataFetchListener(customRewardVideoAdapter2, null, aTEventInterface));
                            }
                            if (customRewardVideoAdapter.isMixSplash()) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C5578a.m17165a(C5578a.this, activity, customRewardVideoAdapter, aTRewardVideoListener);
                            } else if (customRewardVideoAdapter.isMixNative()) {
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                C5578a c5578a = C5578a.this;
                                Activity activity3 = activity;
                                C4655c c4655c = c4655cM8447b;
                                ATShowConfig aTShowConfig3 = aTShowConfig;
                                CustomRewardVideoAdapter customRewardVideoAdapter3 = customRewardVideoAdapter;
                                C5578a.m17164a(c5578a, activity3, c4655c, aTShowConfig3, customRewardVideoAdapter3, C5578a.m17161a(customRewardVideoAdapter3, aTRewardVideoListener), aTNativeAdCustomRender);
                            } else {
                                CustomRewardVideoAdapter customRewardVideoAdapter4 = customRewardVideoAdapter;
                                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                customRewardVideoAdapter4.internalShow(activity, null, C5578a.m17161a(customRewardVideoAdapter4, aTRewardVideoListener));
                            }
                            C4672n trackingInfo2 = customRewardVideoAdapter.getTrackingInfo();
                            C5160f.m14137a("4", trackingInfo2, trackingInfo2.m9533aP(), trackingInfo2.m9532aO(), trackingInfo2.m10150M(), trackingInfo2.m10173Y(), 4, SystemClock.elapsedRealtime() - jElapsedRealtime);
                        }
                    });
                }
            });
        } else {
            if (this.f20319d.m8445a((ATAdStatusInfo) null, 7)) {
                m17173a(C4569s.m8182b().m8237O(), 7, (InterfaceC4551a) null, (C4553c) null, (ATAdMultipleLoadedListener) null, map, (ATAdRequest) null);
            }
            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noADError, "", "No Cache.");
            if (aTRewardVideoListener != null) {
                aTRewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, C4561k.m8130a((ATBaseAdAdapter) null));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static C5582e m17167b(CustomRewardVideoAdapter customRewardVideoAdapter, ATRewardVideoListener aTRewardVideoListener) {
        C4569s.m8182b();
        C5582e c5582e = new C5582e(new C5583f(customRewardVideoAdapter, C4569s.m8151I(), aTRewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType());
        if (customRewardVideoAdapter.isMixInterstitial()) {
            c5582e.m17194a(3);
        } else if (customRewardVideoAdapter.isMixNative()) {
            c5582e.m17194a(0);
        }
        return c5582e;
    }

    /* JADX INFO: renamed from: a */
    private C4606ae m17159a(ATShowConfig aTShowConfig, Map<String, Object> map) {
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        if (aTShowConfig != null) {
            c4606ae.m8889a(aTShowConfig.getATAdInfo());
        }
        C4575f c4575f = this.f20319d;
        if (c4575f != null) {
            c4606ae.m8890a(c4575f.m8459i());
        }
        return c4606ae;
    }

    /* JADX INFO: renamed from: a */
    public final void m17173a(Context context, int i, InterfaceC4551a interfaceC4551a, C4553c c4553c, ATAdMultipleLoadedListener aTAdMultipleLoadedListener, Map<String, Object> map, ATAdRequest aTAdRequest) {
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(context);
        c4619ar.m9077a(aTAdRequest);
        c4619ar.f12584c = i;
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
        this.f20319d.m8450b(this.f20317b, "1", this.f20318c, c4619ar, interfaceC4551a);
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m17170a(Map<String, Object> map) {
        C4606ae c4606aeM17159a = m17159a((ATShowConfig) null, map);
        C4575f c4575f = this.f20319d;
        if (c4575f != null) {
            return c4575f.m8447b(this.f20317b, false, false, c4606aeM17159a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m17171a(Context context) {
        C4575f c4575f = this.f20319d;
        if (c4575f != null) {
            return c4575f.m8435a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m17169a(Context context, Map<String, Object> map) {
        C4575f c4575f = this.f20319d;
        if (c4575f != null) {
            return c4575f.m8432a(context, map);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m17163a(Activity activity, CustomRewardVideoAdapter customRewardVideoAdapter, ATRewardVideoListener aTRewardVideoListener) {
        C4472c c4472c = new C4472c();
        C4652bx unitGroupInfo = customRewardVideoAdapter.getUnitGroupInfo();
        if (unitGroupInfo == null) {
            return;
        }
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customRewardVideoAdapter, null);
        if (!(interfaceC4828aM10932a instanceof InterfaceC4832e)) {
            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adShowError, "", "create reward video bridge with unknow error.");
            if (aTRewardVideoListener != null) {
                aTRewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, C4561k.m8130a((ATBaseAdAdapter) null));
                return;
            }
            return;
        }
        c4472c.f10444d = C4575f.m8388a(this.f20318c, unitGroupInfo.m9576G(), String.valueOf(unitGroupInfo.m9795n()));
        ((InterfaceC4832e) interfaceC4828aM10932a).mo10941a(activity, c4472c, new AnonymousClass2(customRewardVideoAdapter, aTRewardVideoListener, activity));
    }

    /* JADX INFO: renamed from: com.anythink.rewardvideo.a.a$2, reason: invalid class name */
    public class AnonymousClass2 implements InterfaceC4844a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomRewardVideoAdapter f20332a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ATRewardVideoListener f20333b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Activity f20334c;

        public AnonymousClass2(CustomRewardVideoAdapter customRewardVideoAdapter, ATRewardVideoListener aTRewardVideoListener, Activity activity) {
            this.f20332a = customRewardVideoAdapter;
            this.f20333b = aTRewardVideoListener;
            this.f20334c = activity;
        }

        @Override // com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a.a
        /* JADX INFO: renamed from: a */
        public final void mo11513a(final Activity activity, ViewGroup viewGroup) {
            CustomRewardVideoAdapter customRewardVideoAdapter = this.f20332a;
            C4569s.m8182b();
            C5582e c5582e = new C5582e(new C5583f(customRewardVideoAdapter, C4569s.m8151I(), this.f20333b), this.f20332a.isMixFormatAd(), this.f20332a.getAdRewardCallbackType()) { // from class: com.anythink.rewardvideo.a.a.2.1
                @Override // com.anythink.rewardvideo.p227a.AbstractC5581d, com.anythink.core.api.ATCommonImpressionListener
                public final void onAdDismiss() {
                    C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.rewardvideo.a.a.2.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (AnonymousClass2.this.f20334c.isFinishing()) {
                                return;
                            }
                            activity.finish();
                        }
                    });
                    super.onAdDismiss();
                }
            };
            c5582e.m17194a(4);
            this.f20332a.internalShow(activity, viewGroup, c5582e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17162a(Activity activity, C4655c c4655c, ATShowConfig aTShowConfig, CustomRewardVideoAdapter customRewardVideoAdapter, ATCommonImpressionListener aTCommonImpressionListener, ATNativeAdCustomRender aTNativeAdCustomRender) {
        String strM8388a;
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "showThirdPartyNativeReward fail, no ad cache.");
                return;
            }
            return;
        }
        C4672n c4672nM9863i = c4655c.m9863i();
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customRewardVideoAdapter, new C4834a.a().m11478a(activity).m11480a(baseAdM9860f).m11481a(c4672nM9863i).m11479a(aTNativeAdCustomRender).m11483a(new AnonymousClass3(c4655c, aTCommonImpressionListener)).m11485a());
        if (!(interfaceC4828aM10932a instanceof InterfaceC4832e)) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "create reward video bridge failed. adapterFormatBridge: ".concat(String.valueOf(interfaceC4828aM10932a)));
                return;
            }
            return;
        }
        C4472c c4472c = new C4472c();
        String scenarioId = "";
        if (c4672nM9863i == null || this.f20319d == null) {
            strM8388a = "";
        } else {
            strM8388a = C4575f.m8388a(c4672nM9863i.m9532aO(), c4672nM9863i.m10150M(), String.valueOf(c4672nM9863i.m10173Y()));
        }
        if (TextUtils.isEmpty(strM8388a)) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "create reward video bridge with error: eventId is empty.");
                return;
            }
            return;
        }
        c4472c.f10444d = strM8388a;
        c4472c.f10445e = C5198l.m14533f(activity);
        if (aTShowConfig != null) {
            scenarioId = aTShowConfig.getScenarioId();
        }
        c4472c.f10442b = scenarioId;
        c4472c.f10441a = Integer.parseInt("1");
        ((InterfaceC4832e) interfaceC4828aM10932a).mo10940a(activity, c4472c, new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.anythink.rewardvideo.a.a$3, reason: invalid class name */
    public class AnonymousClass3 extends AbstractC4836a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATCommonImpressionListener f20339a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C4655c c4655c, ATCommonImpressionListener aTCommonImpressionListener) {
            super(c4655c);
            this.f20339a = aTCommonImpressionListener;
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdImpressed() {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdImpression();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdClicked(View view) {
            super.onAdClicked(view);
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdClick();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoStart() {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdVideoPlayStart();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoEnd() {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdVideoPlayEnd();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onVideoError(String str, String str2) {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "onVideoError, errorCode: " + str + ", errorMsg: " + str2);
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onClose() {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdDismiss();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onDeeplinkCallback(boolean z) {
            ATCommonImpressionListener aTCommonImpressionListener = this.f20339a;
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onDeeplinkCallback(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.rewardvideo.a.a$4, reason: invalid class name */
    public class AnonymousClass4 implements InterfaceC4837a.a {
        @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a.a
        /* JADX INFO: renamed from: a */
        public final void mo11512a(Activity activity) {
        }

        public AnonymousClass4() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17165a(C5578a c5578a, Activity activity, CustomRewardVideoAdapter customRewardVideoAdapter, ATRewardVideoListener aTRewardVideoListener) {
        C4472c c4472c = new C4472c();
        C4652bx unitGroupInfo = customRewardVideoAdapter.getUnitGroupInfo();
        if (unitGroupInfo != null) {
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customRewardVideoAdapter, null);
            if (!(interfaceC4828aM10932a instanceof InterfaceC4832e)) {
                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adShowError, "", "create reward video bridge with unknow error.");
                if (aTRewardVideoListener != null) {
                    aTRewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, C4561k.m8130a((ATBaseAdAdapter) null));
                    return;
                }
                return;
            }
            c4472c.f10444d = C4575f.m8388a(c5578a.f20318c, unitGroupInfo.m9576G(), String.valueOf(unitGroupInfo.m9795n()));
            ((InterfaceC4832e) interfaceC4828aM10932a).mo10941a(activity, c4472c, c5578a.new AnonymousClass2(customRewardVideoAdapter, aTRewardVideoListener, activity));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5582e m17161a(CustomRewardVideoAdapter customRewardVideoAdapter, ATRewardVideoListener aTRewardVideoListener) {
        C4569s.m8182b();
        C5582e c5582e = new C5582e(new C5583f(customRewardVideoAdapter, C4569s.m8151I(), aTRewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType());
        if (customRewardVideoAdapter.isMixInterstitial()) {
            c5582e.m17194a(3);
        } else if (customRewardVideoAdapter.isMixNative()) {
            c5582e.m17194a(0);
        }
        return c5582e;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17164a(C5578a c5578a, Activity activity, C4655c c4655c, ATShowConfig aTShowConfig, CustomRewardVideoAdapter customRewardVideoAdapter, ATCommonImpressionListener aTCommonImpressionListener, ATNativeAdCustomRender aTNativeAdCustomRender) {
        String strM8388a;
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "showThirdPartyNativeReward fail, no ad cache.");
                return;
            }
            return;
        }
        C4672n c4672nM9863i = c4655c.m9863i();
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customRewardVideoAdapter, new C4834a.a().m11478a(activity).m11480a(baseAdM9860f).m11481a(c4672nM9863i).m11479a(aTNativeAdCustomRender).m11483a(c5578a.new AnonymousClass3(c4655c, aTCommonImpressionListener)).m11485a());
        if (!(interfaceC4828aM10932a instanceof InterfaceC4832e)) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "create reward video bridge failed. adapterFormatBridge: ".concat(String.valueOf(interfaceC4828aM10932a)));
                return;
            }
            return;
        }
        C4472c c4472c = new C4472c();
        String scenarioId = "";
        if (c4672nM9863i == null || c5578a.f20319d == null) {
            strM8388a = "";
        } else {
            strM8388a = C4575f.m8388a(c4672nM9863i.m9532aO(), c4672nM9863i.m10150M(), String.valueOf(c4672nM9863i.m10173Y()));
        }
        if (TextUtils.isEmpty(strM8388a)) {
            if (aTCommonImpressionListener != null) {
                aTCommonImpressionListener.onAdShowFail(ErrorCode.adShowError, "create reward video bridge with error: eventId is empty.");
                return;
            }
            return;
        }
        c4472c.f10444d = strM8388a;
        c4472c.f10445e = C5198l.m14533f(activity);
        if (aTShowConfig != null) {
            scenarioId = aTShowConfig.getScenarioId();
        }
        c4472c.f10442b = scenarioId;
        c4472c.f10441a = Integer.parseInt("1");
        ((InterfaceC4832e) interfaceC4828aM10932a).mo10940a(activity, c4472c, c5578a.new AnonymousClass4());
    }
}
