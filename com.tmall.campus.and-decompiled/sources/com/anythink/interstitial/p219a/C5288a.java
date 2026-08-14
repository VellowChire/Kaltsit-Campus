package com.anythink.interstitial.p219a;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4562l;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.interstitial.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5288a {

    /* JADX INFO: renamed from: b */
    private static final String f18868b = "a";

    /* JADX INFO: renamed from: c */
    private static final int f18869c = 1;

    /* JADX INFO: renamed from: d */
    private static final int f18870d = 2;

    /* JADX INFO: renamed from: a */
    ATNativeAdCustomRender f18871a;

    /* JADX INFO: renamed from: e */
    private final WeakReference<Activity> f18872e;

    /* JADX INFO: renamed from: f */
    private final String f18873f;

    /* JADX INFO: renamed from: g */
    private final ATShowConfig f18874g;

    /* JADX INFO: renamed from: h */
    private final ATInterstitialListener f18875h;

    /* JADX INFO: renamed from: i */
    private final ATEventInterface f18876i;

    /* JADX INFO: renamed from: j */
    private final Map<String, Object> f18877j;

    /* JADX INFO: renamed from: k */
    private final C5289b f18878k;

    /* JADX INFO: renamed from: l */
    private CustomInterstitialAdapter f18879l;

    /* JADX INFO: renamed from: m */
    private C4655c f18880m;

    /* JADX INFO: renamed from: p */
    private int f18883p;

    /* JADX INFO: renamed from: u */
    private int f18888u;

    /* JADX INFO: renamed from: n */
    private int f18881n = 0;

    /* JADX INFO: renamed from: o */
    private int f18882o = 1;

    /* JADX INFO: renamed from: q */
    private final List<Integer> f18884q = Arrays.asList(8, 15, 22, 28);

    /* JADX INFO: renamed from: r */
    private final List<CustomInterstitialAdapter> f18885r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private final List<CustomInterstitialAdapter> f18886s = new ArrayList();

    /* JADX INFO: renamed from: t */
    private final Map<CustomInterstitialAdapter, WeakReference<Activity>> f18887t = new HashMap();

    /* JADX INFO: renamed from: v */
    private int f18889v = 3;

    /* JADX INFO: renamed from: w */
    private int f18890w = -1;

    /* JADX INFO: renamed from: x */
    private final Handler f18891x = new Handler(Looper.getMainLooper()) { // from class: com.anythink.interstitial.a.a.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x002:" + C5288a.this.f18881n);
                if (C5288a.this.f18881n == 1) {
                    Object obj = message.obj;
                    if (obj instanceof Integer) {
                        try {
                            int iIntValue = ((Integer) obj).intValue() / 1000;
                            C4655c c4655cM15836i = C5288a.this.m15836i();
                            if (c4655cM15836i != null) {
                                C5288a.this.f18880m = c4655cM15836i;
                                if (C5288a.this.f18880m.m9859e() != null) {
                                    C5170aa.m14284b(C4559i.f11284x, "handleMessage:nextPlayAdCacheInfo:" + C5288a.this.f18880m.m9859e().getNetworkName());
                                }
                                Context contextM8317g = C4569s.m8182b().m8317g();
                                if (contextM8317g == null) {
                                    contextM8317g = C5288a.this.m15832g();
                                }
                                if (contextM8317g != null) {
                                    String string = "";
                                    try {
                                        string = contextM8317g.getString(C5202p.m14641a(contextM8317g, "interstitial_text_next_play", "string"));
                                    } catch (Exception unused) {
                                    }
                                    C5288a.m15821a(contextM8317g, string, iIntValue);
                                    return;
                                }
                                return;
                            }
                            C5288a.m15843o(C5288a.this);
                            C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x002:There are no ads available for carousel, so the carousel is terminated.");
                            return;
                        } catch (Throwable th) {
                            C5288a.m15843o(C5288a.this);
                            th.printStackTrace();
                            return;
                        }
                    }
                    C5288a.m15843o(C5288a.this);
                    C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x002:msg.obj is not Integer");
                    return;
                }
                C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x002:carouselState!=1");
                return;
            }
            try {
                C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:" + C5288a.this.f18881n);
                if (C5288a.this.f18880m == null || !C5288a.this.f18880m.m9865k() || C5288a.this.f18881n != 1) {
                    if (C5288a.this.f18880m != null) {
                        C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:nextPlayAdCacheInfo:" + C5288a.this.f18880m.m9865k() + ":carouselState:" + C5288a.this.f18881n);
                    } else {
                        C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:nextPlayAdCacheInfo is null and carouselState=" + C5288a.this.f18881n);
                    }
                    C5288a.m15843o(C5288a.this);
                    return;
                }
                if (C5288a.this.f18882o < C5288a.this.f18883p) {
                    String strM15829e = C5288a.m15829e(C5288a.this);
                    if (TextUtils.isEmpty(strM15829e)) {
                        C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:close:success");
                        if (C5288a.this.f18878k != null) {
                            ATBaseAdAdapter aTBaseAdAdapterM9859e = C5288a.this.f18880m.m9859e();
                            if (aTBaseAdAdapterM9859e != null) {
                                C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:internalShow:" + aTBaseAdAdapterM9859e.getNetworkName());
                                aTBaseAdAdapterM9859e.setCarouselShowType(1);
                            }
                            if (C5288a.this.f18890w > 0) {
                                C5288a.m15833h(C5288a.this);
                            }
                            C5288a.m15835i(C5288a.this);
                            C5288a.this.f18878k.m15880a(C5288a.this.m15832g(), C5288a.this.f18880m, C5288a.this.f18874g, C5288a.this.f18875h, C5288a.this.f18876i, C5288a.this.f18877j, C5288a.this.f18871a);
                            return;
                        }
                        C5288a.m15843o(C5288a.this);
                        return;
                    }
                    C5288a.m15843o(C5288a.this);
                    C5160f.m14138a("1", C5288a.this.f18879l != null ? C5288a.this.f18879l.getTrackingInfo() : null, C4569s.m8182b().m8247Y(), strM15829e);
                    C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:close is exception:".concat(String.valueOf(strM15829e)));
                    return;
                }
                C5288a.m15843o(C5288a.this);
                C5170aa.m14284b(C4559i.f11284x, "handleMessage:0x001:rotation_num is out");
            } catch (Throwable th2) {
                C5288a.m15843o(C5288a.this);
                th2.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: y */
    private final InterfaceC4562l f18892y = new InterfaceC4562l() { // from class: com.anythink.interstitial.a.a.2
        @Override // com.anythink.core.common.p117d.InterfaceC4562l
        /* JADX INFO: renamed from: a */
        public final void mo7177a(boolean z) {
            C5170aa.m14284b(C4559i.f11284x, "backToForeground:".concat(String.valueOf(z)));
            if (z) {
                return;
            }
            C5288a.m15843o(C5288a.this);
            if (C5288a.this.f18879l == null || C5288a.this.f18879l.getTrackingInfo() == null) {
                return;
            }
            C5160f.m14087a(C5288a.this.f18879l.getTrackingInfo(), String.valueOf(C5288a.this.m15856f()));
        }
    };

    /* JADX INFO: renamed from: z */
    private final Map<CustomInterstitialAdapter, CustomInterstitialEventListener> f18893z = new HashMap();

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m15829e(C5288a c5288a) {
        return c5288a.m15819a(1);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m15833h(C5288a c5288a) {
        int i = c5288a.f18890w;
        c5288a.f18890w = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m15835i(C5288a c5288a) {
        int i = c5288a.f18882o;
        c5288a.f18882o = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ int m15843o(C5288a c5288a) {
        c5288a.f18881n = 2;
        return 2;
    }

    public C5288a(Activity activity, ATShowConfig aTShowConfig, ATInterstitialListener aTInterstitialListener, ATEventInterface aTEventInterface, Map<String, Object> map, ATNativeAdCustomRender aTNativeAdCustomRender, String str, C5289b c5289b) {
        this.f18872e = new WeakReference<>(activity);
        this.f18874g = aTShowConfig;
        this.f18875h = aTInterstitialListener;
        this.f18876i = aTEventInterface;
        this.f18877j = map;
        this.f18871a = aTNativeAdCustomRender;
        this.f18873f = str;
        this.f18878k = c5289b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public Activity m15832g() {
        Activity activity = this.f18872e.get() != null ? this.f18872e.get() : null;
        return activity == null ? C4569s.m8182b().m8238P() : activity;
    }

    /* JADX INFO: renamed from: b */
    private static void m15824b(Context context, String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Toast.makeText(context, str.replace("_SEC_", String.valueOf(i)), 1).show();
                return;
            }
            Toast.makeText(context, "Show the next ad after " + i + " seconds", 1).show();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private void m15834h() {
        boolean z;
        C4672n trackingInfo;
        C4652bx unitGroupInfo;
        try {
            CustomInterstitialAdapter customInterstitialAdapter = this.f18879l;
            if (customInterstitialAdapter == null || (trackingInfo = customInterstitialAdapter.getTrackingInfo()) == null || (unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo()) == null) {
                z = false;
            } else {
                if (trackingInfo.m10204ad() == 3) {
                    int iM9683an = unitGroupInfo.m9683an();
                    if (this.f18884q.contains(Integer.valueOf(trackingInfo.m10173Y())) && iM9683an == 1) {
                    }
                    z = false;
                }
                z = true;
            }
            C5170aa.m14284b(C4559i.f11284x, "startCarouse:canCarouse:".concat(String.valueOf(z)));
            if (z) {
                C4569s.m8182b().m8261a(this.f18892y);
                C5170aa.m14284b(C4559i.f11284x, "startCarouse:" + this.f18881n);
                C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f18873f);
                CustomInterstitialAdapter customInterstitialAdapter2 = this.f18879l;
                C4652bx unitGroupInfo2 = customInterstitialAdapter2 != null ? customInterstitialAdapter2.getUnitGroupInfo() : null;
                if (c5273lM15749a != null && unitGroupInfo2 != null) {
                    this.f18883p = c5273lM15749a.m15683bA();
                    C5170aa.m14284b(C4559i.f11284x, "startCarouse:" + this.f18883p + SymbolExpUtil.SYMBOL_COLON + this.f18882o);
                    int i = this.f18883p;
                    if (i >= 2) {
                        if (this.f18882o < i) {
                            int iM15684bB = c5273lM15749a.m15684bB();
                            int iM9684ao = unitGroupInfo2.m9684ao();
                            if (iM9684ao == 0) {
                                iM9684ao = iM15684bB;
                            }
                            int iM15685bC = c5273lM15749a.m15685bC();
                            this.f18888u = iM15684bB;
                            if (this.f18879l.isMixSplash()) {
                                this.f18888u = iM9684ao;
                            }
                            int i2 = this.f18888u - iM15685bC;
                            C5170aa.m14284b(C4559i.f11284x, "startCarouse:interval:" + this.f18888u + SymbolExpUtil.SYMBOL_COLON + i2);
                            if (this.f18888u > 0 && i2 > 0) {
                                this.f18891x.removeCallbacksAndMessages(null);
                                this.f18891x.sendEmptyMessageDelayed(1, this.f18888u);
                                Handler handler = this.f18891x;
                                handler.sendMessageDelayed(Message.obtain(handler, 2, Integer.valueOf(iM15685bC)), i2);
                                this.f18881n = 1;
                                return;
                            }
                            C5170aa.m14284b(C4559i.f11284x, "startCarouse:currentInterval is exception");
                            this.f18881n = 0;
                            return;
                        }
                        this.f18881n = 2;
                        C5170aa.m14284b(C4559i.f11284x, "startCarouse:The number of carousel items exceeds the limit, so the carousel is terminated.");
                        return;
                    }
                    this.f18881n = 0;
                    return;
                }
                this.f18881n = 0;
            }
        } catch (Throwable unused) {
            this.f18881n = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public C4655c m15836i() {
        try {
            List<C4655c> listM15838j = m15838j();
            if (listM15838j != null) {
                C5170aa.m14284b(C4559i.f11284x, "checkNextAdCacheInfo:" + listM15838j.size());
            }
            if (listM15838j == null || listM15838j.isEmpty()) {
                return null;
            }
            if (this.f18883p - this.f18882o == 1) {
                C5170aa.m14284b(C4559i.f11284x, "checkNextAdCacheInfo:When it comes to the last item, just play randomly.");
                List<C4655c> listM15823b = m15823b(listM15838j);
                if (listM15823b.isEmpty()) {
                    return null;
                }
                return listM15823b.get(0);
            }
            List<C4655c> listM15820a = m15820a(listM15838j);
            if (listM15820a.isEmpty()) {
                return null;
            }
            this.f18890w = listM15820a.size();
            List<C4655c> listM15823b2 = m15823b(listM15820a);
            if (listM15823b2 == null || listM15823b2.isEmpty()) {
                return null;
            }
            return listM15823b2.get(0);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private List<C4655c> m15838j() {
        C4575f c4575fM15876a;
        List<C4655c> listM8448b;
        try {
            C5289b c5289b = this.f18878k;
            if (c5289b == null || (c4575fM15876a = c5289b.m15876a()) == null) {
                return null;
            }
            Context contextM8317g = C4569s.m8182b().m8317g();
            if (contextM8317g == null) {
                contextM8317g = m15832g();
            }
            if (contextM8317g == null || (listM8448b = c4575fM15876a.m8448b(contextM8317g)) == null || listM8448b.isEmpty()) {
                return null;
            }
            C5170aa.m14284b(C4559i.f11284x, "getAllAdCacheInfoList:" + listM8448b.size());
            return listM8448b;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private List<C4655c> m15820a(List<C4655c> list) {
        C4652bx unitGroupInfo;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            try {
                C4655c c4655c = list.get(i);
                ATBaseAdAdapter aTBaseAdAdapterM9859e = c4655c.m9859e();
                C4672n c4672nM9863i = c4655c.m9863i();
                if (c4672nM9863i != null && aTBaseAdAdapterM9859e != null && (unitGroupInfo = aTBaseAdAdapterM9859e.getUnitGroupInfo()) != null) {
                    int iM9683an = unitGroupInfo.m9683an();
                    if (c4672nM9863i.m10204ad() != 3) {
                        if (iM9683an == 1) {
                            arrayList.add(c4655c);
                        }
                    } else if (this.f18884q.contains(Integer.valueOf(c4672nM9863i.m10173Y())) && iM9683an == 1) {
                        arrayList.add(c4655c);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        C5170aa.m14284b(C4559i.f11284x, "getAdSupportCacheInfoList:" + arrayList.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static List<C4655c> m15823b(List<C4655c> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    Collections.sort(list);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: a */
    public final void m15847a(CustomInterstitialAdapter customInterstitialAdapter) {
        C5170aa.m14284b(C4559i.f11284x, "notifyAdPlay:hashCode:" + hashCode());
        if (customInterstitialAdapter != null) {
            C5170aa.m14284b(C4559i.f11284x, "notifyAdPlay::" + customInterstitialAdapter.getNetworkName());
            CustomInterstitialAdapter customInterstitialAdapter2 = this.f18879l;
            if (customInterstitialAdapter2 == null) {
                this.f18879l = customInterstitialAdapter;
                m15834h();
            } else {
                if (customInterstitialAdapter != customInterstitialAdapter2) {
                    this.f18879l = customInterstitialAdapter;
                    if (this.f18881n == 1) {
                        m15834h();
                        return;
                    } else {
                        C5170aa.m14284b(C4559i.f11284x, "notifyAdPlay:Currently in a carousel-disabled state.");
                        return;
                    }
                }
                C5170aa.m14284b(C4559i.f11284x, "notifyAdPlay:adapter == currentPlayAdapter");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m15827d(CustomInterstitialAdapter customInterstitialAdapter) {
        C4672n trackingInfo;
        C4652bx unitGroupInfo;
        if (customInterstitialAdapter != null && (trackingInfo = customInterstitialAdapter.getTrackingInfo()) != null && (unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo()) != null) {
            if (trackingInfo.m10204ad() != 3) {
                return true;
            }
            int iM9683an = unitGroupInfo.m9683an();
            if (this.f18884q.contains(Integer.valueOf(trackingInfo.m10173Y())) && iM9683an == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m15851b(CustomInterstitialAdapter customInterstitialAdapter) {
        C4672n trackingInfo;
        if (customInterstitialAdapter == null || customInterstitialAdapter != this.f18879l) {
            C5170aa.m14284b(C4559i.f11284x, "notifyAdClick:adapter != currentPlayAdapter");
            return;
        }
        C5170aa.m14284b(C4559i.f11284x, "notifyAdClick:" + customInterstitialAdapter.getNetworkName());
        this.f18881n = 2;
        C4652bx unitGroupInfo = this.f18879l.getUnitGroupInfo();
        if (unitGroupInfo == null || unitGroupInfo.m9682am() != 1 || (trackingInfo = this.f18879l.getTrackingInfo()) == null) {
            return;
        }
        if (trackingInfo.m10204ad() != 3 || this.f18884q.contains(Integer.valueOf(trackingInfo.m10173Y()))) {
            String strM15819a = m15819a(2);
            if (TextUtils.isEmpty(strM15819a)) {
                return;
            }
            C5160f.m14138a("2", trackingInfo, C4569s.m8182b().m8247Y(), strM15819a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m15853c(CustomInterstitialAdapter customInterstitialAdapter) {
        C5170aa.m14284b(C4559i.f11284x, "notifyAdClose:hashCode:" + hashCode());
        if (customInterstitialAdapter != null && customInterstitialAdapter == this.f18879l) {
            if (this.f18885r.contains(customInterstitialAdapter)) {
                this.f18889v = 1;
                C5170aa.m14284b(C4559i.f11284x, "notifyAdClose:The closure triggered by the carousel ad:" + customInterstitialAdapter.getNetworkName() + SymbolExpUtil.SYMBOL_COLON + this.f18881n);
                return;
            }
            if (this.f18886s.contains(customInterstitialAdapter)) {
                this.f18881n = 2;
                this.f18889v = 2;
                C5170aa.m14284b(C4559i.f11284x, "notifyAdClose:The close triggered by the server-side click shutdown:" + customInterstitialAdapter.getNetworkName() + SymbolExpUtil.SYMBOL_COLON + this.f18881n);
                return;
            }
            this.f18881n = 2;
            this.f18889v = 3;
            C5170aa.m14284b(C4559i.f11284x, "notifyAdClose:The closure triggered by the user clicking the close button:" + customInterstitialAdapter.getNetworkName() + SymbolExpUtil.SYMBOL_COLON + this.f18881n);
            return;
        }
        C5170aa.m14284b(C4559i.f11284x, "notifyAdClose:adapter != currentPlayAdapter");
    }

    /* JADX INFO: renamed from: a */
    public final void m15849a(CustomInterstitialAdapter customInterstitialAdapter, CustomInterstitialEventListener customInterstitialEventListener) {
        if (customInterstitialAdapter != null) {
            this.f18893z.put(customInterstitialAdapter, customInterstitialEventListener);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m15819a(int i) {
        try {
            this.f18889v = i;
            if (this.f18879l != null) {
                C5170aa.m14284b(C4559i.f11284x, "closeAd:" + i + SymbolExpUtil.SYMBOL_COLON + this.f18879l.getNetworkName());
                int i2 = this.f18889v;
                if (i2 == 1) {
                    this.f18885r.add(this.f18879l);
                } else if (i2 == 2) {
                    this.f18881n = 2;
                    this.f18886s.add(this.f18879l);
                } else {
                    this.f18881n = 2;
                }
                if (!this.f18879l.isMixFormatAd()) {
                    return this.f18879l.internalCloseAd();
                }
                WeakReference<Activity> weakReferenceRemove = this.f18887t.remove(this.f18879l);
                Activity activity = weakReferenceRemove != null ? weakReferenceRemove.get() : null;
                if (activity != null) {
                    C5170aa.m14284b(C4559i.f11284x, "removeMixActivity:" + this.f18881n + SymbolExpUtil.SYMBOL_COLON + activity.getClass().getName());
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                    CustomInterstitialEventListener customInterstitialEventListener = this.f18893z.get(this.f18879l);
                    if (customInterstitialEventListener != null) {
                        customInterstitialEventListener.onInterstitialAdClose();
                        return "";
                    }
                    return "";
                }
                return "mixActivityMap get is null";
            }
            return "closeAd currentPlayAdapter is null";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15846a() {
        try {
            C5170aa.m14284b(C4559i.f11284x, "destroy:hashCode:" + hashCode() + ":carouselState:" + this.f18881n);
            this.f18881n = 0;
            this.f18882o = 1;
            this.f18889v = 3;
            this.f18890w = -1;
            this.f18887t.clear();
            this.f18885r.clear();
            this.f18886s.clear();
            this.f18893z.clear();
            this.f18891x.removeCallbacksAndMessages(null);
            C4569s.m8182b().m8291b(this.f18892y);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15848a(CustomInterstitialAdapter customInterstitialAdapter, Activity activity) {
        if (customInterstitialAdapter == null || activity == null) {
            return;
        }
        C5170aa.m14284b(C4559i.f11284x, "saveMixActivity:" + this.f18881n + SymbolExpUtil.SYMBOL_COLON + activity.getClass().getName());
        this.f18887t.put(customInterstitialAdapter, new WeakReference<>(activity));
    }

    /* JADX INFO: renamed from: e */
    private Activity m15828e(CustomInterstitialAdapter customInterstitialAdapter) {
        WeakReference<Activity> weakReferenceRemove = this.f18887t.remove(customInterstitialAdapter);
        if (weakReferenceRemove != null) {
            return weakReferenceRemove.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final int m15850b() {
        return this.f18881n;
    }

    /* JADX INFO: renamed from: c */
    public final int m15852c() {
        return this.f18882o;
    }

    /* JADX INFO: renamed from: d */
    public final int m15854d() {
        return this.f18888u;
    }

    /* JADX INFO: renamed from: e */
    public final int m15855e() {
        return this.f18889v;
    }

    /* JADX INFO: renamed from: f */
    public final int m15856f() {
        return this.f18890w;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15821a(Context context, String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Toast.makeText(context, str.replace("_SEC_", String.valueOf(i)), 1).show();
                return;
            }
            Toast.makeText(context, "Show the next ad after " + i + " seconds", 1).show();
        } catch (Throwable unused) {
        }
    }
}
