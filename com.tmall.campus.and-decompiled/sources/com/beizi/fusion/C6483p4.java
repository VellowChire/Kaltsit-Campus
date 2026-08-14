package com.beizi.fusion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.C6636ui;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdDownloadAppInfo;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdEventListener;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BeiZiAdContainer;
import com.beizi.p235ad.lance.ApkBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.p4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6483p4 extends AbstractC6157e2 {

    /* JADX INFO: renamed from: B0 */
    private boolean f25620B0;

    /* JADX INFO: renamed from: C0 */
    private boolean f25621C0;

    /* JADX INFO: renamed from: D0 */
    private ViewGroup f25622D0;

    /* JADX INFO: renamed from: E0 */
    private FrameLayout f25623E0;

    /* JADX INFO: renamed from: F0 */
    private long f25624F0;

    /* JADX INFO: renamed from: G0 */
    private boolean f25625G0;

    /* JADX INFO: renamed from: H0 */
    private long f25626H0;

    /* JADX INFO: renamed from: I0 */
    private BeiZiUnifiedAdResponse f25627I0;

    /* JADX INFO: renamed from: J0 */
    private FrameLayout f25628J0;

    /* JADX INFO: renamed from: M0 */
    private BeiZiUnifiedAdEventListener f25631M0;

    /* JADX INFO: renamed from: Q0 */
    private C6284ih f25635Q0;

    /* JADX INFO: renamed from: R0 */
    private o f25636R0;

    /* JADX INFO: renamed from: U */
    private Context f25639U;

    /* JADX INFO: renamed from: V */
    private C6420mp f25641V;

    /* JADX INFO: renamed from: V0 */
    private String f25642V0;

    /* JADX INFO: renamed from: W */
    private InterfaceC6497pi f25643W;

    /* JADX INFO: renamed from: W0 */
    private String f25644W0;

    /* JADX INFO: renamed from: X */
    private AdSpacesBean.BuyerBean.ShakeViewBean f25645X;

    /* JADX INFO: renamed from: Y */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f25646Y;

    /* JADX INFO: renamed from: Z */
    private C6636ui f25647Z;

    /* JADX INFO: renamed from: c0 */
    private int f25650c0;

    /* JADX INFO: renamed from: d0 */
    private int f25651d0;

    /* JADX INFO: renamed from: f0 */
    private View f25653f0;

    /* JADX INFO: renamed from: h0 */
    private boolean f25655h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f25656i0;

    /* JADX INFO: renamed from: j0 */
    private Boolean f25657j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f25658k0;

    /* JADX INFO: renamed from: l0 */
    private long f25659l0;

    /* JADX INFO: renamed from: m0 */
    private long f25660m0;

    /* JADX INFO: renamed from: n0 */
    private long f25661n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f25662o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f25663p0;

    /* JADX INFO: renamed from: q0 */
    private long f25664q0;

    /* JADX INFO: renamed from: r0 */
    private int f25665r0;

    /* JADX INFO: renamed from: s0 */
    private int f25666s0;

    /* JADX INFO: renamed from: t0 */
    private FrameLayout f25667t0;

    /* JADX INFO: renamed from: u0 */
    private boolean f25668u0;

    /* JADX INFO: renamed from: w0 */
    private long f25670w0;

    /* JADX INFO: renamed from: x0 */
    private String f25671x0;

    /* JADX INFO: renamed from: y0 */
    private boolean f25672y0;

    /* JADX INFO: renamed from: z0 */
    private boolean f25673z0;

    /* JADX INFO: renamed from: a0 */
    private String f25648a0 = null;

    /* JADX INFO: renamed from: b0 */
    private boolean f25649b0 = false;

    /* JADX INFO: renamed from: e0 */
    private int f25652e0 = 0;

    /* JADX INFO: renamed from: g0 */
    private String f25654g0 = null;

    /* JADX INFO: renamed from: v0 */
    private String[] f25669v0 = new String[4];

    /* JADX INFO: renamed from: A0 */
    private String f25619A0 = "#00000000";

    /* JADX INFO: renamed from: K0 */
    private boolean f25629K0 = false;

    /* JADX INFO: renamed from: L0 */
    private boolean f25630L0 = false;

    /* JADX INFO: renamed from: N0 */
    private boolean f25632N0 = true;

    /* JADX INFO: renamed from: O0 */
    private ViewTreeObserver.OnScrollChangedListener f25633O0 = new a();

    /* JADX INFO: renamed from: P0 */
    private ViewTreeObserver.OnScrollChangedListener f25634P0 = new c();

    /* JADX INFO: renamed from: S0 */
    public String f25637S0 = "com.beizi.fusion.install.receiver";

    /* JADX INFO: renamed from: T0 */
    public String f25638T0 = "com.beizi.fusion.download.receiver";

    /* JADX INFO: renamed from: U0 */
    private int f25640U0 = 0;

    /* JADX INFO: renamed from: com.beizi.fusion.p4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ViewTreeObserver.OnScrollChangedListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6483p4.this.f25668u0 && !C6483p4.this.f25662o0 && !C6483p4.this.f25672y0 && System.currentTimeMillis() - C6483p4.this.f25670w0 >= C6483p4.this.f25664q0 && System.currentTimeMillis() - C6483p4.this.f25661n0 >= 50) {
                    C6483p4.this.f25661n0 = System.currentTimeMillis();
                    if (AbstractC6098bq.m20273a(C6483p4.this.f25628J0, 0.8d)) {
                        int[] iArr = new int[2];
                        if (C6483p4.this.f25628J0 != null) {
                            C6483p4.this.f25628J0.getLocationOnScreen(iArr);
                        }
                        if (iArr[1] > 0 && C6483p4.this.f25666s0 == 0) {
                            C6483p4.this.f25666s0 = iArr[1];
                        }
                        AbstractC6396mh.m23009b("BeiZis", "mOnScrollChangedListener mAdSlideScrollDistance:" + C6483p4.this.f25666s0 + ";mAdSlideClickDistance:" + C6483p4.this.f25665r0 + ";screenLocation[1]:" + iArr[1]);
                        if (Math.abs(C6483p4.this.f25666s0 - iArr[1]) < C6483p4.this.f25665r0) {
                            return;
                        }
                        C6483p4 c6483p4 = C6483p4.this;
                        c6483p4.m23632a(c6483p4.f25669v0, 0);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f25675a;

        public b(float[] fArr) {
            this.f25675a = fArr;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f25675a[0] = motionEvent.getX();
                    this.f25675a[1] = motionEvent.getY();
                    this.f25675a[2] = motionEvent.getRawX();
                    this.f25675a[3] = motionEvent.getRawY();
                    if (C6483p4.this.f25620B0) {
                        C6483p4 c6483p4 = C6483p4.this;
                        FrameLayout frameLayout = c6483p4.f25623E0;
                        FrameLayout frameLayout2 = C6483p4.this.f25628J0;
                        float[] fArr = this.f25675a;
                        C6483p4.this.m23632a(c6483p4.m23635a(frameLayout, frameLayout2, fArr[0], fArr[1], fArr[2], fArr[3]), 0);
                    }
                }
                if (motionEvent.getAction() == 1 && C6483p4.this.f25621C0) {
                    C6483p4 c6483p42 = C6483p4.this;
                    FrameLayout frameLayout3 = c6483p42.f25623E0;
                    FrameLayout frameLayout4 = C6483p4.this.f25628J0;
                    float[] fArr2 = this.f25675a;
                    C6483p4.this.m23632a(c6483p42.m23635a(frameLayout3, frameLayout4, fArr2[0], fArr2[1], fArr2[2], fArr2[3]), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6483p4.this.f25620B0) {
                if (!C6483p4.this.f25621C0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements ViewTreeObserver.OnScrollChangedListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6483p4.this.f25628J0 != null && System.currentTimeMillis() - C6483p4.this.f25624F0 >= 100) {
                    C6483p4.this.f25624F0 = System.currentTimeMillis();
                    int[] iArr = new int[2];
                    C6483p4.this.f25628J0.getLocationOnScreen(iArr);
                    if (iArr[1] < 0) {
                        C6483p4.this.f25628J0.getViewTreeObserver().removeOnScrollChangedListener(this);
                        if (C6483p4.this.f25623E0 == null || C6483p4.this.f25622D0 == null) {
                            return;
                        }
                        C6483p4.this.f25622D0.removeView(C6483p4.this.f25623E0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        String[] f25678a = new String[4];

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f25679b;

        public d(View view) {
            this.f25679b = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ViewParent parent;
            try {
                if (motionEvent.getAction() == 0) {
                    if (C6483p4.this.f25620B0 || C6483p4.this.f25621C0) {
                        View view2 = this.f25679b;
                        if (view2 != null && (parent = view2.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f25678a[0] = motionEvent.getX() + "";
                    this.f25678a[1] = motionEvent.getY() + "";
                    this.f25678a[2] = motionEvent.getRawX() + "";
                    this.f25678a[3] = motionEvent.getRawY() + "";
                    if (C6483p4.this.f25620B0) {
                        C6483p4.this.m23631a(this.f25678a);
                    }
                }
                if (motionEvent.getAction() == 1 && C6483p4.this.f25621C0) {
                    C6483p4.this.m23631a(this.f25678a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6483p4.this.f25620B0) {
                if (!C6483p4.this.f25621C0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6397mi {
        public e() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6483p4.this.m23608Z0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6098bq.m20272a(C6483p4.this.f25628J0) && !C6483p4.this.f25662o0) {
                    C6483p4.this.f23722G = 2;
                    if (C6483p4.this.f25643W != null) {
                        C6483p4.this.f25643W.mo20578a(C6483p4.this.f23722G);
                    }
                    C6483p4.this.m23638a1();
                    C6483p4.this.m20811C0();
                    if (C6483p4.this.f25643W != null) {
                        C6483p4.this.f25643W.mo20578a(C6483p4.this.f23722G);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements InterfaceC6441ni {
        public g() {
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        /* JADX INFO: renamed from: a */
        public void mo21436a(InterfaceC6497pi interfaceC6497pi) {
            ApkBean apkBeanMo20620p;
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdLoaded()");
            C6483p4.this.f23745j = EnumC6102c2.ADLOAD;
            C6483p4 c6483p4 = C6483p4.this;
            c6483p4.f25657j0 = Boolean.valueOf(c6483p4.f25641V.m22520s());
            C6483p4 c6483p42 = C6483p4.this;
            c6483p42.f25658k0 = c6483p42.f25641V.m22522u();
            if (C6483p4.this.f25641V != null) {
                C6483p4 c6483p43 = C6483p4.this;
                c6483p43.f23720E = c6483p43.f25641V.m22510i();
                if (C6483p4.this.f23720E != null) {
                    C6483p4 c6483p44 = C6483p4.this;
                    c6483p44.f23721F = c6483p44.f23720E.m21445c();
                    if (C6483p4.this.f23721F != 0) {
                        C6483p4 c6483p45 = C6483p4.this;
                        c6483p45.f23722G = c6483p45.f23720E.m21449f() + 1;
                    }
                }
                C6483p4 c6483p46 = C6483p4.this;
                c6483p46.f23723H = c6483p46.f25641V.m22514m();
            }
            if (C6483p4.this.f25658k0) {
                C6483p4 c6483p47 = C6483p4.this;
                c6483p47.f25659l0 = c6483p47.f25641V.m22507f();
                C6483p4.this.f23737b.setIsCacheAd("1");
                if (C6483p4.this.f25659l0 > 0) {
                    C6483p4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6483p4.this.f25659l0));
                }
                C6483p4.this.m20822I0();
            }
            if (C6483p4.this.f25641V.m22518q() != null) {
                try {
                    C6483p4 c6483p48 = C6483p4.this;
                    c6483p48.m20841a(Double.parseDouble(c6483p48.f25641V.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6483p4.this.m20871g0();
            if (interfaceC6497pi == null) {
                C6483p4.this.m20842a(-991);
                return;
            }
            interfaceC6497pi.mo20596b(1);
            C6483p4.this.f25643W = interfaceC6497pi;
            C6483p4 c6483p49 = C6483p4.this;
            c6483p49.f25644W0 = c6483p49.f25643W.mo20613i();
            if ("1".equals(C6483p4.this.f25644W0)) {
                if (C6483p4.this.f25643W != null && (apkBeanMo20620p = C6483p4.this.f25643W.mo20620p()) != null) {
                    C6483p4.this.f25642V0 = apkBeanMo20620p.getPkgName();
                }
            } else if ("2".equals(C6483p4.this.f25644W0) && C6483p4.this.f25643W != null) {
                C6483p4 c6483p410 = C6483p4.this;
                c6483p410.f25642V0 = c6483p410.f25643W.mo20607e();
            }
            C6483p4.this.m23671g1();
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdFailed: " + i);
            C6483p4.this.m20854a(String.valueOf(i), i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements BeiZiUnifiedAdResponse {
        public h() {
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public void bindAdToView(Context context, BeiZiAdContainer beiZiAdContainer, List list) {
            C6483p4.this.m23619a(context, beiZiAdContainer, list);
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getAdLogoUrl() {
            return C6483p4.this.m23604X0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getAppName() {
            return C6483p4.this.m23596T0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public int getAppStatus() {
            return C6483p4.this.f25640U0;
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getDesc() {
            return C6483p4.this.m23598U0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public BeiZiUnifiedAdDownloadAppInfo getDownloadAppInfo() {
            return C6483p4.this.m23600V0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public int getECPM() {
            String strMo20401s = C6483p4.this.mo20401s();
            if (strMo20401s == null) {
                return -1;
            }
            try {
                return Integer.parseInt(strMo20401s);
            } catch (Exception unused) {
                return -1;
            }
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public Map getExtraInfo() {
            return null;
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getIconUrl() {
            return C6483p4.this.m23602W0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getRewardTaskAction() {
            return C6483p4.this.f25644W0;
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public String getTitle() {
            return C6483p4.this.m23606Y0();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public boolean isValid() {
            return C6483p4.this.m23654c1();
        }

        @Override // com.beizi.fusion.bzunified.BeiZiUnifiedAdResponse
        public void setNativeADEventListener(BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener) {
            C6483p4.this.m23620a(beiZiUnifiedAdEventListener);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f25685a;

        /* JADX INFO: renamed from: com.beizi.fusion.p4$i$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6483p4.this.m23608Z0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
                Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdWillLeaveApplication");
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.p4$i$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements InterfaceC6397mi {
            public b() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6483p4.this.m23608Z0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
                Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdWillLeaveApplication");
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.p4$i$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class c implements InterfaceC6552ri {
            public c() {
            }

            @Override // com.beizi.fusion.InterfaceC6552ri
            public void onAdShown() {
                C6483p4.this.m23647b1();
            }
        }

        public i(List list) {
            this.f25685a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C6483p4.this.f25628J0 != null) {
                    C6483p4.this.m23584N0();
                    C6483p4.this.m23680k1();
                    C6483p4 c6483p4 = C6483p4.this;
                    c6483p4.f25650c0 = c6483p4.f25628J0.getWidth();
                    C6483p4 c6483p42 = C6483p4.this;
                    c6483p42.f25651d0 = c6483p42.f25628J0.getHeight();
                    C6483p4 c6483p43 = C6483p4.this;
                    c6483p43.m23618a(c6483p43.f25650c0, C6483p4.this.f25651d0, C6483p4.this.f25651d0);
                }
                if (C6483p4.this.f25643W != null) {
                    C6483p4.this.f25643W.mo20578a(C6483p4.this.f23722G);
                }
                if (C6483p4.this.f25620B0 || C6483p4.this.f25621C0) {
                    C6483p4.this.m23630a(this.f25685a);
                } else {
                    List list = this.f25685a;
                    if (list == null || list.size() <= 0) {
                        AbstractC6580si.m24495a(C6483p4.this.f25643W, C6483p4.this.f25628J0, new b());
                    } else {
                        AbstractC6580si.m24497a(C6483p4.this.f25643W, C6483p4.this.f25628J0, this.f25685a, new a());
                    }
                }
                if (!C6483p4.this.f25632N0 && ("1".equals(C6483p4.this.f25644W0) || "2".equals(C6483p4.this.f25644W0))) {
                    if (AbstractC6670vo.m25101a(C6483p4.this.f25639U, C6483p4.this.f25642V0)) {
                        C6483p4.this.f25640U0 = 1;
                    }
                    if (C6483p4.this.f25631M0 != null) {
                        C6483p4.this.f25631M0.onADStatusChanged();
                    }
                }
                C6483p4.this.f25632N0 = false;
                if (C6483p4.this.f25629K0 || C6483p4.this.f25641V == null) {
                    return;
                }
                C6483p4.this.f25641V.m23143a(C6483p4.this.f25628J0, new c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6483p4.this.m23638a1();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k implements C6636ui.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25691a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f25692b;

        /* JADX INFO: renamed from: com.beizi.fusion.p4$k$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6483p4.this.m23608Z0();
                C6483p4.this.m20811C0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
            }
        }

        public k(int i, int i2) {
            this.f25691a = i;
            this.f25692b = i2;
        }

        @Override // com.beizi.fusion.C6636ui.b
        /* JADX INFO: renamed from: a */
        public void mo21437a() {
            try {
                if (AbstractC6098bq.m20272a(C6483p4.this.f25628J0) && !C6483p4.this.f25672y0) {
                    C6483p4.this.f25662o0 = true;
                    C6483p4.this.f25672y0 = true;
                    int[] iArr = new int[2];
                    C6483p4.this.f25628J0.getLocationOnScreen(iArr);
                    int[] iArrM24190b = AbstractC6555rl.m24190b(this.f25691a / 2, this.f25692b / 2);
                    if (C6483p4.this.f25643W != null && C6483p4.this.f25628J0 != null) {
                        C6483p4.this.m23592R0();
                        C6483p4.this.f25643W.mo20579a(C6483p4.this.f25628J0, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 2, new a());
                    }
                    if (!C6483p4.this.f25649b0 || C6483p4.this.f25646Y == null) {
                        return;
                    }
                    C6483p4.this.f25649b0 = false;
                    C6483p4.this.f25647Z.m24764b(C6483p4.this.f25646Y);
                    AbstractC6236go.m21587b(C6483p4.this.f25639U, C6483p4.this.f25648a0, Long.valueOf(System.currentTimeMillis()));
                    C6613tn.m24669a().m24671a(C6483p4.this.f25648a0, System.currentTimeMillis());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f25695a;

        public l(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f25695a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6483p4.this.f25647Z.m24756a(this.f25695a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m implements InterfaceC6397mi {
        public m() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6483p4.this.m23608Z0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n implements View.OnTouchListener {
        public n() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C6483p4.this.f25668u0 = true;
                C6483p4.this.f25669v0[0] = motionEvent.getX() + "";
                C6483p4.this.f25669v0[1] = motionEvent.getY() + "";
                C6483p4.this.f25669v0[2] = motionEvent.getRawX() + "";
                C6483p4.this.f25669v0[3] = motionEvent.getRawY() + "";
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.p4$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o extends BroadcastReceiver {
        private o() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if (C6483p4.this.f25643W != null && !TextUtils.isEmpty(C6483p4.this.f25642V0)) {
                    String stringExtra = intent.getStringExtra("pkName");
                    if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals(C6483p4.this.f25642V0)) {
                        if (C6483p4.this.f25638T0.equals(intent.getAction())) {
                            C6483p4.this.f25640U0 = 4;
                            if (C6483p4.this.f25631M0 != null) {
                                C6483p4.this.f25631M0.onADStatusChanged();
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        public /* synthetic */ o(C6483p4 c6483p4, g gVar) {
            this();
        }
    }

    public C6483p4(Context context, long j2, long j3, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f25639U = context;
        this.f25626H0 = j3;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f25660m0 = j2;
        this.f25655h0 = true;
        this.f25656i0 = true;
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public void m23584N0() {
        try {
            if (this.f25643W == null || this.f25655h0) {
                return;
            }
            LinearLayout linearLayout = new LinearLayout(this.f25639U);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this.f25639U, this.f25643W.mo20618n());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this.f25639U, this.f25643W.mo20576a());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            this.f25628J0.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            int iM25097a = AbstractC6670vo.m25097a(this.f25639U, 6.0f);
            layoutParams2.setMargins(0, 0, iM25097a, iM25097a);
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m23586O0() {
        try {
            if (this.f25663p0 && this.f25628J0 != null && this.f25639U != null) {
                this.f25667t0 = new FrameLayout(this.f25639U);
                int width = this.f25628J0.getWidth();
                int height = this.f25628J0.getHeight();
                if (width <= 0) {
                    width = -1;
                }
                if (height <= 0) {
                    height = -1;
                }
                this.f25667t0.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                this.f25667t0.setBackgroundColor(Color.parseColor(this.f25619A0));
                this.f25628J0.addView(this.f25667t0);
                this.f25667t0.setOnTouchListener(new n());
                this.f25667t0.getViewTreeObserver().addOnScrollChangedListener(this.f25633O0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m23588P0() {
        Handler handler;
        try {
            int iM20877k = m20877k();
            if (iM20877k > 0 && (handler = this.f23727L) != null) {
                handler.postDelayed(new f(), iM20877k);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m23590Q0() {
        AdSpacesBean.BuyerBean buyerBean;
        AdSpacesBean.NativeOptimizeBean nativeOptimize;
        AdSpacesBean.NativeOptimizeClickAreaBean clickArea;
        try {
            if (this.f25628J0 != null && this.f25639U != null && (buyerBean = this.f23740e) != null) {
                if ((this.f25620B0 || this.f25621C0) && (nativeOptimize = buyerBean.getNativeOptimize()) != null && (clickArea = nativeOptimize.getClickArea()) != null && AbstractC6555rl.m24188a(clickArea.getRandomNum())) {
                    int reference = clickArea.getReference();
                    String width = clickArea.getWidth();
                    String height = clickArea.getHeight();
                    String horizontalSpace = clickArea.getHorizontalSpace();
                    String verticalSpace = clickArea.getVerticalSpace();
                    View rootView = this.f25628J0.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
                    this.f25622D0 = viewGroup;
                    if (viewGroup == null) {
                        return;
                    }
                    int iM25116j = AbstractC6670vo.m25116j(this.f25639U);
                    int iM25113g = AbstractC6670vo.m25113g(this.f25639U);
                    int width2 = this.f25628J0.getWidth();
                    int height2 = this.f25628J0.getHeight();
                    int[] iArr = new int[2];
                    this.f25628J0.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    int i3 = iArr[1];
                    int i4 = -1;
                    if (reference == 0) {
                        iM25116j = width2;
                        iM25113g = height2;
                    } else if (reference != 1) {
                        iM25116j = -1;
                        iM25113g = -1;
                    }
                    try {
                        if (!TextUtils.isEmpty(width)) {
                            iM25116j = width.endsWith("%") ? (Integer.parseInt(width.substring(0, width.indexOf("%"))) * iM25116j) / 100 : Integer.parseInt(width);
                        }
                        if (!TextUtils.isEmpty(height)) {
                            iM25113g = height.endsWith("%") ? (Integer.parseInt(height.substring(0, height.indexOf("%"))) * iM25113g) / 100 : Integer.parseInt(height);
                        }
                    } catch (NumberFormatException e2) {
                        e2.printStackTrace();
                    }
                    if (iM25116j < 0) {
                        iM25116j = -1;
                    }
                    if (iM25113g >= 0) {
                        i4 = iM25113g;
                    }
                    this.f25623E0 = new FrameLayout(this.f25639U);
                    this.f25623E0.setLayoutParams(new FrameLayout.LayoutParams(iM25116j, i4));
                    int iM23609a = m23609a(horizontalSpace, iM25116j, width2, i2);
                    int iM23640b = m23640b(verticalSpace, i4, height2, i3);
                    int iM25097a = AbstractC6670vo.m25097a(this.f25639U, 25.0f);
                    if (iM23640b > iM25097a) {
                        iM23640b -= iM25097a;
                    }
                    this.f25623E0.setX(iM23609a);
                    this.f25623E0.setY(iM23640b);
                    this.f25623E0.setBackgroundColor(Color.parseColor(this.f25619A0));
                    this.f25622D0.addView(this.f25623E0);
                    this.f25623E0.setOnTouchListener(new b(new float[4]));
                    this.f25628J0.getViewTreeObserver().addOnScrollChangedListener(this.f25634P0);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public void m23592R0() {
        C6636ui c6636ui;
        try {
            if (this.f23720E != null && (c6636ui = this.f25647Z) != null) {
                if (this.f25646Y == null) {
                    c6636ui.m24751a(1.9d, 1.5d);
                }
                if (this.f23722G != 1) {
                    return;
                }
                double dM21442b = this.f23720E.m21442b();
                double dM21438a = this.f23720E.m21438a();
                double dM24765c = this.f25647Z.m24765c();
                double dM24768d = this.f25647Z.m24768d();
                if (dM21438a > 0.0d && dM24765c > 0.0d && dM24765c < dM21438a) {
                    this.f23722G = 2;
                } else if (dM21442b > 0.0d && dM24768d > 0.0d && dM24768d < dM21442b) {
                    this.f23722G = 2;
                }
                InterfaceC6497pi interfaceC6497pi = this.f25643W;
                if (interfaceC6497pi != null) {
                    interfaceC6497pi.mo20578a(this.f23722G);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m23594S0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public String m23596T0() {
        InterfaceC6497pi interfaceC6497pi = this.f25643W;
        if (interfaceC6497pi == null) {
            return null;
        }
        return interfaceC6497pi.getAppName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public String m23598U0() {
        ArrayList arrayListMo20616l;
        String strMo20604d = null;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25643W;
            if (interfaceC6497pi != null && !TextUtils.isEmpty(interfaceC6497pi.mo20604d())) {
                strMo20604d = this.f25643W.mo20604d();
                if (TextUtils.isEmpty(strMo20604d) && (arrayListMo20616l = this.f25643W.mo20616l()) != null && arrayListMo20616l.size() >= 2) {
                    return (String) arrayListMo20616l.get(1);
                }
            }
            return strMo20604d;
        } catch (Exception e2) {
            e2.printStackTrace();
            return strMo20604d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public BeiZiUnifiedAdDownloadAppInfo m23600V0() {
        try {
            ApkBean apkBeanMo20620p = this.f25643W.mo20620p();
            if (apkBeanMo20620p == null || TextUtils.isEmpty(apkBeanMo20620p.getApkName()) || TextUtils.isEmpty(apkBeanMo20620p.getAppDeveloper()) || TextUtils.isEmpty(apkBeanMo20620p.getAppVersion()) || TextUtils.isEmpty(apkBeanMo20620p.getAppPrivacyUrl()) || TextUtils.isEmpty(apkBeanMo20620p.getAppintro())) {
                return null;
            }
            String appPermissionsUrl = apkBeanMo20620p.getAppPermissionsUrl();
            String appPermissionsDesc = apkBeanMo20620p.getAppPermissionsDesc();
            if (TextUtils.isEmpty(appPermissionsUrl) && TextUtils.isEmpty(appPermissionsDesc)) {
                return null;
            }
            BeiZiUnifiedAdDownloadAppInfo beiZiUnifiedAdDownloadAppInfo = new BeiZiUnifiedAdDownloadAppInfo();
            beiZiUnifiedAdDownloadAppInfo.setAppName(apkBeanMo20620p.getApkName());
            beiZiUnifiedAdDownloadAppInfo.setAppVersion(apkBeanMo20620p.getAppVersion());
            beiZiUnifiedAdDownloadAppInfo.setAppDeveloper(apkBeanMo20620p.getAppDeveloper());
            String appPermissionsUrl2 = apkBeanMo20620p.getAppPermissionsUrl();
            if (TextUtils.isEmpty(appPermissionsUrl2)) {
                String appPermissionsDesc2 = apkBeanMo20620p.getAppPermissionsDesc();
                if (!TextUtils.isEmpty(appPermissionsDesc2)) {
                    beiZiUnifiedAdDownloadAppInfo.setAppPermission(appPermissionsDesc2);
                }
            } else {
                beiZiUnifiedAdDownloadAppInfo.setAppPermission(appPermissionsUrl2);
            }
            if (!TextUtils.isEmpty(apkBeanMo20620p.getAppPrivacyUrl())) {
                beiZiUnifiedAdDownloadAppInfo.setAppPrivacy(apkBeanMo20620p.getAppPrivacyUrl());
            }
            beiZiUnifiedAdDownloadAppInfo.setAppIntro(apkBeanMo20620p.getAppintro());
            return beiZiUnifiedAdDownloadAppInfo;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public String m23602W0() {
        InterfaceC6497pi interfaceC6497pi = this.f25643W;
        if (interfaceC6497pi == null || TextUtils.isEmpty(interfaceC6497pi.getIconUrl())) {
            return null;
        }
        return this.f25643W.getIconUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public String m23604X0() {
        if (this.f25641V == null) {
            return null;
        }
        try {
            C6557rn.e eVarMo20618n = this.f25643W.mo20618n();
            if (eVarMo20618n == null) {
                return null;
            }
            return eVarMo20618n.m24324a();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public String m23606Y0() {
        ArrayList arrayListMo20616l;
        String strMo20595b = null;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25643W;
            if (interfaceC6497pi != null) {
                strMo20595b = interfaceC6497pi.mo20595b();
                if (TextUtils.isEmpty(strMo20595b) && (arrayListMo20616l = this.f25643W.mo20616l()) != null && arrayListMo20616l.size() >= 1) {
                    return (String) arrayListMo20616l.get(0);
                }
            }
            return strMo20595b;
        } catch (Exception e2) {
            e2.printStackTrace();
            return strMo20595b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public void m23608Z0() {
        C6636ui c6636ui;
        AdSpacesBean.BuyerBean buyerBean;
        try {
            if ("1".equals(this.f25644W0) || "2".equals(this.f25644W0)) {
                if (AbstractC6670vo.m25101a(this.f25639U, this.f25642V0)) {
                    this.f25640U0 = 1;
                } else if ("2".equals(this.f25644W0)) {
                    this.f25640U0 = 8;
                }
                BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener = this.f25631M0;
                if (beiZiUnifiedAdEventListener != null) {
                    beiZiUnifiedAdEventListener.onADStatusChanged();
                }
            }
            m23676i1();
            this.f25662o0 = true;
            this.f25672y0 = false;
            this.f25673z0 = false;
            m23678j1();
            if (this.f23724I && (buyerBean = this.f23740e) != null) {
                this.f23737b.setCallBackStrategyUuid(buyerBean.getCallBackStrategyUuid());
                m20822I0();
            }
            m20856a0();
            m20845a(this.f25639U, this.f25628J0, this.f23723H);
            if ((!this.f23724I || this.f23725J || this.f23721F != 0) && this.f23722G != 2) {
                AbstractC6426n3 abstractC6426n3 = this.f23739d;
                if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                    this.f23739d.m23250b(mo20402x());
                }
                m20839Z();
                m20824J0();
                BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener2 = this.f25631M0;
                if (beiZiUnifiedAdEventListener2 != null) {
                    beiZiUnifiedAdEventListener2.onADClicked();
                }
                if (this.f25652e0 != 0 && (c6636ui = this.f25647Z) != null && this.f25653f0 != null) {
                    c6636ui.m24773h();
                    this.f25653f0.setVisibility(8);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public void m23638a1() {
        FrameLayout frameLayout;
        try {
            if (!this.f25672y0 && !this.f25662o0 && this.f25643W != null && (frameLayout = this.f25628J0) != null) {
                int[] iArr = new int[2];
                int width = frameLayout.getWidth();
                int height = this.f25628J0.getHeight();
                this.f25628J0.getLocationOnScreen(iArr);
                int[] iArrM24190b = AbstractC6555rl.m24190b(width / 2, height / 2);
                m23632a(new String[]{String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1])}, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public void m23647b1() {
        if (this.f25629K0) {
            return;
        }
        Log.d("BeiZis", "showNativeUnifiedAd Callback --> onAdShow()");
        this.f25670w0 = System.currentTimeMillis();
        this.f23745j = EnumC6102c2.ADSHOW;
        if (this.f25658k0) {
            this.f23737b.setIsCacheAd("1");
            if (this.f25659l0 > 0) {
                this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - this.f25659l0));
            }
            m20822I0();
        }
        if (!this.f25629K0) {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                this.f23739d.m23256d(mo20402x());
            }
            this.f25629K0 = true;
            m20876j0();
            m20868e0();
            m20829M0();
        }
        BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener = this.f25631M0;
        if (beiZiUnifiedAdEventListener != null) {
            beiZiUnifiedAdEventListener.onADExposed();
        }
        m23586O0();
        m23590Q0();
        m23674h1();
        m23588P0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public boolean m23654c1() {
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return false;
        }
        return c6420mp.m22523v();
    }

    /* JADX INFO: renamed from: d1 */
    private boolean m23659d1() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f25645X;
        if (shakeViewBean == null) {
            return false;
        }
        return AbstractC6555rl.m24188a(shakeViewBean.getRenderRate());
    }

    /* JADX INFO: renamed from: e1 */
    private boolean m23664e1() {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f25639U).longValue() < this.f25646Y.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: f1 */
    private void m23668f1() {
        if (this.f23739d == null) {
            return;
        }
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            m23682l1();
            this.f23739d.m23245a(mo20402x(), this.f25627I0);
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public void m23671g1() {
        if (m20837W()) {
            m23668f1();
        } else {
            m20808A();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m23674h1() {
        int iM26345a;
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return;
        }
        try {
            C6823zk c6823zkM22517p = c6420mp.m22517p();
            if (c6823zkM22517p != null && (iM26345a = c6823zkM22517p.m26345a()) > 0) {
                new Handler().postDelayed(new j(), iM26345a);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: i1 */
    private void m23676i1() {
        try {
            if (("1".equals(this.f25644W0) || "2".equals(this.f25644W0)) && "1".equals(this.f25644W0) && this.f25635Q0 == null) {
                this.f25635Q0 = C6284ih.m22101a(this.f25639U.getApplicationContext());
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(this.f25637S0);
                intentFilter.addAction(this.f25638T0);
                o oVar = new o(this, null);
                this.f25636R0 = oVar;
                this.f25635Q0.m22105a(oVar, intentFilter);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j1 */
    private void m23678j1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        try {
            FrameLayout frameLayout3 = this.f25667t0;
            if (frameLayout3 != null && this.f25633O0 != null) {
                frameLayout3.getViewTreeObserver().removeOnScrollChangedListener(this.f25633O0);
            }
            FrameLayout frameLayout4 = this.f25628J0;
            if (frameLayout4 != null && (frameLayout2 = this.f25667t0) != null) {
                frameLayout4.removeView(frameLayout2);
                this.f25667t0 = null;
            }
            FrameLayout frameLayout5 = this.f25628J0;
            if (frameLayout5 != null && this.f25634P0 != null) {
                frameLayout5.getViewTreeObserver().removeOnScrollChangedListener(this.f25634P0);
            }
            ViewGroup viewGroup = this.f25622D0;
            if (viewGroup == null || (frameLayout = this.f25623E0) == null) {
                return;
            }
            viewGroup.removeView(frameLayout);
            this.f25623E0 = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m23680k1() {
        View viewM24492a;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25643W;
            if (interfaceC6497pi == null || this.f25656i0 || interfaceC6497pi.mo20620p() == null || (viewM24492a = AbstractC6580si.m24492a(this.f25639U, this.f25643W)) == null) {
                return;
            }
            viewM24492a.setLayoutParams(new FrameLayout.LayoutParams((this.f25628J0.getLayoutParams().width * 2) / 3, -2));
            this.f25628J0.addView(viewM24492a, new FrameLayout.LayoutParams(-2, -2, 51));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l1 */
    private void m23682l1() {
        this.f25627I0 = new h();
    }

    /* JADX INFO: renamed from: m1 */
    private void m23684m1() {
        o oVar;
        try {
            C6284ih c6284ih = this.f25635Q0;
            if (c6284ih != null && (oVar = this.f25636R0) != null) {
                c6284ih.m22104a(oVar);
            }
            this.f25635Q0 = null;
            this.f25636R0 = null;
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        this.f25645X = shakeView;
        if (shakeView != null) {
            this.f25646Y = shakeView.getCoolShakeView();
            this.f25652e0 = this.f25645X.getClkremove();
            this.f25654g0 = this.f25645X.getTitle();
        }
        this.f25648a0 = "cool_" + this.f23744i;
        C6420mp c6420mp = new C6420mp(this.f25639U, this.f23744i, new g());
        this.f25641V = c6420mp;
        c6420mp.m22500b(true);
        try {
            this.f25641V.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f25641V.m22490a((int) this.f25660m0);
        this.f25641V.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f25641V.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f25641V.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f25641V.m22503c(abstractC6426n32.m23276y());
            this.f25641V.m22505d(this.f23739d.m23274v());
            this.f25641V.m22496a(true);
        }
        this.f25641V.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        r6.f23725J = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
     */
    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo20390B0() {
        if (this.f23739d == null) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        AdSpacesBean.NativeOptimizeBean nativeOptimize = this.f23740e.getNativeOptimize();
        if (nativeOptimize != null) {
            this.f25671x0 = nativeOptimize.getNativeUuid();
            AdSpacesBean.NativeOptimizeAdSlideBean adSlide = nativeOptimize.getAdSlide();
            if (adSlide != null) {
                this.f25663p0 = AbstractC6555rl.m24188a(adSlide.getRandomNum());
                this.f25664q0 = adSlide.getNeedTime();
                this.f25665r0 = adSlide.getDistance();
            }
            this.f25673z0 = AbstractC6555rl.m24188a(nativeOptimize.getCloseClickNum());
            this.f25620B0 = AbstractC6555rl.m24188a(nativeOptimize.getTouchDownNum());
            this.f25621C0 = AbstractC6555rl.m24188a(nativeOptimize.getHoldSlideNum());
            this.f25625G0 = AbstractC6555rl.m24188a(nativeOptimize.getAddClickNum());
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f23724I = true;
                int i2 = 0;
                while (true) {
                    if (i2 >= callBackStrategy.size()) {
                        break;
                    }
                    AdSpacesBean.CallBackStrategyBean callBackStrategyBean = callBackStrategy.get(i2);
                    if ("290.300".equalsIgnoreCase(callBackStrategyBean.getEventCode())) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f25639U, this.f23743h);
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f25626H0);
        long j2 = this.f25626H0;
        if (j2 > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, j2);
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null || abstractC6426n3.m23266n() >= 1 || this.f23739d.m23277z() == 2) {
            return;
        }
        mo20389A0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: D0 */
    public void mo20813D0() {
        C6636ui c6636ui;
        try {
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f25647Z) == null) {
                return;
            }
            c6636ui.m24772g();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return false;
        }
        return c6420mp.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: U */
    public void mo20835U() {
        try {
            C6636ui c6636ui = this.f25647Z;
            if (c6636ui != null) {
                c6636ui.m24772g();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: V */
    public void mo20836V() {
        C6636ui c6636ui;
        try {
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f25647Z) == null) {
                return;
            }
            c6636ui.m24760a(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6420mp c6420mp = this.f25641V;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f25641V == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6497pi interfaceC6497pi = this.f25643W;
        if (interfaceC6497pi != null) {
            interfaceC6497pi.destroy();
        }
        C6420mp c6420mp = this.f25641V;
        if (c6420mp != null) {
            c6420mp.m22489a();
        }
        C6636ui c6636ui = this.f25647Z;
        if (c6636ui != null) {
            c6636ui.m24773h();
        }
        m23678j1();
        m23684m1();
        m23594S0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6420mp c6420mp = this.f25641V;
            if (c6420mp == null) {
                return;
            }
            c6420mp.m22499b(map);
            if (map.containsKey("winPrice") && (obj4 = map.get("winPrice")) != null && (obj4 instanceof String)) {
                String str = (String) obj4;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setWinPrice(str);
                }
            }
            if (map.containsKey("adnId") && (obj3 = map.get("adnId")) != null && (obj3 instanceof String)) {
                String str2 = (String) obj3;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setAdnId(str2);
                }
            }
            if (map.containsKey("highestLossPrice") && (obj2 = map.get("highestLossPrice")) != null && (obj2 instanceof String)) {
                String str3 = (String) obj2;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setHighestLossPrice(str3);
                }
            }
            if (map.containsKey("auctionExt") && (obj = map.get("auctionExt")) != null && (obj instanceof String)) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    this.f23737b.setSecondPrice(str4);
                }
            }
            m20822I0();
            m20892t0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23644b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            try {
                shakeViewBean = this.f25645X;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        int regulatoryAngle = shakeViewBean.getRegulatoryAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        C6636ui c6636ui = this.f25647Z;
        if (c6636ui != null) {
            c6636ui.m24763b(regulatoryAngle);
            this.f25647Z.m24770d(isUnidirection);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f25647Z.m24750a(c6217g5.m21442b());
            }
        }
        if (this.f25646Y == null) {
            this.f25649b0 = true;
            this.f25647Z.m24756a(shakeViewBean);
        } else if (m23633a(shakeViewBean)) {
            this.f25647Z.m24764b(this.f25646Y);
        } else if (m23664e1()) {
            this.f25647Z.m24764b(this.f25646Y);
        } else {
            this.f25649b0 = true;
            this.f25647Z.m24756a(shakeViewBean);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6420mp c6420mp = this.f25641V;
            if (c6420mp == null) {
                return;
            }
            c6420mp.m22495a(map);
            if (map.containsKey("winPrice") && (obj3 = map.get("winPrice")) != null && (obj3 instanceof String)) {
                String str = (String) obj3;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setWinPrice(str);
                }
            }
            if (map.containsKey("adnId") && (obj2 = map.get("adnId")) != null && (obj2 instanceof String)) {
                String str2 = (String) obj2;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setAdnId(str2);
                }
            }
            if (map.containsKey("lossReason") && (obj = map.get("lossReason")) != null && (obj instanceof String)) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setLossReason(str3);
                }
            }
            m20822I0();
            m20890s0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23619a(Context context, BeiZiAdContainer beiZiAdContainer, List list) {
        try {
            this.f25628J0 = beiZiAdContainer;
            if (beiZiAdContainer != null) {
                beiZiAdContainer.post(new i(list));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private int m23640b(String str, int i2, int i3, int i4) {
        int i5;
        int i6;
        try {
            if (TextUtils.isEmpty(str)) {
                return i4;
            }
            if (!"top".equals(str)) {
                if ("center".equals(str)) {
                    if (i2 > i3) {
                        i6 = (i2 - i3) / 2;
                        i4 -= i6;
                    } else {
                        i5 = (i3 - i2) / 2;
                        i4 += i5;
                    }
                } else if (!"bottom".equals(str)) {
                    i4 = 0;
                } else if (i2 > i3) {
                    i6 = i2 - i3;
                    i4 -= i6;
                } else {
                    i5 = i3 - i2;
                    i4 += i5;
                }
            }
            if (i4 < 0) {
                return 0;
            }
            return i4;
        } catch (Exception e2) {
            e2.printStackTrace();
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23620a(BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener) {
        this.f25631M0 = beiZiUnifiedAdEventListener;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m23614a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBean = (AdSpacesBean.BuyerBean.OrderDataShakeViewBean) it.next();
                List<String> orderList = orderDataShakeViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataShakeViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23618a(int i2, int i3, int i4) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (!m20832P() && !C6508q1.m23854i().m23881v() && m23659d1()) {
                if (this.f25647Z == null) {
                    this.f25647Z = new C6636ui(this.f25639U);
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f25645X;
                if (shakeViewBean == null || this.f25647Z == null || shakeViewBean.getPosition() == null) {
                    return;
                }
                String shakeViewUuid = this.f25645X.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM23614a = m23614a(this.f25645X.getOrderData(), this.f25641V.m22501c());
                if (orderDataShakeViewBeanM23614a == null || orderDataShakeViewBeanM23614a.getShakeView() == null) {
                    shakeView = null;
                } else {
                    shakeView = orderDataShakeViewBeanM23614a.getShakeView();
                    if (shakeView != null) {
                        shakeViewUuid = shakeView.getShakeViewUuid();
                    }
                }
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setShakeViewUuid(shakeViewUuid);
                    m20822I0();
                }
                if (i3 <= 0) {
                    i3 = i4;
                }
                this.f25647Z.m24758a(this.f25657j0);
                View viewM24749a = this.f25647Z.m24749a(AbstractC6670vo.m25103b(this.f25639U, i2), AbstractC6670vo.m25103b(this.f25639U, i3), this.f25645X.getPosition(), this.f25654g0);
                this.f25653f0 = viewM24749a;
                if (viewM24749a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM24749a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        layoutParams2.topMargin = marginLayoutParams.topMargin;
                        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f25645X;
                        if (shakeViewBean2 != null && shakeViewBean2.getIsHideAnim() == 0) {
                            this.f25628J0.addView(this.f25653f0, layoutParams2);
                        }
                    }
                }
                m23644b(shakeView);
                this.f25647Z.m24757a(new k(i2, i3));
                AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f25646Y;
                if (coolShakeViewBean != null) {
                    this.f25647Z.m24755a(coolShakeViewBean, this.f25648a0);
                }
                this.f25647Z.m24753a(this.f25628J0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m23633a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f25639U, this.f25648a0, (Object) 0L)).longValue();
        if (jLongValue != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (jCurrentTimeMillis < this.f25646Y.getCoolTime()) {
                new Handler().postDelayed(new l(shakeViewBean), this.f25646Y.getCoolTime() - jCurrentTimeMillis);
                return true;
            }
            C6613tn.m24669a().m24672b(this.f25648a0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23632a(String[] strArr, int i2) {
        FrameLayout frameLayout;
        try {
            m23678j1();
            if (this.f25643W != null && this.f25628J0 != null && !this.f25672y0 && !this.f25662o0) {
                this.f25662o0 = true;
                this.f25672y0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f25671x0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f25643W;
                if (interfaceC6497pi == null || (frameLayout = this.f25628J0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(frameLayout, strArr[0], strArr[1], strArr[2], strArr[3], i2, new m());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m23609a(String str, int i2, int i3, int i4) {
        int i5;
        int i6;
        try {
            if (TextUtils.isEmpty(str)) {
                return i4;
            }
            if (!"left".equals(str)) {
                if ("center".equals(str)) {
                    if (i2 > i3) {
                        i6 = (i2 - i3) / 2;
                        i4 -= i6;
                    } else {
                        i5 = (i3 - i2) / 2;
                        i4 += i5;
                    }
                } else if (!"right".equals(str)) {
                    i4 = 0;
                } else if (i2 > i3) {
                    i6 = i2 - i3;
                    i4 -= i6;
                } else {
                    i5 = i3 - i2;
                    i4 += i5;
                }
            }
            if (i4 < 0) {
                return 0;
            }
            return i4;
        } catch (Exception e2) {
            e2.printStackTrace();
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String[] m23635a(View view, View view2, float f2, float f3, float f4, float f5) {
        String[] strArr = new String[0];
        try {
            String[] strArr2 = {f2 + "", f3 + "", f4 + "", f5 + ""};
            if (view == null || view2 == null) {
                return strArr2;
            }
            try {
                view.getLocationOnScreen(new int[2]);
                int width = (int) ((((double) f2) * 100.0d) / ((double) view.getWidth()));
                int height = (int) ((((double) f3) * 100.0d) / ((double) view.getHeight()));
                int width2 = view2.getWidth();
                int height2 = view2.getHeight();
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                int i2 = (width2 * width) / 100;
                int i3 = (height2 * height) / 100;
                int i4 = iArr[0] + i2;
                int i5 = iArr[1] + i3;
                strArr2[0] = i2 + "";
                strArr2[1] = i3 + "";
                strArr2[2] = i4 + "";
                strArr2[3] = i5 + "";
                return strArr2;
            } catch (Exception e2) {
                try {
                    e2.printStackTrace();
                    return strArr2;
                } catch (Exception e3) {
                    e = e3;
                    strArr = strArr2;
                    e.printStackTrace();
                    return strArr;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23630a(List list) {
        FrameLayout frameLayout;
        if (list == null || list.size() == 0) {
            list = new ArrayList();
        }
        if (this.f25625G0 && (frameLayout = this.f25628J0) != null) {
            list.add(frameLayout);
        }
        if (list.size() == 0) {
            return;
        }
        for (View view : list) {
            if (view != null) {
                view.setOnTouchListener(new d(view));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23631a(String[] strArr) {
        FrameLayout frameLayout;
        try {
            m23678j1();
            if (this.f25643W != null && this.f25628J0 != null && !this.f25672y0) {
                this.f25662o0 = true;
                this.f25672y0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f25671x0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f25643W;
                if (interfaceC6497pi == null || (frameLayout = this.f25628J0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(frameLayout, strArr[0], strArr[1], strArr[2], strArr[3], 0, new e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
