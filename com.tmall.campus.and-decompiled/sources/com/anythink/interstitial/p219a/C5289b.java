package com.anythink.interstitial.p219a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.inner.mixad.p129b.C4709b;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4828a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4830c;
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
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5203q;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.taobao.android.dinamic.DinamicConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.interstitial.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5289b {

    /* JADX INFO: renamed from: a */
    public static final String f18896a = "b";

    /* JADX INFO: renamed from: g */
    private static Map<String, C5289b> f18897g = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: b */
    private View f18898b;

    /* JADX INFO: renamed from: c */
    private AtomicBoolean f18899c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private Context f18900d;

    /* JADX INFO: renamed from: e */
    private String f18901e;

    /* JADX INFO: renamed from: f */
    private final C4575f f18902f;

    /* JADX INFO: renamed from: h */
    private C5288a f18903h;

    /* JADX INFO: renamed from: b */
    private static void m15868b() {
    }

    /* JADX INFO: renamed from: c */
    private static void m15870c() {
    }

    /* JADX INFO: renamed from: d */
    private static void m15872d() {
    }

    /* JADX INFO: renamed from: a */
    public static C5289b m15860a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5289b c5289b = f18897g.get(str);
        if (c5289b == null) {
            synchronized (C5289b.class) {
                if (c5289b == null) {
                    try {
                        c5289b = new C5289b(context, str);
                        f18897g.put(str, c5289b);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c5289b;
    }

    private C5289b(Context context, String str) {
        this.f18900d = context.getApplicationContext();
        this.f18901e = str;
        this.f18902f = C4575f.m8382a(context, str, "3");
    }

    /* JADX INFO: renamed from: a */
    private void m15861a(Activity activity) {
        if (activity == null) {
            return;
        }
        C5263b c5263bM15374b = C5265d.m15352a(this.f18900d).m15374b(C4569s.m8182b().m8334p());
        String strM15278q = c5263bM15374b.m15278q();
        String strM15277p = c5263bM15374b.m15277p();
        if (this.f18898b == null) {
            this.f18898b = LayoutInflater.from(activity.getApplicationContext()).inflate(C5202p.m14641a(activity, "interstitial_loading_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        }
        this.f18898b.setOnTouchListener(new AnonymousClass1());
        ImageView imageView = (ImageView) this.f18898b.findViewById(C5202p.m14641a(activity, "interstitial_iv_loading", "id"));
        TextView textView = (TextView) this.f18898b.findViewById(C5202p.m14641a(activity, "interstitial_tv_loading", "id"));
        int iM14640a = C5202p.m14640a((Context) activity, 30.0f);
        imageView.setMinimumWidth(iM14640a);
        imageView.setMinimumHeight(iM14640a);
        int iM14640a2 = C5202p.m14640a((Context) activity, 90.0f);
        imageView.setMaxWidth(iM14640a2);
        imageView.setMaxHeight(iM14640a2);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int iM14641a = C5202p.m14641a(activity, "interstitial_loading_default", "drawable");
        if (TextUtils.isEmpty(strM15278q)) {
            imageView.setImageResource(iM14641a);
        } else {
            C5089b.m13499a(activity.getApplicationContext()).m13514a(new C5095e(3, strM15278q), new AnonymousClass2(new WeakReference(imageView), strM15278q, iM14641a));
        }
        if (!TextUtils.isEmpty(strM15277p)) {
            textView.setText(strM15277p);
        } else {
            textView.setText(C5202p.m14641a(activity, "interstitial_text_loading_default", "string"));
        }
        View view = this.f18898b;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) this.f18898b.getParent()).removeView(this.f18898b);
        }
        ((ViewGroup) activity.getWindow().getDecorView()).addView(this.f18898b, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: com.anythink.interstitial.a.b$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }

        public AnonymousClass1() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.interstitial.a.b$2, reason: invalid class name */
    public class AnonymousClass2 implements C5089b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f18905a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f18906b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18907c;

        public AnonymousClass2(WeakReference weakReference, String str, int i) {
            this.f18905a = weakReference;
            this.f18906b = str;
            this.f18907c = i;
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = (ImageView) this.f18905a.get();
            if (!TextUtils.equals(this.f18906b, str) || imageView == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
            Log.e(C5289b.f18896a, "load: image load fail:".concat(String.valueOf(str2)));
            ImageView imageView = (ImageView) this.f18905a.get();
            if (!TextUtils.equals(this.f18906b, str) || imageView == null) {
                return;
            }
            imageView.setImageResource(this.f18907c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15881a(Context context, int i, InterfaceC4551a interfaceC4551a, C4553c c4553c, ATAdMultipleLoadedListener aTAdMultipleLoadedListener, Map<String, Object> map, ATAdRequest aTAdRequest) {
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
        this.f18902f.m8450b(this.f18900d, "3", this.f18901e, c4619ar, interfaceC4551a);
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m15878a(Context context) {
        return this.f18902f.m8435a(context);
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m15875a(Context context, Map<String, Object> map) {
        return this.f18902f.m8432a(context, map);
    }

    /* JADX INFO: renamed from: a */
    private C4655c m15859a(Context context, C4606ae c4606ae) {
        return this.f18902f.m8447b(context, false, true, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m15877a(Map<String, Object> map) {
        C4606ae c4606aeM15858a = m15858a((ATShowConfig) null, map);
        C4575f c4575f = this.f18902f;
        if (c4575f != null) {
            return c4575f.m8447b(this.f18900d, false, false, c4606aeM15858a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m15879a(Activity activity, ATShowConfig aTShowConfig, ATInterstitialListener aTInterstitialListener, ATEventInterface aTEventInterface, Map<String, Object> map, ATNativeAdCustomRender aTNativeAdCustomRender) {
        try {
            if (this.f18899c.get()) {
                return;
            }
            C5288a c5288a = this.f18903h;
            if (c5288a != null) {
                c5288a.m15846a();
                this.f18903h = null;
            }
            this.f18903h = new C5288a(activity, aTShowConfig, aTInterstitialListener, aTEventInterface, map, aTNativeAdCustomRender, this.f18901e, this);
            m15880a(activity, this.f18902f.m8447b((Context) activity, false, true, m15858a(aTShowConfig, map)), aTShowConfig, aTInterstitialListener, aTEventInterface, map, aTNativeAdCustomRender);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4575f m15876a() {
        return this.f18902f;
    }

    /* JADX INFO: renamed from: a */
    public final void m15880a(final Activity activity, final C4655c c4655c, final ATShowConfig aTShowConfig, final ATInterstitialListener aTInterstitialListener, final ATEventInterface aTEventInterface, final Map<String, Object> map, final ATNativeAdCustomRender aTNativeAdCustomRender) {
        if (c4655c != null && (c4655c.m9859e() instanceof CustomInterstitialAdapter)) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f18902f.m8441a(c4655c);
            c4655c.m9848a(c4655c.m9856c() + 1);
            final int iM9694ay = c4655c.m9859e().getUnitGroupInfo().m9694ay();
            if (iM9694ay > 0) {
                this.f18899c.set(true);
            }
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.interstitial.a.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    final String scenarioId;
                    String showCustomExt;
                    final CustomInterstitialAdapter customInterstitialAdapter = (CustomInterstitialAdapter) c4655c.m9859e();
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        customInterstitialAdapter.refreshActivityContext(activity2);
                    }
                    final C4672n trackingInfo = c4655c.m9859e().getTrackingInfo();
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
                        C5177ah.m14333a(C5289b.this.f18902f.m8459i(), trackingInfo);
                        trackingInfo.f13475z = C5289b.this.f18902f.m8458h();
                        trackingInfo.f13306H = scenarioId;
                        trackingInfo.m10360z(showCustomExt);
                        trackingInfo.m10311n(C5201o.m14609a(trackingInfo.m9533aP(), trackingInfo.m10150M(), jCurrentTimeMillis));
                        C5177ah.m14332a(C5289b.this.f18900d, trackingInfo);
                        C5177ah.m14343a((Map<String, Object>) map, trackingInfo);
                        C5177ah.m14341a(C5289b.this.f18901e, trackingInfo);
                    }
                    C4520a.m7776a().m7798a(C5289b.this.f18900d, c4655c);
                    C5159e.m14054a(C5289b.this.f18900d);
                    C5159e.m14057a(13, trackingInfo, c4655c.m9859e().getUnitGroupInfo(), jCurrentTimeMillis);
                    C5190d.m14431a().m14441a(trackingInfo, c4655c.m9859e().getUnitGroupInfo(), C5190d.f17645b);
                    if (iM9694ay > 0) {
                        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.interstitial.a.b.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                C5289b.m15863a(C5289b.this, activity);
                            }
                        });
                    }
                    C4569s.m8182b().m8264a(new Runnable() { // from class: com.anythink.interstitial.a.b.3.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            customInterstitialAdapter.setScenario(scenarioId);
                            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                            if (c4568rM8298c != null) {
                                CustomInterstitialAdapter customInterstitialAdapter2 = customInterstitialAdapter;
                                customInterstitialAdapter2.setAdDownloadListener(c4568rM8298c.createDataFetchListener(customInterstitialAdapter2, null, aTEventInterface));
                            }
                            CustomInterstitialAdapter customInterstitialAdapter3 = customInterstitialAdapter;
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            C5293f c5293f = new C5293f(customInterstitialAdapter3, aTInterstitialListener, C5289b.this.f18903h);
                            if (customInterstitialAdapter.isMixNative()) {
                                AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                C5289b.m15865a(C5289b.this, customInterstitialAdapter, activity, c5293f, c4655c, trackingInfo, scenarioId, aTNativeAdCustomRender);
                            } else if (customInterstitialAdapter.isMixSplash()) {
                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                C5289b.m15864a(C5289b.this, activity, customInterstitialAdapter, c5293f);
                            } else {
                                customInterstitialAdapter.internalShow(activity, null, new C5290c(c5293f));
                            }
                            C4672n trackingInfo2 = customInterstitialAdapter.getTrackingInfo();
                            C5160f.m14137a("4", trackingInfo2, trackingInfo2.m9533aP(), trackingInfo2.m9532aO(), trackingInfo2.m10150M(), trackingInfo2.m10173Y(), 4, SystemClock.elapsedRealtime() - jElapsedRealtime);
                            AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                            if (iM9694ay <= 0 || !C5289b.this.f18899c.get()) {
                                return;
                            }
                            if (C5289b.this.f18898b != null) {
                                ((ViewGroup) C5289b.this.f18898b.getParent()).removeView(C5289b.this.f18898b);
                            }
                            C5289b.this.f18899c.set(false);
                        }
                    }, iM9694ay);
                }
            });
            return;
        }
        if (this.f18902f.m8445a((ATAdStatusInfo) null, 7)) {
            m15881a(C4569s.m8182b().m8237O(), 7, (InterfaceC4551a) null, (C4553c) null, (ATAdMultipleLoadedListener) null, map, (ATAdRequest) null);
        }
    }

    /* JADX INFO: renamed from: a */
    private C4606ae m15858a(ATShowConfig aTShowConfig, Map<String, Object> map) {
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        C4575f c4575f = this.f18902f;
        if (c4575f != null) {
            c4606ae.m8890a(c4575f.m8459i());
        }
        if (aTShowConfig != null) {
            c4606ae.m8889a(aTShowConfig.getATAdInfo());
        }
        return c4606ae;
    }

    /* JADX INFO: renamed from: a */
    private void m15866a(CustomInterstitialAdapter customInterstitialAdapter, Activity activity, C5293f c5293f, C4655c c4655c, C4672n c4672n, String str, ATNativeAdCustomRender aTNativeAdCustomRender) {
        String strM8388a;
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoError("", "showThirdPartyNativeInterstitial fail, no ad cache.");
                return;
            }
            return;
        }
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customInterstitialAdapter, new C4834a.a().m11478a(activity).m11480a(baseAdM9860f).m11481a(c4672n).m11479a(aTNativeAdCustomRender).m11483a(new AnonymousClass4(c4655c, c5293f)).m11485a());
        if (!(interfaceC4828aM10932a instanceof InterfaceC4830c)) {
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
                return;
            }
            return;
        }
        C4472c c4472c = new C4472c();
        if (c4672n == null || this.f18902f == null) {
            strM8388a = "";
        } else {
            strM8388a = C4575f.m8388a(c4672n.m9532aO(), c4672n.m10150M(), String.valueOf(c4672n.m10173Y()));
        }
        if (TextUtils.isEmpty(strM8388a)) {
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoError("", "create interstitial bridge with error: eventId is empty.");
            }
        } else {
            c4472c.f10444d = strM8388a;
            c4472c.f10445e = C5198l.m14533f(activity);
            c4472c.f10442b = str;
            c4472c.f10441a = Integer.parseInt("3");
            ((InterfaceC4830c) interfaceC4828aM10932a).mo10935a(activity, c4472c, new AnonymousClass5(customInterstitialAdapter));
        }
    }

    /* JADX INFO: renamed from: com.anythink.interstitial.a.b$4, reason: invalid class name */
    public class AnonymousClass4 extends AbstractC4836a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5293f f18924a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C4655c c4655c, C5293f c5293f) {
            super(c4655c);
            this.f18924a = c5293f;
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdImpressed() {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdShow();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdClicked(View view) {
            super.onAdClicked(view);
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdClicked();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoStart() {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoStart();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onAdVideoEnd() {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoEnd();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onVideoError(String str, String str2) {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdVideoError(str, str2);
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onClose() {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onInterstitialAdClose();
            }
        }

        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
        public final void onDeeplinkCallback(boolean z) {
            C5293f c5293f = this.f18924a;
            if (c5293f != null) {
                c5293f.onDeeplinkCallback(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.interstitial.a.b$5, reason: invalid class name */
    public class AnonymousClass5 implements InterfaceC4837a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomInterstitialAdapter f18926a;

        public AnonymousClass5(CustomInterstitialAdapter customInterstitialAdapter) {
            this.f18926a = customInterstitialAdapter;
        }

        @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a.a
        /* JADX INFO: renamed from: a */
        public final void mo11512a(Activity activity) {
            if (C5289b.this.f18903h != null) {
                C5289b.this.f18903h.m15848a(this.f18926a, activity);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15862a(Activity activity, CustomInterstitialAdapter customInterstitialAdapter, C5293f c5293f) {
        C4472c c4472c = new C4472c();
        C4652bx unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo();
        if (unitGroupInfo == null) {
            return;
        }
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customInterstitialAdapter, null);
        if (interfaceC4828aM10932a instanceof InterfaceC4830c) {
            c4472c.f10444d = C4575f.m8388a(this.f18901e, unitGroupInfo.m9576G(), String.valueOf(unitGroupInfo.m9795n()));
            ((InterfaceC4830c) interfaceC4828aM10932a).mo10936a(activity, c4472c, new AnonymousClass6(customInterstitialAdapter, c5293f));
        } else if (c5293f != null) {
            c5293f.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
        }
    }

    /* JADX INFO: renamed from: com.anythink.interstitial.a.b$6, reason: invalid class name */
    public class AnonymousClass6 implements InterfaceC4844a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomInterstitialAdapter f18928a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5293f f18929b;

        public AnonymousClass6(CustomInterstitialAdapter customInterstitialAdapter, C5293f c5293f) {
            this.f18928a = customInterstitialAdapter;
            this.f18929b = c5293f;
        }

        @Override // com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a.a
        /* JADX INFO: renamed from: a */
        public final void mo11513a(final Activity activity, ViewGroup viewGroup) {
            if (C5289b.this.f18903h != null) {
                C5289b.this.f18903h.m15848a(this.f18928a, activity);
            }
            this.f18928a.internalShow(activity, viewGroup, new C5290c(this.f18929b) { // from class: com.anythink.interstitial.a.b.6.1
                @Override // com.anythink.interstitial.p219a.C5290c, com.anythink.core.api.ATCommonImpressionListener
                public final void onAdDismiss() {
                    C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.interstitial.a.b.6.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (activity.isFinishing()) {
                                return;
                            }
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    });
                    super.onAdDismiss();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15863a(C5289b c5289b, Activity activity) {
        if (activity != null) {
            C5263b c5263bM15374b = C5265d.m15352a(c5289b.f18900d).m15374b(C4569s.m8182b().m8334p());
            String strM15278q = c5263bM15374b.m15278q();
            String strM15277p = c5263bM15374b.m15277p();
            if (c5289b.f18898b == null) {
                c5289b.f18898b = LayoutInflater.from(activity.getApplicationContext()).inflate(C5202p.m14641a(activity, "interstitial_loading_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
            }
            c5289b.f18898b.setOnTouchListener(c5289b.new AnonymousClass1());
            ImageView imageView = (ImageView) c5289b.f18898b.findViewById(C5202p.m14641a(activity, "interstitial_iv_loading", "id"));
            TextView textView = (TextView) c5289b.f18898b.findViewById(C5202p.m14641a(activity, "interstitial_tv_loading", "id"));
            int iM14640a = C5202p.m14640a((Context) activity, 30.0f);
            imageView.setMinimumWidth(iM14640a);
            imageView.setMinimumHeight(iM14640a);
            int iM14640a2 = C5202p.m14640a((Context) activity, 90.0f);
            imageView.setMaxWidth(iM14640a2);
            imageView.setMaxHeight(iM14640a2);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iM14641a = C5202p.m14641a(activity, "interstitial_loading_default", "drawable");
            if (TextUtils.isEmpty(strM15278q)) {
                imageView.setImageResource(iM14641a);
            } else {
                C5089b.m13499a(activity.getApplicationContext()).m13514a(new C5095e(3, strM15278q), c5289b.new AnonymousClass2(new WeakReference(imageView), strM15278q, iM14641a));
            }
            if (!TextUtils.isEmpty(strM15277p)) {
                textView.setText(strM15277p);
            } else {
                textView.setText(C5202p.m14641a(activity, "interstitial_text_loading_default", "string"));
            }
            View view = c5289b.f18898b;
            if (view != null && view.getParent() != null) {
                ((ViewGroup) c5289b.f18898b.getParent()).removeView(c5289b.f18898b);
            }
            ((ViewGroup) activity.getWindow().getDecorView()).addView(c5289b.f18898b, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15865a(C5289b c5289b, CustomInterstitialAdapter customInterstitialAdapter, Activity activity, C5293f c5293f, C4655c c4655c, C4672n c4672n, String str, ATNativeAdCustomRender aTNativeAdCustomRender) {
        String strM8388a;
        BaseAd baseAdM9860f = c4655c.m9860f();
        if (baseAdM9860f == null) {
            c5293f.onInterstitialAdVideoError("", "showThirdPartyNativeInterstitial fail, no ad cache.");
            return;
        }
        InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customInterstitialAdapter, new C4834a.a().m11478a(activity).m11480a(baseAdM9860f).m11481a(c4672n).m11479a(aTNativeAdCustomRender).m11483a(c5289b.new AnonymousClass4(c4655c, c5293f)).m11485a());
        if (!(interfaceC4828aM10932a instanceof InterfaceC4830c)) {
            c5293f.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
            return;
        }
        C4472c c4472c = new C4472c();
        if (c4672n == null || c5289b.f18902f == null) {
            strM8388a = "";
        } else {
            strM8388a = C4575f.m8388a(c4672n.m9532aO(), c4672n.m10150M(), String.valueOf(c4672n.m10173Y()));
        }
        if (TextUtils.isEmpty(strM8388a)) {
            c5293f.onInterstitialAdVideoError("", "create interstitial bridge with error: eventId is empty.");
            return;
        }
        c4472c.f10444d = strM8388a;
        c4472c.f10445e = C5198l.m14533f(activity);
        c4472c.f10442b = str;
        c4472c.f10441a = Integer.parseInt("3");
        ((InterfaceC4830c) interfaceC4828aM10932a).mo10935a(activity, c4472c, c5289b.new AnonymousClass5(customInterstitialAdapter));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15864a(C5289b c5289b, Activity activity, CustomInterstitialAdapter customInterstitialAdapter, C5293f c5293f) {
        C4472c c4472c = new C4472c();
        C4652bx unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo();
        if (unitGroupInfo != null) {
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customInterstitialAdapter, null);
            if (!(interfaceC4828aM10932a instanceof InterfaceC4830c)) {
                c5293f.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
            } else {
                c4472c.f10444d = C4575f.m8388a(c5289b.f18901e, unitGroupInfo.m9576G(), String.valueOf(unitGroupInfo.m9795n()));
                ((InterfaceC4830c) interfaceC4828aM10932a).mo10936a(activity, c4472c, c5289b.new AnonymousClass6(customInterstitialAdapter, c5293f));
            }
        }
    }
}
