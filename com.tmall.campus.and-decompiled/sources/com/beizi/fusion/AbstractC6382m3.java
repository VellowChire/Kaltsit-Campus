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
import android.widget.TextView;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6636ui;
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

/* JADX INFO: renamed from: com.beizi.fusion.m3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6382m3 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: A0 */
    protected int f25082A0;

    /* JADX INFO: renamed from: B0 */
    protected int f25083B0;

    /* JADX INFO: renamed from: C0 */
    private boolean f25084C0;

    /* JADX INFO: renamed from: D0 */
    private boolean f25085D0;

    /* JADX INFO: renamed from: E0 */
    private long f25086E0;

    /* JADX INFO: renamed from: F0 */
    private int f25087F0;

    /* JADX INFO: renamed from: G0 */
    private int f25088G0;

    /* JADX INFO: renamed from: H0 */
    private FrameLayout f25089H0;

    /* JADX INFO: renamed from: I0 */
    private boolean f25090I0;

    /* JADX INFO: renamed from: K0 */
    private long f25092K0;

    /* JADX INFO: renamed from: L0 */
    private String f25093L0;

    /* JADX INFO: renamed from: M0 */
    private boolean f25094M0;

    /* JADX INFO: renamed from: N0 */
    protected boolean f25095N0;

    /* JADX INFO: renamed from: P0 */
    private boolean f25097P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f25098Q0;

    /* JADX INFO: renamed from: R0 */
    private ViewGroup f25099R0;

    /* JADX INFO: renamed from: S0 */
    private FrameLayout f25100S0;

    /* JADX INFO: renamed from: T0 */
    private long f25101T0;

    /* JADX INFO: renamed from: U */
    protected Context f25102U;

    /* JADX INFO: renamed from: U0 */
    protected BZVideoView f25103U0;

    /* JADX INFO: renamed from: V */
    protected String f25104V;

    /* JADX INFO: renamed from: V0 */
    protected String f25105V0;

    /* JADX INFO: renamed from: W */
    protected long f25106W;

    /* JADX INFO: renamed from: X */
    protected long f25108X;

    /* JADX INFO: renamed from: Y */
    protected float f25110Y;

    /* JADX INFO: renamed from: Y0 */
    protected boolean f25111Y0;

    /* JADX INFO: renamed from: Z */
    protected float f25112Z;

    /* JADX INFO: renamed from: Z0 */
    private boolean f25113Z0;

    /* JADX INFO: renamed from: a0 */
    protected ViewGroup f25114a0;

    /* JADX INFO: renamed from: a1 */
    private boolean f25115a1;

    /* JADX INFO: renamed from: b0 */
    protected View f25116b0;

    /* JADX INFO: renamed from: b1 */
    private boolean f25117b1;

    /* JADX INFO: renamed from: c0 */
    protected List f25118c0;

    /* JADX INFO: renamed from: c1 */
    protected boolean f25119c1;

    /* JADX INFO: renamed from: d0 */
    protected AdSpacesBean.RenderViewBean f25120d0;

    /* JADX INFO: renamed from: e0 */
    protected List f25121e0;

    /* JADX INFO: renamed from: f0 */
    protected AdSpacesBean.BuyerBean.ShakeViewBean f25122f0;

    /* JADX INFO: renamed from: g0 */
    protected AdSpacesBean.BuyerBean.CoolShakeViewBean f25123g0;

    /* JADX INFO: renamed from: h0 */
    protected C6636ui f25124h0;

    /* JADX INFO: renamed from: k0 */
    protected AdSpacesBean.BuyerBean.DislikeConfigBean f25127k0;

    /* JADX INFO: renamed from: l0 */
    protected AdSpacesBean.BuyerBean.DislikeConfigBean f25128l0;

    /* JADX INFO: renamed from: r0 */
    protected InterfaceC6497pi f25134r0;

    /* JADX INFO: renamed from: s0 */
    protected C6420mp f25135s0;

    /* JADX INFO: renamed from: t0 */
    protected View f25136t0;

    /* JADX INFO: renamed from: u0 */
    protected AdSpacesBean.ComplainBean f25137u0;

    /* JADX INFO: renamed from: w0 */
    protected Boolean f25139w0;

    /* JADX INFO: renamed from: x0 */
    private boolean f25140x0;

    /* JADX INFO: renamed from: y0 */
    private long f25141y0;

    /* JADX INFO: renamed from: z0 */
    private long f25142z0;

    /* JADX INFO: renamed from: i0 */
    protected String f25125i0 = null;

    /* JADX INFO: renamed from: j0 */
    protected boolean f25126j0 = false;

    /* JADX INFO: renamed from: m0 */
    protected float f25129m0 = 0.0f;

    /* JADX INFO: renamed from: n0 */
    protected float f25130n0 = 0.0f;

    /* JADX INFO: renamed from: o0 */
    protected float f25131o0 = 0.0f;

    /* JADX INFO: renamed from: p0 */
    protected float f25132p0 = 0.0f;

    /* JADX INFO: renamed from: q0 */
    protected String f25133q0 = null;

    /* JADX INFO: renamed from: v0 */
    protected String f25138v0 = null;

    /* JADX INFO: renamed from: J0 */
    private String[] f25091J0 = new String[4];

    /* JADX INFO: renamed from: O0 */
    private String f25096O0 = "#00000000";

    /* JADX INFO: renamed from: W0 */
    private ViewTreeObserver.OnScrollChangedListener f25107W0 = new b();

    /* JADX INFO: renamed from: X0 */
    private ViewTreeObserver.OnScrollChangedListener f25109X0 = new d();

    /* JADX INFO: renamed from: com.beizi.fusion.m3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                AbstractC6382m3.this.f25090I0 = true;
                AbstractC6382m3.this.f25091J0[0] = motionEvent.getX() + "";
                AbstractC6382m3.this.f25091J0[1] = motionEvent.getY() + "";
                AbstractC6382m3.this.f25091J0[2] = motionEvent.getRawX() + "";
                AbstractC6382m3.this.f25091J0[3] = motionEvent.getRawY() + "";
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ViewTreeObserver.OnScrollChangedListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (AbstractC6382m3.this.f25090I0 && !AbstractC6382m3.this.f25084C0 && !AbstractC6382m3.this.f25094M0 && System.currentTimeMillis() - AbstractC6382m3.this.f25092K0 >= AbstractC6382m3.this.f25086E0 && System.currentTimeMillis() - AbstractC6382m3.this.f25142z0 >= 50) {
                    AbstractC6382m3.this.f25142z0 = System.currentTimeMillis();
                    if (AbstractC6098bq.m20273a(AbstractC6382m3.this.f25116b0, 0.8d)) {
                        int[] iArr = new int[2];
                        View view = AbstractC6382m3.this.f25116b0;
                        if (view != null) {
                            view.getLocationOnScreen(iArr);
                        }
                        if (iArr[1] > 0 && AbstractC6382m3.this.f25088G0 == 0) {
                            AbstractC6382m3.this.f25088G0 = iArr[1];
                        }
                        if (Math.abs(AbstractC6382m3.this.f25088G0 - iArr[1]) < AbstractC6382m3.this.f25087F0) {
                            return;
                        }
                        AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
                        abstractC6382m3.m22983a(abstractC6382m3.f25091J0, 0);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f25145a;

        public c(float[] fArr) {
            this.f25145a = fArr;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f25145a[0] = motionEvent.getX();
                    this.f25145a[1] = motionEvent.getY();
                    this.f25145a[2] = motionEvent.getRawX();
                    this.f25145a[3] = motionEvent.getRawY();
                    if (AbstractC6382m3.this.f25097P0) {
                        AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
                        FrameLayout frameLayout = abstractC6382m3.f25100S0;
                        ViewGroup viewGroup = AbstractC6382m3.this.f25114a0;
                        float[] fArr = this.f25145a;
                        AbstractC6382m3.this.m22983a(abstractC6382m3.m22935a(frameLayout, viewGroup, fArr[0], fArr[1], fArr[2], fArr[3]), 0);
                    }
                }
                if (motionEvent.getAction() == 1 && AbstractC6382m3.this.f25098Q0) {
                    AbstractC6382m3 abstractC6382m32 = AbstractC6382m3.this;
                    FrameLayout frameLayout2 = abstractC6382m32.f25100S0;
                    ViewGroup viewGroup2 = AbstractC6382m3.this.f25114a0;
                    float[] fArr2 = this.f25145a;
                    AbstractC6382m3.this.m22983a(abstractC6382m32.m22935a(frameLayout2, viewGroup2, fArr2[0], fArr2[1], fArr2[2], fArr2[3]), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!AbstractC6382m3.this.f25097P0) {
                if (!AbstractC6382m3.this.f25098Q0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements ViewTreeObserver.OnScrollChangedListener {
        public d() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (AbstractC6382m3.this.f25114a0 != null && System.currentTimeMillis() - AbstractC6382m3.this.f25101T0 >= 50) {
                    AbstractC6382m3.this.f25101T0 = System.currentTimeMillis();
                    int[] iArr = new int[2];
                    AbstractC6382m3.this.f25114a0.getLocationOnScreen(iArr);
                    if (iArr[1] < 0) {
                        AbstractC6382m3.this.f25114a0.getViewTreeObserver().removeOnScrollChangedListener(this);
                        if (AbstractC6382m3.this.f25100S0 == null || AbstractC6382m3.this.f25099R0 == null) {
                            return;
                        }
                        AbstractC6382m3.this.f25099R0.removeView(AbstractC6382m3.this.f25100S0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        String[] f25148a = new String[4];

        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ViewParent parent;
            try {
                if (motionEvent.getAction() == 0) {
                    if (AbstractC6382m3.this.f25097P0 || AbstractC6382m3.this.f25098Q0) {
                        ViewGroup viewGroup = AbstractC6382m3.this.f25114a0;
                        if (viewGroup != null && (parent = viewGroup.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f25148a[0] = motionEvent.getX() + "";
                    this.f25148a[1] = motionEvent.getY() + "";
                    this.f25148a[2] = motionEvent.getRawX() + "";
                    this.f25148a[3] = motionEvent.getRawY() + "";
                    if (AbstractC6382m3.this.f25097P0) {
                        AbstractC6382m3.this.m22931a(this.f25148a);
                    }
                }
                if (motionEvent.getAction() == 1 && AbstractC6382m3.this.f25098Q0) {
                    AbstractC6382m3.this.m22931a(this.f25148a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!AbstractC6382m3.this.f25097P0) {
                if (!AbstractC6382m3.this.f25098Q0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements InterfaceC6397mi {
        public f() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            AbstractC6382m3.this.m22914T0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f25151a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f25152b;

        /* JADX INFO: renamed from: com.beizi.fusion.m3$g$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BitmapDrawable f25154a;

            public a(BitmapDrawable bitmapDrawable) {
                this.f25154a = bitmapDrawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView;
                try {
                    BitmapDrawable bitmapDrawable = this.f25154a;
                    if (bitmapDrawable == null || (imageView = g.this.f25152b) == null) {
                        return;
                    }
                    imageView.setBackground(bitmapDrawable);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public g(Bitmap bitmap, ImageView imageView) {
            this.f25151a = bitmap;
            this.f25152b = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap;
            try {
                Context context = AbstractC6382m3.this.f25102U;
                if (context == null || (bitmap = this.f25151a) == null) {
                    return;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6577sf.m24486a(context, bitmap, 20.0f));
                if (AbstractC6382m3.this.f23727L != null) {
                    AbstractC6382m3.this.f23727L.post(new a(bitmapDrawable));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6098bq.m20272a(AbstractC6382m3.this.f25114a0) && !AbstractC6382m3.this.f25084C0) {
                    AbstractC6382m3.this.f23722G = 2;
                    AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
                    InterfaceC6497pi interfaceC6497pi = abstractC6382m3.f25134r0;
                    if (interfaceC6497pi != null) {
                        interfaceC6497pi.mo20578a(abstractC6382m3.f23722G);
                    }
                    AbstractC6382m3.this.m22916U0();
                    AbstractC6382m3.this.m20811C0();
                    AbstractC6382m3 abstractC6382m32 = AbstractC6382m3.this;
                    InterfaceC6497pi interfaceC6497pi2 = abstractC6382m32.f25134r0;
                    if (interfaceC6497pi2 != null) {
                        interfaceC6497pi2.mo20578a(abstractC6382m32.f23722G);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements InterfaceC6441ni {
        public i() {
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        /* JADX INFO: renamed from: a */
        public void mo21436a(InterfaceC6497pi interfaceC6497pi) {
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdLoaded()");
            AbstractC6382m3.this.f23745j = EnumC6102c2.ADLOAD;
            AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
            abstractC6382m3.f25139w0 = Boolean.valueOf(abstractC6382m3.f25135s0.m22520s());
            AbstractC6382m3 abstractC6382m32 = AbstractC6382m3.this;
            abstractC6382m32.f25140x0 = abstractC6382m32.f25135s0.m22522u();
            AbstractC6382m3 abstractC6382m33 = AbstractC6382m3.this;
            C6420mp c6420mp = abstractC6382m33.f25135s0;
            if (c6420mp != null) {
                abstractC6382m33.f23720E = c6420mp.m22510i();
                if (AbstractC6382m3.this.f23720E != null) {
                    AbstractC6382m3 abstractC6382m34 = AbstractC6382m3.this;
                    abstractC6382m34.f23721F = abstractC6382m34.f23720E.m21445c();
                    if (AbstractC6382m3.this.f23721F != 0) {
                        AbstractC6382m3 abstractC6382m35 = AbstractC6382m3.this;
                        abstractC6382m35.f23722G = abstractC6382m35.f23720E.m21449f() + 1;
                    }
                }
                AbstractC6382m3 abstractC6382m36 = AbstractC6382m3.this;
                abstractC6382m36.f23723H = abstractC6382m36.f25135s0.m22514m();
            }
            if (AbstractC6382m3.this.f25140x0) {
                AbstractC6382m3 abstractC6382m37 = AbstractC6382m3.this;
                abstractC6382m37.f25141y0 = abstractC6382m37.f25135s0.m22507f();
                AbstractC6382m3.this.f23737b.setIsCacheAd("1");
                if (AbstractC6382m3.this.f25141y0 > 0) {
                    AbstractC6382m3.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - AbstractC6382m3.this.f25141y0));
                }
                AbstractC6382m3.this.m20822I0();
            }
            if (AbstractC6382m3.this.f25135s0.m22518q() != null) {
                try {
                    AbstractC6382m3 abstractC6382m38 = AbstractC6382m3.this;
                    abstractC6382m38.m20841a(Double.parseDouble(abstractC6382m38.f25135s0.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            AbstractC6382m3.this.m20871g0();
            if (interfaceC6497pi == null) {
                AbstractC6382m3.this.m20842a(-991);
                return;
            }
            AbstractC6382m3 abstractC6382m39 = AbstractC6382m3.this;
            abstractC6382m39.f25134r0 = interfaceC6497pi;
            abstractC6382m39.mo20977c1();
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiNativeUnifiedAd onAdFailed: " + i);
            AbstractC6382m3.this.m20854a(String.valueOf(i), i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f25158a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f25159b;

        public j(TextView textView, ImageView imageView) {
            this.f25158a = textView;
            this.f25159b = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                TextView textView = this.f25158a;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f25159b;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    this.f25159b.setImageBitmap(bitmap);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f25161a;

        public k(View view) {
            this.f25161a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
            C6420mp c6420mp = abstractC6382m3.f25135s0;
            int optimizeSize = abstractC6382m3.f25120d0.getOptimizeSize();
            View view = this.f25161a;
            AbstractC6382m3 abstractC6382m32 = AbstractC6382m3.this;
            c6420mp.m23142a(optimizeSize, view, abstractC6382m32.f25114a0, abstractC6382m32.f25120d0.getDirection());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l implements InterfaceC6397mi {

        /* JADX INFO: renamed from: a */
        boolean f25163a = false;

        public l() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            AbstractC6382m3.this.m22914T0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
            Log.d("BeiZis", "showBeiZiNativeAd onAdWillLeaveApplication");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m implements InterfaceC6552ri {
        public m() {
        }

        @Override // com.beizi.fusion.InterfaceC6552ri
        public void onAdShown() {
            Log.d("BeiZis", "showBeiZiNativeAd onAdShown()");
            AbstractC6382m3.this.f25092K0 = System.currentTimeMillis();
            AbstractC6382m3.this.f23745j = EnumC6102c2.ADSHOW;
            if (AbstractC6382m3.this.f25140x0) {
                AbstractC6382m3.this.f23737b.setIsCacheAd("1");
                if (AbstractC6382m3.this.f25141y0 > 0) {
                    AbstractC6382m3.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - AbstractC6382m3.this.f25141y0));
                }
                AbstractC6382m3.this.m20822I0();
            }
            if (AbstractC6382m3.this.f23739d != null && AbstractC6382m3.this.f23739d.m23277z() != 2) {
                AbstractC6382m3.this.f23739d.m23256d(AbstractC6382m3.this.mo20402x());
            }
            AbstractC6382m3.this.m20876j0();
            AbstractC6382m3.this.m20868e0();
            AbstractC6382m3.this.m20829M0();
            AbstractC6382m3.this.m22902N0();
            AbstractC6382m3.this.m22908Q0();
            AbstractC6382m3.this.m22904O0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n implements C6636ui.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25166a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f25167b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC6497pi f25168c;

        /* JADX INFO: renamed from: com.beizi.fusion.m3$n$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6397mi {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: a */
            public void mo21434a() {
                AbstractC6382m3.this.m22914T0();
                AbstractC6382m3.this.m20811C0();
            }

            @Override // com.beizi.fusion.InterfaceC6397mi
            /* JADX INFO: renamed from: b */
            public void mo21435b() {
            }
        }

        public n(int i, int i2, InterfaceC6497pi interfaceC6497pi) {
            this.f25166a = i;
            this.f25167b = i2;
            this.f25168c = interfaceC6497pi;
        }

        @Override // com.beizi.fusion.C6636ui.b
        /* JADX INFO: renamed from: a */
        public void mo21437a() {
            AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean;
            try {
                if (AbstractC6098bq.m20272a(AbstractC6382m3.this.f25116b0) && !AbstractC6382m3.this.f25094M0) {
                    AbstractC6382m3.this.f25084C0 = true;
                    AbstractC6382m3.this.f25094M0 = true;
                    int[] iArr = new int[2];
                    AbstractC6382m3.this.f25116b0.getLocationOnScreen(iArr);
                    int[] iArrM24190b = AbstractC6555rl.m24190b(this.f25166a / 2, this.f25167b / 2);
                    if (this.f25168c != null) {
                        AbstractC6382m3 abstractC6382m3 = AbstractC6382m3.this;
                        if (abstractC6382m3.f25116b0 != null) {
                            abstractC6382m3.m22910R0();
                            this.f25168c.mo20579a(AbstractC6382m3.this.f25116b0, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 2, new a());
                        }
                    }
                    AbstractC6382m3 abstractC6382m32 = AbstractC6382m3.this;
                    if (!abstractC6382m32.f25126j0 || (coolShakeViewBean = abstractC6382m32.f25123g0) == null) {
                        return;
                    }
                    abstractC6382m32.f25126j0 = false;
                    abstractC6382m32.f25124h0.m24764b(coolShakeViewBean);
                    AbstractC6382m3 abstractC6382m33 = AbstractC6382m3.this;
                    AbstractC6236go.m21587b(abstractC6382m33.f25102U, abstractC6382m33.f25125i0, Long.valueOf(System.currentTimeMillis()));
                    C6613tn.m24669a().m24671a(AbstractC6382m3.this.f25125i0, System.currentTimeMillis());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f25171a;

        public o(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f25171a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6382m3.this.f25124h0.m24756a(this.f25171a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class p implements DialogC6219g7.c {
        public p() {
        }

        @Override // com.beizi.fusion.DialogC6219g7.c
        /* JADX INFO: renamed from: a */
        public void mo21464a() {
            try {
                if (AbstractC6382m3.this.f23739d != null && AbstractC6382m3.this.f23739d.m23277z() != 2) {
                    AbstractC6382m3.this.f23739d.m23243a(AbstractC6382m3.this.mo20402x(), AbstractC6382m3.this.f25116b0);
                }
                AbstractC6382m3.this.m20863c0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.m3$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class q implements InterfaceC6397mi {
        public q() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            AbstractC6382m3.this.m22914T0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
        }
    }

    public AbstractC6382m3(Context context, String str, long j2, long j3, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, float f2, float f3) {
        this.f25102U = context;
        this.f25104V = str;
        this.f25106W = j2;
        this.f25108X = j3;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f25110Y = f2;
        this.f25112Z = f3;
        this.f25114a0 = new SplashContainer(context);
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public void m22902N0() {
        try {
            if (this.f25085D0 && this.f25114a0 != null && this.f25102U != null) {
                this.f25089H0 = new FrameLayout(this.f25102U);
                int width = this.f25114a0.getWidth();
                int height = this.f25114a0.getHeight();
                if (width <= 0) {
                    width = -1;
                }
                if (height <= 0) {
                    height = -1;
                }
                this.f25089H0.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                this.f25089H0.setBackgroundColor(Color.parseColor(this.f25096O0));
                this.f25114a0.addView(this.f25089H0);
                this.f25089H0.setOnTouchListener(new a());
                this.f25089H0.getViewTreeObserver().addOnScrollChangedListener(this.f25107W0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m22904O0() {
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

    /* JADX INFO: renamed from: P0 */
    private void m22906P0() {
        ViewGroup viewGroup = this.f25114a0;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setOnTouchListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public void m22908Q0() {
        AdSpacesBean.BuyerBean buyerBean;
        AdSpacesBean.NativeOptimizeBean nativeOptimize;
        AdSpacesBean.NativeOptimizeClickAreaBean clickArea;
        try {
            if (this.f25114a0 != null && this.f25102U != null && (buyerBean = this.f23740e) != null) {
                if ((this.f25097P0 || this.f25098Q0) && (nativeOptimize = buyerBean.getNativeOptimize()) != null && (clickArea = nativeOptimize.getClickArea()) != null && AbstractC6555rl.m24188a(clickArea.getRandomNum())) {
                    int reference = clickArea.getReference();
                    String width = clickArea.getWidth();
                    String height = clickArea.getHeight();
                    String horizontalSpace = clickArea.getHorizontalSpace();
                    String verticalSpace = clickArea.getVerticalSpace();
                    View rootView = this.f25114a0.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
                    this.f25099R0 = viewGroup;
                    if (viewGroup == null) {
                        return;
                    }
                    int iM25116j = AbstractC6670vo.m25116j(this.f25102U);
                    int iM25113g = AbstractC6670vo.m25113g(this.f25102U);
                    int width2 = this.f25114a0.getWidth();
                    int height2 = this.f25114a0.getHeight();
                    int[] iArr = new int[2];
                    this.f25114a0.getLocationOnScreen(iArr);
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
                    this.f25100S0 = new FrameLayout(this.f25102U);
                    this.f25100S0.setLayoutParams(new FrameLayout.LayoutParams(iM25116j, i4));
                    int iM22920a = m22920a(horizontalSpace, iM25116j, width2, i2);
                    int iM22938b = m22938b(verticalSpace, i4, height2, i3);
                    int iM25097a = AbstractC6670vo.m25097a(this.f25102U, 25.0f);
                    if (iM22938b > iM25097a) {
                        iM22938b -= iM25097a;
                    }
                    this.f25100S0.setX(iM22920a);
                    this.f25100S0.setY(iM22938b);
                    this.f25100S0.setBackgroundColor(Color.parseColor(this.f25096O0));
                    this.f25099R0.addView(this.f25100S0);
                    this.f25100S0.setOnTouchListener(new c(new float[4]));
                    this.f25114a0.getViewTreeObserver().addOnScrollChangedListener(this.f25109X0);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public void m22910R0() {
        C6636ui c6636ui;
        try {
            if (this.f23720E != null && (c6636ui = this.f25124h0) != null) {
                if (this.f25123g0 == null) {
                    c6636ui.m24751a(1.9d, 1.5d);
                }
                if (this.f23722G != 1) {
                    return;
                }
                double dM21442b = this.f23720E.m21442b();
                double dM21438a = this.f23720E.m21438a();
                double dM24765c = this.f25124h0.m24765c();
                double dM24768d = this.f25124h0.m24768d();
                if (dM21438a > 0.0d && dM24765c > 0.0d && dM24765c < dM21438a) {
                    this.f23722G = 2;
                } else if (dM21442b > 0.0d && dM24768d > 0.0d && dM24768d < dM21442b) {
                    this.f23722G = 2;
                }
                InterfaceC6497pi interfaceC6497pi = this.f25134r0;
                if (interfaceC6497pi != null) {
                    interfaceC6497pi.mo20578a(this.f23722G);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m22912S0() {
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfig = this.f23740e.getDislikeConfig();
        this.f25127k0 = dislikeConfig;
        if (dislikeConfig == null) {
            return;
        }
        String dislikeUuid = dislikeConfig.getDislikeUuid();
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBeanM22924a = m22924a(this.f25127k0.getOrderData(), this.f25135s0.m22501c());
        if (dislikeConfigBeanM22924a != null) {
            this.f25128l0 = dislikeConfigBeanM22924a;
            dislikeUuid = dislikeConfigBeanM22924a.getDislikeUuid();
        }
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setDislikeUuid(dislikeUuid);
            m20822I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public void m22914T0() {
        AdSpacesBean.BuyerBean buyerBean;
        Log.d("BeiZis", "showBeiZiNativeAd onAdWasClicked");
        this.f25084C0 = true;
        this.f25094M0 = false;
        this.f25095N0 = false;
        m22945b1();
        if (this.f23724I && (buyerBean = this.f23740e) != null) {
            this.f23737b.setCallBackStrategyUuid(buyerBean.getCallBackStrategyUuid());
            m20822I0();
        }
        m20856a0();
        m20845a(this.f25102U, this.f25114a0, this.f23723H);
        if (m20831O()) {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                this.f23739d.m23250b(mo20402x());
            }
            m20839Z();
            m20824J0();
            C6420mp c6420mp = this.f25135s0;
            if (c6420mp != null) {
                c6420mp.m23147y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public synchronized void m22916U0() {
        try {
            if (!this.f25094M0 && !this.f25084C0) {
                double width = this.f25114a0.getWidth();
                int[] iArr = {((int) (0.1d * width)) / 2, (int) (((double) this.f25114a0.getHeight()) * 0.8d)};
                int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (width * 0.9d)) / 2, AbstractC6670vo.m25097a(this.f25102U, 65.0f) / 2);
                m22983a(new String[]{String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1])}, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: X0 */
    private boolean m22917X0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f25122f0;
        if (shakeViewBean == null) {
            return false;
        }
        return AbstractC6555rl.m24188a(shakeViewBean.getRenderRate());
    }

    /* JADX INFO: renamed from: Y0 */
    private boolean m22918Y0() {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f25102U).longValue() < this.f25123g0.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private boolean m22919Z0() {
        try {
            AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean = this.f25128l0;
            if (dislikeConfigBean != null) {
                return dislikeConfigBean.getIsShowDialog() == 1;
            }
            AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean2 = this.f25127k0;
            return dislikeConfigBean2 != null && dislikeConfigBean2.getIsShowDialog() == 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: b1 */
    private void m22945b1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        try {
            FrameLayout frameLayout3 = this.f25089H0;
            if (frameLayout3 != null && this.f25107W0 != null) {
                frameLayout3.getViewTreeObserver().removeOnScrollChangedListener(this.f25107W0);
            }
            ViewGroup viewGroup = this.f25114a0;
            if (viewGroup != null && (frameLayout2 = this.f25089H0) != null) {
                viewGroup.removeView(frameLayout2);
                this.f25089H0 = null;
            }
            ViewGroup viewGroup2 = this.f25114a0;
            if (viewGroup2 != null && this.f25109X0 != null) {
                viewGroup2.getViewTreeObserver().removeOnScrollChangedListener(this.f25109X0);
            }
            ViewGroup viewGroup3 = this.f25099R0;
            if (viewGroup3 == null || (frameLayout = this.f25100S0) == null) {
                return;
            }
            viewGroup3.removeView(frameLayout);
            this.f25100S0 = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        this.f25122f0 = shakeView;
        if (shakeView != null) {
            this.f25123g0 = shakeView.getCoolShakeView();
        }
        this.f25125i0 = "cool_" + this.f23744i;
        this.f25133q0 = "dl_cool_" + this.f23744i;
        if (this.f25110Y <= 0.0f) {
            this.f25110Y = AbstractC6670vo.m25115i(this.f25102U);
        }
        if (this.f25112Z <= 0.0f) {
            this.f25112Z = 0.0f;
        }
        C6420mp c6420mp = new C6420mp(this.f25102U, this.f23744i, new i());
        this.f25135s0 = c6420mp;
        c6420mp.m22500b(true);
        try {
            this.f25135s0.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f25135s0.m22490a((int) this.f25106W);
        this.f25135s0.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f25135s0.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f25135s0.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f25135s0.m22503c(abstractC6426n32.m23276y());
            this.f25135s0.m22505d(this.f23739d.m23274v());
        }
        this.f25135s0.mo20142w();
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
        this.f25137u0 = this.f23740e.getComplain();
        this.f25138v0 = "complain_config_" + this.f23744i;
        AdSpacesBean.NativeOptimizeBean nativeOptimize = this.f23740e.getNativeOptimize();
        if (nativeOptimize != null) {
            this.f25093L0 = nativeOptimize.getNativeUuid();
            AdSpacesBean.NativeOptimizeAdSlideBean adSlide = nativeOptimize.getAdSlide();
            if (adSlide != null) {
                this.f25085D0 = AbstractC6555rl.m24188a(adSlide.getRandomNum());
                this.f25086E0 = adSlide.getNeedTime();
                this.f25087F0 = adSlide.getDistance();
            }
            this.f25095N0 = AbstractC6555rl.m24188a(nativeOptimize.getCloseClickNum());
            this.f25097P0 = AbstractC6555rl.m24188a(nativeOptimize.getTouchDownNum());
            this.f25098Q0 = AbstractC6555rl.m24188a(nativeOptimize.getHoldSlideNum());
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
        this.f25118c0 = renderView;
        if (renderView != null && renderView.size() > 0) {
            AdSpacesBean.RenderViewBean renderViewBean = (AdSpacesBean.RenderViewBean) this.f25118c0.get(0);
            this.f25120d0 = renderViewBean;
            this.f25121e0 = AbstractC6385m6.m22988a(renderViewBean.getDpLinkUrlList());
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f25102U, this.f23743h);
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f25108X);
        long j2 = this.f25108X;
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
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f25124h0) == null) {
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
    /* JADX INFO: renamed from: V */
    public void mo20836V() {
        C6636ui c6636ui;
        try {
            if (!C6508q1.m23854i().m23882w() || (c6636ui = this.f25124h0) == null) {
                return;
            }
            c6636ui.m24760a(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: V0 */
    public boolean m22977V0() {
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean = this.f25128l0;
        if (dislikeConfigBean != null) {
            return dislikeConfigBean.getIsHide() == 0;
        }
        AdSpacesBean.BuyerBean.DislikeConfigBean dislikeConfigBean2 = this.f25127k0;
        return dislikeConfigBean2 != null && dislikeConfigBean2.getIsHide() == 0;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m22978W0() {
        return this.f25095N0;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20976a(InterfaceC6497pi interfaceC6497pi);

    /* JADX INFO: renamed from: a1 */
    public void m22984a1() {
        try {
            if (!m20837W()) {
                m20808A();
                return;
            }
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 == null) {
                return;
            }
            Log.d("BeiZis", mo20402x() + " NativeAdWorker:" + abstractC6426n3.m23220C().toString());
            m20869f();
            EnumC6623u5 enumC6623u5 = this.f23742g;
            if (enumC6623u5 == EnumC6623u5.SUCCESS) {
                if (this.f25116b0 != null) {
                    this.f23739d.m23251b(mo20402x(), this.f25116b0);
                    return;
                } else {
                    this.f23739d.m23233a(10140);
                    return;
                }
            }
            if (enumC6623u5 == EnumC6623u5.FAIL) {
                Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c1 */
    public abstract void mo20977c1();

    /* JADX INFO: renamed from: d1 */
    public void m22985d1() {
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi != null && this.f25136t0 != null) {
                interfaceC6497pi.mo20578a(this.f23722G);
                if (!this.f25097P0 && !this.f25098Q0) {
                    AbstractC6580si.m24495a(this.f25134r0, this.f25136t0, new l());
                    return;
                }
                m22906P0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e1 */
    public void m22986e1() {
        View view;
        try {
            C6420mp c6420mp = this.f25135s0;
            if (c6420mp != null && (view = this.f25136t0) != null) {
                c6420mp.m23143a(view, new m());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public void m22987f1() {
        try {
            if (m22919Z0()) {
                DialogC6219g7.a aVar = new DialogC6219g7.a(this.f25102U);
                aVar.m21456a(new p());
                aVar.m21457a().show();
            } else {
                AbstractC6426n3 abstractC6426n3 = this.f23739d;
                if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
                    this.f23739d.m23243a(mo20402x(), this.f25116b0);
                }
                m20863c0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6420mp c6420mp = this.f25135s0;
        if (c6420mp == null) {
            return false;
        }
        return c6420mp.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: T */
    public void mo20834T() {
        BZVideoView bZVideoView;
        try {
            if (TextUtils.isEmpty(this.f25105V0) || (bZVideoView = this.f25103U0) == null) {
                return;
            }
            bZVideoView.onViewPause(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: U */
    public void mo20835U() {
        BZVideoView bZVideoView;
        try {
            C6636ui c6636ui = this.f25124h0;
            if (c6636ui != null) {
                c6636ui.m24772g();
            }
            if (TextUtils.isEmpty(this.f25105V0) || (bZVideoView = this.f25103U0) == null) {
                return;
            }
            bZVideoView.onViewResume(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6497pi interfaceC6497pi = this.f25134r0;
        if (interfaceC6497pi != null) {
            interfaceC6497pi.destroy();
        }
        C6420mp c6420mp = this.f25135s0;
        if (c6420mp != null) {
            c6420mp.m22489a();
        }
        C6636ui c6636ui = this.f25124h0;
        if (c6636ui != null) {
            c6636ui.m24773h();
        }
        m22945b1();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6420mp c6420mp = this.f25135s0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6420mp c6420mp = this.f25135s0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: r */
    public View mo20888r() {
        return this.f25116b0;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6420mp c6420mp = this.f25135s0;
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
        if (!m20826L() || this.f25135s0 == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6420mp c6420mp = this.f25135s0;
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
            C6420mp c6420mp = this.f25135s0;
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
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m22942b(List list, String str) {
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

    /* JADX INFO: renamed from: b */
    private void m22943b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            shakeViewBean = this.f25122f0;
        }
        int regulatoryAngle = shakeViewBean.getRegulatoryAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        C6636ui c6636ui = this.f25124h0;
        if (c6636ui != null) {
            c6636ui.m24763b(regulatoryAngle);
            this.f25124h0.m24770d(isUnidirection);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f25124h0.m24750a(c6217g5.m21442b());
            }
        }
        if (this.f25123g0 == null) {
            this.f25126j0 = true;
            this.f25124h0.m24756a(shakeViewBean);
        } else if (m22934a(shakeViewBean)) {
            this.f25124h0.m24764b(this.f25123g0);
        } else if (m22918Y0()) {
            this.f25124h0.m24764b(this.f25123g0);
        } else {
            this.f25126j0 = true;
            this.f25124h0.m24756a(shakeViewBean);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22982a(TextView textView, ImageView imageView) {
        ArrayList arrayListMo20616l;
        try {
            InterfaceC6497pi interfaceC6497pi = this.f25134r0;
            if (interfaceC6497pi == null) {
                return;
            }
            String strMo20615k = interfaceC6497pi.mo20615k();
            if (TextUtils.isEmpty(strMo20615k) && (arrayListMo20616l = this.f25134r0.mo20616l()) != null && arrayListMo20616l.size() >= 3) {
                strMo20615k = (String) arrayListMo20616l.get(2);
            }
            if (TextUtils.isEmpty(strMo20615k)) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                    return;
                }
                return;
            }
            if (strMo20615k.startsWith("http")) {
                C6549rf.m24132a((Context) null).m24138a(strMo20615k, new j(textView, imageView));
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(strMo20615k);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private int m22938b(String str, int i2, int i3, int i4) {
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

    /* JADX INFO: renamed from: a */
    public void m22981a(View view) {
        try {
            int iM25097a = AbstractC6670vo.m25097a(this.f25102U, this.f25110Y);
            float f2 = this.f25112Z;
            int iM25097a2 = f2 > 0.0f ? AbstractC6670vo.m25097a(this.f25102U, f2) : -2;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM25097a, iM25097a2);
            ViewGroup viewGroup = this.f25114a0;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                StringBuilder sb = new StringBuilder();
                sb.append("mNativeAd != null ? ");
                boolean z = true;
                sb.append(this.f25135s0 != null);
                sb.append(",renderViewBean != null ? ");
                if (this.f25120d0 == null) {
                    z = false;
                }
                sb.append(z);
                AbstractC6396mh.m23008a("BeiZis", sb.toString());
                this.f25114a0.addView(this.f25136t0, layoutParams);
                this.f25136t0.measure(0, 0);
                m22930a(this.f25134r0, iM25097a, iM25097a2, this.f25136t0.getMeasuredHeight());
                m22912S0();
                if (m22977V0()) {
                    mo20976a(this.f25134r0);
                }
                ViewGroup viewGroup2 = this.f25114a0;
                this.f25116b0 = viewGroup2;
                C6636ui c6636ui = this.f25124h0;
                if (c6636ui != null) {
                    c6636ui.m24753a(viewGroup2);
                }
            }
            C6420mp c6420mp = this.f25135s0;
            if (c6420mp == null || this.f25120d0 == null) {
                return;
            }
            c6420mp.m23144a(this.f25121e0);
            this.f25135s0.m23145b(this.f25120d0.getOptimizePercent());
            AbstractC6396mh.m23008a("BeiZis", "percent = " + this.f25120d0.getOptimizePercent());
            this.f25114a0.post(new k(view));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: b */
    public void mo20858b(int i2) {
        C6420mp c6420mp = this.f25135s0;
        if (c6420mp == null) {
            return;
        }
        c6420mp.m22491a(this.f25114a0, i2);
    }

    /* JADX INFO: renamed from: a */
    private void m22930a(InterfaceC6497pi interfaceC6497pi, int i2, int i3, int i4) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (!m20832P() && !C6508q1.m23854i().m23881v() && m22917X0()) {
                if (this.f25124h0 == null) {
                    this.f25124h0 = new C6636ui(this.f25102U);
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f25122f0;
                if (shakeViewBean == null || this.f25124h0 == null || shakeViewBean.getPosition() == null) {
                    return;
                }
                String shakeViewUuid = this.f25122f0.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM22942b = m22942b(this.f25122f0.getOrderData(), this.f25135s0.m22501c());
                if (orderDataShakeViewBeanM22942b == null || orderDataShakeViewBeanM22942b.getShakeView() == null) {
                    shakeView = null;
                } else {
                    shakeView = orderDataShakeViewBeanM22942b.getShakeView();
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
                this.f25124h0.m24758a(this.f25139w0);
                View viewM24748a = this.f25124h0.m24748a(AbstractC6670vo.m25103b(this.f25102U, i2), AbstractC6670vo.m25103b(this.f25102U, i3), this.f25122f0.getPosition());
                if (viewM24748a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM24748a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        layoutParams2.topMargin = marginLayoutParams.topMargin;
                        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f25122f0;
                        if (shakeViewBean2 != null && shakeViewBean2.getIsHideAnim() == 0) {
                            this.f25114a0.addView(viewM24748a, layoutParams2);
                        }
                    }
                }
                m22943b(shakeView);
                this.f25124h0.m24757a(new n(i2, i3, interfaceC6497pi));
                AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f25123g0;
                if (coolShakeViewBean != null) {
                    this.f25124h0.m24755a(coolShakeViewBean, this.f25125i0);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m22934a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f25102U, this.f25125i0, (Object) 0L)).longValue();
        if (jLongValue != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (jCurrentTimeMillis < this.f25123g0.getCoolTime()) {
                new Handler().postDelayed(new o(shakeViewBean), this.f25123g0.getCoolTime() - jCurrentTimeMillis);
                return true;
            }
            C6613tn.m24669a().m24672b(this.f25125i0);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.DislikeConfigBean m22924a(List list, String str) {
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

    /* JADX INFO: renamed from: a */
    public void m22983a(String[] strArr, int i2) {
        View view;
        try {
            m22945b1();
            if (this.f25134r0 != null && this.f25116b0 != null && !this.f25094M0 && !this.f25084C0) {
                this.f25084C0 = true;
                this.f25094M0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f25093L0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f25134r0;
                if (interfaceC6497pi == null || (view = this.f25116b0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(view, strArr[0], strArr[1], strArr[2], strArr[3], 0, new q());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m22920a(String str, int i2, int i3, int i4) {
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
    public String[] m22935a(View view, View view2, float f2, float f3, float f4, float f5) {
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
    public void m22931a(String[] strArr) {
        View view;
        try {
            m22945b1();
            if (this.f25134r0 != null && this.f25116b0 != null && !this.f25094M0) {
                this.f25084C0 = true;
                this.f25094M0 = true;
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setNativeRuleUuid(this.f25093L0);
                    m20822I0();
                }
                InterfaceC6497pi interfaceC6497pi = this.f25134r0;
                if (interfaceC6497pi == null || (view = this.f25116b0) == null) {
                    return;
                }
                interfaceC6497pi.mo20579a(view, strArr[0], strArr[1], strArr[2], strArr[3], 0, new f());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22980a(int i2, int i3, float f2, Bitmap bitmap, ImageView imageView) {
        try {
            float fAbs = Math.abs(((float) ((((double) i2) * 1.0d) / ((double) i3))) - f2);
            if (fAbs > 0.15f) {
                C6750x3.m25674c().m25679e().execute(new g(bitmap, imageView));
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

    /* JADX INFO: renamed from: a */
    public void m22979a(int i2, int i3) {
        double d2 = i3;
        double d3 = i2;
        if (d2 >= 0.25d * d3 && !this.f25113Z0) {
            this.f25113Z0 = true;
            mo20858b(25);
        }
        if (d2 >= 0.5d * d3 && !this.f25115a1) {
            this.f25115a1 = true;
            mo20858b(50);
        }
        if (d2 < d3 * 0.75d || this.f25117b1) {
            return;
        }
        this.f25117b1 = true;
        mo20858b(75);
    }
}
