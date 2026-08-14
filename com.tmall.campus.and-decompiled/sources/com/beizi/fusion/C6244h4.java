package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6636ui;
import com.beizi.fusion.C6752x5;
import com.beizi.fusion.DialogC6219g7;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BZVideoView;
import com.beizi.fusion.work.splash.SplashContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.h4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6244h4 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: A0 */
    private long f24267A0;

    /* JADX INFO: renamed from: B0 */
    private int f24268B0;

    /* JADX INFO: renamed from: C0 */
    private int f24269C0;

    /* JADX INFO: renamed from: D0 */
    private FrameLayout f24270D0;

    /* JADX INFO: renamed from: E0 */
    private boolean f24271E0;

    /* JADX INFO: renamed from: G0 */
    private long f24273G0;

    /* JADX INFO: renamed from: H0 */
    private String f24274H0;

    /* JADX INFO: renamed from: I0 */
    private boolean f24275I0;

    /* JADX INFO: renamed from: J0 */
    private boolean f24276J0;

    /* JADX INFO: renamed from: L0 */
    private boolean f24278L0;

    /* JADX INFO: renamed from: M0 */
    private boolean f24279M0;

    /* JADX INFO: renamed from: N0 */
    private ViewGroup f24280N0;

    /* JADX INFO: renamed from: O0 */
    private FrameLayout f24281O0;

    /* JADX INFO: renamed from: P0 */
    private long f24282P0;

    /* JADX INFO: renamed from: Q0 */
    private AdSpacesBean.ComplainBean f24283Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f24284R0;

    /* JADX INFO: renamed from: S0 */
    private long f24285S0;

    /* JADX INFO: renamed from: U */
    private Context f24287U;

    /* JADX INFO: renamed from: V */
    private String f24289V;

    /* JADX INFO: renamed from: V0 */
    private BZVideoView f24290V0;

    /* JADX INFO: renamed from: W */
    private long f24291W;

    /* JADX INFO: renamed from: W0 */
    private boolean f24292W0;

    /* JADX INFO: renamed from: X */
    private long f24293X;

    /* JADX INFO: renamed from: X0 */
    private boolean f24294X0;

    /* JADX INFO: renamed from: Y */
    private float f24295Y;

    /* JADX INFO: renamed from: Y0 */
    private boolean f24296Y0;

    /* JADX INFO: renamed from: Z */
    private float f24297Z;

    /* JADX INFO: renamed from: Z0 */
    private boolean f24298Z0;

    /* JADX INFO: renamed from: a0 */
    private C6313ji f24299a0;

    /* JADX INFO: renamed from: a1 */
    private boolean f24300a1;

    /* JADX INFO: renamed from: b0 */
    private ViewGroup f24301b0;

    /* JADX INFO: renamed from: c0 */
    private View f24302c0;

    /* JADX INFO: renamed from: d0 */
    private List f24303d0;

    /* JADX INFO: renamed from: e0 */
    private AdSpacesBean.RenderViewBean f24304e0;

    /* JADX INFO: renamed from: f0 */
    private List f24305f0;

    /* JADX INFO: renamed from: g0 */
    private AdSpacesBean.BuyerBean.ShakeViewBean f24306g0;

    /* JADX INFO: renamed from: h0 */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f24307h0;

    /* JADX INFO: renamed from: i0 */
    private C6636ui f24308i0;

    /* JADX INFO: renamed from: l0 */
    private AdSpacesBean.BuyerBean.DislikeConfigBean f24311l0;

    /* JADX INFO: renamed from: m0 */
    private AdSpacesBean.BuyerBean.DislikeConfigBean f24312m0;

    /* JADX INFO: renamed from: s0 */
    private InterfaceC6497pi f24318s0;

    /* JADX INFO: renamed from: u0 */
    private Boolean f24320u0;

    /* JADX INFO: renamed from: v0 */
    private long f24321v0;

    /* JADX INFO: renamed from: w0 */
    private int f24322w0;

    /* JADX INFO: renamed from: x0 */
    private int f24323x0;

    /* JADX INFO: renamed from: y0 */
    private boolean f24324y0;

    /* JADX INFO: renamed from: z0 */
    private boolean f24325z0;

    /* JADX INFO: renamed from: j0 */
    private String f24309j0 = null;

    /* JADX INFO: renamed from: k0 */
    private boolean f24310k0 = false;

    /* JADX INFO: renamed from: n0 */
    private float f24313n0 = 0.0f;

    /* JADX INFO: renamed from: o0 */
    private float f24314o0 = 0.0f;

    /* JADX INFO: renamed from: p0 */
    private float f24315p0 = 0.0f;

    /* JADX INFO: renamed from: q0 */
    private float f24316q0 = 0.0f;

    /* JADX INFO: renamed from: r0 */
    private String f24317r0 = null;

    /* JADX INFO: renamed from: t0 */
    private String f24319t0 = null;

    /* JADX INFO: renamed from: F0 */
    private String[] f24272F0 = new String[4];

    /* JADX INFO: renamed from: K0 */
    private String f24277K0 = "#00000000";

    /* JADX INFO: renamed from: T0 */
    private ViewTreeObserver.OnScrollChangedListener f24286T0 = new d();

    /* JADX INFO: renamed from: U0 */
    private ViewTreeObserver.OnScrollChangedListener f24288U0 = new f();

    /* JADX INFO: renamed from: com.beizi.fusion.h4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements DialogC6219g7.c {
        public a() {
        }

        @Override // com.beizi.fusion.DialogC6219g7.c
        /* JADX INFO: renamed from: a */
        public void mo21464a() {
            try {
                if (C6244h4.this.f23739d != null && C6244h4.this.f23739d.m23277z() != 2) {
                    C6244h4.this.f23739d.m23243a(C6244h4.this.mo20402x(), C6244h4.this.f24302c0);
                }
                C6244h4.this.m20863c0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6397mi {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6244h4.this.m21631U0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C6244h4.this.f24271E0 = true;
                C6244h4.this.f24272F0[0] = motionEvent.getX() + "";
                C6244h4.this.f24272F0[1] = motionEvent.getY() + "";
                C6244h4.this.f24272F0[2] = motionEvent.getRawX() + "";
                C6244h4.this.f24272F0[3] = motionEvent.getRawY() + "";
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements ViewTreeObserver.OnScrollChangedListener {
        public d() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6244h4.this.f24271E0 && !C6244h4.this.f24324y0 && !C6244h4.this.f24275I0 && System.currentTimeMillis() - C6244h4.this.f24273G0 >= C6244h4.this.f24267A0 && System.currentTimeMillis() - C6244h4.this.f24321v0 >= 50) {
                    C6244h4.this.f24321v0 = System.currentTimeMillis();
                    if (AbstractC6098bq.m20273a(C6244h4.this.f24302c0, 0.8d)) {
                        int[] iArr = new int[2];
                        if (C6244h4.this.f24302c0 != null) {
                            C6244h4.this.f24302c0.getLocationOnScreen(iArr);
                        }
                        if (iArr[1] > 0 && C6244h4.this.f24269C0 == 0) {
                            C6244h4.this.f24269C0 = iArr[1];
                        }
                        if (Math.abs(C6244h4.this.f24269C0 - iArr[1]) < C6244h4.this.f24268B0) {
                            return;
                        }
                        C6244h4 c6244h4 = C6244h4.this;
                        c6244h4.m21666a(c6244h4.f24272F0, 0);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24330a;

        public e(float[] fArr) {
            this.f24330a = fArr;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f24330a[0] = motionEvent.getX();
                    this.f24330a[1] = motionEvent.getY();
                    this.f24330a[2] = motionEvent.getRawX();
                    this.f24330a[3] = motionEvent.getRawY();
                    if (C6244h4.this.f24278L0) {
                        C6244h4 c6244h4 = C6244h4.this;
                        FrameLayout frameLayout = c6244h4.f24281O0;
                        ViewGroup viewGroup = C6244h4.this.f24301b0;
                        float[] fArr = this.f24330a;
                        C6244h4.this.m21666a(c6244h4.m21669a(frameLayout, viewGroup, fArr[0], fArr[1], fArr[2], fArr[3]), 0);
                    }
                }
                if (motionEvent.getAction() == 1 && C6244h4.this.f24279M0) {
                    C6244h4 c6244h42 = C6244h4.this;
                    FrameLayout frameLayout2 = c6244h42.f24281O0;
                    ViewGroup viewGroup2 = C6244h4.this.f24301b0;
                    float[] fArr2 = this.f24330a;
                    C6244h4.this.m21666a(c6244h42.m21669a(frameLayout2, viewGroup2, fArr2[0], fArr2[1], fArr2[2], fArr2[3]), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6244h4.this.f24278L0) {
                if (!C6244h4.this.f24279M0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements ViewTreeObserver.OnScrollChangedListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C6244h4.this.f24301b0 != null && System.currentTimeMillis() - C6244h4.this.f24282P0 >= 100) {
                    C6244h4.this.f24282P0 = System.currentTimeMillis();
                    int[] iArr = new int[2];
                    C6244h4.this.f24301b0.getLocationOnScreen(iArr);
                    if (iArr[1] < 0) {
                        C6244h4.this.f24301b0.getViewTreeObserver().removeOnScrollChangedListener(this);
                        if (C6244h4.this.f24281O0 == null || C6244h4.this.f24280N0 == null) {
                            return;
                        }
                        C6244h4.this.f24280N0.removeView(C6244h4.this.f24281O0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        String[] f24333a = new String[4];

        public g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ViewParent parent;
            try {
                if (motionEvent.getAction() == 0) {
                    if (C6244h4.this.f24278L0 || C6244h4.this.f24279M0) {
                        if (C6244h4.this.f24301b0 != null && (parent = C6244h4.this.f24301b0.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f24333a[0] = motionEvent.getX() + "";
                    this.f24333a[1] = motionEvent.getY() + "";
                    this.f24333a[2] = motionEvent.getRawX() + "";
                    this.f24333a[3] = motionEvent.getRawY() + "";
                    if (C6244h4.this.f24278L0) {
                        C6244h4.this.m21665a(this.f24333a);
                    }
                }
                if (motionEvent.getAction() == 1 && C6244h4.this.f24279M0) {
                    C6244h4.this.m21665a(this.f24333a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C6244h4.this.f24278L0) {
                if (!C6244h4.this.f24279M0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements InterfaceC6397mi {
        public h() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6244h4.this.m21631U0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f24336a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f24337b;

        /* JADX INFO: renamed from: com.beizi.fusion.h4$i$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BitmapDrawable f24339a;

            public a(BitmapDrawable bitmapDrawable) {
                this.f24339a = bitmapDrawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView;
                try {
                    BitmapDrawable bitmapDrawable = this.f24339a;
                    if (bitmapDrawable == null || (imageView = i.this.f24337b) == null) {
                        return;
                    }
                    imageView.setBackground(bitmapDrawable);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public i(Bitmap bitmap, ImageView imageView) {
            this.f24336a = bitmap;
            this.f24337b = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C6244h4.this.f24287U == null || this.f24336a == null) {
                    return;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6577sf.m24486a(C6244h4.this.f24287U, this.f24336a, 20.0f));
                if (C6244h4.this.f23727L != null) {
                    C6244h4.this.f23727L.post(new a(bitmapDrawable));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6098bq.m20272a(C6244h4.this.f24301b0) && !C6244h4.this.f24324y0) {
                    C6244h4.this.f23722G = 2;
                    if (C6244h4.this.f24318s0 != null) {
                        C6244h4.this.f24318s0.mo20578a(C6244h4.this.f23722G);
                    }
                    C6244h4.this.m21633V0();
                    C6244h4.this.m20811C0();
                    if (C6244h4.this.f24318s0 != null) {
                        C6244h4.this.f24318s0.mo20578a(C6244h4.this.f23722G);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k implements InterfaceC6441ni {
        public k() {
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        /* JADX INFO: renamed from: a */
        public void mo21436a(InterfaceC6497pi interfaceC6497pi) {
            Log.d("BeiZis", "showBeiZiNativeAd onAdLoaded()");
            C6244h4.this.f23745j = EnumC6102c2.ADLOAD;
            C6244h4.this.f24318s0 = interfaceC6497pi;
            C6244h4 c6244h4 = C6244h4.this;
            c6244h4.f24320u0 = Boolean.valueOf(c6244h4.f24299a0.m22520s());
            C6244h4 c6244h42 = C6244h4.this;
            c6244h42.f24284R0 = c6244h42.f24299a0.m22522u();
            if (C6244h4.this.f24299a0 != null) {
                C6244h4 c6244h43 = C6244h4.this;
                c6244h43.f23720E = c6244h43.f24299a0.m22510i();
                if (C6244h4.this.f23720E != null) {
                    C6244h4 c6244h44 = C6244h4.this;
                    c6244h44.f23721F = c6244h44.f23720E.m21445c();
                    if (C6244h4.this.f23721F != 0) {
                        C6244h4 c6244h45 = C6244h4.this;
                        c6244h45.f23722G = c6244h45.f23720E.m21449f() + 1;
                    }
                }
                C6244h4 c6244h46 = C6244h4.this;
                c6244h46.f23723H = c6244h46.f24299a0.m22514m();
            }
            if (C6244h4.this.f24284R0) {
                C6244h4 c6244h47 = C6244h4.this;
                c6244h47.f24285S0 = c6244h47.f24299a0.m22507f();
                C6244h4.this.f23737b.setIsCacheAd("1");
                if (C6244h4.this.f24285S0 > 0) {
                    C6244h4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6244h4.this.f24285S0));
                }
                C6244h4.this.m20822I0();
            }
            if (C6244h4.this.f24299a0.m22518q() != null) {
                try {
                    C6244h4 c6244h48 = C6244h4.this;
                    c6244h48.m20841a(Double.parseDouble(c6244h48.f24299a0.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6244h4.this.m20871g0();
            if (interfaceC6497pi == null) {
                C6244h4.this.m20842a(-991);
            } else {
                C6244h4.this.m21715f(interfaceC6497pi);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiNativeAd onAdFailed: " + i);
            C6244h4.this.m20854a(String.valueOf(i), i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l implements BZVideoView.InterfaceC6710i {
        public l() {
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20980a(int i, int i2) {
            C6244h4.this.m21654a(i, i2);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: b */
        public void mo20981b() {
            if (C6244h4.this.f24292W0) {
                return;
            }
            C6244h4.this.f24292W0 = true;
            C6244h4.this.mo20858b(0);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20979a() {
            if (C6244h4.this.f24300a1) {
                return;
            }
            C6244h4.this.f24300a1 = true;
            C6244h4.this.mo20858b(100);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6244h4.this.f24299a0.m22426a(C6244h4.this.f24304e0.getOptimizeSize(), C6244h4.this.f24290V0, C6244h4.this.f24301b0, C6244h4.this.f24304e0.getDirection());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n implements InterfaceC6397mi {

        /* JADX INFO: renamed from: a */
        boolean f24345a = false;

        public n() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            C6244h4.this.m21631U0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
            Log.d("BeiZis", "showBeiZiNativeAd onAdWillLeaveApplication");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o implements InterfaceC6552ri {
        public o() {
        }

        @Override // com.beizi.fusion.InterfaceC6552ri
        public void onAdShown() {
            Log.d("BeiZis", "showBeiZiNativeAd onAdShown()");
            C6244h4.this.f24273G0 = System.currentTimeMillis();
            C6244h4.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6244h4.this.f24284R0) {
                C6244h4.this.f23737b.setIsCacheAd("1");
                if (C6244h4.this.f24285S0 > 0) {
                    C6244h4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6244h4.this.f24285S0));
                }
                C6244h4.this.m20822I0();
            }
            if (C6244h4.this.f23739d != null && C6244h4.this.f23739d.m23277z() != 2) {
                C6244h4.this.f23739d.m23256d(C6244h4.this.mo20402x());
            }
            C6244h4.this.m20876j0();
            C6244h4.this.m20868e0();
            C6244h4.this.m20829M0();
            C6244h4.this.m21617N0();
            C6244h4.this.m21625R0();
            C6244h4.this.m21619O0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class q implements C6752x5.b {
        public q() {
        }

        @Override // com.beizi.fusion.C6752x5.b
        /* JADX INFO: renamed from: a */
        public void mo20978a(String str) {
            try {
                AbstractC6236go.m21587b(C6244h4.this.f24287U, C6244h4.this.f24319t0, Long.valueOf(System.currentTimeMillis()));
                C6244h4.this.f23737b.setComplain(str);
                C6244h4.this.m20822I0();
                C6244h4.this.m20866d0();
                C6244h4.this.m21696c1();
                if (C6244h4.this.f23739d != null && C6244h4.this.f23739d.m23277z() != 2) {
                    C6244h4.this.f23739d.m23243a(C6244h4.this.mo20402x(), C6244h4.this.f24302c0);
                }
                C6244h4.this.m20863c0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$r */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class r implements C6636ui.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24352a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f24353b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC6497pi f24354c;

        /* JADX INFO: renamed from: com.beizi.fusion.h4$r$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                C6244h4.this.m21631U0();
                C6244h4.this.m20811C0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
            }
        }

        public r(int i, int i2, InterfaceC6497pi interfaceC6497pi) {
            this.f24352a = i;
            this.f24353b = i2;
            this.f24354c = interfaceC6497pi;
        }

        @Override // com.beizi.fusion.C6636ui.b
        /* JADX INFO: renamed from: a */
        public void mo21437a() {
            try {
                if (AbstractC6098bq.m20272a(C6244h4.this.f24302c0) && !C6244h4.this.f24275I0) {
                    C6244h4.this.f24324y0 = true;
                    C6244h4.this.f24275I0 = true;
                    int[] iArr = new int[2];
                    C6244h4.this.f24302c0.getLocationOnScreen(iArr);
                    int[] iArrM24190b = AbstractC6555rl.m24190b(this.f24352a / 2, this.f24353b / 2);
                    if (this.f24354c != null && C6244h4.this.f24302c0 != null) {
                        C6244h4.this.m21627S0();
                        this.f24354c.mo20579a(C6244h4.this.f24302c0, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 2, new a());
                    }
                    if (!C6244h4.this.f24310k0 || C6244h4.this.f24307h0 == null) {
                        return;
                    }
                    C6244h4.this.f24310k0 = false;
                    C6244h4.this.f24308i0.m24764b(C6244h4.this.f24307h0);
                    AbstractC6236go.m21587b(C6244h4.this.f24287U, C6244h4.this.f24309j0, Long.valueOf(System.currentTimeMillis()));
                    C6613tn.m24669a().m24671a(C6244h4.this.f24309j0, System.currentTimeMillis());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$s */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class s implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f24357a;

        public s(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f24357a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6244h4.this.f24308i0.m24756a(this.f24357a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$t */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class t implements View.OnTouchListener {
        public t() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            C6244h4.this.f24313n0 = motionEvent.getX();
            C6244h4.this.f24314o0 = motionEvent.getY();
            C6244h4.this.f24315p0 = motionEvent.getRawX();
            C6244h4.this.f24316q0 = motionEvent.getRawY();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h4$u */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!C6244h4.this.m21637X0()) {
                C6244h4.this.m21712e1();
                return;
            }
            C6244h4.this.f24276J0 = false;
            C6244h4.this.m21666a(new String[]{String.valueOf(C6244h4.this.f24313n0), String.valueOf(C6244h4.this.f24314o0), String.valueOf(C6244h4.this.f24315p0), String.valueOf(C6244h4.this.f24316q0)}, 0);
        }
    }

    public C6244h4(Context context, String str, long j2, long j3, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, float f2, float f3) {
        this.f24287U = context;
        this.f24289V = str;
        this.f24291W = j2;
        this.f24293X = j3;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f24295Y = f2;
        this.f24297Z = f3;
        this.f24301b0 = new SplashContainer(context);
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public void m21617N0() {
        try {
            if (this.f24325z0 && this.f24301b0 != null && this.f24287U != null) {
                this.f24270D0 = new FrameLayout(this.f24287U);
                int width = this.f24301b0.getWidth();
                int height = this.f24301b0.getHeight();
                if (width <= 0) {
                    width = -1;
                }
                if (height <= 0) {
                    height = -1;
                }
                this.f24270D0.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                this.f24270D0.setBackgroundColor(Color.parseColor(this.f24277K0));
                this.f24301b0.addView(this.f24270D0);
                this.f24270D0.setOnTouchListener(new c());
                this.f24270D0.getViewTreeObserver().addOnScrollChangedListener(this.f24286T0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m21619O0() {
        Handler handler;
        try {
            int iM20877k = m20877k();
            if (iM20877k > 0 && (handler = this.f23727L) != null) {
                handler.postDelayed(new j(), iM20877k);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m21621P0() {
        ViewGroup viewGroup = this.f24301b0;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setOnTouchListener(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public void m21623Q0() {
        try {
            AdSpacesBean.ComplainBean complainBean = this.f24283Q0;
            if (complainBean != null && complainBean.getOpen() == 1) {
                C6752x5 c6752x5 = new C6752x5();
                c6752x5.m25695a(this.f24287U, this.f24301b0, "1");
                c6752x5.m25696a(new q());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public void m21625R0() {
        AdSpacesBean.BuyerBean buyerBean;
        AdSpacesBean.NativeOptimizeBean nativeOptimize;
        AdSpacesBean.NativeOptimizeClickAreaBean clickArea;
        try {
            if (this.f24301b0 != null && this.f24287U != null && (buyerBean = this.f23740e) != null) {
                if ((this.f24278L0 || this.f24279M0) && (nativeOptimize = buyerBean.getNativeOptimize()) != null && (clickArea = nativeOptimize.getClickArea()) != null && AbstractC6555rl.m24188a(clickArea.getRandomNum())) {
                    int reference = clickArea.getReference();
                    String width = clickArea.getWidth();
                    String height = clickArea.getHeight();
                    String horizontalSpace = clickArea.getHorizontalSpace();
                    String verticalSpace = clickArea.getVerticalSpace();
                    View rootView = this.f24301b0.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
                    this.f24280N0 = viewGroup;
                    if (viewGroup == null) {
                        return;
                    }
                    int iM25116j = AbstractC6670vo.m25116j(this.f24287U);
                    int iM25113g = AbstractC6670vo.m25113g(this.f24287U);
                    int width2 = this.f24301b0.getWidth();
                    int height2 = this.f24301b0.getHeight();
                    int[] iArr = new int[2];
                    this.f24301b0.getLocationOnScreen(iArr);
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
                    this.f24281O0 = new FrameLayout(this.f24287U);
                    this.f24281O0.setLayoutParams(new FrameLayout.LayoutParams(iM25116j, i4));
                    int iM21644a = m21644a(horizontalSpace, iM25116j, width2, i2);
                    int iM21675b = m21675b(verticalSpace, i4, height2, i3);
                    int iM25097a = AbstractC6670vo.m25097a(this.f24287U, 25.0f);
                    if (iM21675b > iM25097a) {
                        iM21675b -= iM25097a;
                    }
                    this.f24281O0.setX(iM21644a);
                    this.f24281O0.setY(iM21675b);
                    this.f24281O0.setBackgroundColor(Color.parseColor(this.f24277K0));
                    this.f24280N0.addView(this.f24281O0);
                    this.f24281O0.setOnTouchListener(new e(new float[4]));
                    this.f24301b0.getViewTreeObserver().addOnScrollChangedListener(this.f24288U0);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public void m21627S0() {
        C6636ui c6636ui;
        try {
            if (this.f23720E != null && (c6636ui = this.f24308i0) != null) {
                if (this.f24307h0 == null) {
                    c6636ui.m24751a(1.9d, 1.5d);
                }
                if (this.f23722G != 1) {
                    return;
                }
                double dM21442b = this.f23720E.m21442b();
                double dM21438a = this.f23720E.m21438a();
                double dM24765c = this.f24308i0.m24765c();
                double dM24768d = this.f24308i0.m24768d();
                if (dM21438a > 0.0d && dM24765c > 0.0d && dM24765c < dM21438a) {
                    this.f23722G = 2;
                } else if (dM21442b > 0.0d && dM24768d > 0.0d && dM24768d < dM21442b) {
                    this.f23722G = 2;
                }
                InterfaceC6497pi interfaceC6497pi = this.f24318s0;
                if (interfaceC6497pi != null) {
                    interfaceC6497pi.mo20578a(this.f23722G);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public void m21629T0() {
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfig = this.f23740e.getDislikeConfig();
        this.f24311l0 = dislikeConfig;
        if (dislikeConfig == null) {
            return;
        }
        String dislikeUuid = dislikeConfig.getDislikeUuid();
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBeanM21649a = m21649a(this.f24311l0.getOrderData(), this.f24299a0.m22501c());
        if (dislikeConfigBeanM21649a != null) {
            this.f24312m0 = dislikeConfigBeanM21649a;
            dislikeUuid = dislikeConfigBeanM21649a.getDislikeUuid();
        }
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setDislikeUuid(dislikeUuid);
            m20822I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public void m21631U0() {
        AdSpacesBean.BuyerBean buyerBean;
        Log.d("BeiZis", "showBeiZiNativeAd onAdWasClicked");
        this.f24324y0 = true;
        this.f24275I0 = false;
        this.f24276J0 = false;
        m21686b1();
        if (this.f23724I && (buyerBean = this.f23740e) != null) {
            this.f23737b.setCallBackStrategyUuid(buyerBean.getCallBackStrategyUuid());
            m20822I0();
        }
        m20856a0();
        m20845a(this.f24287U, this.f24301b0, this.f23723H);
        if (m20831O()) {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                this.f23739d.m23250b(mo20402x());
            }
            m20839Z();
            m20824J0();
            C6313ji c6313ji = this.f24299a0;
            if (c6313ji != null) {
                c6313ji.m22431y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public synchronized void m21633V0() {
        try {
            if (!this.f24275I0 && !this.f24324y0) {
                double width = this.f24301b0.getWidth();
                int[] iArr = {((int) (0.1d * width)) / 2, (int) (((double) this.f24301b0.getHeight()) * 0.8d)};
                int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (width * 0.9d)) / 2, AbstractC6670vo.m25097a(this.f24287U, 65.0f) / 2);
                m21666a(new String[]{String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1])}, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public boolean m21635W0() {
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean = this.f24312m0;
        if (dislikeConfigBean != null) {
            return dislikeConfigBean.getIsHide() == 0;
        }
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean2 = this.f24311l0;
        return dislikeConfigBean2 != null && dislikeConfigBean2.getIsHide() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public boolean m21637X0() {
        return this.f24276J0;
    }

    /* JADX INFO: renamed from: Y0 */
    private boolean m21639Y0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24306g0;
        if (shakeViewBean == null) {
            return false;
        }
        return AbstractC6555rl.m24188a(shakeViewBean.getRenderRate());
    }

    /* JADX INFO: renamed from: Z0 */
    private boolean m21641Z0() {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f24287U).longValue() < this.f24307h0.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m21672a1() {
        try {
            AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean = this.f24312m0;
            if (dislikeConfigBean != null) {
                return dislikeConfigBean.getIsShowDialog() == 1;
            }
            AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean2 = this.f24311l0;
            return dislikeConfigBean2 != null && dislikeConfigBean2.getIsShowDialog() == 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: b1 */
    private void m21686b1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        try {
            FrameLayout frameLayout3 = this.f24270D0;
            if (frameLayout3 != null && this.f24286T0 != null) {
                frameLayout3.getViewTreeObserver().removeOnScrollChangedListener(this.f24286T0);
            }
            ViewGroup viewGroup = this.f24301b0;
            if (viewGroup != null && (frameLayout2 = this.f24270D0) != null) {
                viewGroup.removeView(frameLayout2);
                this.f24270D0 = null;
            }
            ViewGroup viewGroup2 = this.f24301b0;
            if (viewGroup2 != null && this.f24288U0 != null) {
                viewGroup2.getViewTreeObserver().removeOnScrollChangedListener(this.f24288U0);
            }
            ViewGroup viewGroup3 = this.f24280N0;
            if (viewGroup3 == null || (frameLayout = this.f24281O0) == null) {
                return;
            }
            viewGroup3.removeView(frameLayout);
            this.f24281O0 = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public void m21696c1() {
        try {
            LinearLayout linearLayout = new LinearLayout(this.f24287U);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            ImageView imageView = new ImageView(this.f24287U);
            imageView.setImageResource(C5985R.drawable.beizi_icon_checkbox);
            imageView.setColorFilter(Color.parseColor("#000000"));
            linearLayout.addView(imageView);
            TextView textView = new TextView(this.f24287U);
            textView.setText("投诉成功，我们将重视您的反馈。");
            textView.setTextColor(Color.parseColor("#000000"));
            textView.setTextSize(2, 13.0f);
            textView.setGravity(17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 30, 0, 0);
            linearLayout.addView(textView, layoutParams);
            this.f24302c0.measure(0, 0);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f24302c0.getMeasuredWidth(), this.f24302c0.getMeasuredHeight());
            layoutParams2.gravity = 17;
            this.f24301b0.addView(linearLayout, layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX INFO: renamed from: d1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m21705d1() {
        int iM25097a;
        try {
            String strMo20621q = this.f24318s0.mo20621q();
            if (TextUtils.isEmpty(strMo20621q)) {
                return;
            }
            String strMo20611g = this.f24318s0.mo20611g();
            this.f24290V0 = new BZVideoView(this.f24287U);
            boolean zMo20612h = this.f24318s0.mo20612h();
            this.f24290V0.setPlayProgressCallback(new l());
            this.f24290V0.initVideoResource(strMo20621q, strMo20611g, zMo20612h);
            int iM25097a2 = AbstractC6670vo.m25097a(this.f24287U, this.f24295Y);
            float f2 = this.f24297Z;
            if (f2 > 0.0f) {
                iM25097a = AbstractC6670vo.m25097a(this.f24287U, f2);
            } else {
                InterfaceC6497pi interfaceC6497pi = this.f24318s0;
                if (interfaceC6497pi != null) {
                    float fMo20617m = (float) ((((double) interfaceC6497pi.mo20617m()) * 1.0d) / ((double) this.f24318s0.mo20619o()));
                    if (fMo20617m <= 1.0f) {
                        fMo20617m = 1.7f;
                    }
                    iM25097a = (int) (iM25097a2 / fMo20617m);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM25097a2, iM25097a);
            ViewGroup viewGroup = this.f24301b0;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                this.f24301b0.setLayoutParams(layoutParams);
                this.f24301b0.setBackgroundColor(Color.parseColor("#000000"));
                this.f24301b0.addView(this.f24290V0, layoutParams);
                m21663a(this.f24318s0);
                m21623Q0();
                m21708e(this.f24318s0);
                m21664a(this.f24318s0, iM25097a2, iM25097a, 0);
                m21629T0();
                if (m21635W0()) {
                    m21683b(this.f24318s0);
                }
                ViewGroup viewGroup2 = this.f24301b0;
                this.f24302c0 = viewGroup2;
                C6636ui c6636ui = this.f24308i0;
                if (c6636ui != null) {
                    c6636ui.m24753a(viewGroup2);
                }
            }
            C6313ji c6313ji = this.f24299a0;
            if (c6313ji != null && this.f24304e0 != null) {
                c6313ji.m22428a(this.f24305f0);
                this.f24299a0.m22429b(this.f24304e0.getOptimizePercent());
                AbstractC6396mh.m23008a("BeiZis", "percent = " + this.f24304e0.getOptimizePercent());
                this.f24301b0.post(new m());
            }
            m21702d(this.f24318s0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public void m21712e1() {
        try {
            if (m21672a1()) {
                DialogC6219g7.a aVar = new DialogC6219g7.a(this.f24287U);
                aVar.m21456a(new a());
                aVar.m21457a().show();
            } else {
                AbstractC6426n3 abstractC6426n3 = this.f23739d;
                if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                    this.f23739d.m23243a(mo20402x(), this.f24302c0);
                }
                m20863c0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        this.f24306g0 = shakeView;
        if (shakeView != null) {
            this.f24307h0 = shakeView.getCoolShakeView();
        }
        this.f24309j0 = "cool_" + this.f23744i;
        this.f24317r0 = "dl_cool_" + this.f23744i;
        if (this.f24295Y <= 0.0f) {
            this.f24295Y = AbstractC6670vo.m25115i(this.f24287U);
        }
        if (this.f24297Z <= 0.0f) {
            this.f24297Z = 0.0f;
        }
        C6313ji c6313ji = new C6313ji(this.f24287U, this.f23744i, 3, new k());
        this.f24299a0 = c6313ji;
        c6313ji.m22500b(true);
        try {
            this.f24299a0.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f24299a0.m22490a((int) this.f24291W);
        this.f24299a0.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f24299a0.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f24299a0.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f24299a0.m22503c(abstractC6426n32.m23276y());
            this.f24299a0.m22505d(this.f23739d.m23274v());
        }
        this.f24299a0.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00af, code lost:
    
        r7.f23725J = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r4.getRate()));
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
        this.f24283Q0 = this.f23740e.getComplain();
        this.f24319t0 = "complain_config_" + this.f23744i;
        AdSpacesBean.NativeOptimizeBean nativeOptimize = this.f23740e.getNativeOptimize();
        if (nativeOptimize != null) {
            this.f24274H0 = nativeOptimize.getNativeUuid();
            AdSpacesBean.NativeOptimizeAdSlideBean adSlide = nativeOptimize.getAdSlide();
            if (adSlide != null) {
                this.f24325z0 = AbstractC6555rl.m24188a(adSlide.getRandomNum());
                this.f24267A0 = adSlide.getNeedTime();
                this.f24268B0 = adSlide.getDistance();
            }
            this.f24276J0 = AbstractC6555rl.m24188a(nativeOptimize.getCloseClickNum());
            this.f24278L0 = AbstractC6555rl.m24188a(nativeOptimize.getTouchDownNum());
            this.f24279M0 = AbstractC6555rl.m24188a(nativeOptimize.getHoldSlideNum());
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
        List<AdSpacesBean.RenderViewBean> renderView = this.f23740e.getRenderView();
        this.f24303d0 = renderView;
        if (renderView != null && renderView.size() > 0) {
            AdSpacesBean.RenderViewBean renderViewBean = (AdSpacesBean.RenderViewBean) this.f24303d0.get(0);
            this.f24304e0 = renderViewBean;
            this.f24305f0 = AbstractC6385m6.m22988a(renderViewBean.getDpLinkUrlList());
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f24287U, this.f23743h);
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f24293X);
        long j2 = this.f24293X;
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
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f24308i0) == null) {
                return;
            }
            c6636ui.m24772g();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji == null) {
            return false;
        }
        return c6313ji.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: T */
    public void mo20834T() {
        try {
            BZVideoView bZVideoView = this.f24290V0;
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
            C6636ui c6636ui = this.f24308i0;
            if (c6636ui != null) {
                c6636ui.m24772g();
            }
            BZVideoView bZVideoView = this.f24290V0;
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
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f24308i0) == null) {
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
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji == null) {
            return null;
        }
        return c6313ji.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji == null) {
            return null;
        }
        return c6313ji.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: r */
    public View mo20888r() {
        return this.f24302c0;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji == null) {
            return null;
        }
        return c6313ji.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f24299a0 == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6497pi interfaceC6497pi = this.f24318s0;
        if (interfaceC6497pi != null) {
            interfaceC6497pi.destroy();
        }
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji != null) {
            c6313ji.m22489a();
        }
        C6636ui c6636ui = this.f24308i0;
        if (c6636ui != null) {
            c6636ui.m24773h();
        }
        m21686b1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m21708e(InterfaceC6497pi interfaceC6497pi) {
        View viewM24492a;
        if (interfaceC6497pi == null) {
            return;
        }
        try {
            if (interfaceC6497pi.mo20620p() == null || (viewM24492a = AbstractC6580si.m24492a(this.f24287U, interfaceC6497pi)) == null) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((this.f24301b0.getLayoutParams().width * 2) / 3, -2);
            layoutParams.gravity = 83;
            this.f24301b0.addView(viewM24492a, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m21715f(InterfaceC6497pi interfaceC6497pi) {
        if (interfaceC6497pi == null) {
            m20842a(-991);
            return;
        }
        if (TextUtils.isEmpty(interfaceC6497pi.mo20621q())) {
            ArrayList arrayListMo20614j = this.f24318s0.mo20614j();
            if (arrayListMo20614j != null && arrayListMo20614j.size() != 0) {
                m21693c((String) arrayListMo20614j.get(0));
            } else {
                Log.d("BeiZis", "showBeiZiNativeAd imageUrls address is null");
                m20842a(-991);
                return;
            }
        } else {
            m21705d1();
        }
        InterfaceC6497pi interfaceC6497pi2 = this.f24318s0;
        if (interfaceC6497pi2 != null) {
            interfaceC6497pi2.mo20578a(this.f23722G);
        }
        if (!this.f24278L0 && !this.f24279M0) {
            AbstractC6580si.m24495a(interfaceC6497pi, this.f24301b0, new n());
        } else {
            m21621P0();
        }
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji != null) {
            c6313ji.m22427a(this.f24301b0, new o());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m21692c(InterfaceC6497pi interfaceC6497pi) {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", mo20402x() + " NativeAdWorker:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            if (this.f24302c0 != null) {
                this.f23739d.m23251b(mo20402x(), this.f24302c0);
                return;
            } else {
                this.f23739d.m23233a(10140);
                return;
            }
        }
        if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m21702d(InterfaceC6497pi interfaceC6497pi) {
        if (m20837W()) {
            m21692c(interfaceC6497pi);
        } else {
            m20808A();
        }
    }

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m21678b(List list, String str) {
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

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6313ji c6313ji = this.f24299a0;
            if (c6313ji == null) {
                return;
            }
            c6313ji.m22499b(map);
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
    private void m21682b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            shakeViewBean = this.f24306g0;
        }
        int regulatoryAngle = shakeViewBean.getRegulatoryAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        C6636ui c6636ui = this.f24308i0;
        if (c6636ui != null) {
            c6636ui.m24763b(regulatoryAngle);
            this.f24308i0.m24770d(isUnidirection);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f24308i0.m24750a(c6217g5.m21442b());
            }
        }
        if (this.f24307h0 == null) {
            this.f24310k0 = true;
            this.f24308i0.m24756a(shakeViewBean);
        } else if (m21668a(shakeViewBean)) {
            this.f24308i0.m24764b(this.f24307h0);
        } else if (m21641Z0()) {
            this.f24308i0.m24764b(this.f24307h0);
        } else {
            this.f24310k0 = true;
            this.f24308i0.m24756a(shakeViewBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21663a(InterfaceC6497pi interfaceC6497pi) {
        try {
            LinearLayout linearLayout = new LinearLayout(this.f24287U);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this.f24287U, interfaceC6497pi.mo20618n());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this.f24287U, interfaceC6497pi.mo20576a());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            this.f24301b0.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            int iM25097a = AbstractC6670vo.m25097a(this.f24287U, 12.0f);
            layoutParams2.setMargins(0, 0, iM25097a, iM25097a);
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m21693c(String str) {
        ImageView imageView = new ImageView(this.f24287U);
        imageView.setVisibility(0);
        C6549rf.m24132a((Context) null).m24138a(str, new p(imageView));
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6313ji c6313ji = this.f24299a0;
            if (c6313ji == null) {
                return;
            }
            c6313ji.m22495a(map);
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
    /* JADX INFO: renamed from: b */
    public void m21683b(InterfaceC6497pi interfaceC6497pi) {
        ImageView imageView = new ImageView(this.f24287U);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(85, 85);
        imageView.setPadding(25, 15, 15, 25);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(0);
        imageView.setImageResource(C5985R.drawable.beizi_close);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(85, 85);
        layoutParams2.gravity = 5;
        this.f24301b0.addView(imageView, layoutParams2);
        imageView.setOnTouchListener(new t());
        imageView.setOnClickListener(new u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21664a(InterfaceC6497pi interfaceC6497pi, int i2, int i3, int i4) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (!m20832P() && !C6508q1.m23854i().m23881v() && m21639Y0()) {
                if (this.f24308i0 == null) {
                    this.f24308i0 = new C6636ui(this.f24287U);
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24306g0;
                if (shakeViewBean == null || this.f24308i0 == null || shakeViewBean.getPosition() == null) {
                    return;
                }
                String shakeViewUuid = this.f24306g0.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM21678b = m21678b(this.f24306g0.getOrderData(), this.f24299a0.m22501c());
                if (orderDataShakeViewBeanM21678b == null || orderDataShakeViewBeanM21678b.getShakeView() == null) {
                    shakeView = null;
                } else {
                    shakeView = orderDataShakeViewBeanM21678b.getShakeView();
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
                this.f24308i0.m24758a(this.f24320u0);
                View viewM24748a = this.f24308i0.m24748a(AbstractC6670vo.m25103b(this.f24287U, i2), AbstractC6670vo.m25103b(this.f24287U, i3), this.f24306g0.getPosition());
                if (viewM24748a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM24748a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        if (this.f24290V0 != null) {
                            layoutParams2.gravity = 17;
                        } else {
                            layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                            layoutParams2.topMargin = marginLayoutParams.topMargin;
                        }
                        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f24306g0;
                        if (shakeViewBean2 != null && shakeViewBean2.getIsHideAnim() == 0) {
                            this.f24301b0.addView(viewM24748a, layoutParams2);
                        }
                    }
                }
                m21682b(shakeView);
                this.f24308i0.m24757a(new r(i2, i3, interfaceC6497pi));
                AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f24307h0;
                if (coolShakeViewBean != null) {
                    this.f24308i0.m24755a(coolShakeViewBean, this.f24309j0);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private int m21675b(String str, int i2, int i3, int i4) {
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

    /* JADX INFO: renamed from: com.beizi.fusion.h4$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class p implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f24348a;

        /* JADX INFO: renamed from: com.beizi.fusion.h4$p$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C6313ji c6313ji = C6244h4.this.f24299a0;
                int optimizeSize = C6244h4.this.f24304e0.getOptimizeSize();
                p pVar = p.this;
                c6313ji.m22426a(optimizeSize, pVar.f24348a, C6244h4.this.f24301b0, C6244h4.this.f24304e0.getDirection());
            }
        }

        public p(ImageView imageView) {
            this.f24348a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            ViewGroup.LayoutParams layoutParams;
            try {
                Log.d("BeiZis", "showBeiZiNativeAd onBitmapLoaded");
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float f = (float) ((((double) width) * 1.0d) / ((double) height));
                int iM25097a = AbstractC6670vo.m25097a(C6244h4.this.f24287U, C6244h4.this.f24295Y);
                int iM25097a2 = C6244h4.this.f24297Z > 0.0f ? AbstractC6670vo.m25097a(C6244h4.this.f24287U, C6244h4.this.f24297Z) : (int) (iM25097a / f);
                ImageView imageView = this.f24348a;
                if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
                    layoutParams.width = iM25097a;
                    layoutParams.height = iM25097a2;
                    this.f24348a.setLayoutParams(layoutParams);
                }
                ImageView imageView2 = this.f24348a;
                if (imageView2 != null) {
                    C6244h4.this.m21655a(iM25097a, iM25097a2, f, bitmap, imageView2);
                    this.f24348a.setImageBitmap(bitmap);
                }
                C6244h4.this.f24322w0 = iM25097a;
                C6244h4.this.f24323x0 = iM25097a2;
                if (C6244h4.this.f24323x0 < 0) {
                    C6244h4.this.f24323x0 = height;
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM25097a, iM25097a2);
                if (C6244h4.this.f24301b0 != null) {
                    C6244h4.this.f24301b0.removeAllViews();
                    C6244h4.this.f24301b0.setLayoutParams(layoutParams2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("mNativeAd != null ? ");
                    sb.append(C6244h4.this.f24299a0 != null);
                    sb.append(",renderViewBean != null ? ");
                    sb.append(C6244h4.this.f24304e0 != null);
                    AbstractC6396mh.m23008a("BeiZis", sb.toString());
                    C6244h4.this.f24301b0.addView(this.f24348a, layoutParams2);
                    C6244h4 c6244h4 = C6244h4.this;
                    c6244h4.m21663a(c6244h4.f24318s0);
                    C6244h4.this.m21623Q0();
                    C6244h4 c6244h42 = C6244h4.this;
                    c6244h42.m21708e(c6244h42.f24318s0);
                    C6244h4 c6244h43 = C6244h4.this;
                    c6244h43.m21664a(c6244h43.f24318s0, iM25097a, iM25097a2, bitmap.getHeight());
                    C6244h4.this.m21629T0();
                    if (C6244h4.this.m21635W0()) {
                        C6244h4 c6244h44 = C6244h4.this;
                        c6244h44.m21683b(c6244h44.f24318s0);
                    }
                    C6244h4 c6244h45 = C6244h4.this;
                    c6244h45.f24302c0 = c6244h45.f24301b0;
                    if (C6244h4.this.f24308i0 != null) {
                        C6244h4.this.f24308i0.m24753a(C6244h4.this.f24302c0);
                    }
                }
                if (C6244h4.this.f24299a0 != null && C6244h4.this.f24304e0 != null) {
                    C6244h4.this.f24299a0.m22428a(C6244h4.this.f24305f0);
                    C6244h4.this.f24299a0.m22429b(C6244h4.this.f24304e0.getOptimizePercent());
                    AbstractC6396mh.m23008a("BeiZis", "percent = " + C6244h4.this.f24304e0.getOptimizePercent());
                    C6244h4.this.f24301b0.post(new a());
                }
                C6244h4 c6244h46 = C6244h4.this;
                c6244h46.m21702d(c6244h46.f24318s0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            Log.d("BeiZis", "showBeiZiNativeAd onBitmapLoadFailed");
            C6244h4.this.m20854a("sdk custom error ".concat("onBitmapLoadFailed"), 99991);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: b */
    public void mo20858b(int i2) {
        C6313ji c6313ji = this.f24299a0;
        if (c6313ji == null) {
            return;
        }
        c6313ji.m22491a(this.f24301b0, i2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m21668a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f24287U, this.f24309j0, (Object) 0L)).longValue();
        if (jLongValue != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (jCurrentTimeMillis < this.f24307h0.getCoolTime()) {
                new Handler().postDelayed(new s(shakeViewBean), this.f24307h0.getCoolTime() - jCurrentTimeMillis);
                return true;
            }
            C6613tn.m24669a().m24672b(this.f24309j0);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.DislikeConfigBean m21649a(List list, String str) {
        AdSpacesBean.BuyerBean.DislikeConfigBean dislike;
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataDislikeConfigBean orderDataDislikeConfigBean = (AdSpacesBean.BuyerBean.OrderDataDislikeConfigBean) it.next();
                List<String> orderList = orderDataDislikeConfigBean.getOrderList();
                if (orderList != null && orderList.contains(str) && (dislike = orderDataDislikeConfigBean.getDislike()) != null) {
                    return dislike;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21666a(String[] strArr, int i2) {
        View view;
        try {
            m21686b1();
            if (this.f24318s0 != null && this.f24302c0 != null && !this.f24275I0 && !this.f24324y0) {
                this.f24324y0 = true;
                this.f24275I0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f24274H0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f24318s0;
                if (interfaceC6497pi == null || (view = this.f24302c0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(view, strArr[0], strArr[1], strArr[2], strArr[3], 0, new b());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m21644a(String str, int i2, int i3, int i4) {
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
    public String[] m21669a(View view, View view2, float f2, float f3, float f4, float f5) {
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
    public void m21665a(String[] strArr) {
        View view;
        try {
            m21686b1();
            if (this.f24318s0 != null && this.f24302c0 != null && !this.f24275I0) {
                this.f24324y0 = true;
                this.f24275I0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f24274H0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f24318s0;
                if (interfaceC6497pi == null || (view = this.f24302c0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(view, strArr[0], strArr[1], strArr[2], strArr[3], 0, new h());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21655a(int i2, int i3, float f2, Bitmap bitmap, ImageView imageView) {
        try {
            float fAbs = Math.abs(((float) ((((double) i2) * 1.0d) / ((double) i3))) - f2);
            if (fAbs > 0.15f) {
                C6750x3.m25674c().m25679e().execute(new i(bitmap, imageView));
            } else if (imageView != null) {
                if (fAbs > 0.1d) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21654a(int i2, int i3) {
        double d2 = i3;
        double d3 = i2;
        if (d2 >= 0.25d * d3 && !this.f24294X0) {
            this.f24294X0 = true;
            mo20858b(25);
        }
        if (d2 >= 0.5d * d3 && !this.f24296Y0) {
            this.f24296Y0 = true;
            mo20858b(50);
        }
        if (d2 < d3 * 0.75d || this.f24298Z0) {
            return;
        }
        this.f24298Z0 = true;
        mo20858b(75);
    }
}
