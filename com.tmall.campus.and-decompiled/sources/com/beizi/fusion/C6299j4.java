package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.beizi.fusion.C6346kn;
import com.beizi.fusion.C6374ln;
import com.beizi.fusion.C6401mm;
import com.beizi.fusion.C6402mn;
import com.beizi.fusion.C6470oj;
import com.beizi.fusion.C6597t7;
import com.beizi.fusion.C6667vl;
import com.beizi.fusion.C6742wn;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.update.ShakeArcView;
import com.beizi.fusion.widget.BZVideoView;
import com.beizi.fusion.widget.CircleProgressView;
import com.beizi.fusion.widget.ScrollClickView;
import com.beizi.fusion.widget.SkipView;
import com.beizi.fusion.work.splash.SplashContainer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.j4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6299j4 extends AbstractC6157e2 implements C6742wn.c, C6667vl.c, C6346kn.d {

    /* JADX INFO: renamed from: D0 */
    AdSpacesBean.BuyerBean.RegionalClickViewBean f24647D0;

    /* JADX INFO: renamed from: E0 */
    AdSpacesBean.BuyerBean.ScrollClickBean f24648E0;

    /* JADX INFO: renamed from: F0 */
    AdSpacesBean.BuyerBean.ScrollClickBean f24649F0;

    /* JADX INFO: renamed from: G0 */
    AdSpacesBean.BuyerBean.ScrollClickBean f24650G0;

    /* JADX INFO: renamed from: H0 */
    AdSpacesBean.BuyerBean.FullScreenClickBean f24651H0;

    /* JADX INFO: renamed from: J0 */
    View.OnClickListener f24653J0;

    /* JADX INFO: renamed from: K0 */
    private C6742wn f24654K0;

    /* JADX INFO: renamed from: L0 */
    private C6667vl f24655L0;

    /* JADX INFO: renamed from: M0 */
    private C6346kn f24656M0;

    /* JADX INFO: renamed from: N0 */
    private AdSpacesBean.BuyerBean.RollViewBean f24657N0;

    /* JADX INFO: renamed from: O0 */
    private AdSpacesBean.BuyerBean.CoolRollViewBean f24658O0;

    /* JADX INFO: renamed from: P0 */
    private C6401mm f24659P0;

    /* JADX INFO: renamed from: Q0 */
    private AdSpacesBean.BuyerBean.EulerAngleViewBean f24660Q0;

    /* JADX INFO: renamed from: R0 */
    private C6597t7 f24661R0;

    /* JADX INFO: renamed from: S0 */
    private List f24662S0;

    /* JADX INFO: renamed from: T0 */
    private View f24663T0;

    /* JADX INFO: renamed from: U */
    private Context f24664U;

    /* JADX INFO: renamed from: U0 */
    private Boolean f24665U0;

    /* JADX INFO: renamed from: V */
    private String f24666V;

    /* JADX INFO: renamed from: W */
    private long f24668W;

    /* JADX INFO: renamed from: X */
    private C6203fj f24670X;

    /* JADX INFO: renamed from: X0 */
    private int f24671X0;

    /* JADX INFO: renamed from: Y */
    private ViewGroup f24672Y;

    /* JADX INFO: renamed from: Y0 */
    private int f24673Y0;

    /* JADX INFO: renamed from: Z */
    private ViewGroup f24674Z;

    /* JADX INFO: renamed from: Z0 */
    private boolean f24675Z0;

    /* JADX INFO: renamed from: a0 */
    private View f24676a0;

    /* JADX INFO: renamed from: a1 */
    private int f24677a1;

    /* JADX INFO: renamed from: b0 */
    private List f24678b0;

    /* JADX INFO: renamed from: b1 */
    private boolean f24679b1;

    /* JADX INFO: renamed from: c1 */
    private long f24681c1;

    /* JADX INFO: renamed from: e1 */
    private boolean f24685e1;

    /* JADX INFO: renamed from: f1 */
    private boolean f24687f1;

    /* JADX INFO: renamed from: g1 */
    private boolean f24689g1;

    /* JADX INFO: renamed from: h1 */
    private boolean f24691h1;

    /* JADX INFO: renamed from: i1 */
    private C6402mn f24693i1;

    /* JADX INFO: renamed from: j1 */
    private C6374ln f24695j1;

    /* JADX INFO: renamed from: k0 */
    private long f24696k0;

    /* JADX INFO: renamed from: k1 */
    private boolean f24697k1;

    /* JADX INFO: renamed from: l0 */
    private long f24698l0;

    /* JADX INFO: renamed from: l1 */
    private C6470oj f24699l1;

    /* JADX INFO: renamed from: m0 */
    private boolean f24700m0;

    /* JADX INFO: renamed from: n0 */
    private CircleProgressView f24701n0;

    /* JADX INFO: renamed from: o0 */
    private AdSpacesBean.PositionBean f24702o0;

    /* JADX INFO: renamed from: p0 */
    private AdSpacesBean.PositionBean f24703p0;

    /* JADX INFO: renamed from: q0 */
    private float f24704q0;

    /* JADX INFO: renamed from: r0 */
    private float f24705r0;

    /* JADX INFO: renamed from: s0 */
    private AdSpacesBean.RenderViewBean f24706s0;

    /* JADX INFO: renamed from: t0 */
    private int f24707t0;

    /* JADX INFO: renamed from: u0 */
    private int f24708u0;

    /* JADX INFO: renamed from: v0 */
    private String f24709v0;

    /* JADX INFO: renamed from: w0 */
    private String f24710w0;

    /* JADX INFO: renamed from: x0 */
    private String f24711x0;

    /* JADX INFO: renamed from: y0 */
    AdSpacesBean.BuyerBean.ShakeViewBean f24712y0;

    /* JADX INFO: renamed from: z0 */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f24713z0;

    /* JADX INFO: renamed from: c0 */
    private List f24680c0 = new ArrayList();

    /* JADX INFO: renamed from: d0 */
    private List f24682d0 = new ArrayList();

    /* JADX INFO: renamed from: e0 */
    private boolean f24684e0 = false;

    /* JADX INFO: renamed from: f0 */
    private boolean f24686f0 = false;

    /* JADX INFO: renamed from: g0 */
    private boolean f24688g0 = false;

    /* JADX INFO: renamed from: h0 */
    private boolean f24690h0 = false;

    /* JADX INFO: renamed from: i0 */
    private boolean f24692i0 = false;

    /* JADX INFO: renamed from: j0 */
    private long f24694j0 = 5000;

    /* JADX INFO: renamed from: A0 */
    private String f24644A0 = null;

    /* JADX INFO: renamed from: B0 */
    private boolean f24645B0 = false;

    /* JADX INFO: renamed from: C0 */
    private int f24646C0 = -1;

    /* JADX INFO: renamed from: I0 */
    private String f24652I0 = "full";

    /* JADX INFO: renamed from: V0 */
    private boolean f24667V0 = false;

    /* JADX INFO: renamed from: W0 */
    private boolean f24669W0 = false;

    /* JADX INFO: renamed from: d1 */
    private int f24683d1 = 5;

    /* JADX INFO: renamed from: com.beizi.fusion.j4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6374ln.d {
        public a() {
        }

        @Override // com.beizi.fusion.C6374ln.d
        /* JADX INFO: renamed from: a */
        public void mo22377a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            try {
                if (!C6299j4.this.f24697k1) {
                    AbstractC6236go.m21587b(C6299j4.this.f24664U, C6299j4.this.f24644A0, Long.valueOf(System.currentTimeMillis()));
                }
                C6299j4.this.f24652I0 = "scroll";
                C6299j4.this.f23737b.setClickType(C6299j4.this.f24652I0);
                C6299j4.this.m20822I0();
                AbstractC6396mh.m23008a("BeiZis", "enter onScrollSlideCallBack ");
                C6299j4.this.m22281a(str, str2, str3, str4, str5, str6, str7, str8, 1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements C6597t7.c {
        public c() {
        }

        @Override // com.beizi.fusion.C6597t7.c
        /* JADX INFO: renamed from: a */
        public void mo22380a() {
            try {
                C6299j4.this.f24652I0 = "eulerAngle";
                C6299j4.this.f23737b.setClickType("eulerAngle");
                C6299j4.this.m20822I0();
                C6299j4.this.m22281a("", "", "", "", "", "", "", "", 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24718a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f24719b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float[] f24720c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float f24721d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ float f24722e;

        public d(float[] fArr, ImageView imageView, float[] fArr2, float f, float f2) {
            this.f24718a = fArr;
            this.f24719b = imageView;
            this.f24720c = fArr2;
            this.f24721d = f;
            this.f24722e = f2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            int iM25097a;
            int left;
            int top2;
            try {
                float f = this.f24718a[0] / this.f24719b.getLayoutParams().width;
                float f2 = this.f24720c[0] / this.f24719b.getLayoutParams().height;
                if (C6299j4.this.f24663T0 != null) {
                    i = C6299j4.this.f24663T0.getLayoutParams().width;
                    iM25097a = C6299j4.this.f24663T0.getLayoutParams().height;
                    left = C6299j4.this.f24663T0.getLeft();
                    top2 = C6299j4.this.f24663T0.getTop();
                } else {
                    i = (int) (((double) this.f24721d) * 0.9d);
                    iM25097a = AbstractC6670vo.m25097a(C6299j4.this.f24664U, 65.0f);
                    left = (int) ((((double) this.f24721d) * 0.1d) / 2.0d);
                    top2 = (int) (((double) this.f24722e) * 0.8d);
                }
                int i2 = (int) (i * f);
                int i3 = (int) (iM25097a * f2);
                int i4 = left + i2;
                int i5 = top2 + i3;
                C6299j4.this.mo22376b(i2 + ".0", i3 + ".0", i4 + ".0", i5 + ".0", i2 + ".0", i3 + ".0", i4 + ".0", i5 + ".0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24724a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float[] f24725b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float[] f24726c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float[] f24727d;

        public e(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
            this.f24724a = fArr;
            this.f24725b = fArr2;
            this.f24726c = fArr3;
            this.f24727d = fArr4;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f24724a[0] = motionEvent.getX();
                    this.f24725b[0] = motionEvent.getY();
                    this.f24726c[0] = motionEvent.getRawX();
                    this.f24727d[0] = motionEvent.getRawY();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements C6470oj.e {
        public f() {
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: a */
        public void mo19102a() {
            C6299j4.this.m22252V0();
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: b */
        public void mo19103b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6299j4.this.m22252V0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24731a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f24732b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float[] f24733c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float f24734d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ float f24735e;

        public h(float[] fArr, ImageView imageView, float[] fArr2, float f, float f2) {
            this.f24731a = fArr;
            this.f24732b = imageView;
            this.f24733c = fArr2;
            this.f24734d = f;
            this.f24735e = f2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            int iM25097a;
            int left;
            int top2;
            try {
                float f = this.f24731a[0] / this.f24732b.getLayoutParams().width;
                float f2 = this.f24733c[0] / this.f24732b.getLayoutParams().height;
                if (C6299j4.this.f24663T0 != null) {
                    i = C6299j4.this.f24663T0.getLayoutParams().width;
                    iM25097a = C6299j4.this.f24663T0.getLayoutParams().height;
                    left = C6299j4.this.f24663T0.getLeft();
                    top2 = C6299j4.this.f24663T0.getTop();
                } else {
                    i = (int) (((double) this.f24734d) * 0.9d);
                    iM25097a = AbstractC6670vo.m25097a(C6299j4.this.f24664U, 65.0f);
                    left = (int) ((((double) this.f24734d) * 0.1d) / 2.0d);
                    top2 = (int) (((double) this.f24735e) * 0.8d);
                }
                int i2 = (int) (i * f);
                int i3 = (int) (iM25097a * f2);
                int i4 = left + i2;
                int i5 = top2 + i3;
                C6299j4.this.mo22376b(i2 + ".0", i3 + ".0", i4 + ".0", i5 + ".0", i2 + ".0", i3 + ".0", i4 + ".0", i5 + ".0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float[] f24737a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float[] f24738b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float[] f24739c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float[] f24740d;

        public i(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
            this.f24737a = fArr;
            this.f24738b = fArr2;
            this.f24739c = fArr3;
            this.f24740d = fArr4;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f24737a[0] = motionEvent.getX();
                    this.f24738b[0] = motionEvent.getY();
                    this.f24739c[0] = motionEvent.getRawX();
                    this.f24740d[0] = motionEvent.getRawY();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractC6098bq.m20272a(C6299j4.this.f24674Z) && !C6299j4.this.f24687f1) {
                    C6299j4.this.f23722G = 2;
                    C6299j4.this.m22252V0();
                    C6299j4.this.m20811C0();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l implements InterfaceC6122cm {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f24745a;

        public l(boolean z) {
            this.f24745a = z;
        }

        @Override // com.beizi.fusion.InterfaceC6122cm
        /* JADX INFO: renamed from: e */
        public void mo20478e() {
            if (this.f24745a) {
                C6299j4.this.m22339l1();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        boolean f24747a;

        /* JADX INFO: renamed from: b */
        boolean f24748b;

        /* JADX INFO: renamed from: com.beizi.fusion.j4$m$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements View.OnTouchListener {
            public a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public m() {
        }

        /* JADX INFO: renamed from: a */
        public void m22382a(boolean z) {
            if (z || C6299j4.this.f24670X == null) {
                return;
            }
            C6299j4.this.f24670X.m21210a(new a());
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                if (C6299j4.this.f24674Z == null) {
                    return;
                }
                C6299j4.this.f24674Z.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                if (C6299j4.this.f23740e == null) {
                    return;
                }
                AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean = C6299j4.this.f24651H0;
                if (fullScreenClickBean != null) {
                    String fullScreenClickUuid = fullScreenClickBean.getFullScreenClickUuid();
                    C6299j4 c6299j4 = C6299j4.this;
                    AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBeanM22288b = c6299j4.m22288b(c6299j4.f24651H0.getOrderData(), C6299j4.this.f24670X.m22501c());
                    if (orderDataFullScreenClickBeanM22288b != null) {
                        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick = orderDataFullScreenClickBeanM22288b.getFullScreenClick();
                        if (fullScreenClick != null) {
                            fullScreenClickUuid = fullScreenClick.getFullScreenClickUuid();
                            this.f24748b = AbstractC6555rl.m24188a(fullScreenClick.getRandomClickNum());
                            AbstractC6396mh.m23008a("BeiZis", "beizi clickable = " + this.f24748b);
                            m22382a(this.f24748b);
                        }
                    } else {
                        this.f24747a = AbstractC6555rl.m24188a(C6299j4.this.f24651H0.getRandomClickNum());
                        AbstractC6396mh.m23008a("BeiZis", "beizi clickable Two = " + this.f24747a);
                        m22382a(this.f24747a);
                    }
                    if (C6299j4.this.f23737b != null) {
                        C6299j4.this.f23737b.setFullScreenClickUuid(fullScreenClickUuid);
                        C6299j4.this.m20822I0();
                    }
                }
                C6299j4.this.m22342m1();
                if (C6299j4.this.f23740e.getInteractionRules() != null && C6299j4.this.f23740e.getInteractionRules().size() > 0) {
                    String strM20517a = AbstractC6130d2.m20517a(C6299j4.this.f23740e.getInteractionRules(), AbstractC6555rl.m24189b(100));
                    switch (strM20517a.hashCode()) {
                        case -1671124246:
                            if (strM20517a.equals("eulerAngle")) {
                                if (!C6299j4.this.m20832P() && !C6508q1.m23854i().m23881v()) {
                                    C6299j4.this.m22255W0();
                                    break;
                                }
                                C6299j4.this.m22261Y0();
                                return;
                            }
                            break;
                        case -907680051:
                            if (strM20517a.equals("scroll")) {
                                C6299j4.this.m22303c1();
                            }
                            break;
                        case -690338273:
                            if (strM20517a.equals("regional")) {
                                C6299j4.this.m22261Y0();
                            }
                            break;
                        case 3506301:
                            if (strM20517a.equals("roll")) {
                                if (!C6299j4.this.m20832P() && !C6508q1.m23854i().m23881v()) {
                                    C6299j4.this.m22263Z0();
                                    break;
                                }
                                C6299j4.this.m22261Y0();
                                return;
                            }
                            break;
                        case 109399814:
                            if (strM20517a.equals("shake")) {
                                if (!C6299j4.this.m20832P() && !C6508q1.m23854i().m23881v()) {
                                    C6299j4.this.m22316e1();
                                    break;
                                }
                                C6299j4.this.m22261Y0();
                                return;
                            }
                            break;
                    }
                } else if (C6299j4.this.m20832P() || C6508q1.m23854i().m23881v()) {
                    C6299j4.this.m22261Y0();
                    C6299j4.this.m22303c1();
                } else {
                    C6299j4.this.m22316e1();
                    C6299j4.this.m22261Y0();
                    C6299j4.this.m22303c1();
                    C6299j4.this.m22263Z0();
                    C6299j4.this.m22255W0();
                }
                C6299j4.this.m22229N0();
                C6299j4.this.m22234P0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f24751a;

        public n(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f24751a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6299j4.this.f24645B0 = true;
            C6299j4.this.f24654K0.m25522a(this.f24751a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f24753a;

        public o(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f24753a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6299j4.this.f24645B0 = true;
            C6299j4.this.f24654K0.m25522a(this.f24753a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class p implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f24755a;

        /* JADX INFO: renamed from: b */
        float f24756b;

        /* JADX INFO: renamed from: c */
        float f24757c;

        /* JADX INFO: renamed from: d */
        float f24758d;

        /* JADX INFO: renamed from: e */
        float f24759e;

        /* JADX INFO: renamed from: f */
        float f24760f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ int f24761g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ String f24762h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ C6346kn.d f24763i;

        public p(int i, String str, C6346kn.d dVar) {
            this.f24761g = i;
            this.f24762h = str;
            this.f24763i = dVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f24755a = motionEvent.getX();
                this.f24756b = motionEvent.getY();
                this.f24757c = motionEvent.getX();
                this.f24758d = motionEvent.getY();
                this.f24759e = motionEvent.getRawX();
                this.f24760f = motionEvent.getRawY();
            } else if (action == 1) {
                AbstractC6396mh.m23010c("ScrollClickUtil", "mCurPosX = " + this.f24757c + ",mCurPosY = " + this.f24758d + ",mPosX = " + this.f24755a + ",mPosY = " + this.f24756b);
                float f = this.f24758d - this.f24756b;
                if (f <= 0.0f || Math.abs(f) <= this.f24761g) {
                    float f2 = this.f24758d - this.f24756b;
                    if (f2 >= 0.0f || Math.abs(f2) <= this.f24761g) {
                        float f3 = this.f24757c - this.f24755a;
                        if (f3 >= 0.0f || Math.abs(f3) <= this.f24761g) {
                            float f4 = this.f24757c - this.f24755a;
                            if (f4 > 0.0f && Math.abs(f4) > this.f24761g && ("right".equalsIgnoreCase(this.f24762h) || C6299j4.this.f24689g1)) {
                                C6299j4.this.m22277a(this.f24763i, this.f24755a + "", this.f24756b + "", this.f24759e + "", this.f24760f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                            }
                        } else if ("left".equalsIgnoreCase(this.f24762h) || C6299j4.this.f24689g1) {
                            C6299j4.this.m22277a(this.f24763i, this.f24755a + "", this.f24756b + "", this.f24759e + "", this.f24760f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                        }
                    } else if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f24762h) || C6299j4.this.f24689g1) {
                        C6299j4.this.m22277a(this.f24763i, this.f24755a + "", this.f24756b + "", this.f24759e + "", this.f24760f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                    }
                } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f24762h) || C6299j4.this.f24689g1) {
                    C6299j4.this.m22277a(this.f24763i, this.f24755a + "", this.f24756b + "", this.f24759e + "", this.f24760f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            } else if (action == 2) {
                this.f24757c = motionEvent.getX();
                this.f24758d = motionEvent.getY();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class q implements Comparator {
        public q() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AdSpacesBean.RenderViewBean renderViewBean, AdSpacesBean.RenderViewBean renderViewBean2) {
            return renderViewBean2.getLevel() - renderViewBean.getLevel();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$r */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (C6299j4.this.f24691h1 && !C6299j4.this.f24687f1) {
                    C6299j4.this.f24691h1 = false;
                    C6299j4.this.m22252V0();
                } else {
                    if (C6299j4.this.f24670X != null) {
                        C6299j4.this.f24670X.m22497b();
                    }
                    C6299j4.this.m20861b0();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$s */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class s implements C6402mn.f {
        public s() {
        }

        @Override // com.beizi.fusion.C6402mn.f
        /* JADX INFO: renamed from: a */
        public void mo22384a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            try {
                if (!C6299j4.this.f24697k1) {
                    AbstractC6236go.m21587b(C6299j4.this.f24664U, C6299j4.this.f24644A0, Long.valueOf(System.currentTimeMillis()));
                }
                C6299j4.this.f24652I0 = "scroll";
                C6299j4.this.f23737b.setClickType(C6299j4.this.f24652I0);
                C6299j4.this.m20822I0();
                AbstractC6396mh.m23008a("BeiZis", "enter onScrollSlideCallBack ");
                C6299j4.this.m22281a(str, str2, str3, str4, str5, str6, str7, str8, 1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C6299j4(Context context, String str, long j2, View view, ViewGroup viewGroup, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, List list, int i2, int i3, AbstractC6426n3 abstractC6426n3) {
        this.f24664U = context;
        this.f24666V = str;
        this.f24668W = j2;
        this.f24672Y = viewGroup;
        this.f23740e = buyerBean;
        this.f23741f = forwardBean;
        this.f23739d = abstractC6426n3;
        this.f24674Z = new SplashContainer(context);
        this.f24676a0 = view;
        this.f24678b0 = list;
        this.f24671X0 = i2;
        this.f24673Y0 = i3;
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public void m22261Y0() {
        try {
            if (this.f24647D0 == null && (m20832P() || C6508q1.m23854i().m23881v())) {
                AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean = new AdSpacesBean.BuyerBean.RegionalClickViewBean();
                this.f24647D0 = regionalClickViewBean;
                regionalClickViewBean.setTitleColor("#FFFFFF");
                this.f24647D0.setTitle("点击跳转至网页或第三方应用");
                this.f24647D0.setRegionalClickUuid("-4");
                this.f24647D0.setIsDisableClick(0);
                AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean = new AdSpacesBean.BuyerBean.PercentPositionBean();
                percentPositionBean.setCenterX("50%");
                percentPositionBean.setCenterY("80%");
                this.f24647D0.setPosition(percentPositionBean);
            }
            AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean2 = this.f24647D0;
            if (regionalClickViewBean2 == null || this.f24655L0 == null || regionalClickViewBean2.getPosition() == null) {
                return;
            }
            String regionalClickUuid = this.f24647D0.getRegionalClickUuid();
            AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBeanM22298c = m22298c(this.f24647D0.getOrderData(), this.f24670X.m22501c());
            if (orderDataRegionalClickViewBeanM22298c != null) {
                AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView = orderDataRegionalClickViewBeanM22298c.getRegionalClickView();
                if (regionalClickView != null) {
                    regionalClickUuid = regionalClickView.getRegionalClickUuid();
                }
                this.f24655L0.m25045a(regionalClickView);
            } else {
                this.f24655L0.m25045a(this.f24647D0);
            }
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setRegionalClickUuid(regionalClickUuid);
                m20822I0();
            }
            this.f24655L0.m25047a(this.f24665U0);
            View viewM25044a = this.f24655L0.m25044a(AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getWidth()), AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getHeight()), this.f24647D0.getPosition(), true);
            this.f24663T0 = viewM25044a;
            if (viewM25044a != null) {
                ViewGroup.LayoutParams layoutParams = viewM25044a.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                    layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                    layoutParams2.topMargin = marginLayoutParams.topMargin;
                    try {
                        this.f24672Y.addView(this.f24663T0, layoutParams2);
                        this.f24655L0.m25046a(this);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public void m22263Z0() {
        try {
            AdSpacesBean.BuyerBean.RollViewBean rollView = this.f23740e.getRollView();
            this.f24657N0 = rollView;
            if (rollView == null) {
                return;
            }
            AdSpacesBean.BuyerBean.OrderDataRollViewBean orderDataRollViewBeanM22305d = m22305d(rollView.getOrderData(), this.f24670X.m22501c());
            AdSpacesBean.BuyerBean.RollViewBean rollView2 = (orderDataRollViewBeanM22305d == null || orderDataRollViewBeanM22305d.getRollView() == null) ? null : orderDataRollViewBeanM22305d.getRollView();
            if (rollView2 == null) {
                rollView2 = this.f24657N0;
            }
            if (rollView2.getPosition() == null) {
                return;
            }
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setRollViewUuid(rollView2.getRollViewUuid());
                m20822I0();
            }
            if (this.f24659P0 == null) {
                this.f24659P0 = new C6401mm(this.f24664U);
            }
            this.f24659P0.m23067a(this.f24665U0);
            this.f24659P0.m23063a(this.f24672Y, AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getWidth()), AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getHeight()), rollView2);
            AdSpacesBean.BuyerBean.RollViewBean rollViewBean = this.f24657N0;
            if (rollViewBean != null) {
                this.f24658O0 = rollViewBean.getCoolRollView();
            }
            m22278a(rollView2);
            this.f24659P0.m23069f();
            this.f24659P0.m23064a(new b(rollView2.getIsClick()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a1 */
    private void m22285a1() {
        try {
            if (this.f24648E0 != null) {
                this.f24693i1 = new C6402mn(this.f24664U);
                int width = this.f24674Z.getWidth();
                int height = this.f24674Z.getHeight();
                if (this.f24697k1) {
                    this.f24693i1.m23135a(this.f24650G0, m22327h1(), this.f24665U0.booleanValue(), width, height);
                } else {
                    AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f24649F0;
                    if (scrollClickBean != null) {
                        this.f24693i1.m23135a(scrollClickBean, m22327h1(), this.f24665U0.booleanValue(), width, height);
                    } else {
                        this.f24693i1.m23135a(this.f24648E0, m22327h1(), this.f24665U0.booleanValue(), width, height);
                    }
                }
                View viewM23133a = this.f24693i1.m23133a(this.f24674Z);
                ViewGroup.LayoutParams layoutParams = viewM23133a.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    ViewGroup viewGroup = this.f24672Y;
                    if (viewGroup != null) {
                        viewGroup.addView(viewM23133a, layoutParams2);
                    }
                }
                this.f24693i1.m23134a(new s());
                this.f24693i1.m23137k();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b1 */
    private void m22296b1() {
        try {
            if (this.f24648E0 != null) {
                this.f24695j1 = new C6374ln(this.f24664U);
                int width = this.f24674Z.getWidth();
                int height = this.f24674Z.getHeight();
                if (this.f24697k1) {
                    this.f24695j1.m22866a(this.f24650G0, m22327h1(), this.f24665U0.booleanValue(), width, height);
                } else {
                    AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f24649F0;
                    if (scrollClickBean != null) {
                        this.f24695j1.m22866a(scrollClickBean, m22327h1(), this.f24665U0.booleanValue(), width, height);
                    } else {
                        this.f24695j1.m22866a(this.f24648E0, m22327h1(), this.f24665U0.booleanValue(), width, height);
                    }
                }
                View viewM22864a = this.f24695j1.m22864a(this.f24674Z);
                ViewGroup.LayoutParams layoutParams = viewM22864a.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, layoutParams.height);
                    layoutParams2.topMargin = marginLayoutParams.topMargin;
                    layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                    ViewGroup viewGroup = this.f24672Y;
                    if (viewGroup != null) {
                        viewGroup.addView(viewM22864a, layoutParams2);
                    }
                }
                this.f24695j1.m22865a(new a());
                this.f24695j1.m22868i();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public void m22303c1() {
        int style;
        String scrollClickUuid;
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f24648E0;
            if (scrollClickBean == null) {
                return;
            }
            AdSpacesBean.BuyerBean.ScrollClickBean coolScrollClick = scrollClickBean.getCoolScrollClick();
            this.f24650G0 = coolScrollClick;
            if (coolScrollClick != null && (m22299c(coolScrollClick.getUserProtectTime()) || m22293b(this.f24650G0.getCoolTime()))) {
                this.f24697k1 = true;
            }
            if (this.f24697k1) {
                style = this.f24650G0.getStyle();
            } else {
                AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBeanM22310e = m22310e(this.f24648E0.getOrderData(), this.f24670X.m22501c());
                if (orderDataScrollViewOrderBeanM22310e != null) {
                    this.f24649F0 = orderDataScrollViewOrderBeanM22310e.getScrollClick();
                }
                AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean2 = this.f24649F0;
                style = scrollClickBean2 != null ? scrollClickBean2.getStyle() : this.f24648E0.getStyle();
            }
            if (this.f24697k1) {
                scrollClickUuid = this.f24650G0.getScrollClickUuid();
            } else {
                AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean3 = this.f24649F0;
                scrollClickUuid = scrollClickBean3 != null ? scrollClickBean3.getScrollClickUuid() : this.f24648E0.getScrollClickUuid();
            }
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setScrollClickUuid(scrollClickUuid);
                m20822I0();
            }
            if (style == 1) {
                m22285a1();
            } else if (style == 2) {
                m22296b1();
            } else {
                m22258X0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d1 */
    private void m22309d1() {
        View view;
        View.OnClickListener onClickListener;
        if (this.f24700m0 || (view = this.f24676a0) == null || (onClickListener = this.f24653J0) == null) {
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public void m22316e1() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (this.f24654K0 == null) {
                this.f24654K0 = new C6742wn(this.f24664U);
            }
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24712y0;
            if (shakeViewBean == null || this.f24654K0 == null || shakeViewBean.getPosition() == null) {
                return;
            }
            this.f24667V0 = true;
            String shakeViewUuid = this.f24712y0.getShakeViewUuid();
            AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM22317f = m22317f(this.f24712y0.getOrderData(), this.f24670X.m22501c());
            if (orderDataShakeViewBeanM22317f == null || orderDataShakeViewBeanM22317f.getShakeView() == null) {
                shakeView = null;
            } else {
                shakeView = orderDataShakeViewBeanM22317f.getShakeView();
                if (shakeView != null) {
                    shakeViewUuid = shakeView.getShakeViewUuid();
                }
            }
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setShakeViewUuid(shakeViewUuid);
                m20822I0();
            }
            this.f24654K0.m25526a(this.f24665U0);
            View viewM25516a = this.f24654K0.m25516a(AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getWidth()), AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getHeight()), this.f24712y0.getPosition());
            if (viewM25516a != null) {
                ViewGroup.LayoutParams layoutParams = viewM25516a.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                    layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                    layoutParams2.topMargin = marginLayoutParams.topMargin;
                    this.f24672Y.addView(viewM25516a, layoutParams2);
                }
            }
            m22345n1();
            m22292b(shakeView);
            this.f24654K0.m25525a(this);
            m22279a(shakeView, viewM25516a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: f1 */
    private void m22321f1() {
        boolean z = false;
        for (int i2 = 0; i2 < this.f24678b0.size(); i2++) {
            AdSpacesBean.RenderViewBean renderViewBean = (AdSpacesBean.RenderViewBean) this.f24678b0.get(i2);
            String type = renderViewBean.getType();
            if ("SKIPVIEW".equals(type)) {
                this.f24682d0.add(renderViewBean);
            } else if ("MATERIALVIEW".equals(type)) {
                this.f24680c0.add(renderViewBean);
            }
        }
        if (this.f24682d0.size() > 0) {
            AdSpacesBean.RenderViewBean renderViewBean2 = (AdSpacesBean.RenderViewBean) this.f24682d0.get(0);
            this.f24706s0 = renderViewBean2;
            if (renderViewBean2 != null) {
                this.f24703p0 = renderViewBean2.getTapPosition();
                this.f24702o0 = this.f24706s0.getLayerPosition();
                long skipViewTotalTime = this.f24706s0.getSkipViewTotalTime();
                if (skipViewTotalTime > 0) {
                    this.f24694j0 = skipViewTotalTime;
                }
                long skipUnavailableTime = this.f24706s0.getSkipUnavailableTime();
                if (skipUnavailableTime > 0) {
                    this.f24698l0 = skipUnavailableTime;
                }
                this.f24707t0 = this.f24706s0.getShowCountDown();
                this.f24708u0 = this.f24706s0.getShowBorder();
                String skipText = this.f24706s0.getSkipText();
                this.f24709v0 = skipText;
                if (TextUtils.isEmpty(skipText)) {
                    this.f24709v0 = "跳过";
                }
                String textColor = this.f24706s0.getTextColor();
                this.f24710w0 = textColor;
                if (TextUtils.isEmpty(textColor)) {
                    this.f24710w0 = "#FFFFFF";
                }
                String countDownColor = this.f24706s0.getCountDownColor();
                this.f24711x0 = countDownColor;
                if (TextUtils.isEmpty(countDownColor)) {
                    this.f24711x0 = "#FFFFFF";
                }
                this.f24691h1 = AbstractC6555rl.m24188a(this.f24706s0.getRandomClick());
                List<AdSpacesBean.PassPolicyBean> passPolicy = this.f24706s0.getPassPolicy();
                if (passPolicy != null && passPolicy.size() > 0) {
                    for (AdSpacesBean.PassPolicyBean passPolicyBean : passPolicy) {
                        String passType = passPolicyBean.getPassType();
                        int passPercent = passPolicyBean.getPassPercent();
                        passType.getClass();
                        ?? r7 = -1;
                        r7 = -1;
                        r7 = -1;
                        r7 = -1;
                        switch (passType.hashCode()) {
                            case 601561940:
                                if (passType.equals("RANDOMPASS")) {
                                    r7 = z;
                                }
                                break;
                            case 1028793094:
                                if (passType.equals("WAITPASS")) {
                                    r7 = 1;
                                }
                                break;
                            case 1122973890:
                                if (passType.equals("LAYERPASS")) {
                                    r7 = 2;
                                }
                                break;
                        }
                        switch (r7) {
                            case 0:
                                this.f24686f0 = AbstractC6555rl.m24188a(passPercent);
                                z = false;
                                break;
                            case 1:
                                this.f24684e0 = AbstractC6555rl.m24188a(passPercent);
                                z = false;
                                break;
                            case 2:
                                AdSpacesBean.PositionBean positionBean = this.f24702o0;
                                if (positionBean != null && this.f24703p0 != null) {
                                    double centerX = positionBean.getCenterX();
                                    double centerY = this.f24702o0.getCenterY();
                                    double width = this.f24702o0.getWidth();
                                    double height = this.f24702o0.getHeight();
                                    double centerX2 = this.f24703p0.getCenterX();
                                    double centerY2 = this.f24703p0.getCenterY();
                                    double width2 = this.f24703p0.getWidth();
                                    double height2 = this.f24703p0.getHeight();
                                    if ((centerX > 0.0d && centerX2 > 0.0d && centerX != centerX2) || ((centerY > 0.0d && centerY2 > 0.0d && centerY != centerY2) || ((width > 0.0d && width2 > 0.0d && width != width2) || (height > 0.0d && height2 > 0.0d && height != height2)))) {
                                        this.f24688g0 = AbstractC6555rl.m24188a(passPercent);
                                    }
                                    if (width2 * height2 < width * height) {
                                        this.f24690h0 = true;
                                    }
                                    z = false;
                                }
                                break;
                        }
                    }
                }
            }
        }
        if (this.f24680c0.size() > 0) {
            Collections.sort(this.f24680c0, new q());
        }
    }

    /* JADX INFO: renamed from: g1 */
    private View m22324g1() {
        View view;
        String str;
        this.f24653J0 = new r();
        if (this.f24700m0) {
            View view2 = this.f24676a0;
            if (view2 != null) {
                view2.setVisibility(8);
                view2.setAlpha(0.0f);
            }
            SkipView skipView = new SkipView(this.f24664U);
            this.f24676a0 = skipView;
            skipView.setOnClickListener(this.f24653J0);
            CircleProgressView circleProgressView = new CircleProgressView(this.f24664U);
            this.f24701n0 = circleProgressView;
            circleProgressView.setAlpha(0.0f);
            view = this.f24701n0;
            str = "beizi";
        } else {
            view = this.f24676a0;
            if (view != null) {
                CircleProgressView circleProgressView2 = new CircleProgressView(this.f24664U);
                this.f24701n0 = circleProgressView2;
                circleProgressView2.setAlpha(0.0f);
                view = this.f24701n0;
                str = "app";
            } else {
                str = "buyer";
            }
        }
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setSkipType(str);
            m20822I0();
        }
        return view;
    }

    /* JADX INFO: renamed from: h1 */
    private boolean m22327h1() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return false;
        }
        try {
            C6823zk c6823zkM22517p = c6203fj.m22517p();
            if (c6823zkM22517p == null) {
                return false;
            }
            boolean z = true;
            if (c6823zkM22517p.m26351d() != 1) {
                z = false;
            }
            this.f24689g1 = z;
            return z;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: i1 */
    private boolean m22330i1() {
        try {
            if (this.f23740e.getInteractionRules() != null && this.f23740e.getInteractionRules().size() > 0) {
                if ("shake".equals(AbstractC6130d2.m20517a(this.f23740e.getInteractionRules(), AbstractC6555rl.m24189b(100))) && !m20832P() && !C6508q1.m23854i().m23881v() && this.f24712y0 != null) {
                    return true;
                }
            } else if (!m20832P() && !C6508q1.m23854i().m23881v() && this.f24712y0 != null) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public void m22333j1() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            m22309d1();
            this.f23739d.m23251b(mo20402x(), (View) null);
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m22336k1() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return;
        }
        try {
            C6823zk c6823zkM22517p = c6203fj.m22517p();
            if (c6823zkM22517p == null) {
                return;
            }
            int iM26345a = c6823zkM22517p.m26345a();
            boolean z = true;
            if (c6823zkM22517p.m26351d() != 1) {
                z = false;
            }
            this.f24689g1 = z;
            if (iM26345a <= 0) {
                return;
            }
            new Handler().postDelayed(new g(), iM26345a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public void m22339l1() {
        StringBuilder sb = new StringBuilder();
        sb.append("shakeViewBean != null ? ");
        sb.append(this.f24712y0 != null);
        sb.append(",regionalClickViewBean != null ? ");
        sb.append(this.f24647D0 != null);
        sb.append(",fullScreenClickBean != null ? ");
        sb.append(this.f24651H0 != null);
        AbstractC6396mh.m23008a("BeiZis", sb.toString());
        this.f24674Z.getViewTreeObserver().addOnGlobalLayoutListener(new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m22342m1() {
        try {
            List list = this.f24662S0;
            if (list != null && list.size() != 0) {
                for (AdSpacesBean.ScreenConfigVoBean screenConfigVoBean : this.f24662S0) {
                    float width = this.f24674Z.getWidth();
                    float height = this.f24674Z.getHeight();
                    if (width == 0.0f) {
                        width = this.f24704q0;
                    }
                    float f2 = width;
                    float f3 = height == 0.0f ? this.f24705r0 : height;
                    String screenW = screenConfigVoBean.getScreenW();
                    String screenH = screenConfigVoBean.getScreenH();
                    String screenX = screenConfigVoBean.getScreenX();
                    String screenY = screenConfigVoBean.getScreenY();
                    int i2 = (TextUtils.isEmpty(screenW) || screenW.equals("0")) ? (int) f2 : screenW.endsWith("%") ? (((int) f2) * Integer.parseInt(screenW.substring(0, screenW.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(screenW));
                    int i3 = (TextUtils.isEmpty(screenH) || screenH.equals("0")) ? (int) f3 : screenH.endsWith("%") ? (((int) f3) * Integer.parseInt(screenH.substring(0, screenH.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(screenH));
                    int i4 = (TextUtils.isEmpty(screenX) || screenX.equals("0")) ? (int) f2 : screenX.endsWith("%") ? (((int) f2) * Integer.parseInt(screenX.substring(0, screenX.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(screenX));
                    int i5 = (TextUtils.isEmpty(screenY) || screenY.equals("0")) ? (int) f3 : screenY.endsWith("%") ? (((int) f3) * Integer.parseInt(screenY.substring(0, screenY.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(screenY));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
                    int i6 = i5 - (i3 / 2);
                    int i7 = i4 - (i2 / 2);
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    layoutParams.topMargin = i6;
                    layoutParams.leftMargin = i7;
                    ImageView imageView = new ImageView(this.f24664U);
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView.setVisibility(0);
                    imageView.setLayoutParams(layoutParams);
                    String screenImage = screenConfigVoBean.getScreenImage();
                    if (!TextUtils.isEmpty(screenImage) && screenImage.contains("http")) {
                        C5991a4.m19447a(this.f24664U).m19455b(screenImage).m19461a(imageView);
                    }
                    float[] fArr = new float[1];
                    float[] fArr2 = new float[1];
                    imageView.setOnClickListener(new d(fArr, imageView, fArr2, f2, f3));
                    imageView.setOnTouchListener(new e(fArr, fArr2, new float[1], new float[1]));
                    this.f24672Y.addView(imageView, layoutParams);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n1 */
    private void m22345n1() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24712y0;
        if (shakeViewBean == null) {
            return;
        }
        int sensorParam = shakeViewBean.getSensorParam();
        int compliantAngle = this.f24712y0.getCompliantAngle();
        boolean zIsReturnAngle = this.f24712y0.isReturnAngle();
        int isUnidirection = this.f24712y0.getIsUnidirection();
        C6203fj c6203fj = this.f24670X;
        Map mapM22519r = c6203fj != null ? c6203fj.m22519r() : null;
        C6742wn c6742wn = this.f24654K0;
        if (c6742wn == null) {
            return;
        }
        c6742wn.m25519a(sensorParam, compliantAngle, zIsReturnAngle, isUnidirection, mapM22519r);
    }

    /* JADX INFO: renamed from: o1 */
    private void m22348o1() {
        int i2 = (int) (((double) this.f24704q0) * 0.15d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, (int) (((double) i2) * 0.45d));
        layoutParams.gravity = 53;
        layoutParams.topMargin = AbstractC6670vo.m25097a(this.f24664U, 20.0f);
        layoutParams.rightMargin = AbstractC6670vo.m25097a(this.f24664U, 20.0f);
        ViewGroup viewGroup = this.f24672Y;
        if (viewGroup != null) {
            viewGroup.addView(this.f24676a0, layoutParams);
        }
        View view = this.f24676a0;
        if (view != null) {
            this.f24707t0 = 1;
            this.f24708u0 = 1;
            ((SkipView) view).setData(1, 0);
            ((SkipView) this.f24676a0).setText(String.format("跳过 %d", Integer.valueOf(this.f24683d1)));
            this.f24676a0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public void m22351p1() {
        float pivotX;
        float pivotY;
        int height;
        try {
            View view = this.f24676a0;
            if (view == null) {
                return;
            }
            view.getLocationOnScreen(new int[2]);
            if (this.f24703p0 != null) {
                float f2 = this.f24704q0;
                float height2 = this.f24672Y.getHeight();
                if (height2 == 0.0f) {
                    height2 = this.f24705r0 - AbstractC6670vo.m25097a(this.f24664U, 100.0f);
                }
                int width = (int) (((double) f2) * this.f24703p0.getWidth() * 0.01d);
                int height3 = (int) (((double) width) * this.f24703p0.getHeight() * 0.01d);
                ViewGroup.LayoutParams layoutParams = this.f24701n0.getLayoutParams();
                layoutParams.width = width;
                layoutParams.height = height3;
                this.f24701n0.setLayoutParams(layoutParams);
                pivotX = (f2 * ((float) (this.f24703p0.getCenterX() * 0.01d))) - (width / 2);
                pivotY = height2 * ((float) (this.f24703p0.getCenterY() * 0.01d));
                height = height3 / 2;
            } else {
                pivotX = (r2[0] + this.f24676a0.getPivotX()) - (this.f24701n0.getWidth() / 2);
                pivotY = r2[1] + this.f24676a0.getPivotY();
                height = this.f24701n0.getHeight() / 2;
            }
            this.f24701n0.setX(pivotX);
            this.f24701n0.setY(pivotY - height);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public void m22354q1() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null || this.f24672Y == null || this.f24674Z == null) {
            return;
        }
        try {
            C6442nj c6442njM22516o = c6203fj.m22516o();
            if (c6442njM22516o != null && c6442njM22516o.m23361f() > 0) {
                this.f24699l1 = new C6470oj();
                this.f24699l1.m23530a(c6442njM22516o.m23365h() == 0 ? this.f24672Y : this.f24674Z, this.f24674Z.getWidth(), this.f24674Z.getHeight(), c6442njM22516o, new f());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: r1 */
    private void m22357r1() {
        if (this.f24684e0) {
            m20881m0();
        }
        if (this.f24686f0) {
            m20884o0();
        }
        if (this.f24688g0) {
            m20882n0();
        }
        if (this.f24690h0) {
            m20885p0();
        }
        this.f24696k0 = this.f24694j0 - this.f24698l0;
    }

    /* JADX INFO: renamed from: com.beizi.fusion.j4$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k extends AbstractC6480p1 {

        /* JADX INFO: renamed from: a */
        boolean f24743a = false;

        public k() {
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo20405a(int i) {
            Log.d("BeiZis", "showBeiZiSplash onAdFailedToLoad:" + i);
            C6299j4.this.m20854a(String.valueOf(i), i);
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: b */
        public void mo20407b() {
            Log.d("BeiZis", "showBeiZiSplash onAdClosed()");
            try {
                if (C6299j4.this.f23739d != null) {
                    C6299j4.this.f23739d.m23254c(C6299j4.this.mo20402x());
                }
                C6299j4.this.m20863c0();
                if (C6299j4.this.f24654K0 != null) {
                    C6299j4.this.f24654K0.m25543q();
                }
                if (C6299j4.this.f24655L0 != null) {
                    C6299j4.this.f24655L0.m25048e();
                }
                if (C6299j4.this.f24656M0 != null) {
                    C6299j4.this.f24656M0.m22614b();
                }
                if (C6299j4.this.f24659P0 != null) {
                    C6299j4.this.f24659P0.m23071h();
                }
                if (C6299j4.this.f24661R0 != null) {
                    C6299j4.this.f24661R0.m24598f();
                }
                if (C6299j4.this.f24693i1 != null) {
                    C6299j4.this.f24693i1.m23136c();
                }
                if (C6299j4.this.f24695j1 != null) {
                    C6299j4.this.f24695j1.m22867c();
                }
                C6299j4.this.m22246T0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: c */
        public void mo20408c() {
            if (C6508q1.m23854i().m23880u() && C6299j4.this.f24668W - (System.currentTimeMillis() - C6299j4.this.f23739d.m23273u()) < C6299j4.this.f24677a1) {
                Log.d("BeiZis", "showBeiZiSplash onAdLoaded slow");
                C6299j4.this.f24675Z0 = true;
                C6299j4.this.m20854a(String.valueOf(3), 3);
                return;
            }
            Log.d("BeiZis", "showBeiZiSplash onAdLoaded:" + System.currentTimeMillis());
            C6299j4 c6299j4 = C6299j4.this;
            c6299j4.f24683d1 = c6299j4.f24670X.m22506e();
            C6299j4.this.f23745j = EnumC6102c2.ADLOAD;
            if (C6299j4.this.f24670X.m22518q() != null) {
                try {
                    C6299j4 c6299j42 = C6299j4.this;
                    c6299j42.m20841a(Double.parseDouble(c6299j42.f24670X.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6299j4 c6299j43 = C6299j4.this;
            c6299j43.f24665U0 = Boolean.valueOf(c6299j43.f24670X.m22520s());
            C6299j4 c6299j44 = C6299j4.this;
            c6299j44.f24679b1 = c6299j44.f24670X.m22522u();
            if (C6299j4.this.f24670X != null) {
                C6299j4 c6299j45 = C6299j4.this;
                c6299j45.f23720E = c6299j45.f24670X.m22510i();
                if (C6299j4.this.f23720E != null) {
                    C6299j4 c6299j46 = C6299j4.this;
                    c6299j46.f23721F = c6299j46.f23720E.m21445c();
                    if (C6299j4.this.f23721F != 0) {
                        C6299j4 c6299j47 = C6299j4.this;
                        c6299j47.f23722G = c6299j47.f23720E.m21449f() + 1;
                    }
                }
                C6299j4 c6299j48 = C6299j4.this;
                c6299j48.f23723H = c6299j48.f24670X.m22514m();
            }
            if (C6299j4.this.f24679b1) {
                C6299j4 c6299j49 = C6299j4.this;
                c6299j49.f24681c1 = c6299j49.f24670X.m22507f();
                C6299j4.this.f23737b.setIsCacheAd("1");
                if (C6299j4.this.f24681c1 > 0) {
                    C6299j4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6299j4.this.f24681c1));
                }
                C6299j4.this.m20822I0();
            }
            C6299j4.this.m20871g0();
            if (C6299j4.this.m20837W()) {
                C6299j4.this.m22333j1();
            } else {
                C6299j4.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: d */
        public void mo20409d() {
            Log.d("BeiZis", "showBeiZiSplash onAdShown()");
            C6299j4.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6299j4.this.f24679b1) {
                C6299j4.this.f23737b.setIsCacheAd("1");
                if (C6299j4.this.f24681c1 > 0) {
                    C6299j4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6299j4.this.f24681c1));
                }
                C6299j4.this.m20822I0();
            }
            if (C6299j4.this.f23739d != null) {
                if (C6299j4.this.f23739d.m23277z() != 2) {
                    C6299j4.this.f23739d.m23256d(C6299j4.this.mo20402x());
                }
                C6299j4.this.m20829M0();
            }
            C6299j4.this.m20876j0();
            C6299j4.this.m20902z0();
            C6299j4.this.m20868e0();
            C6299j4.this.m22354q1();
            C6299j4.this.m22336k1();
            C6299j4.this.m22232O0();
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo20404a() {
            Log.d("BeiZis", "showBeiZiSplash onAdClicked()");
            AbstractC6236go.m21587b(C6299j4.this.f24664U, "uniteTime", Long.valueOf(System.currentTimeMillis()));
            if (C6299j4.this.f23724I && C6299j4.this.f23740e != null) {
                C6299j4.this.f23737b.setCallBackStrategyUuid(C6299j4.this.f23740e.getCallBackStrategyUuid());
                C6299j4.this.m20822I0();
            }
            C6299j4.this.m20856a0();
            C6299j4 c6299j4 = C6299j4.this;
            c6299j4.m20845a(c6299j4.f24664U, C6299j4.this.f24672Y, C6299j4.this.f23723H);
            if (C6299j4.this.m20831O()) {
                C6299j4.this.f24669W0 = true;
                if (C6299j4.this.f23739d != null) {
                    C6299j4.this.f23739d.m23250b(C6299j4.this.mo20402x());
                    C6299j4.this.m20824J0();
                }
                C6299j4.this.m20839Z();
            }
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo22381a(long j) {
            try {
                if (!this.f24743a) {
                    C6299j4.this.m22351p1();
                    this.f24743a = true;
                }
                if (C6299j4.this.f24700m0) {
                    if (C6299j4.this.f24698l0 > 0 && C6299j4.this.f24698l0 <= C6299j4.this.f24694j0) {
                        if (C6299j4.this.f24684e0) {
                            if (C6299j4.this.f24696k0 <= 0 || j <= C6299j4.this.f24696k0) {
                                C6299j4.this.f24692i0 = false;
                                C6299j4.this.f24676a0.setAlpha(1.0f);
                            } else {
                                C6299j4.this.f24692i0 = true;
                                C6299j4.this.f24676a0.setAlpha(0.2f);
                            }
                        }
                        if (C6299j4.this.f24698l0 == C6299j4.this.f24694j0) {
                            C6299j4.this.f24676a0.setEnabled(false);
                        } else {
                            C6299j4.this.f24676a0.setEnabled(true);
                        }
                    }
                    C6299j4.this.m22311e(Math.round(j / 1000.0f));
                }
                if (C6299j4.this.f23739d == null || C6299j4.this.f23739d.m23277z() == 2) {
                    return;
                }
                C6299j4.this.f23739d.m23235a(j);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public void m22229N0() {
        List listM22509h;
        ViewGroup viewGroup;
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj != null && (listM22509h = c6203fj.m22509h()) != null && !listM22509h.isEmpty() && (viewGroup = this.f24674Z) != null) {
                float width = viewGroup.getWidth();
                float height = this.f24674Z.getHeight();
                if (width == 0.0f) {
                    width = this.f24704q0;
                }
                float f2 = width;
                if (height == 0.0f) {
                    height = this.f24705r0;
                }
                float f3 = height;
                Iterator it = listM22509h.iterator();
                while (it.hasNext()) {
                    C6133d5 c6133d5 = (C6133d5) it.next();
                    if (c6133d5 != null) {
                        C6205fl c6205flM20633c = c6133d5.m20633c();
                        String strM21228e = c6205flM20633c.m21228e();
                        String strM21224c = c6205flM20633c.m21224c();
                        String strM21220a = c6205flM20633c.m21220a();
                        String strM21222b = c6205flM20633c.m21222b();
                        int i2 = (TextUtils.isEmpty(strM21228e) || strM21228e.equals("0")) ? (int) f2 : strM21228e.endsWith("%") ? (((int) f2) * Integer.parseInt(strM21228e.substring(0, strM21228e.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(strM21228e));
                        int i3 = (TextUtils.isEmpty(strM21224c) || strM21224c.equals("0")) ? (int) f3 : strM21224c.endsWith("%") ? (((int) f3) * Integer.parseInt(strM21224c.substring(0, strM21224c.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(strM21224c));
                        int i4 = (TextUtils.isEmpty(strM21220a) || strM21220a.equals("0")) ? (int) f2 : strM21220a.endsWith("%") ? (((int) f2) * Integer.parseInt(strM21220a.substring(0, strM21220a.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(strM21220a));
                        int i5 = (TextUtils.isEmpty(strM21222b) || strM21222b.equals("0")) ? (int) f3 : strM21222b.endsWith("%") ? (((int) f3) * Integer.parseInt(strM21222b.substring(0, strM21222b.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f24664U, Integer.parseInt(strM21222b));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
                        int i6 = i5 - (i3 / 2);
                        int i7 = i4 - (i2 / 2);
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        if (i7 < 0) {
                            i7 = 0;
                        }
                        layoutParams.topMargin = i6;
                        layoutParams.leftMargin = i7;
                        ImageView imageView = new ImageView(this.f24664U);
                        imageView.setVisibility(0);
                        imageView.setLayoutParams(layoutParams);
                        String strM20628a = c6133d5.m20628a();
                        if (!TextUtils.isEmpty(strM20628a) && strM20628a.startsWith("#")) {
                            imageView.setBackgroundColor(Color.parseColor(strM20628a));
                        }
                        String strM20631b = c6133d5.m20631b();
                        if (!TextUtils.isEmpty(strM20631b) && strM20631b.contains("http")) {
                            C5991a4.m19447a(this.f24664U).m19455b(strM20631b).m19461a(imageView);
                        }
                        float[] fArr = new float[1];
                        float[] fArr2 = new float[1];
                        Iterator it2 = it;
                        imageView.setOnClickListener(new h(fArr, imageView, fArr2, f2, f3));
                        imageView.setOnTouchListener(new i(fArr, fArr2, new float[1], new float[1]));
                        this.f24674Z.addView(imageView, layoutParams);
                        it = it2;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m22232O0() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m22234P0() {
        View viewM22324g1 = m22324g1();
        if (this.f24701n0 != null) {
            this.f24672Y.addView(this.f24701n0, new FrameLayout.LayoutParams(-2, -2));
        }
        this.f24670X.m21211a(viewM22324g1);
        m22240R0();
        if (this.f24700m0) {
            m22357r1();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m22237Q0() {
        C6742wn c6742wn;
        try {
            if (this.f23720E != null && (c6742wn = this.f24654K0) != null) {
                if (this.f24713z0 == null) {
                    c6742wn.m25518a(1.9d, 1.5d);
                }
                if (this.f23722G != 1) {
                    return;
                }
                double dM21442b = this.f23720E.m21442b();
                double dM21438a = this.f23720E.m21438a();
                double dM25539i = this.f24654K0.m25539i();
                double dM25540j = this.f24654K0.m25540j();
                if (dM21438a > 0.0d && dM25539i > 0.0d && dM25539i < dM21438a) {
                    this.f23722G = 2;
                } else {
                    if (dM21442b <= 0.0d || dM25540j <= 0.0d || dM25540j >= dM21442b) {
                        return;
                    }
                    this.f23722G = 2;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: R0 */
    private void m22240R0() {
        C6205fl c6205flM22511j;
        if (!this.f24700m0) {
            View view = this.f24676a0;
            if (view != null) {
                view.setVisibility(0);
                this.f24676a0.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (this.f24702o0 == null || this.f24706s0 == null) {
            m22348o1();
            return;
        }
        float f2 = this.f24704q0;
        float height = this.f24672Y.getHeight();
        if (height == 0.0f) {
            height = this.f24705r0 - AbstractC6670vo.m25097a(this.f24664U, 100.0f);
        }
        int width = (int) (((double) f2) * this.f24702o0.getWidth() * 0.01d);
        if (this.f24702o0.getHeight() < 12.0d) {
            m22348o1();
            return;
        }
        int height2 = (int) (((double) width) * this.f24702o0.getHeight() * 0.01d);
        int paddingHeight = (int) (((double) height2) * this.f24706s0.getPaddingHeight() * 0.01d);
        if (paddingHeight < 0) {
            paddingHeight = 0;
        }
        ((SkipView) this.f24676a0).setData(this.f24708u0, paddingHeight);
        m22311e(this.f24683d1);
        this.f24672Y.addView(this.f24676a0, new FrameLayout.LayoutParams(width, height2));
        float centerX = (((float) (this.f24702o0.getCenterX() * 0.01d)) * f2) - (width / 2);
        float centerY = (((float) (this.f24702o0.getCenterY() * 0.01d)) * height) - (height2 / 2);
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj != null && (c6205flM22511j = c6203fj.m22511j()) != null) {
                String strM21220a = c6205flM22511j.m21220a();
                String strM21226d = c6205flM22511j.m21226d();
                if (!TextUtils.isEmpty(strM21220a)) {
                    centerX = strM21220a.endsWith("%") ? (f2 * Integer.parseInt(strM21220a.substring(0, strM21220a.indexOf("%")))) / 100.0f : Integer.parseInt(strM21220a);
                }
                if (!TextUtils.isEmpty(strM21226d)) {
                    centerY = strM21226d.endsWith("%") ? ((height * Integer.parseInt(strM21226d.substring(0, strM21226d.indexOf("%")))) / 100.0f) + (height2 / 2) : Integer.parseInt(strM21226d);
                }
            }
        } catch (Exception unused) {
        }
        this.f24676a0.setX(centerX);
        this.f24676a0.setY(centerY);
        View view2 = this.f24676a0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m22243S0() {
        try {
            this.f24687f1 = true;
            C6203fj c6203fj = this.f24670X;
            if (c6203fj != null) {
                c6203fj.m21216x();
            }
            C6470oj c6470oj = this.f24699l1;
            if (c6470oj != null) {
                c6470oj.m23532c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public void m22246T0() {
        try {
            C6470oj c6470oj = this.f24699l1;
            if (c6470oj != null) {
                c6470oj.m23531b();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: U0 */
    private void m22249U0() {
        ViewGroup viewGroup;
        boolean z;
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null || !c6203fj.m22521t() || (viewGroup = this.f24672Y) == null) {
            m20809B();
            return;
        }
        viewGroup.removeAllViews();
        this.f24672Y.addView(this.f24674Z);
        AdSpacesBean.BuyerBean buyerBean = this.f23740e;
        boolean z2 = false;
        if (buyerBean != null) {
            boolean z3 = buyerBean.getIsImageSpeed() == 1;
            z = this.f23740e.getIsHideInteraction() == 1;
            z2 = z3;
        } else {
            z = false;
        }
        if (!z2) {
            m22339l1();
            return;
        }
        this.f24670X.m21212a(new l(z));
        if (z) {
            return;
        }
        m22339l1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public synchronized void m22252V0() {
        try {
            if (this.f24687f1) {
                return;
            }
            this.f24687f1 = true;
            this.f24652I0 = "regionalClick";
            this.f23737b.setClickType("regionalClick");
            m20822I0();
            AbstractC6396mh.m23008a("BeiZis", "enter onClick");
            double width = this.f24674Z.getWidth();
            int[] iArr = {((int) (0.1d * width)) / 2, (int) (((double) this.f24674Z.getHeight()) * 0.8d)};
            int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (width * 0.9d)) / 2, AbstractC6670vo.m25097a(this.f24664U, 65.0f) / 2);
            m22281a(String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 0);
            return;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public void m22255W0() {
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule = this.f23740e.getEulerAngleRule();
            this.f24660Q0 = eulerAngleRule;
            if (eulerAngleRule == null) {
                return;
            }
            AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBeanM22269a = m22269a(eulerAngleRule.getOrderData(), this.f24670X.m22501c());
            AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule2 = (orderDataEulerAngleViewBeanM22269a == null || orderDataEulerAngleViewBeanM22269a.getEulerAngleRule() == null) ? null : orderDataEulerAngleViewBeanM22269a.getEulerAngleRule();
            if (eulerAngleRule2 != null) {
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setEulerAngleUuid(eulerAngleRule2.getEulerAngleUuid());
                    m20822I0();
                }
            } else {
                EventBean eventBean2 = this.f23737b;
                if (eventBean2 != null) {
                    eventBean2.setEulerAngleUuid(this.f24660Q0.getEulerAngleUuid());
                    m20822I0();
                }
            }
            if (this.f24661R0 == null) {
                this.f24661R0 = new C6597t7(this.f24664U, this.f23744i, this.f24660Q0, eulerAngleRule2);
            }
            this.f24661R0.m24596a(this.f24665U0);
            this.f24661R0.m24594a(this.f24672Y, AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getWidth()), AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getHeight()));
            this.f24661R0.m24595a(new c());
            this.f24661R0.m24597e();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: X0 */
    private void m22258X0() {
        if (this.f24648E0 == null) {
            return;
        }
        C6346kn c6346kn = new C6346kn(this.f24664U);
        this.f24656M0 = c6346kn;
        if (this.f24697k1) {
            c6346kn.m22612a(this.f24650G0);
        } else {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f24649F0;
            if (scrollClickBean != null) {
                c6346kn.m22612a(scrollClickBean);
            } else {
                c6346kn.m22612a(this.f24648E0);
            }
        }
        this.f24656M0.m22613a(this.f24665U0);
        View viewM22609a = this.f24656M0.m22609a(AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getWidth()), AbstractC6670vo.m25103b(this.f24664U, this.f24674Z.getHeight()), this.f24648E0.getPosition());
        if (viewM22609a != null) {
            ViewGroup.LayoutParams layoutParams = viewM22609a.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                layoutParams2.topMargin = marginLayoutParams.topMargin;
                try {
                    this.f24672Y.addView(viewM22609a, layoutParams2);
                    this.f24656M0.m22611a(this);
                    m22280a(this.f24648E0.getScrollDirection(), this.f24648E0.getScrollDistance(), this);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        Object obj;
        EventBean eventBean;
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        this.f24712y0 = shakeView;
        if (shakeView != null) {
            this.f24713z0 = shakeView.getCoolShakeView();
        }
        this.f24647D0 = this.f23740e.getRegionalClickView();
        this.f24651H0 = this.f23740e.getFullScreenClick();
        this.f24648E0 = this.f23740e.getScrollClick();
        this.f24662S0 = this.f23740e.getScreenConfigVo();
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f23740e;
            if (buyerBean != null && buyerBean.getIsImageSpeed() == 1 && (eventBean = this.f23737b) != null) {
                eventBean.setIsImageSpeed("1");
                m20822I0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m20872h0();
        m20827L0();
        k kVar = new k();
        C6203fj c6203fj = new C6203fj(this.f24664U, this.f24674Z, null, this.f23744i);
        this.f24670X = c6203fj;
        c6203fj.m22490a((int) this.f24668W);
        this.f24670X.m22493a(this.f23740e);
        try {
            this.f24670X.m22492a(this.f23737b.m86984clone());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.f24670X.m21209a(10, 20, 10, 10);
        this.f24670X.m22500b(true);
        this.f24670X.m21213a(kVar);
        this.f24670X.m21208a(AbstractC6670vo.m25097a(this.f24664U, this.f24671X0), AbstractC6670vo.m25097a(this.f24664U, this.f24673Y0));
        if ("S2S".equals(m20879l())) {
            this.f24670X.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f24670X.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            Map mapM23276y = abstractC6426n32.m23276y();
            this.f24670X.m22503c(mapM23276y);
            if (mapM23276y != null && mapM23276y.containsKey("returnInteraction") && (obj = mapM23276y.get("returnInteraction")) != null && (obj instanceof Boolean)) {
                this.f24685e1 = ((Boolean) obj).booleanValue();
            }
            this.f24670X.m22505d(this.f23739d.m23274v());
        }
        this.f24670X.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007d, code lost:
    
        r8.f23725J = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r5.getRate()));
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
        this.f24644A0 = "splash_cool_" + this.f23744i;
        this.f24677a1 = this.f23740e.getMinShowTime();
        AbstractC6396mh.m23010c("BeiZis", "AdWorker chanel = " + this.f23738c);
        boolean z = false;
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
                AbstractC6801yq.m26191b(this.f24664U, this.f23743h);
                m20898w0();
            }
        }
        long sleepTime = this.f23741f.getSleepTime();
        if (this.f23739d.m23222I()) {
            sleepTime = Math.max(sleepTime, this.f23741f.getHotRequestDelay());
        }
        List list = this.f24678b0;
        if (list != null && list.size() > 0) {
            z = true;
        }
        this.f24700m0 = z;
        if (z) {
            m22321f1();
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + sleepTime);
        if (sleepTime > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, sleepTime);
        } else {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && abstractC6426n3.m23266n() < 1 && this.f23739d.m23277z() != 2) {
                mo20389A0();
            }
        }
        this.f24704q0 = AbstractC6670vo.m25114h(this.f24664U);
        this.f24705r0 = AbstractC6670vo.m25111e(this.f24664U);
        this.f24655L0 = new C6667vl(this.f24664U);
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
        Log.d("BeiZis", mo20402x() + " out make show ad");
        try {
            m22249U0();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return false;
        }
        return c6203fj.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: T */
    public void mo20834T() {
        BZVideoView bZVideoViewM21217y;
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj == null || (bZVideoViewM21217y = c6203fj.m21217y()) == null) {
                return;
            }
            bZVideoViewM21217y.onViewPause(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: U */
    public void mo20835U() {
        BZVideoView bZVideoViewM21217y;
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj == null || (bZVideoViewM21217y = c6203fj.m21217y()) == null) {
                return;
            }
            bZVideoViewM21217y.onViewResume(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        super.mo20396g();
        C6203fj c6203fj = this.f24670X;
        if (c6203fj != null) {
            c6203fj.m22489a();
            this.f24670X = null;
        }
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
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return null;
        }
        return c6203fj.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: o */
    public Map mo20883o() {
        try {
            if (!this.f24685e1) {
                if (!this.f24669W0) {
                    return null;
                }
                if (this.f24667V0) {
                    C6742wn c6742wn = this.f24654K0;
                    if (c6742wn == null) {
                        return null;
                    }
                    return c6742wn.m25532d();
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f24712y0;
                if (shakeViewBean == null || shakeViewBean.getSensorParam() == 0) {
                    return null;
                }
                HashMap map = new HashMap();
                map.put("actionType", 0);
                return map;
            }
            if (!m22330i1()) {
                HashMap map2 = new HashMap();
                map2.put("actionType", 0);
                return map2;
            }
            C6203fj c6203fj = this.f24670X;
            if (c6203fj == null) {
                return null;
            }
            Map mapM22512k = c6203fj.m22512k();
            if (mapM22512k == null) {
                mapM22512k = new HashMap();
                mapM22512k.put("maxAcc", 15);
                mapM22512k.put("angle", 35);
                mapM22512k.put("duration", 3000);
                mapM22512k.put("direction", "x或y或z");
            }
            mapM22512k.put("actionType", 1);
            return mapM22512k;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return null;
        }
        return c6203fj.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6203fj c6203fj = this.f24670X;
        if (c6203fj == null) {
            return null;
        }
        return c6203fj.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f24670X == null) {
            return;
        }
        m20819G0();
    }

    /* JADX INFO: renamed from: f */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m22317f(List list, String str) {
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

    /* JADX INFO: renamed from: c */
    private boolean m22299c(long j2) {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f24664U).longValue() < j2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.OrderDataRollViewBean m22305d(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataRollViewBean orderDataRollViewBean = (AdSpacesBean.BuyerBean.OrderDataRollViewBean) it.next();
                List<String> orderList = orderDataRollViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataRollViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean m22310e(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBean = (AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean) it.next();
                List<String> orderList = orderDataScrollViewOrderBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataScrollViewOrderBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m22292b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = shakeViewBean != null ? shakeViewBean : this.f24712y0;
        int regulatoryAngle = shakeViewBean2.getRegulatoryAngle();
        C6742wn c6742wn = this.f24654K0;
        if (c6742wn != null) {
            c6742wn.m25537g(regulatoryAngle);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f24654K0.m25517a(c6217g5.m21442b());
            }
        }
        AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f24713z0;
        if (coolShakeViewBean == null) {
            if (m22283a(shakeViewBean)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView = shakeViewBean2.getAliaseShakeView();
                if (aliaseShakeView != null) {
                    this.f24654K0.m25520a(aliaseShakeView);
                    new Handler().postDelayed(new n(shakeViewBean2), AbstractC6555rl.m24189b(aliaseShakeView.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f24645B0 = true;
            this.f24654K0.m25522a(shakeViewBean2);
            return;
        }
        if (m22293b(coolShakeViewBean.getCoolTime())) {
            this.f24646C0 = this.f24713z0.getFeedback();
            this.f24654K0.m25521a(this.f24713z0);
            return;
        }
        if (m22299c(this.f24713z0.getUserProtectTime())) {
            this.f24646C0 = this.f24713z0.getFeedback();
            this.f24654K0.m25521a(this.f24713z0);
        } else {
            if (m22283a(shakeViewBean)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView2 = shakeViewBean2.getAliaseShakeView();
                if (aliaseShakeView2 != null) {
                    this.f24654K0.m25520a(aliaseShakeView2);
                    new Handler().postDelayed(new o(shakeViewBean2), AbstractC6555rl.m24189b(aliaseShakeView2.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f24645B0 = true;
            this.f24654K0.m25522a(shakeViewBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m22311e(int i2) {
        if (this.f24707t0 == 1) {
            String strValueOf = String.valueOf(i2);
            String str = this.f24709v0 + TextNode.PADDING_TEXT;
            String str2 = str + strValueOf;
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(this.f24710w0)), 0, str.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(this.f24711x0)), str2.indexOf(strValueOf), str2.length(), 33);
            ((SkipView) this.f24676a0).setText(spannableString);
            return;
        }
        SpannableString spannableString2 = new SpannableString(this.f24709v0);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor(this.f24710w0)), 0, this.f24709v0.length(), 33);
        ((SkipView) this.f24676a0).setText(spannableString2);
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj == null) {
                return;
            }
            c6203fj.m22499b(map);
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

    /* JADX INFO: renamed from: com.beizi.fusion.j4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6401mm.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24715a;

        public b(int i) {
            this.f24715a = i;
        }

        @Override // com.beizi.fusion.C6401mm.e
        /* JADX INFO: renamed from: a */
        public void mo22378a() {
            if (C6299j4.this.f24645B0 && C6299j4.this.f24658O0 != null) {
                AbstractC6236go.m21587b(C6299j4.this.f24664U, C6299j4.this.f24644A0, Long.valueOf(System.currentTimeMillis()));
            }
            C6299j4.this.f24652I0 = "roll";
            C6299j4.this.f23737b.setClickType("roll");
            C6299j4.this.m20822I0();
            AbstractC6396mh.m23008a("BeiZis", "enter onRollHappened  ");
            C6299j4.this.m22281a("", "", "", "", "", "", "", "", 5);
        }

        @Override // com.beizi.fusion.C6401mm.e
        /* JADX INFO: renamed from: a */
        public void mo22379a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            if (this.f24715a == 1) {
                C6299j4.this.f24652I0 = "regionalClick";
                C6299j4.this.f23737b.setClickType("regionalClick");
                C6299j4.this.m20822I0();
                AbstractC6396mh.m23008a("BeiZis", "enter onClickHappened  ");
                C6299j4.this.m22281a(str, str2, str3, str4, str5, str6, str7, str8, 0);
                C6299j4.this.f24659P0.m23070g();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean m22298c(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBean = (AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean) it.next();
                List<String> orderList = orderDataRegionalClickViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataRegionalClickViewBean;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20846a(Message message) {
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            int i2 = message.what;
            if (this.f24675Z0) {
                i2 = 10180;
            }
            eventBean.setError(String.valueOf(i2));
            this.f23737b.setErrorCode(String.valueOf(i2));
            m20822I0();
            m20870f0();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6203fj c6203fj = this.f24670X;
            if (c6203fj == null) {
                return;
            }
            c6203fj.m22495a(map);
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

    /* JADX INFO: renamed from: a */
    private boolean m22283a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean != null) {
            AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView = shakeViewBean.getAliaseShakeView();
            if (aliaseShakeView == null || aliaseShakeView.getPassivationTime() <= 0) {
                return false;
            }
            return aliaseShakeView.getShakeCount() > 0 || aliaseShakeView.getRotatCount() > 0;
        }
        AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView2 = this.f24712y0.getAliaseShakeView();
        if (this.f24712y0.getAliaseShakeView() == null || aliaseShakeView2.getPassivationTime() <= 0) {
            return false;
        }
        return aliaseShakeView2.getShakeCount() > 0 || aliaseShakeView2.getRotatCount() > 0;
    }

    /* JADX INFO: renamed from: a */
    private void m22279a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, View view) {
        if (this.f24646C0 == -1) {
            this.f24646C0 = this.f24712y0.getFeedback();
            if (shakeViewBean != null) {
                this.f24646C0 = shakeViewBean.getFeedback();
            }
        }
        if (this.f24646C0 == 0 || view == null || this.f24654K0 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ShakeArcView shakeArcView = new ShakeArcView(this.f24664U);
            shakeArcView.setLineRadius(5);
            int i2 = (int) (((double) marginLayoutParams.width) * 0.5d);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
            layoutParams2.leftMargin = marginLayoutParams.leftMargin + (((marginLayoutParams.width - i2) - 12) / 2);
            layoutParams2.topMargin = (int) (((double) marginLayoutParams.topMargin) + (((double) marginLayoutParams.height) * 0.08d));
            this.f24672Y.addView(shakeArcView, layoutParams2);
            this.f24654K0.m25524a(shakeArcView, this.f24646C0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m22280a(String str, int i2, C6346kn.d dVar) {
        this.f24670X.m21215b(new p(AbstractC6670vo.m25097a(this.f24664U, i2), str, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22277a(C6346kn.d dVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        try {
            if (!this.f24697k1) {
                AbstractC6236go.m21587b(this.f24664U, this.f24644A0, Long.valueOf(System.currentTimeMillis()));
            }
            if (dVar != null) {
                dVar.mo22374a(str, str2, str3, str4, str5, str6, str7, str8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean m22269a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBean = (AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean) it.next();
                List<String> orderList = orderDataEulerAngleViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataEulerAngleViewBean;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.C6742wn.c
    /* JADX INFO: renamed from: a */
    public void mo20956a() {
        if (this.f24645B0 && this.f24713z0 != null) {
            AbstractC6236go.m21587b(this.f24664U, this.f24644A0, Long.valueOf(System.currentTimeMillis()));
        }
        this.f24652I0 = "shake";
        this.f23737b.setClickType("shake");
        m20822I0();
        AbstractC6396mh.m23008a("BeiZis", "enter onShakeHappened  ");
        m22237Q0();
        m22281a("", "", "", "", "", "", "", "", 2);
        m20811C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22281a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        try {
            this.f24687f1 = true;
            C6203fj c6203fj = this.f24670X;
            if (c6203fj != null) {
                c6203fj.m21214a(str, str2, str3, str4, str5, str6, str7, str8, i2, this.f23722G);
            }
            C6470oj c6470oj = this.f24699l1;
            if (c6470oj != null) {
                c6470oj.m23532c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m22293b(long j2) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f24664U, this.f24644A0, (Object) 0L)).longValue();
        return jLongValue != 0 && System.currentTimeMillis() - jLongValue < j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean m22288b(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBean = (AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean) it.next();
                List<String> orderList = orderDataFullScreenClickBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataFullScreenClickBean;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.C6346kn.d
    /* JADX INFO: renamed from: a */
    public void mo22374a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f24652I0 = "scroll";
        this.f23737b.setClickType("scroll");
        m20822I0();
        AbstractC6396mh.m23008a("BeiZis", "enter onScrollDistanceMeetByPosition ");
        m22281a(str, str2, str3, str4, str5, str6, str7, str8, 1);
    }

    @Override // com.beizi.fusion.C6667vl.c
    /* JADX INFO: renamed from: b */
    public void mo22376b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f24652I0 = "regionalClick";
        this.f23737b.setClickType("regionalClick");
        m20822I0();
        AbstractC6396mh.m23008a("BeiZis", "enter onRegionClickByPosition ");
        m22281a(str, str2, str3, str4, str5, str6, str7, str8, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m22278a(AdSpacesBean.BuyerBean.RollViewBean rollViewBean) {
        AdSpacesBean.BuyerBean.CoolRollViewBean coolRollViewBean = this.f24658O0;
        if (coolRollViewBean == null) {
            this.f24645B0 = true;
            this.f24659P0.m23066a(rollViewBean);
        } else if (m22293b(coolRollViewBean.getCoolTime())) {
            this.f24659P0.m23065a(this.f24658O0);
        } else if (m22299c(this.f24658O0.getUserProtectTime())) {
            this.f24659P0.m23065a(this.f24658O0);
        } else {
            this.f24645B0 = true;
            this.f24659P0.m23066a(rollViewBean);
        }
    }

    @Override // com.beizi.fusion.C6346kn.d
    /* JADX INFO: renamed from: b */
    public void mo22375b() {
        this.f24652I0 = "scroll";
        this.f23737b.setClickType("scroll");
        m20822I0();
        AbstractC6396mh.m23008a("BeiZis", "enter onScrollDistanceMeet ");
        m22243S0();
    }
}
