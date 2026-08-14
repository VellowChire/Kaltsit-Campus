package p007cj.mobile.p013jt.core.nativead;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.p1574uc.webview.export.media.MessageID;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2287a;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.track.event.C2292f;
import p007cj.mobile.p013jt.common.utils.AbstractC2338o;
import p007cj.mobile.p013jt.common.utils.C2308e;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2337n1;
import p007cj.mobile.p013jt.common.utils.C2340p;
import p007cj.mobile.p013jt.common.utils.C2356x;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.common.utils.RunnableC2346s;
import p007cj.mobile.p013jt.common.utils.RunnableC2352v;
import p007cj.mobile.p013jt.common.utils.ViewTreeObserverOnGlobalLayoutListenerC2331l1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.common.video.C2394m;
import p007cj.mobile.p013jt.common.video.C2396n;
import p007cj.mobile.p013jt.common.video.cache.C2370c;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.AppInformation;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;
import p007cj.mobile.p013jt.core.p014ui.widget.C2572a0;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2517i implements JuTuiNativeAdData {

    /* JADX INFO: renamed from: C */
    public static final HashMap f3819C = new HashMap();

    /* JADX INFO: renamed from: A */
    public boolean f3820A;

    /* JADX INFO: renamed from: B */
    public ViewTreeObserverOnGlobalLayoutListenerC2331l1 f3821B;

    /* JADX INFO: renamed from: a */
    public final String f3822a;

    /* JADX INFO: renamed from: b */
    public final String f3823b;

    /* JADX INFO: renamed from: c */
    public final int f3824c;

    /* JADX INFO: renamed from: d */
    public final String f3825d;

    /* JADX INFO: renamed from: e */
    public final String f3826e;

    /* JADX INFO: renamed from: f */
    public final String f3827f;

    /* JADX INFO: renamed from: g */
    public final String f3828g;

    /* JADX INFO: renamed from: h */
    public final String f3829h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f3830i;

    /* JADX INFO: renamed from: j */
    public final String f3831j;

    /* JADX INFO: renamed from: k */
    public final long f3832k;

    /* JADX INFO: renamed from: l */
    public final AppInformation f3833l;

    /* JADX INFO: renamed from: m */
    public ViewOnTouchListenerC2417f f3834m;

    /* JADX INFO: renamed from: n */
    public C2516h f3835n;

    /* JADX INFO: renamed from: o */
    public final C2390k f3836o;

    /* JADX INFO: renamed from: p */
    public final C2468g0 f3837p;

    /* JADX INFO: renamed from: q */
    public NativeAdEventListener f3838q;

    /* JADX INFO: renamed from: r */
    public final C2288b f3839r;

    /* JADX INFO: renamed from: s */
    public volatile boolean f3840s = false;

    /* JADX INFO: renamed from: t */
    public volatile boolean f3841t = false;

    /* JADX INFO: renamed from: u */
    public volatile boolean f3842u = false;

    /* JADX INFO: renamed from: v */
    public volatile boolean f3843v = false;

    /* JADX INFO: renamed from: w */
    public final String f3844w;

    /* JADX INFO: renamed from: x */
    public final boolean f3845x;

    /* JADX INFO: renamed from: y */
    public C2640h f3846y;

    /* JADX INFO: renamed from: z */
    public C2572a0 f3847z;

    public C2517i(C2468g0 c2468g0) {
        this.f3837p = c2468g0;
        this.f3822a = c2468g0.m1688b().m1681i();
        this.f3823b = c2468g0.m1688b().m1677e();
        int iM1680h = c2468g0.m1688b().m1680h();
        this.f3824c = iM1680h;
        this.f3825d = c2468g0.m1688b().m1674b();
        String strM1675c = c2468g0.m1688b().m1675c();
        this.f3826e = strM1675c;
        this.f3832k = c2468g0.m1688b().m1683k();
        this.f3828g = c2468g0.m1688b().m1679g();
        this.f3829h = c2468g0.m1688b().m1673a();
        this.f3831j = c2468g0.m1688b().m1678f();
        this.f3844w = c2468g0.m1688b().m1676d();
        this.f3833l = c2468g0.m1687a();
        String strM1682j = c2468g0.m1688b().m1682j();
        this.f3827f = strM1682j;
        ArrayList arrayList = new ArrayList();
        this.f3830i = arrayList;
        if (iM1680h == 1 && !TextUtils.isEmpty(strM1675c)) {
            arrayList.add(0, strM1675c);
        } else if (!TextUtils.isEmpty(strM1682j)) {
            arrayList.add(0, strM1682j);
        }
        Context appContext = JuTuiAdSdk.getAppContext();
        c2468g0.m1688b().getClass();
        this.f3836o = m1720a(appContext, c2468g0.m1694h());
        this.f3839r = new C2288b(3, c2468g0.m1691e());
        System.currentTimeMillis();
        c2468g0.m1688b().getClass();
        this.f3845x = c2468g0.m1694h().m1700b() == 1;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final void bindAdToView(Context context, ViewGroup viewGroup, List list, View view) {
        try {
            if (viewGroup == null) {
                m1724a(AdErrorCode.RENDER_LESS_CONTAINER);
            } else {
                m1723a(viewGroup, list, view);
                m1722a(viewGroup);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final void destroy() {
        C2168a.m1335a("destroy");
        this.f3838q = null;
        this.f3834m = null;
        ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1 = this.f3821B;
        if (viewTreeObserverOnGlobalLayoutListenerC2331l1 != null) {
            viewTreeObserverOnGlobalLayoutListenerC2331l1.m1532b();
            this.f3821B = null;
        }
        C2640h c2640h = this.f3846y;
        if (c2640h != null) {
            c2640h.m1810a();
            this.f3846y = null;
        }
        C2572a0 c2572a0 = this.f3847z;
        if (c2572a0 != null) {
            c2572a0.setVisibility(8);
            c2572a0.m1768a();
            this.f3847z = null;
        }
        f3819C.clear();
        this.f3842u = true;
        C2516h c2516h = this.f3835n;
        if (c2516h != null) {
            C2358y.f3345a.removeCallbacks(c2516h);
            this.f3835n = null;
        }
        C2390k c2390k = this.f3836o;
        if (c2390k != null) {
            c2390k.m1597f();
        }
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final int getAdMaterialType() {
        return this.f3824c;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final View getAdMediaView() {
        return this.f3836o;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final AppInformation getAppInformation() {
        return this.f3833l;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getAppName() {
        return this.f3829h;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getCreativeId() {
        return this.f3844w;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getDescription() {
        return this.f3823b;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getDownloadUrl() {
        return this.f3831j;
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final long getEcpm() {
        return this.f3832k;
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final Map getExtra() {
        C2455a c2455a;
        HashMap map;
        C2468g0 c2468g0 = this.f3837p;
        return (c2468g0 == null || (c2455a = c2468g0.f3685b) == null || (map = c2455a.f3656q) == null) ? Collections.emptyMap() : map;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getImgUrl() {
        return this.f3826e;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final List getImgUrls() {
        return this.f3830i;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getLogoUrl() {
        return this.f3828g;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final View getShakeView(Context context) {
        if (this.f3845x && this.f3847z == null) {
            this.f3847z = new C2572a0(context);
        }
        return this.f3847z;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getSource() {
        return this.f3825d;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final String getTitle() {
        return this.f3822a;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final boolean isValid() {
        return true;
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final void notifyLoss(float f, IJuTuiBiddingAdData.LOSS_REASON loss_reason, String str) {
        C2468g0 c2468g0 = this.f3837p;
        C2283b.m1456a(c2468g0.f3687d.f3774b, new C2287a((int) f, 1, "bid_fail", c2468g0.f3684a));
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final void notifyWin(float f) {
        C2468g0 c2468g0 = this.f3837p;
        C2283b.m1456a(c2468g0.f3687d.f3773a, new C2287a((int) this.f3832k, 1, "bid_win", c2468g0.f3684a));
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final void onPause() {
        C2168a.m1335a(MessageID.onPause);
        C2640h c2640h = this.f3846y;
        if (c2640h != null) {
            c2640h.m1810a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        C2640h c2640h;
        C2168a.m1335a("onResume");
        if (!this.f3820A || (c2640h = this.f3846y) == null) {
            return;
        }
        c2640h.m1810a();
        if (!this.f3846y.f4208c) {
            this.f3846y = this.f3845x ? new C2640h() : null;
        }
        C2640h c2640h2 = this.f3846y;
        if (c2640h2 != null) {
            c2640h2.m1810a();
            if (!this.f3846y.f4208c) {
                this.f3846y = this.f3845x ? new C2640h() : null;
            }
        }
        C2640h c2640h3 = this.f3846y;
        if (c2640h3 == null || c2640h3.f4209d || this.f3846y.f4208c) {
            return;
        }
        this.f3846y.m1811a(this.f3837p, new C2510c(this));
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final void setNativeAdEventListener(NativeAdEventListener nativeAdEventListener) {
        this.f3838q = nativeAdEventListener;
    }

    @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData
    public final void setVideoListener(NativeVideoListener nativeVideoListener) {
        C2390k c2390k = this.f3836o;
        if (c2390k != null) {
            c2390k.setNativeVideoListener(nativeVideoListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C2390k m1720a(Context context, C2500s c2500s) {
        if (this.f3824c != 2) {
            return null;
        }
        C2390k c2390kM1601a = C2396n.m1601a(context, this.f3837p.f3684a);
        c2390kM1601a.setBackgroundColor(-16777216);
        c2390kM1601a.m1592a(this.f3827f, ImageView.ScaleType.FIT_XY);
        c2390kM1601a.setScaleType(1);
        C2394m config = c2390kM1601a.getConfig();
        config.f3438d = c2500s.f3770s;
        config.f3436b = c2500s.f3771t;
        c2390kM1601a.m1591a(config);
        return c2390kM1601a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1724a(AdErrorCode adErrorCode) {
        NativeAdEventListener nativeAdEventListener = this.f3838q;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onShowError(new AdError.Builder().fromAdErrorCode(adErrorCode).build());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1722a(ViewGroup viewGroup) {
        try {
            f3819C.put(Integer.valueOf(viewGroup.hashCode()), this.f3837p.f3684a);
            if (this.f3821B != null) {
                C2168a.m1338b("had set visible listener");
                return;
            }
            C2390k c2390k = this.f3836o;
            if (c2390k != null) {
                c2390k.setDataSource(this.f3837p.f3685b.f3650k);
            }
            ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1M1540a = C2337n1.m1540a(viewGroup, new C2512d(this, viewGroup), false, 0L);
            this.f3821B = viewTreeObserverOnGlobalLayoutListenerC2331l1M1540a;
            viewTreeObserverOnGlobalLayoutListenerC2331l1M1540a.f3301g = this.f3837p.f3684a;
        } catch (Exception unused) {
            C2168a.m1338b("Error setting up visibility observer");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d4  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1719a(C2517i c2517i, ViewGroup viewGroup) {
        boolean z;
        C2500s c2500s;
        if (c2517i.f3840s) {
            return;
        }
        C2168a.m1335a("handleExposed");
        C2513e c2513e = new C2513e(c2517i);
        C2455a c2455a = c2517i.f3837p.f3685b;
        String str = c2455a.f3650k;
        String str2 = c2455a.f3651l;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            String str3 = c2517i.f3837p.f3685b.f3647h;
            boolean zM1516a = C2324j0.m1511a().m1516a(str3);
            C2168a.m1335a("hadMainImg " + zM1516a);
            if (zM1516a) {
                c2513e.mo1501a(true);
            } else {
                C2508a c2508a = new C2508a(c2517i, c2513e);
                int i = C2356x.f3344a;
                int i2 = C2340p.f3319b;
                AbstractC2338o.f3314a.f3322a.execute(new RunnableC2352v(str3, c2508a));
            }
        } else {
            C2370c c2370cM1570a = C2370c.m1570a();
            c2370cM1570a.getClass();
            if (C2310e1.m1476a(str)) {
                C2168a.m1341c("VideoCacheManager", "Invalid parameters for hadInDisk");
            } else {
                if (c2370cM1570a.f3370a.m1577a(str) != null) {
                    C2168a.m1336a("VideoCacheManager", "Video found in disk cache: " + str);
                    z = true;
                }
                boolean zM1516a2 = C2324j0.m1511a().m1516a(str2);
                C2168a.m1335a("disk had video " + z + "; had img " + zM1516a2);
                if (z && !zM1516a2) {
                    String[] strArr = {str, str2};
                    C2509b c2509b = new C2509b(c2517i, c2513e);
                    int i3 = C2356x.f3344a;
                    int i4 = C2340p.f3319b;
                    AbstractC2338o.f3314a.f3322a.execute(new RunnableC2346s(2, strArr, c2509b));
                } else {
                    c2513e.mo1501a(true);
                }
            }
            z = false;
            boolean zM1516a22 = C2324j0.m1511a().m1516a(str2);
            C2168a.m1335a("disk had video " + z + "; had img " + zM1516a22);
            if (z) {
                c2513e.mo1501a(true);
            }
        }
        if (viewGroup != null) {
            try {
                C2468g0 c2468g0 = c2517i.f3837p;
                C2292f c2292f = new C2292f(c2468g0.f3684a, c2468g0.f3685b.f3643d);
                c2292f.f3189d = viewGroup.getWidth();
                c2292f.f3190e = viewGroup.getHeight();
                viewGroup.getLocationOnScreen(new int[2]);
                C2283b.m1456a(c2517i.f3837p.f3687d.f3775c, c2292f);
            } catch (Exception unused) {
            }
        }
        c2517i.f3840s = true;
        C2468g0 c2468g02 = c2517i.f3837p;
        if (c2468g02 == null || (c2500s = c2468g02.f3686c) == null) {
            return;
        }
        int iMax = Math.max(0, c2500s.f3767p);
        if ((c2517i.f3837p.f3686c.f3766o & 1) != 0) {
            C2516h c2516h = new C2516h(c2517i, new SoftReference(viewGroup));
            c2517i.f3835n = c2516h;
            long j = iMax;
            if (j > 0) {
                C2358y.f3345a.postDelayed(c2516h, j);
            } else {
                C2358y.f3345a.post(c2516h);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1723a(ViewGroup viewGroup, List list, View view) {
        if (list == null) {
            list = new ArrayList();
        }
        if (list.size() == 0) {
            list.add(viewGroup);
        }
        this.f3834m = new ViewOnTouchListenerC2417f(viewGroup, this.f3839r);
        for (View view2 : list) {
            view2.setOnTouchListener(this.f3834m);
            view2.setOnClickListener(new ViewOnClickListenerC2514f(this));
        }
        if (view != null) {
            boolean z = this.f3837p.f3686c.f3763l == 1;
            if (z) {
                view.setOnTouchListener(this.f3834m);
            }
            view.setOnClickListener(new ViewOnClickListenerC2515g(this, z));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1721a() {
        C2288b c2288b;
        C2500s c2500s;
        C2468g0 c2468g0 = this.f3837p;
        int i = (c2468g0 == null || (c2500s = c2468g0.f3686c) == null || c2500s.f3765n == 1) ? 1 : 0;
        C2288b c2288b2 = this.f3839r;
        if (c2288b2 != null) {
            c2288b2.f3217p = i;
        }
        if (this.f3838q != null && !this.f3841t) {
            if (i != 0) {
                C2168a.m1335a("onAdClicked");
                this.f3838q.onAdClicked();
            }
            this.f3841t = true;
            C2640h c2640h = this.f3846y;
            if (c2640h != null) {
                c2640h.f4208c = true;
            }
            C2468g0 c2468g02 = this.f3837p;
            if (c2468g02 != null && (c2288b = this.f3839r) != null) {
                C2283b.m1456a(c2468g02.f3687d.f3778f, c2288b);
            }
        }
        C2308e.m1472a(JuTuiAdSdk.getAppContext(), this.f3837p, this.f3839r, null);
    }
}
