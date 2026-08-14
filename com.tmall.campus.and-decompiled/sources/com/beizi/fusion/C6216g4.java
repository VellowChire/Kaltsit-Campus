package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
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
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.UnifiedAdDownloadAppInfo;
import com.beizi.fusion.widget.BZVideoView;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.lance.ApkBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.g4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6216g4 extends AbstractC6454o3 {

    /* JADX INFO: renamed from: A0 */
    private FrameLayout f24049A0;

    /* JADX INFO: renamed from: B0 */
    private boolean f24050B0;

    /* JADX INFO: renamed from: C0 */
    private String[] f24051C0;

    /* JADX INFO: renamed from: D0 */
    private long f24052D0;

    /* JADX INFO: renamed from: E0 */
    private String f24053E0;

    /* JADX INFO: renamed from: F0 */
    private boolean f24054F0;

    /* JADX INFO: renamed from: G0 */
    private boolean f24055G0;

    /* JADX INFO: renamed from: H0 */
    private String f24056H0;

    /* JADX INFO: renamed from: I0 */
    private boolean f24057I0;

    /* JADX INFO: renamed from: J0 */
    private boolean f24058J0;

    /* JADX INFO: renamed from: K0 */
    private ViewGroup f24059K0;

    /* JADX INFO: renamed from: L0 */
    private FrameLayout f24060L0;

    /* JADX INFO: renamed from: M0 */
    private long f24061M0;

    /* JADX INFO: renamed from: N0 */
    private boolean f24062N0;

    /* JADX INFO: renamed from: O0 */
    private String[] f24063O0;

    /* JADX INFO: renamed from: P0 */
    private String[] f24064P0;

    /* JADX INFO: renamed from: Q0 */
    private int f24065Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f24066R0;

    /* JADX INFO: renamed from: S0 */
    private boolean f24067S0;

    /* JADX INFO: renamed from: T0 */
    private BZVideoView f24068T0;

    /* JADX INFO: renamed from: U0 */
    private ViewTreeObserver.OnScrollChangedListener f24069U0;

    /* JADX INFO: renamed from: V0 */
    private ViewTreeObserver.OnScrollChangedListener f24070V0;

    /* JADX INFO: renamed from: W0 */
    private boolean f24071W0;

    /* JADX INFO: renamed from: X0 */
    private boolean f24072X0;

    /* JADX INFO: renamed from: Y0 */
    private boolean f24073Y0;

    /* JADX INFO: renamed from: Z0 */
    private boolean f24074Z0;

    /* JADX INFO: renamed from: a1 */
    private boolean f24075a1;

    /* JADX INFO: renamed from: b1 */
    private C6532qp f24076b1;

    /* JADX INFO: renamed from: c0 */
    private C6420mp f24077c0;

    /* JADX INFO: renamed from: c1 */
    private String[] f24078c1;

    /* JADX INFO: renamed from: d0 */
    private InterfaceC6497pi f24079d0;

    /* JADX INFO: renamed from: d1 */
    private FrameLayout f24080d1;

    /* JADX INFO: renamed from: e0 */
    private AdSpacesBean.BuyerBean.ShakeViewBean f24081e0;

    /* JADX INFO: renamed from: e1 */
    private int f24082e1;

    /* JADX INFO: renamed from: f0 */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f24083f0;

    /* JADX INFO: renamed from: f1 */
    private boolean f24084f1;

    /* JADX INFO: renamed from: g0 */
    private C6636ui f24085g0;

    /* JADX INFO: renamed from: g1 */
    private long f24086g1;

    /* JADX INFO: renamed from: h0 */
    private String f24087h0;

    /* JADX INFO: renamed from: h1 */
    private ViewTreeObserver.OnScrollChangedListener f24088h1;

    /* JADX INFO: renamed from: i0 */
    private boolean f24089i0;

    /* JADX INFO: renamed from: j0 */
    private int f24090j0;

    /* JADX INFO: renamed from: k0 */
    private int f24091k0;

    /* JADX INFO: renamed from: l0 */
    private int f24092l0;

    /* JADX INFO: renamed from: m0 */
    private View f24093m0;

    /* JADX INFO: renamed from: n0 */
    private String f24094n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f24095o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f24096p0;

    /* JADX INFO: renamed from: q0 */
    private Boolean f24097q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f24098r0;

    /* JADX INFO: renamed from: s0 */
    private long f24099s0;

    /* JADX INFO: renamed from: t0 */
    private long f24100t0;

    /* JADX INFO: renamed from: u0 */
    private long f24101u0;

    /* JADX INFO: renamed from: v0 */
    private boolean f24102v0;

    /* JADX INFO: renamed from: w0 */
    private boolean f24103w0;

    /* JADX INFO: renamed from: x0 */
    private long f24104x0;

    /* JADX INFO: renamed from: y0 */
    private int f24105y0;

    /* JADX INFO: renamed from: z0 */
    private int f24106z0;

    /* JADX INFO: renamed from: com.beizi.fusion.g4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24107a;

        public a(float[] fArr) {
            this.f24107a = fArr;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f24107a[0] = motionEvent.getX();
                    this.f24107a[1] = motionEvent.getY();
                    this.f24107a[2] = motionEvent.getRawX();
                    this.f24107a[3] = motionEvent.getRawY();
                    if (C6216g4.this.f24057I0) {
                        C6216g4 c6216g4 = C6216g4.this;
                        FrameLayout frameLayout = c6216g4.f24060L0;
                        FrameLayout frameLayout2 = C6216g4.this.f25539Z;
                        float[] fArr = this.f24107a;
                        C6216g4.this.m21355a(c6216g4.m21358a(frameLayout, frameLayout2, fArr[0], fArr[1], fArr[2], fArr[3]), 0);
                    }
                }
                if (motionEvent.getAction() == 1 && C6216g4.this.f24058J0) {
                    C6216g4 c6216g42 = C6216g4.this;
                    FrameLayout frameLayout3 = c6216g42.f24060L0;
                    FrameLayout frameLayout4 = C6216g4.this.f25539Z;
                    float[] fArr2 = this.f24107a;
                    C6216g4.this.m21355a(c6216g42.m21358a(frameLayout3, frameLayout4, fArr2[0], fArr2[1], fArr2[2], fArr2[3]), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6216g4.this.f24057I0) {
                if (!C6216g4.this.f24058J0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ViewTreeObserver.OnScrollChangedListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6216g4.this.f25539Z != null && System.currentTimeMillis() - C6216g4.this.f24061M0 >= 100) {
                    C6216g4.this.f24061M0 = System.currentTimeMillis();
                    int[] iArr = new int[2];
                    C6216g4.this.f25539Z.getLocationOnScreen(iArr);
                    if (iArr[1] < 0) {
                        C6216g4.this.f25539Z.getViewTreeObserver().removeOnScrollChangedListener(this);
                        if (C6216g4.this.f24060L0 == null || C6216g4.this.f24059K0 == null) {
                            return;
                        }
                        C6216g4.this.f24059K0.removeView(C6216g4.this.f24060L0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        String[] f24110a = new String[4];

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f24111b;

        public c(View view) {
            this.f24111b = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ViewParent parent;
            try {
                if (motionEvent.getAction() == 0) {
                    if (C6216g4.this.f24057I0 || C6216g4.this.f24058J0) {
                        View view2 = this.f24111b;
                        if (view2 != null && (parent = view2.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f24110a[0] = motionEvent.getX() + "";
                    this.f24110a[1] = motionEvent.getY() + "";
                    this.f24110a[2] = motionEvent.getRawX() + "";
                    this.f24110a[3] = motionEvent.getRawY() + "";
                    if (C6216g4.this.f24057I0) {
                        C6216g4.this.m21354a(this.f24110a);
                    }
                }
                if (motionEvent.getAction() == 1 && C6216g4.this.f24058J0) {
                    C6216g4.this.m21354a(this.f24110a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6216g4.this.f24057I0) {
                if (!C6216g4.this.f24058J0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6397mi {
        public d() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6216g4.this.m21393j1();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnTouchListener {
        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C6216g4.this.f24084f1 = true;
                C6216g4.this.f24078c1[0] = motionEvent.getX() + "";
                C6216g4.this.f24078c1[1] = motionEvent.getY() + "";
                C6216g4.this.f24078c1[2] = motionEvent.getRawX() + "";
                C6216g4.this.f24078c1[3] = motionEvent.getRawY() + "";
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24115a;

        public f(int i) {
            this.f24115a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                int i = this.f24115a;
                if (i == 1) {
                    if (C6216g4.this.f24068T0 != null) {
                        C6216g4.this.f24068T0.onViewPause(true);
                    }
                } else if (i == 2) {
                    C6216g4 c6216g4 = C6216g4.this;
                    c6216g4.m21354a(c6216g4.f24078c1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements ViewTreeObserver.OnScrollChangedListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6216g4.this.f24084f1 && !C6216g4.this.f24102v0 && System.currentTimeMillis() - C6216g4.this.f24086g1 >= 100) {
                    C6216g4.this.f24086g1 = System.currentTimeMillis();
                    int[] iArr = new int[2];
                    FrameLayout frameLayout = C6216g4.this.f25539Z;
                    if (frameLayout != null) {
                        frameLayout.getLocationOnScreen(iArr);
                    }
                    if (iArr[1] > 0 && C6216g4.this.f24082e1 == 0) {
                        C6216g4.this.f24082e1 = iArr[1];
                    }
                    if (Math.abs(C6216g4.this.f24082e1 - iArr[1]) < 30) {
                        return;
                    }
                    C6216g4 c6216g4 = C6216g4.this;
                    c6216g4.m21355a(c6216g4.f24078c1, 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6098bq.m20272a(C6216g4.this.f25539Z) && !C6216g4.this.f24102v0) {
                    C6216g4.this.f23722G = 2;
                    if (C6216g4.this.f24079d0 != null) {
                        C6216g4.this.f24079d0.mo20578a(C6216g4.this.f23722G);
                    }
                    C6216g4.this.m21395k1();
                    C6216g4.this.m20811C0();
                    if (C6216g4.this.f24079d0 != null) {
                        C6216g4.this.f24079d0.mo20578a(C6216g4.this.f23722G);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements InterfaceC6441ni {
        public i() {
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        /* JADX INFO: renamed from: a */
        public void mo21436a(InterfaceC6497pi interfaceC6497pi) {
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdLoaded()");
            C6216g4.this.f23745j = EnumC6102c2.ADLOAD;
            C6216g4 c6216g4 = C6216g4.this;
            c6216g4.f24097q0 = Boolean.valueOf(c6216g4.f24077c0.m22520s());
            C6216g4 c6216g42 = C6216g4.this;
            c6216g42.f24098r0 = c6216g42.f24077c0.m22522u();
            if (C6216g4.this.f24077c0 != null) {
                C6216g4 c6216g43 = C6216g4.this;
                c6216g43.f23720E = c6216g43.f24077c0.m22510i();
                if (C6216g4.this.f23720E != null) {
                    C6216g4 c6216g44 = C6216g4.this;
                    c6216g44.f23721F = c6216g44.f23720E.m21445c();
                    if (C6216g4.this.f23721F != 0) {
                        C6216g4 c6216g45 = C6216g4.this;
                        c6216g45.f23722G = c6216g45.f23720E.m21449f() + 1;
                    }
                }
                C6216g4 c6216g46 = C6216g4.this;
                c6216g46.f23723H = c6216g46.f24077c0.m22514m();
            }
            if (C6216g4.this.f24098r0) {
                C6216g4 c6216g47 = C6216g4.this;
                c6216g47.f24099s0 = c6216g47.f24077c0.m22507f();
                C6216g4.this.f23737b.setIsCacheAd("1");
                if (C6216g4.this.f24099s0 > 0) {
                    C6216g4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6216g4.this.f24099s0));
                }
                C6216g4.this.m20822I0();
            }
            if (C6216g4.this.f24077c0.m22518q() != null) {
                try {
                    C6216g4 c6216g48 = C6216g4.this;
                    c6216g48.m20841a(Double.parseDouble(c6216g48.f24077c0.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6216g4.this.m20871g0();
            if (interfaceC6497pi == null) {
                C6216g4.this.m20842a(-991);
                return;
            }
            if (C6216g4.this.f24077c0 != null) {
                C6216g4 c6216g49 = C6216g4.this;
                c6216g49.f24076b1 = c6216g49.f24077c0.m22515n();
            }
            C6216g4.this.f24079d0 = interfaceC6497pi;
            C6216g4.this.m23477c1();
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdFailed: " + i);
            C6216g4.this.m20854a(String.valueOf(i), i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements BZVideoView.InterfaceC6710i {
        public j() {
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20980a(int i, int i2) {
            C6216g4.this.m21344a(i, i2);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: b */
        public void mo20981b() {
            if (C6216g4.this.f24071W0) {
                return;
            }
            C6216g4.this.f24071W0 = true;
            C6216g4.this.mo20858b(0);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20979a() {
            if (C6216g4.this.f24075a1) {
                return;
            }
            C6216g4.this.f24075a1 = true;
            C6216g4.this.mo20858b(100);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f24121a;

        /* JADX INFO: renamed from: com.beizi.fusion.g4$k$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6216g4.this.m21393j1();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
                Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdWillLeaveApplication");
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g4$k$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements InterfaceC6397mi {
            public b() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6216g4.this.m21393j1();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
                Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdWillLeaveApplication");
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g4$k$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class c implements InterfaceC6552ri {
            public c() {
            }

            @Override // com.beizi.fusion.InterfaceC6552ri
            public void onAdShown() {
                C6216g4.this.m21397l1();
            }
        }

        public k(List list) {
            this.f24121a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6216g4 c6216g4 = C6216g4.this;
                if (c6216g4.f25539Z != null) {
                    c6216g4.m21433e1();
                    C6216g4.this.m21407q1();
                    C6216g4 c6216g42 = C6216g4.this;
                    c6216g42.f24090j0 = c6216g42.f25539Z.getWidth();
                    C6216g4 c6216g43 = C6216g4.this;
                    c6216g43.f24091k0 = c6216g43.f25539Z.getHeight();
                    C6216g4 c6216g44 = C6216g4.this;
                    c6216g44.m21345a(c6216g44.f24090j0, C6216g4.this.f24091k0, C6216g4.this.f24091k0);
                }
                if (C6216g4.this.f24079d0 != null) {
                    C6216g4.this.f24079d0.mo20578a(C6216g4.this.f23722G);
                }
                if (C6216g4.this.f24057I0 || C6216g4.this.f24058J0) {
                    C6216g4.this.m21365b(this.f24121a);
                } else {
                    List list = this.f24121a;
                    if (list == null || list.size() <= 0) {
                        AbstractC6580si.m24495a(C6216g4.this.f24079d0, C6216g4.this.f25539Z, new b());
                    } else {
                        AbstractC6580si.m24497a(C6216g4.this.f24079d0, C6216g4.this.f25539Z, this.f24121a, new a());
                    }
                }
                C6216g4.this.m21399m1();
                C6216g4 c6216g45 = C6216g4.this;
                if (c6216g45.f25540a0 || c6216g45.f24077c0 == null) {
                    return;
                }
                C6216g4.this.f24077c0.m23143a(C6216g4.this.f25539Z, new c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l implements C6636ui.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24126a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f24127b;

        /* JADX INFO: renamed from: com.beizi.fusion.g4$l$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6216g4.this.m21393j1();
                C6216g4.this.m20811C0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
            }
        }

        public l(int i, int i2) {
            this.f24126a = i;
            this.f24127b = i2;
        }

        @Override // com.beizi.fusion.C6636ui.b
        /* JADX INFO: renamed from: a */
        public void mo21437a() {
            try {
                if (AbstractC6098bq.m20272a(C6216g4.this.f25539Z) && !C6216g4.this.f24054F0) {
                    C6216g4.this.f24102v0 = true;
                    C6216g4.this.f24054F0 = true;
                    int[] iArr = new int[2];
                    C6216g4.this.f25539Z.getLocationOnScreen(iArr);
                    int[] iArrM24190b = AbstractC6555rl.m24190b(this.f24126a / 2, this.f24127b / 2);
                    if (C6216g4.this.f24079d0 != null) {
                        C6216g4 c6216g4 = C6216g4.this;
                        if (c6216g4.f25539Z != null) {
                            c6216g4.m21391i1();
                            C6216g4.this.f24079d0.mo20579a(C6216g4.this.f25539Z, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 2, new a());
                        }
                    }
                    if (!C6216g4.this.f24089i0 || C6216g4.this.f24083f0 == null) {
                        return;
                    }
                    C6216g4.this.f24089i0 = false;
                    C6216g4.this.f24085g0.m24764b(C6216g4.this.f24083f0);
                    C6216g4 c6216g42 = C6216g4.this;
                    AbstractC6236go.m21587b(c6216g42.f25534U, c6216g42.f24087h0, Long.valueOf(System.currentTimeMillis()));
                    C6613tn.m24669a().m24671a(C6216g4.this.f24087h0, System.currentTimeMillis());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f24130a;

        public m(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f24130a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6216g4.this.f24085g0.m24756a(this.f24130a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ApkBean apkBeanMo20620p;
            try {
                C6216g4 c6216g4 = C6216g4.this;
                if (c6216g4.f25534U == null || (apkBeanMo20620p = c6216g4.f24079d0.mo20620p()) == null) {
                    return;
                }
                String apkName = apkBeanMo20620p.getApkName();
                String appPermissionsUrl = apkBeanMo20620p.getAppPermissionsUrl();
                String appPermissionsDesc = apkBeanMo20620p.getAppPermissionsDesc();
                if (TextUtils.isEmpty(appPermissionsUrl)) {
                    appPermissionsUrl = appPermissionsDesc;
                }
                String appPrivacyUrl = apkBeanMo20620p.getAppPrivacyUrl();
                String appintro = apkBeanMo20620p.getAppintro();
                Intent intent = new Intent(C6216g4.this.f25534U, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", apkName);
                intent.putExtra("privacy_content_key", appPrivacyUrl);
                intent.putExtra("permission_content_key", appPermissionsUrl);
                intent.putExtra("intro_content_key", appintro);
                intent.setFlags(268435456);
                C6216g4.this.f25534U.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o implements InterfaceC6397mi {
        public o() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6216g4.this.m21393j1();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class p implements View.OnTouchListener {
        public p() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C6216g4.this.f24050B0 = true;
                C6216g4.this.f24051C0[0] = motionEvent.getX() + "";
                C6216g4.this.f24051C0[1] = motionEvent.getY() + "";
                C6216g4.this.f24051C0[2] = motionEvent.getRawX() + "";
                C6216g4.this.f24051C0[3] = motionEvent.getRawY() + "";
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g4$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class q implements ViewTreeObserver.OnScrollChangedListener {
        public q() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6216g4.this.f24050B0 && !C6216g4.this.f24102v0 && !C6216g4.this.f24054F0 && System.currentTimeMillis() - C6216g4.this.f24052D0 >= C6216g4.this.f24104x0 && System.currentTimeMillis() - C6216g4.this.f24101u0 >= 50) {
                    C6216g4.this.f24101u0 = System.currentTimeMillis();
                    if (AbstractC6098bq.m20273a(C6216g4.this.f25539Z, 0.8d)) {
                        int[] iArr = new int[2];
                        FrameLayout frameLayout = C6216g4.this.f25539Z;
                        if (frameLayout != null) {
                            frameLayout.getLocationOnScreen(iArr);
                        }
                        if (iArr[1] > 0 && C6216g4.this.f24106z0 == 0) {
                            C6216g4.this.f24106z0 = iArr[1];
                        }
                        AbstractC6396mh.m23009b("BeiZis", "mOnScrollChangedListener mAdSlideScrollDistance:" + C6216g4.this.f24106z0 + ";mAdSlideClickDistance:" + C6216g4.this.f24105y0 + ";screenLocation[1]:" + iArr[1]);
                        if (Math.abs(C6216g4.this.f24106z0 - iArr[1]) < C6216g4.this.f24105y0) {
                            return;
                        }
                        C6216g4 c6216g4 = C6216g4.this;
                        c6216g4.m21355a(c6216g4.f24051C0, 0);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00e9, code lost:
    
        r10.f23725J = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r2.getRate()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6216g4(Context context, long j2, long j3, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, int i2, boolean z, boolean z2) {
        super(context, j3, buyerBean, forwardBean, abstractC6426n3, i2);
        this.f24087h0 = null;
        int i3 = 0;
        this.f24089i0 = false;
        this.f24092l0 = 0;
        this.f24094n0 = null;
        this.f24051C0 = new String[4];
        this.f24056H0 = "#00000000";
        this.f24063O0 = new String[]{"为您推荐", "精选呈现", "精彩内容更新", "今日推荐"};
        this.f24064P0 = new String[]{"点击发现更多精彩", "点击即刻了解详情", "立即探索新发现", "精选内容不容错过"};
        this.f24065Q0 = new Random().nextInt(4);
        this.f24069U0 = new q();
        this.f24070V0 = new b();
        this.f24078c1 = new String[4];
        this.f24088h1 = new g();
        this.f24100t0 = j2;
        this.f24095o0 = z;
        this.f24096p0 = z2;
        AdSpacesBean.NativeOptimizeBean nativeOptimize = this.f23740e.getNativeOptimize();
        if (nativeOptimize != null) {
            this.f24053E0 = nativeOptimize.getNativeUuid();
            AdSpacesBean.NativeOptimizeAdSlideBean adSlide = nativeOptimize.getAdSlide();
            if (adSlide != null) {
                this.f24103w0 = AbstractC6555rl.m24188a(adSlide.getRandomNum());
                this.f24104x0 = adSlide.getNeedTime();
                this.f24105y0 = adSlide.getDistance();
            }
            this.f24055G0 = AbstractC6555rl.m24188a(nativeOptimize.getCloseClickNum());
            this.f24057I0 = AbstractC6555rl.m24188a(nativeOptimize.getTouchDownNum());
            this.f24058J0 = AbstractC6555rl.m24188a(nativeOptimize.getHoldSlideNum());
            this.f24062N0 = AbstractC6555rl.m24188a(nativeOptimize.getAddClickNum());
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f23724I = true;
                while (true) {
                    if (i3 >= callBackStrategy.size()) {
                        break;
                    }
                    AdSpacesBean.CallBackStrategyBean callBackStrategyBean = callBackStrategy.get(i3);
                    if ("290.300".equalsIgnoreCase(callBackStrategyBean.getEventCode())) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        this.f24081e0 = shakeView;
        if (shakeView != null) {
            this.f24083f0 = shakeView.getCoolShakeView();
            this.f24092l0 = this.f24081e0.getClkremove();
            this.f24094n0 = this.f24081e0.getTitle();
        }
        this.f24087h0 = "cool_" + this.f23744i;
    }

    /* JADX INFO: renamed from: f1 */
    private void m21381f1() {
        try {
            if (this.f24103w0 && this.f25539Z != null && this.f25534U != null) {
                this.f24049A0 = new FrameLayout(this.f25534U);
                int width = this.f25539Z.getWidth();
                int height = this.f25539Z.getHeight();
                if (width <= 0) {
                    width = -1;
                }
                if (height <= 0) {
                    height = -1;
                }
                this.f24049A0.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                this.f24049A0.setBackgroundColor(Color.parseColor(this.f24056H0));
                this.f25539Z.addView(this.f24049A0);
                this.f24049A0.setOnTouchListener(new p());
                this.f24049A0.getViewTreeObserver().addOnScrollChangedListener(this.f24069U0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m21385g1() {
        Handler handler;
        try {
            int iM20877k = m20877k();
            if (iM20877k > 0 && (handler = this.f23727L) != null) {
                handler.postDelayed(new h(), iM20877k);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m21389h1() {
        AdSpacesBean.BuyerBean buyerBean;
        AdSpacesBean.NativeOptimizeBean nativeOptimize;
        AdSpacesBean.NativeOptimizeClickAreaBean clickArea;
        try {
            if (this.f25539Z != null && this.f25534U != null && (buyerBean = this.f23740e) != null) {
                if ((this.f24057I0 || this.f24058J0) && (nativeOptimize = buyerBean.getNativeOptimize()) != null && (clickArea = nativeOptimize.getClickArea()) != null && AbstractC6555rl.m24188a(clickArea.getRandomNum())) {
                    int reference = clickArea.getReference();
                    String width = clickArea.getWidth();
                    String height = clickArea.getHeight();
                    String horizontalSpace = clickArea.getHorizontalSpace();
                    String verticalSpace = clickArea.getVerticalSpace();
                    View rootView = this.f25539Z.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
                    this.f24059K0 = viewGroup;
                    if (viewGroup == null) {
                        return;
                    }
                    int iM25116j = AbstractC6670vo.m25116j(this.f25534U);
                    int iM25113g = AbstractC6670vo.m25113g(this.f25534U);
                    int width2 = this.f25539Z.getWidth();
                    int height2 = this.f25539Z.getHeight();
                    int[] iArr = new int[2];
                    this.f25539Z.getLocationOnScreen(iArr);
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
                    this.f24060L0 = new FrameLayout(this.f25534U);
                    this.f24060L0.setLayoutParams(new FrameLayout.LayoutParams(iM25116j, i4));
                    int iM21334a = m21334a(horizontalSpace, iM25116j, width2, i2);
                    int iM21361b = m21361b(verticalSpace, i4, height2, i3);
                    int iM25097a = AbstractC6670vo.m25097a(this.f25534U, 25.0f);
                    if (iM21361b > iM25097a) {
                        iM21361b -= iM25097a;
                    }
                    this.f24060L0.setX(iM21334a);
                    this.f24060L0.setY(iM21361b);
                    this.f24060L0.setBackgroundColor(Color.parseColor(this.f24056H0));
                    this.f24059K0.addView(this.f24060L0);
                    this.f24060L0.setOnTouchListener(new a(new float[4]));
                    this.f25539Z.getViewTreeObserver().addOnScrollChangedListener(this.f24070V0);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public void m21391i1() {
        C6636ui c6636ui;
        try {
            if (this.f23720E != null && (c6636ui = this.f24085g0) != null) {
                if (this.f24083f0 == null) {
                    c6636ui.m24751a(1.9d, 1.5d);
                }
                if (this.f23722G != 1) {
                    return;
                }
                double dM21442b = this.f23720E.m21442b();
                double dM21438a = this.f23720E.m21438a();
                double dM24765c = this.f24085g0.m24765c();
                double dM24768d = this.f24085g0.m24768d();
                if (dM21438a > 0.0d && dM24765c > 0.0d && dM24765c < dM21438a) {
                    this.f23722G = 2;
                } else if (dM21442b > 0.0d && dM24768d > 0.0d && dM24768d < dM21442b) {
                    this.f23722G = 2;
                }
                InterfaceC6497pi interfaceC6497pi = this.f24079d0;
                if (interfaceC6497pi != null) {
                    interfaceC6497pi.mo20578a(this.f23722G);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public void m21393j1() {
        C6636ui c6636ui;
        AdSpacesBean.BuyerBean buyerBean;
        try {
            this.f24102v0 = true;
            this.f24054F0 = false;
            this.f24055G0 = false;
            m21405p1();
            if (this.f23724I && (buyerBean = this.f23740e) != null) {
                this.f23737b.setCallBackStrategyUuid(buyerBean.getCallBackStrategyUuid());
                m20822I0();
            }
            m20856a0();
            m20845a(this.f25534U, this.f25539Z, this.f23723H);
            if (m20831O()) {
                AbstractC6426n3 abstractC6426n3 = this.f23739d;
                if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                    this.f23739d.m23250b(mo20402x());
                }
                m20839Z();
                m20824J0();
                if (this.f24092l0 != 0 && (c6636ui = this.f24085g0) != null && this.f24093m0 != null) {
                    c6636ui.m24773h();
                    this.f24093m0.setVisibility(8);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public synchronized void m21395k1() {
        try {
            if (!this.f24054F0 && !this.f24102v0) {
                double width = this.f25539Z.getWidth();
                int[] iArr = {((int) (0.1d * width)) / 2, (int) (((double) this.f25539Z.getHeight()) * 0.8d)};
                int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (width * 0.9d)) / 2, AbstractC6670vo.m25097a(this.f25534U, 65.0f) / 2);
                m21355a(new String[]{String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1])}, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public void m21397l1() {
        Log.d("BeiZis", "showNativeUnifiedAd Callback --> onAdShow()");
        this.f24052D0 = System.currentTimeMillis();
        this.f24090j0 = this.f25539Z.getWidth();
        int height = this.f25539Z.getHeight();
        this.f24091k0 = height;
        if (this.f24090j0 < 20 || height < 20) {
            return;
        }
        this.f23745j = EnumC6102c2.ADSHOW;
        if (this.f24098r0) {
            this.f23737b.setIsCacheAd("1");
            if (this.f24099s0 > 0) {
                this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - this.f24099s0));
            }
            m20822I0();
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
            this.f23739d.m23256d(mo20402x());
        }
        if (!this.f25540a0) {
            this.f25540a0 = true;
            m20876j0();
            m20868e0();
            m20829M0();
        }
        m21381f1();
        m21389h1();
        m21385g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m21399m1() {
        try {
            C6532qp c6532qp = this.f24076b1;
            if (c6532qp != null && this.f25539Z != null && this.f25534U != null) {
                int iM24051b = c6532qp.m24051b();
                int iM24049a = this.f24076b1.m24049a();
                if (iM24051b != 0) {
                    this.f24080d1 = new FrameLayout(this.f25534U);
                    int width = this.f25539Z.getWidth();
                    int height = this.f25539Z.getHeight();
                    if (width <= 0) {
                        width = -1;
                    }
                    if (height <= 0) {
                        height = -1;
                    }
                    this.f24080d1.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                    this.f24080d1.setBackgroundColor(Color.parseColor(this.f24056H0));
                    this.f25539Z.addView(this.f24080d1);
                    this.f24080d1.setOnTouchListener(new e());
                    if (iM24051b == 1) {
                        this.f24080d1.getViewTreeObserver().addOnScrollChangedListener(this.f24088h1);
                    }
                }
                BZVideoView bZVideoView = this.f24068T0;
                if (bZVideoView == null) {
                    return;
                }
                if (iM24049a == 1) {
                    bZVideoView.addPlayButton();
                }
                this.f24068T0.setOnClickListener(new f(iM24049a));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n1 */
    private boolean m21401n1() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24081e0;
        if (shakeViewBean == null) {
            return false;
        }
        return AbstractC6555rl.m24188a(shakeViewBean.getRenderRate());
    }

    /* JADX INFO: renamed from: o1 */
    private boolean m21403o1() {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f25534U).longValue() < this.f24083f0.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: p1 */
    private void m21405p1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        try {
            FrameLayout frameLayout4 = this.f24049A0;
            if (frameLayout4 != null && this.f24069U0 != null) {
                frameLayout4.getViewTreeObserver().removeOnScrollChangedListener(this.f24069U0);
            }
            FrameLayout frameLayout5 = this.f25539Z;
            if (frameLayout5 != null && (frameLayout3 = this.f24049A0) != null) {
                frameLayout5.removeView(frameLayout3);
                this.f24049A0 = null;
            }
            FrameLayout frameLayout6 = this.f25539Z;
            if (frameLayout6 != null && this.f24070V0 != null) {
                frameLayout6.getViewTreeObserver().removeOnScrollChangedListener(this.f24070V0);
            }
            ViewGroup viewGroup = this.f24059K0;
            if (viewGroup != null && (frameLayout2 = this.f24060L0) != null) {
                viewGroup.removeView(frameLayout2);
                this.f24060L0 = null;
            }
            if (this.f25539Z == null || (frameLayout = this.f24080d1) == null) {
                return;
            }
            if (this.f24088h1 != null) {
                frameLayout.getViewTreeObserver().removeOnScrollChangedListener(this.f24088h1);
            }
            this.f25539Z.removeView(this.f24080d1);
            this.f24080d1 = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public void m21407q1() {
        View viewM24492a;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f24079d0;
            if (interfaceC6497pi == null || this.f24096p0 || interfaceC6497pi.mo20620p() == null || (viewM24492a = AbstractC6580si.m24492a(this.f25534U, this.f24079d0)) == null) {
                return;
            }
            viewM24492a.setLayoutParams(new FrameLayout.LayoutParams((this.f25539Z.getLayoutParams().width * 2) / 3, -2));
            this.f25539Z.addView(viewM24492a, new FrameLayout.LayoutParams(-2, -2, 51));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: D0 */
    public void mo20813D0() {
        C6636ui c6636ui;
        try {
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f24085g0) == null) {
                return;
            }
            c6636ui.m24772g();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: N0 */
    public String mo21417N0() {
        String strMo20615k;
        ArrayList arrayListMo20616l;
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        if (interfaceC6497pi != null) {
            strMo20615k = interfaceC6497pi.mo20615k();
            if (TextUtils.isEmpty(strMo20615k) && (arrayListMo20616l = this.f24079d0.mo20616l()) != null && arrayListMo20616l.size() >= 3) {
                strMo20615k = (String) arrayListMo20616l.get(2);
            }
        } else {
            strMo20615k = null;
        }
        return TextUtils.isEmpty(strMo20615k) ? "查看详情" : strMo20615k;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: O0 */
    public ViewGroup mo21418O0() {
        return this.f25539Z;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: P0 */
    public String mo21419P0() {
        ArrayList arrayListMo20616l;
        String strMo20604d = null;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f24079d0;
            if (interfaceC6497pi != null && !TextUtils.isEmpty(interfaceC6497pi.mo20604d())) {
                strMo20604d = this.f24079d0.mo20604d();
                if (TextUtils.isEmpty(strMo20604d) && (arrayListMo20616l = this.f24079d0.mo20616l()) != null && arrayListMo20616l.size() >= 2) {
                    strMo20604d = (String) arrayListMo20616l.get(1);
                }
            }
            return TextUtils.isEmpty(strMo20604d) ? this.f24064P0[this.f24065Q0] : strMo20604d;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: Q0 */
    public UnifiedAdDownloadAppInfo mo21420Q0() {
        try {
            ApkBean apkBeanMo20620p = this.f24079d0.mo20620p();
            if (apkBeanMo20620p == null) {
                return null;
            }
            UnifiedAdDownloadAppInfo unifiedAdDownloadAppInfo = new UnifiedAdDownloadAppInfo();
            unifiedAdDownloadAppInfo.setAppName(apkBeanMo20620p.getApkName());
            unifiedAdDownloadAppInfo.setAppVersion(apkBeanMo20620p.getAppVersion());
            unifiedAdDownloadAppInfo.setAppDeveloper(apkBeanMo20620p.getAppDeveloper());
            String appPermissionsUrl = apkBeanMo20620p.getAppPermissionsUrl();
            if (TextUtils.isEmpty(appPermissionsUrl)) {
                String appPermissionsDesc = apkBeanMo20620p.getAppPermissionsDesc();
                if (!TextUtils.isEmpty(appPermissionsDesc)) {
                    unifiedAdDownloadAppInfo.setAppPermission(appPermissionsDesc);
                }
            } else {
                unifiedAdDownloadAppInfo.setAppPermission(appPermissionsUrl);
            }
            if (!TextUtils.isEmpty(apkBeanMo20620p.getAppPrivacyUrl())) {
                unifiedAdDownloadAppInfo.setAppPrivacy(apkBeanMo20620p.getAppPrivacyUrl());
            }
            unifiedAdDownloadAppInfo.setAppIntro(apkBeanMo20620p.getAppintro());
            return unifiedAdDownloadAppInfo;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: R0 */
    public String mo21421R0() {
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        if (interfaceC6497pi == null || TextUtils.isEmpty(interfaceC6497pi.getIconUrl())) {
            return null;
        }
        return this.f24079d0.getIconUrl();
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: S0 */
    public String mo21422S0() {
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        if (interfaceC6497pi == null || TextUtils.isEmpty(interfaceC6497pi.getImageUrl())) {
            return null;
        }
        return this.f24079d0.getImageUrl();
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: T0 */
    public List mo21423T0() {
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        if (interfaceC6497pi == null) {
            return null;
        }
        if ((interfaceC6497pi.mo20614j() != null) && (this.f24079d0.mo20614j().size() > 0)) {
            return this.f24079d0.mo20614j();
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: U0 */
    public String mo21424U0() {
        if (this.f24077c0 == null) {
            return null;
        }
        try {
            C6557rn.e eVarMo20618n = this.f24079d0.mo20618n();
            if (eVarMo20618n == null) {
                return null;
            }
            return eVarMo20618n.m24324a();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: V0 */
    public int mo21425V0() {
        return 1;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: W0 */
    public String mo21426W0() {
        ArrayList arrayListMo20616l;
        String strMo20595b = null;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f24079d0;
            if (interfaceC6497pi != null) {
                strMo20595b = interfaceC6497pi.mo20595b();
                if (TextUtils.isEmpty(strMo20595b) && (arrayListMo20616l = this.f24079d0.mo20616l()) != null && arrayListMo20616l.size() >= 1) {
                    strMo20595b = (String) arrayListMo20616l.get(0);
                }
            }
            return TextUtils.isEmpty(strMo20595b) ? this.f24063O0[this.f24065Q0] : strMo20595b;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: X0 */
    public View mo21427X0() {
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        if (interfaceC6497pi == null || this.f25534U == null) {
            return null;
        }
        String strMo20621q = interfaceC6497pi.mo20621q();
        if (TextUtils.isEmpty(strMo20621q)) {
            return null;
        }
        String strMo20611g = this.f24079d0.mo20611g();
        this.f24068T0 = new BZVideoView(this.f25534U);
        boolean zMo20612h = this.f24066R0 ? this.f24067S0 : this.f24079d0.mo20612h();
        this.f24068T0.setPlayProgressCallback(new j());
        this.f24068T0.initVideoResource(strMo20621q, strMo20611g, zMo20612h);
        return this.f24068T0;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: Y0 */
    public void mo21428Y0() {
        m20896v0();
        AbstractC6801yq.m26191b(this.f25534U, this.f23743h);
        m20898w0();
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f25535V);
        long j2 = this.f25535V;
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

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: Z0 */
    public boolean mo21429Z0() {
        InterfaceC6497pi interfaceC6497pi = this.f24079d0;
        return (interfaceC6497pi == null || TextUtils.isEmpty(interfaceC6497pi.mo20621q())) ? false : true;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: b1 */
    public void mo21432b1() {
        Object obj;
        this.f25539Z = new FrameLayout(this.f25534U);
        C6420mp c6420mp = new C6420mp(this.f25534U, this.f23744i, new i());
        this.f24077c0 = c6420mp;
        c6420mp.m22500b(true);
        try {
            this.f24077c0.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f24077c0.m22490a((int) this.f24100t0);
        this.f24077c0.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f24077c0.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f24077c0.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            Map mapM23276y = abstractC6426n32.m23276y();
            if (mapM23276y != null && mapM23276y.containsKey("mute") && (obj = mapM23276y.get("mute")) != null && (obj instanceof Boolean)) {
                this.f24066R0 = true;
                this.f24067S0 = ((Boolean) obj).booleanValue();
            }
            this.f24077c0.m22503c(mapM23276y);
            this.f24077c0.m22505d(this.f23739d.m23274v());
        }
        this.f24077c0.mo20142w();
    }

    /* JADX INFO: renamed from: e1 */
    public void m21433e1() {
        try {
            if (this.f24079d0 == null || this.f24095o0) {
                return;
            }
            LinearLayout linearLayout = new LinearLayout(this.f25534U);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this.f25534U, this.f24079d0.mo20618n());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this.f25534U, this.f24079d0.mo20576a());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            this.f25539Z.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            int iM25097a = AbstractC6670vo.m25097a(this.f25534U, 6.0f);
            layoutParams2.setMargins(0, 0, iM25097a, iM25097a);
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6420mp c6420mp = this.f24077c0;
        if (c6420mp == null) {
            return false;
        }
        return c6420mp.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: T */
    public void mo20834T() {
        try {
            BZVideoView bZVideoView = this.f24068T0;
            if (bZVideoView != null) {
                bZVideoView.onViewPause(true);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: U */
    public void mo20835U() {
        try {
            C6636ui c6636ui = this.f24085g0;
            if (c6636ui != null) {
                c6636ui.m24772g();
            }
            BZVideoView bZVideoView = this.f24068T0;
            if (bZVideoView != null) {
                bZVideoView.onViewResume(true);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: V */
    public void mo20836V() {
        C6636ui c6636ui;
        try {
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f24085g0) == null) {
                return;
            }
            c6636ui.m24760a(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6420mp c6420mp = this.f24077c0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6420mp c6420mp = this.f24077c0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6420mp c6420mp = this.f24077c0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6454o3, com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f24077c0 == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        try {
            InterfaceC6497pi interfaceC6497pi = this.f24079d0;
            if (interfaceC6497pi != null) {
                interfaceC6497pi.destroy();
            }
            C6420mp c6420mp = this.f24077c0;
            if (c6420mp != null) {
                c6420mp.m22489a();
            }
            C6636ui c6636ui = this.f24085g0;
            if (c6636ui != null) {
                c6636ui.m24773h();
            }
            BZVideoView bZVideoView = this.f24068T0;
            if (bZVideoView != null) {
                bZVideoView.onViewDestroy();
            }
            m21405p1();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m21364b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            try {
                shakeViewBean = this.f24081e0;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        int regulatoryAngle = shakeViewBean.getRegulatoryAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        C6636ui c6636ui = this.f24085g0;
        if (c6636ui != null) {
            c6636ui.m24763b(regulatoryAngle);
            this.f24085g0.m24770d(isUnidirection);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f24085g0.m24750a(c6217g5.m21442b());
            }
        }
        if (this.f24083f0 == null) {
            this.f24089i0 = true;
            this.f24085g0.m24756a(shakeViewBean);
        } else if (m21357a(shakeViewBean)) {
            this.f24085g0.m24764b(this.f24083f0);
        } else if (m21403o1()) {
            this.f24085g0.m24764b(this.f24083f0);
        } else {
            this.f24089i0 = true;
            this.f24085g0.m24756a(shakeViewBean);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6420mp c6420mp = this.f24077c0;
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

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6420mp c6420mp = this.f24077c0;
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

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: a */
    public void mo21431a(List list) {
        try {
            FrameLayout frameLayout = this.f25539Z;
            if (frameLayout != null) {
                frameLayout.post(new k(list));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private int m21361b(String str, int i2, int i3, int i4) {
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
    /* JADX INFO: renamed from: b */
    public void m21365b(List list) {
        FrameLayout frameLayout;
        if (list == null || list.size() == 0) {
            list = new ArrayList();
        }
        if (this.f24062N0 && (frameLayout = this.f25539Z) != null) {
            list.add(frameLayout);
        }
        if (list.size() == 0) {
            return;
        }
        for (View view : list) {
            if (view != null) {
                view.setOnTouchListener(new c(view));
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: b */
    public void mo20858b(int i2) {
        C6420mp c6420mp = this.f24077c0;
        if (c6420mp == null) {
            return;
        }
        c6420mp.m22491a(this.f25539Z, i2);
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m21339a(List list, String str) {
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
    public void m21345a(int i2, int i3, int i4) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (!m20832P() && !C6508q1.m23854i().m23881v() && m21401n1()) {
                if (this.f24085g0 == null) {
                    this.f24085g0 = new C6636ui(this.f25534U);
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24081e0;
                if (shakeViewBean == null || this.f24085g0 == null || shakeViewBean.getPosition() == null) {
                    return;
                }
                String shakeViewUuid = this.f24081e0.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM21339a = m21339a(this.f24081e0.getOrderData(), this.f24077c0.m22501c());
                if (orderDataShakeViewBeanM21339a == null || orderDataShakeViewBeanM21339a.getShakeView() == null) {
                    shakeView = null;
                } else {
                    shakeView = orderDataShakeViewBeanM21339a.getShakeView();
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
                this.f24085g0.m24758a(this.f24097q0);
                View viewM24749a = this.f24085g0.m24749a(AbstractC6670vo.m25103b(this.f25534U, i2), AbstractC6670vo.m25103b(this.f25534U, i3), this.f24081e0.getPosition(), this.f24094n0);
                this.f24093m0 = viewM24749a;
                if (viewM24749a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM24749a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        layoutParams2.topMargin = marginLayoutParams.topMargin;
                        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f24081e0;
                        if (shakeViewBean2 != null && shakeViewBean2.getIsHideAnim() == 0) {
                            this.f25539Z.addView(this.f24093m0, layoutParams2);
                        }
                    }
                }
                m21364b(shakeView);
                this.f24085g0.m24757a(new l(i2, i3));
                AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f24083f0;
                if (coolShakeViewBean != null) {
                    this.f24085g0.m24755a(coolShakeViewBean, this.f24087h0);
                }
                this.f24085g0.m24753a(this.f25539Z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m21357a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f25534U, this.f24087h0, (Object) 0L)).longValue();
        if (jLongValue != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (jCurrentTimeMillis < this.f24083f0.getCoolTime()) {
                new Handler().postDelayed(new m(shakeViewBean), this.f24083f0.getCoolTime() - jCurrentTimeMillis);
                return true;
            }
            C6613tn.m24669a().m24672b(this.f24087h0);
        }
        return false;
    }

    @Override // com.beizi.fusion.AbstractC6454o3
    /* JADX INFO: renamed from: a */
    public void mo21430a(View view) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21355a(String[] strArr, int i2) {
        FrameLayout frameLayout;
        try {
            m21405p1();
            if (this.f24079d0 != null && this.f25539Z != null && !this.f24054F0 && !this.f24102v0) {
                this.f24102v0 = true;
                this.f24054F0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f24053E0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f24079d0;
                if (interfaceC6497pi == null || (frameLayout = this.f25539Z) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(frameLayout, strArr[0], strArr[1], strArr[2], strArr[3], i2, new o());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m21334a(String str, int i2, int i3, int i4) {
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
    public String[] m21358a(View view, View view2, float f2, float f3, float f4, float f5) {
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
    public void m21354a(String[] strArr) {
        FrameLayout frameLayout;
        try {
            m21405p1();
            if (this.f24079d0 != null && this.f25539Z != null && !this.f24054F0) {
                this.f24102v0 = true;
                this.f24054F0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f24053E0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f24079d0;
                if (interfaceC6497pi == null || (frameLayout = this.f25539Z) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(frameLayout, strArr[0], strArr[1], strArr[2], strArr[3], 0, new d());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21344a(int i2, int i3) {
        double d2 = i3;
        double d3 = i2;
        if (d2 >= 0.25d * d3 && !this.f24072X0) {
            this.f24072X0 = true;
            mo20858b(25);
        }
        if (d2 >= 0.5d * d3 && !this.f24073Y0) {
            this.f24073Y0 = true;
            mo20858b(50);
        }
        if (d2 < d3 * 0.75d || this.f24074Z0) {
            return;
        }
        this.f24074Z0 = true;
        mo20858b(75);
    }
}
