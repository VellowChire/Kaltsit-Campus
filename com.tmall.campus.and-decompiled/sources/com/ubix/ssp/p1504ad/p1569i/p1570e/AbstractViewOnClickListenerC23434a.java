package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.kwad.library.solder.lib.ext.PluginError;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.ViewOnClickListenerC23163g;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23177i;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23325p;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC23434a extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    protected int f73480A;

    /* JADX INFO: renamed from: B */
    protected int f73481B;

    /* JADX INFO: renamed from: C */
    protected int f73482C;

    /* JADX INFO: renamed from: D */
    protected int f73483D;

    /* JADX INFO: renamed from: E */
    protected int f73484E;

    /* JADX INFO: renamed from: F */
    protected int f73485F;

    /* JADX INFO: renamed from: G */
    protected int f73486G;

    /* JADX INFO: renamed from: H */
    protected int f73487H;

    /* JADX INFO: renamed from: I */
    protected int f73488I;

    /* JADX INFO: renamed from: J */
    protected int f73489J;

    /* JADX INFO: renamed from: K */
    protected int f73490K;

    /* JADX INFO: renamed from: L */
    protected int f73491L;

    /* JADX INFO: renamed from: M */
    protected int f73492M;

    /* JADX INFO: renamed from: N */
    protected C23417g f73493N;

    /* JADX INFO: renamed from: O */
    private int f73494O;

    /* JADX INFO: renamed from: P */
    private int f73495P;

    /* JADX INFO: renamed from: Q */
    protected double f73496Q;

    /* JADX INFO: renamed from: R */
    protected int f73497R;

    /* JADX INFO: renamed from: S */
    protected boolean f73498S;

    /* JADX INFO: renamed from: T */
    private double f73499T;

    /* JADX INFO: renamed from: U */
    private int f73500U;

    /* JADX INFO: renamed from: V */
    private boolean f73501V;

    /* JADX INFO: renamed from: W */
    private boolean f73502W;

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> f73503a;

    /* JADX INFO: renamed from: a0 */
    boolean f73504a0;

    /* JADX INFO: renamed from: b */
    private HashMap<String, Drawable> f73505b;

    /* JADX INFO: renamed from: b0 */
    private int f73506b0;

    /* JADX INFO: renamed from: c */
    RelativeLayout.LayoutParams f73507c;

    /* JADX INFO: renamed from: c0 */
    private float f73508c0;

    /* JADX INFO: renamed from: d */
    RelativeLayout.LayoutParams f73509d;

    /* JADX INFO: renamed from: d0 */
    private int f73510d0;

    /* JADX INFO: renamed from: e */
    RelativeLayout.LayoutParams f73511e;

    /* JADX INFO: renamed from: e0 */
    private int f73512e0;

    /* JADX INFO: renamed from: f */
    RelativeLayout.LayoutParams f73513f;

    /* JADX INFO: renamed from: f0 */
    private ObjectAnimator f73514f0;

    /* JADX INFO: renamed from: g */
    RelativeLayout.LayoutParams f73515g;

    /* JADX INFO: renamed from: g0 */
    private boolean f73516g0;

    /* JADX INFO: renamed from: h */
    RelativeLayout.LayoutParams f73517h;

    /* JADX INFO: renamed from: h0 */
    private boolean f73518h0;

    /* JADX INFO: renamed from: i */
    RelativeLayout.LayoutParams f73519i;

    /* JADX INFO: renamed from: i0 */
    private float f73520i0;

    /* JADX INFO: renamed from: j */
    RelativeLayout.LayoutParams f73521j;

    /* JADX INFO: renamed from: j0 */
    private float f73522j0;

    /* JADX INFO: renamed from: k */
    protected RelativeLayout f73523k;

    /* JADX INFO: renamed from: l */
    protected C23200e f73524l;

    /* JADX INFO: renamed from: m */
    protected C23200e[] f73525m;

    /* JADX INFO: renamed from: n */
    protected TextView f73526n;

    /* JADX INFO: renamed from: o */
    protected ImageView f73527o;

    /* JADX INFO: renamed from: p */
    private Path f73528p;

    /* JADX INFO: renamed from: q */
    private Paint f73529q;

    /* JADX INFO: renamed from: r */
    private boolean f73530r;

    /* JADX INFO: renamed from: s */
    private boolean f73531s;

    /* JADX INFO: renamed from: t */
    private boolean f73532t;

    /* JADX INFO: renamed from: u */
    protected float f73533u;

    /* JADX INFO: renamed from: v */
    protected String f73534v;

    /* JADX INFO: renamed from: w */
    protected String f73535w;

    /* JADX INFO: renamed from: x */
    protected String f73536x;

    /* JADX INFO: renamed from: y */
    protected int f73537y;

    /* JADX INFO: renamed from: z */
    protected int f73538z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractViewOnClickListenerC23434a.this.m80775o();
                AbstractViewOnClickListenerC23434a.this.m80776p();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a$b */
    public class b extends C23417g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewOnClickListenerC23163g f73540a;

        public b(ViewOnClickListenerC23163g viewOnClickListenerC23163g) {
            this.f73540a = viewOnClickListenerC23163g;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80545a(int i, long j, long j2) {
            C23417g c23417g = AbstractViewOnClickListenerC23434a.this.f73493N;
            if (c23417g != null) {
                c23417g.mo80545a(0, j, j2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            super.mo78846a(i, view, map);
            ViewOnClickListenerC23163g viewOnClickListenerC23163g = this.f73540a;
            if (viewOnClickListenerC23163g != null) {
                viewOnClickListenerC23163g.m78985b();
            }
            AbstractViewOnClickListenerC23434a.this.onClick(view);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80546a(int i, AdError adError) {
            C23417g c23417g = AbstractViewOnClickListenerC23434a.this.f73493N;
            if (c23417g != null) {
                c23417g.mo80546a(i, C23353a.m80313b(2, "加载在线文件失败"));
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: c */
        public void mo80547c(int i) {
            RelativeLayout relativeLayout = (RelativeLayout) AbstractViewOnClickListenerC23434a.this.findViewById(2020001);
            if (AbstractViewOnClickListenerC23434a.this.f73523k != null && relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            C23200e c23200e = AbstractViewOnClickListenerC23434a.this.f73524l;
            if (c23200e != null) {
                c23200e.setVisibility(0);
            }
            if (AbstractViewOnClickListenerC23434a.this.findViewById(200015) != null) {
                AbstractViewOnClickListenerC23434a.this.findViewById(200015).setVisibility(4);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) AbstractViewOnClickListenerC23434a.this.findViewById(2010001);
            if (relativeLayout2 != null) {
                relativeLayout2.bringToFront();
            }
            C23417g c23417g = AbstractViewOnClickListenerC23434a.this.f73493N;
            if (c23417g != null) {
                c23417g.mo80547c(i);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: g */
        public void mo80548g(int i) {
            C23417g c23417g;
            if (!AbstractViewOnClickListenerC23434a.this.f73502W || (c23417g = AbstractViewOnClickListenerC23434a.this.f73493N) == null) {
                return;
            }
            c23417g.mo80548g(i);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: h */
        public void mo80549h(int i) {
            super.mo80549h(i);
            C23329t.m80212a("onVideoPlayStarted");
            AbstractViewOnClickListenerC23434a.this.f73502W = true;
            C23200e c23200e = AbstractViewOnClickListenerC23434a.this.f73524l;
            if (c23200e != null) {
                c23200e.setVisibility(4);
            }
            View viewFindViewById = AbstractViewOnClickListenerC23434a.this.findViewById(ErrorInfo.Code.WM_200019);
            if (viewFindViewById != null) {
                viewFindViewById.bringToFront();
            }
            C23417g c23417g = AbstractViewOnClickListenerC23434a.this.f73493N;
            if (c23417g != null) {
                c23417g.mo80549h(i);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: j */
        public void mo80550j(int i) {
            C23417g c23417g;
            if (!AbstractViewOnClickListenerC23434a.this.f73502W || (c23417g = AbstractViewOnClickListenerC23434a.this.f73493N) == null) {
                return;
            }
            c23417g.mo80550j(i);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            super.onAnimationEnd(animator, z);
            AbstractViewOnClickListenerC23434a.this.f73514f0 = null;
            AbstractViewOnClickListenerC23434a.this.f73516g0 = false;
            ViewGroup viewGroup = (ViewGroup) AbstractViewOnClickListenerC23434a.this.findViewById(2040001);
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f73543a;

        public d(ImageView imageView) {
            this.f73543a = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageView imageView = this.f73543a;
            if (imageView != null && imageView.isShown()) {
                AbstractViewOnClickListenerC23434a.this.f73516g0 = true;
                return;
            }
            AbstractViewOnClickListenerC23434a.this.f73516g0 = false;
            valueAnimator.cancel();
            AbstractViewOnClickListenerC23434a.this.f73514f0 = null;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.a$e */
    public class e implements Runnable {
        public e() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            int iM80174h = C23326q.m80161a().m80174h(AbstractViewOnClickListenerC23434a.this.getContext());
            PathMeasure pathMeasure = new PathMeasure(AbstractViewOnClickListenerC23434a.this.f73528p, false);
            if (pathMeasure.getLength() > ((double) iM80174h) * AbstractViewOnClickListenerC23434a.this.f73499T) {
                float fRound = Math.round((pathMeasure.getLength() / AbstractViewOnClickListenerC23434a.this.getWidth()) * 100.0f) / 100.0f;
                AbstractViewOnClickListenerC23434a.this.f73503a.put("__TRI_VAL__", Base64.encodeToString((fRound + "").getBytes(), 10));
                AbstractViewOnClickListenerC23434a.this.f73503a.put("__CLICK_AREA__", "7");
                AbstractViewOnClickListenerC23434a.this.f73503a.put("__CLICK_TRIGGER__", "7");
                AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434a = AbstractViewOnClickListenerC23434a.this;
                C23417g c23417g = abstractViewOnClickListenerC23434a.f73493N;
                if (c23417g != null) {
                    int i = abstractViewOnClickListenerC23434a.f73495P;
                    AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434a2 = AbstractViewOnClickListenerC23434a.this;
                    c23417g.mo78846a(i, abstractViewOnClickListenerC23434a2, abstractViewOnClickListenerC23434a2.f73503a);
                }
            }
            AbstractViewOnClickListenerC23434a.this.f73528p.reset();
            AbstractViewOnClickListenerC23434a.this.postInvalidate();
        }
    }

    public AbstractViewOnClickListenerC23434a(Context context) {
        super(context);
        this.f73503a = new HashMap<>();
        this.f73505b = new HashMap<>();
        this.f73507c = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d = new RelativeLayout.LayoutParams(-1, -2);
        this.f73525m = new C23200e[3];
        this.f73528p = new Path();
        this.f73529q = new Paint();
        this.f73530r = false;
        this.f73533u = 0.0f;
        this.f73536x = "";
        this.f73496Q = 4.0d;
        this.f73497R = 2;
        this.f73498S = false;
        this.f73499T = 0.0d;
        this.f73500U = 5;
        this.f73501V = true;
        this.f73502W = false;
        this.f73504a0 = false;
        this.f73506b0 = 0;
        this.f73508c0 = 0.05f;
        this.f73510d0 = 5;
        this.f73512e0 = 5;
        this.f73516g0 = false;
        this.f73518h0 = false;
        this.f73496Q = C23326q.m80161a().m80168a(context);
    }

    /* JADX INFO: renamed from: a */
    private View m80734a(ViewGroup viewGroup, int... iArr) {
        View viewM80734a;
        Arrays.sort(iArr);
        if (viewGroup == null) {
            return null;
        }
        viewGroup.setOnClickListener(this);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if ((viewGroup.getChildAt(i) instanceof LinearLayout) || (viewGroup.getChildAt(i) instanceof RelativeLayout)) {
                viewM80734a = m80734a((ViewGroup) viewGroup.getChildAt(i), iArr);
                if (Arrays.binarySearch(iArr, viewM80734a.getId()) < 0 && !(viewGroup.getChildAt(i) instanceof LinearLayout) && !(viewGroup.getChildAt(i) instanceof RelativeLayout)) {
                    viewM80734a.setOnClickListener(this);
                }
            } else if (Arrays.binarySearch(iArr, viewGroup.getChildAt(i).getId()) < 0) {
                viewM80734a = viewGroup.getChildAt(i);
                viewM80734a.setOnClickListener(this);
            }
        }
        return viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractViewOnClickListenerC23434a m80735a(Context context, Bundle bundle) {
        switch (bundle.getInt("TEMPLATE_ID")) {
            case 2001:
                return new C23443j(context);
            case 2002:
                return new C23435b(context);
            case 2003:
                return new C23440g(context);
            case 2004:
                return new C23441h(context);
            case 2005:
                return new C23442i(context);
            case 2006:
                return new C23437d(context);
            case 2007:
                return new C23439f(context);
            case 2008:
            case PluginError.ERROR_UPD_FILE_NOT_FOUND /* 2009 */:
            case 2010:
            default:
                return null;
            case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
                return new C23444k(context);
            case GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP /* 2012 */:
                return new C23436c(context);
            case GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE /* 2013 */:
                return new C23438e(context);
            case 2014:
                return new C23445l(context);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80736a(Bundle bundle) {
        this.f73506b0 = bundle.getInt("RENDER_MODE", 0);
        this.f73508c0 = bundle.getFloat("SCALE_IGNORE_PERCENT", 0.05f);
        int i = bundle.getInt("SCALE_HORIZONTAL_MARGIN", 5);
        this.f73510d0 = i;
        if (i >= 50) {
            this.f73510d0 = 5;
        }
        int i2 = bundle.getInt("SCALE_VERTICAL_MARGIN", 5);
        this.f73512e0 = i2;
        if (i2 >= 50) {
            this.f73512e0 = 5;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80740b(Bundle bundle) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.f73523k = relativeLayout;
        relativeLayout.setId(2010003);
        C23200e c23200e = new C23200e(getContext());
        this.f73524l = c23200e;
        c23200e.setId(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_ERROR);
        TextView textView = new TextView(getContext());
        this.f73526n = textView;
        textView.setId(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        ImageView imageView = new ImageView(getContext());
        this.f73527o = imageView;
        imageView.setId(2000014);
        this.f73524l.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f73524l.setBackgroundColor(-16777216);
        this.f73524l.setSupportRound(true);
        mo80763c(bundle);
        this.f73526n.setMaxLines(2);
        this.f73526n.setEllipsize(TextUtils.TruncateAt.END);
        this.f73526n.setTextSize(TypedValue.applyDimension(0, this.f73488I, getContext().getResources().getDisplayMetrics()));
        this.f73526n.setTextColor(-13619152);
    }

    /* JADX INFO: renamed from: c */
    private boolean m80743c(int i) {
        return Math.abs((this.f73533u / (i != 2005 ? (i == 2007 || i == 2014) ? 0.5625f : 1.7777778f : 1.5f)) - 1.0f) <= this.f73508c0;
    }

    /* JADX INFO: renamed from: n */
    private void m80746n() {
        m80734a(this, 920101);
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup m80747a(int i) {
        if (i == 2) {
            int i2 = this.f73494O;
            if (i2 != 2006 && i2 != 2013 && i2 != 2007 && i2 != 2014 && i2 != 2003 && i2 != 2004 && i2 != 2005) {
                return this.f73523k;
            }
        } else {
            if (i != 8) {
                if (i != 256) {
                    return null;
                }
                return this;
            }
            int i3 = this.f73494O;
            if (i3 != 2006 && i3 != 2007) {
                if (i3 == 2014 || i3 == 2011 || i3 == 2012 || i3 == 2013 || i3 == 2003 || i3 == 2004 || i3 == 2005) {
                    return null;
                }
                return this.f73523k;
            }
        }
        return (ViewGroup) findViewById(2050001);
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m80748a(double d2, int i) {
        this.f73499T = d2;
        this.f73500U = i;
        this.f73498S = true;
        setWillNotDraw(false);
        C23177i c23177i = new C23177i(getContext());
        this.f73529q.setStrokeWidth(14.0f);
        this.f73529q.setStyle(Paint.Style.STROKE);
        this.f73529q.setColor(-1);
        this.f73529q.setAntiAlias(true);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        relativeLayout.setId(2040001);
        layoutParams.addRule(13);
        ImageView imageView = new ImageView(getContext());
        imageView.setId(ErrorInfo.Code.WM_200022);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setId(ErrorInfo.Code.WM_200023);
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_slide_arrow.webp"));
        imageView2.setImageDrawable(C23180l.m79245a("ubix/ic_slide_hand.webp"));
        linearLayout.setGravity(3);
        linearLayout.addView(imageView);
        linearLayout.addView(imageView2);
        relativeLayout.addView(c23177i, layoutParams);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m80749a(String str, boolean z) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2030001);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        int i = (int) (this.f73496Q * 4.0d);
        layoutParams2.rightMargin = i;
        layoutParams2.leftMargin = i;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        if (z) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_hand_shake.webp"));
            imageView.setId(910101);
            linearLayout.setId(910100);
            int i2 = ((int) this.f73496Q) * 5;
            imageView.setPadding(i2, i2, i2, i2);
            linearLayout2.addView(imageView, layoutParams2);
            linearLayout.addView(linearLayout2, layoutParams2);
            linearLayout2.setBackground(C23312c.m79972a(getContext(), Color.parseColor("#73000000"), 72));
        }
        TextView textView = new TextView(getContext());
        textView.setId(ErrorInfo.Code.WM_200021);
        int i3 = this.f73494O;
        if (i3 != 2003 && i3 != 2004 && i3 != 2005) {
            textView.setText(str);
        }
        textView.setTextColor(-1);
        textView.getPaint().setFakeBoldText(true);
        textView.setShadowLayer(3.0f, 0.0f, 1.0f, 1711276032);
        linearLayout.addView(textView);
        int i4 = (int) this.f73496Q;
        linearLayout.setPadding(i4, i4, i4, i4);
        layoutParams.addRule(13);
        relativeLayout.addView(linearLayout, layoutParams);
        relativeLayout.setBackground(C23312c.m79975a(0, -872415232, 8));
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m80750a(boolean z) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2010001);
        TextView textView = new TextView(getContext());
        textView.setId(DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        ImageView imageView = new ImageView(getContext());
        imageView.setId(200006);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C23326q.m80163b(11.0f), C23326q.m80163b(11.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        layoutParams.addRule(1, DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        layoutParams.addRule(15);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        textView.setGravity(16);
        textView.setTextColor(-8158333);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        relativeLayout.addView(textView, layoutParams2);
        relativeLayout.addView(imageView, layoutParams);
        if (z) {
            relativeLayout.addView(this.f73527o, layoutParams3);
            this.f73527o.setImageDrawable(C23180l.m79245a("ubix/ic_close.webp"));
        }
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public void m80751a() {
        post(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m80752a(String str) {
        m80753a(str, this.f73524l);
    }

    /* JADX INFO: renamed from: a */
    public void m80753a(String str, ImageView imageView) {
        InterfaceC23202a interfaceC23202aM79414b = AbstractC23206e.m79414b();
        interfaceC23202aM79414b.mo79398a(str, imageView);
        interfaceC23202aM79414b.mo79402c(str);
        Bitmap bitmapMo79401b = interfaceC23202aM79414b.mo79401b(str);
        if (bitmapMo79401b == null || bitmapMo79401b.getHeight() * bitmapMo79401b.getWidth() == 0) {
            this.f73533u = 0.0f;
        } else {
            this.f73533u = bitmapMo79401b.getWidth() / bitmapMo79401b.getHeight();
        }
        m80761b(str, imageView);
    }

    /* JADX INFO: renamed from: a */
    public void m80754a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        boolean z;
        String strM80097a;
        String str7;
        String str8;
        try {
            TextView textView = (TextView) findViewById(920101);
            if (textView == null) {
                return;
            }
            String str9 = "";
            if (j > 0) {
                strM80097a = C23319j.m80097a(j);
                z = true;
            } else {
                z = false;
                strM80097a = "";
            }
            Object[] objArr = new Object[6];
            objArr[0] = str;
            objArr[1] = str2;
            objArr[2] = str3;
            if (TextUtils.isEmpty(str5)) {
                str7 = "";
            } else {
                str7 = "丨备案号:" + str5;
            }
            objArr[3] = str7;
            if (TextUtils.isEmpty(str6)) {
                str8 = "";
            } else {
                str8 = "丨适用年龄:" + str6;
            }
            objArr[4] = str8;
            if (z) {
                str9 = "丨应用大小:" + strM80097a;
            }
            objArr[5] = str9;
            textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79167a(this.f73493N));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80755a(String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i] != null) {
                AbstractC23206e.m79414b().mo79398a(strArr[i], this.f73525m[i]);
                m80761b(strArr[i], this.f73525m[i]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo80756a(String[] strArr, String[] strArr2);

    /* JADX INFO: renamed from: b */
    public void mo80757b() {
        HashMap<String, Drawable> map = this.f73505b;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80758b(int i) {
        double dM80168a = C23326q.m80161a().m80168a(getContext());
        float f = getContext().getApplicationContext().getResources().getConfiguration().fontScale;
        if (f < 1.0f) {
            f = 1.0f;
        }
        double dSqrt = Math.sqrt(Math.exp(dM80168a));
        int i2 = i / 22;
        this.f73486G = i2;
        this.f73487H = i2;
        double d2 = i;
        double d3 = 0.4d * d2;
        int i3 = (int) d3;
        this.f73537y = i3;
        this.f73538z = (i3 * 9) / 16;
        int i4 = (int) (d2 / 3.1d);
        this.f73480A = i4;
        this.f73481B = (i4 * 2) / 3;
        this.f73483D = Math.min(3, i / 300);
        this.f73482C = Math.min(12, i / 70);
        double d4 = (d2 / dSqrt) / ((double) f);
        this.f73488I = Math.min((int) (d4 / 13.0d), (int) (16.0f / f));
        int i5 = (int) (d4 / 16.0d);
        int i6 = (int) (14.0f / f);
        this.f73489J = Math.min(i5, i6);
        this.f73490K = Math.min(i5, i6);
        this.f73491L = Math.min((int) (d4 / 18.0d), (int) (12.0f / f));
        this.f73492M = Math.min((int) (d4 / 12.0d), i6);
        TextView textView = (TextView) findViewById(2000016);
        if (textView != null) {
            textView.setTextSize(this.f73488I);
        }
        TextView textView2 = (TextView) findViewById(ErrorInfo.Code.WM_200021);
        if (textView2 != null) {
            textView2.setTextSize(this.f73492M);
        }
        ImageView imageView = (ImageView) findViewById(200006);
        if (imageView != null && imageView.getLayoutParams() != null) {
            imageView.getLayoutParams().width = (i / 3) / 5;
            imageView.getLayoutParams().height = (i / 6) / 5;
        }
        TextView textView3 = (TextView) findViewById(DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        if (textView3 != null) {
            textView3.setTextSize(TypedValue.applyDimension(0, Math.max(2, this.f73491L - 4), getContext().getResources().getDisplayMetrics()));
        }
        TextView textView4 = (TextView) findViewById(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        if (textView4 != null) {
            textView4.setTextSize(TypedValue.applyDimension(0, this.f73488I, getContext().getResources().getDisplayMetrics()));
        }
        ImageView imageView2 = (ImageView) findViewById(2000017);
        if (imageView2 != null && imageView2.getLayoutParams() != null) {
            int i7 = i / 8;
            imageView2.getLayoutParams().width = i7;
            imageView2.getLayoutParams().height = i7;
        }
        ImageView imageView3 = (ImageView) findViewById(910101);
        if (imageView3 != null && imageView3.getLayoutParams() != null) {
            int iMax = (int) Math.max(dSqrt * 18.0d, getMeasuredWidth() / 12);
            imageView3.getLayoutParams().width = iMax;
            imageView3.getLayoutParams().height = iMax;
            ViewGroup viewGroup = (ViewGroup) imageView3.getParent();
            if (viewGroup != null) {
                viewGroup.getLayoutParams().width = iMax;
                viewGroup.getLayoutParams().height = iMax;
            }
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2030001);
        if (relativeLayout != null && relativeLayout.getLayoutParams() != null) {
            relativeLayout.getLayoutParams().height = Math.max(i / 8, 98);
        }
        ImageView imageView4 = (ImageView) findViewById(ErrorInfo.Code.WM_200022);
        if (imageView4 != null && imageView4.getLayoutParams() != null) {
            imageView4.getLayoutParams().width = i3;
            imageView4.getLayoutParams().height = (int) (d3 / 4.5d);
        }
        ImageView imageView5 = (ImageView) findViewById(ErrorInfo.Code.WM_200023);
        if (imageView5 != null && imageView5.getLayoutParams() != null) {
            int i8 = i / 8;
            imageView5.getLayoutParams().width = i8;
            imageView5.getLayoutParams().height = i8;
        }
        if (m80771j() && findViewById(2010002) != null) {
            TextView textView5 = (TextView) findViewById(920101);
            RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2010002);
            if (relativeLayout2 != null) {
                ViewGroup.LayoutParams layoutParams = relativeLayout2.getLayoutParams();
                if (textView5 != null) {
                    layoutParams.height = (textView5.getLineCount() * textView5.getLineHeight()) + C23326q.m80163b(4.0f);
                } else {
                    layoutParams.height = (int) (TypedValue.applyDimension(0, this.f73491L, getContext().getResources().getDisplayMetrics()) * 12.0f);
                }
            }
        }
        mo80774m();
    }

    /* JADX INFO: renamed from: b */
    public void m80759b(Context context, Bundle bundle) {
        C23326q.m80161a().m80168a(context);
        this.f73495P = bundle.getInt("AD_INDEX");
        this.f73535w = bundle.getString("TITLE");
        this.f73484E = bundle.getInt("AD_WIDTH");
        this.f73534v = bundle.getString("AD_SOURCE");
        this.f73485F = bundle.getInt("AD_HEIGHT");
        this.f73530r = bundle.getBoolean("IS_DOWNLOAD", false);
        this.f73503a = (HashMap) bundle.getSerializable("CLICK_MAP");
        this.f73536x = bundle.getString("BUTTON_TEXT", this.f73530r ? "立即下载" : "查看详情");
        this.f73494O = bundle.getInt("TEMPLATE_ID");
        this.f73497R = bundle.getInt("AUTO_PLAY", 2);
        this.f73531s = true;
        this.f73484E = C23326q.m80161a().m80174h(context);
        this.f73532t = true;
        m80740b(bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m80760b(String... strArr) {
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = (ViewOnClickListenerC23163g) findViewById(2060001);
        if (viewOnClickListenerC23163g == null) {
            return;
        }
        viewOnClickListenerC23163g.m78984a(strArr[0], new b(viewOnClickListenerC23163g));
    }

    /* JADX INFO: renamed from: b */
    public boolean m80761b(String str, ImageView imageView) {
        try {
            int i = this.f73506b0;
            if (i == 1) {
                if (!m80743c(getTemplateId())) {
                    ((C23200e) imageView).setSupportRound(false);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    Bitmap bitmapM79994b = C23312c.m79994b(str);
                    if (bitmapM79994b != null) {
                        if (bitmapM79994b.getHeight() != 0) {
                            this.f73533u = (bitmapM79994b.getWidth() * 1.0f) / bitmapM79994b.getHeight();
                        }
                        imageView.setBackground(new C23325p(getContext(), bitmapM79994b, imageView.getMeasuredWidth(), imageView.getMeasuredHeight(), 10.0f));
                    }
                }
            } else if (i == 2) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m80762c() {
        this.f73498S = false;
        this.f73504a0 = false;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo80763c(Bundle bundle);

    /* JADX INFO: renamed from: d */
    public RelativeLayout m80764d() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2010002);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.setMargins(C23326q.m80163b(2.0f), 0, C23326q.m80163b(2.0f), 0);
        relativeLayout.addView(C23173e.m79162a(getContext()), layoutParams);
        relativeLayout.setBackground(C23312c.m79972a(getContext(), -986379, 10));
        TextView textView = (TextView) relativeLayout.findViewById(920101);
        textView.setTextColor(-8158333);
        textView.setMaxLines(5);
        textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: d */
    public void m80765d(Bundle bundle) {
        TextView textView;
        if (bundle == null) {
            return;
        }
        m80736a(bundle);
        ImageView imageView = (ImageView) findViewById(200006);
        if (imageView != null) {
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo_dark.webp"));
        }
        TextView textView2 = (TextView) findViewById(DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        if (!TextUtils.isEmpty(this.f73534v) && textView2 != null) {
            textView2.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView2.setText(this.f73534v);
            if (imageView != null) {
                ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = C23326q.m80163b(2.0f);
            }
        }
        if (!TextUtils.isEmpty(this.f73535w) && (textView = this.f73526n) != null) {
            textView.setText(this.f73535w);
        }
        mo80756a(bundle.getStringArray("IMAGE_URL"), bundle.getStringArray("VIDEO_URL"));
        m80746n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f73498S) {
            canvas.drawPath(this.f73528p, this.f73529q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f73498S) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f73520i0 = motionEvent.getX();
            this.f73522j0 = motionEvent.getY();
            this.f73518h0 = false;
            View viewFindViewById = findViewById(2000014);
            Rect rect = new Rect();
            if (viewFindViewById != null) {
                viewFindViewById.getGlobalVisibleRect(rect);
            }
            if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.f73518h0 = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        if (action == 1) {
            if (this.f73518h0 || !this.f73504a0) {
                if (!this.f73528p.isEmpty()) {
                    motionEvent.getX();
                    motionEvent.getY();
                    if (new PathMeasure(this.f73528p, false).getLength() > ((double) getWidth()) * 0.001d) {
                        postDelayed(new e(), 100L);
                        return true;
                    }
                    this.f73528p.reset();
                    invalidate();
                }
            } else if (Math.abs(this.f73520i0 - motionEvent.getX()) >= this.f73496Q || Math.abs(this.f73522j0 - motionEvent.getY()) >= this.f73496Q) {
                this.f73503a.put("__CLICK_AREA__", AgooConstants.ACK_PACK_NULL);
                this.f73503a.put("__CLICK_TRIGGER__", AgooConstants.ACK_PACK_NULL);
                if (C23158b.f71806y == 1) {
                    m80762c();
                }
                C23417g c23417g = this.f73493N;
                if (c23417g != null) {
                    c23417g.mo78846a(this.f73495P, this, this.f73503a);
                }
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (!this.f73504a0) {
            if (this.f73528p.isEmpty()) {
                this.f73528p.moveTo(motionEvent.getX(), motionEvent.getY());
            }
            this.f73528p.lineTo(motionEvent.getX(), motionEvent.getY());
            invalidate();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public RelativeLayout m80766e() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2010002);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.setMargins(0, 0, 0, 0);
        relativeLayout.addView(C23173e.m79162a(getContext()), layoutParams);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: f */
    public RelativeLayout m80767f() {
        return m80750a(true);
    }

    /* JADX INFO: renamed from: g */
    public void m80768g() {
        this.f73498S = true;
        this.f73504a0 = true;
    }

    public int getAdHeight() {
        return this.f73485F;
    }

    public int getAdWidth() {
        return this.f73484E;
    }

    public int getTemplateId() {
        return this.f73494O;
    }

    /* JADX INFO: renamed from: h */
    public RelativeLayout m80769h() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2050001);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: i */
    public RelativeLayout m80770i() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2020001);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(getContext());
        textView.setId(2000016);
        textView.setGravity(17);
        textView.setTextSize(this.f73488I);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setText(this.f73536x);
        int i = (int) (this.f73496Q * 6.0d);
        textView.setPadding(i, i, i, i);
        textView.setBackgroundColor(-12542209);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.setBackgroundColor(Color.parseColor("#99000000"));
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: j */
    public boolean m80771j() {
        return this.f73530r;
    }

    /* JADX INFO: renamed from: k */
    public void m80772k() {
        ObjectAnimator objectAnimator = this.f73514f0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f73514f0 = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m80773l() {
        m80772k();
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo80774m();

    /* JADX INFO: renamed from: o */
    public Animation m80775o() {
        ImageView imageView = (ImageView) findViewById(910101);
        if (imageView == null || imageView.getWidth() == 0 || this.f73514f0 != null) {
            return null;
        }
        imageView.setPivotX(imageView.getWidth());
        imageView.setPivotY(imageView.getWidth());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, Key.ROTATION, 0.0f, 2.0f, -6.0f, 6.0f, -6.0f, 3.0f, 0.0f);
        this.f73514f0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setStartDelay(500L);
        this.f73514f0.setDuration(1800L);
        this.f73514f0.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f73514f0.setRepeatCount(-1);
        this.f73514f0.start();
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f73516g0 = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == 2000014) {
            C23417g c23417g = this.f73493N;
            if (c23417g != null) {
                c23417g.mo78852e(this.f73495P);
                return;
            }
            return;
        }
        this.f73503a.put("__CLICK_AREA__", "1");
        this.f73503a.put("__CLICK_TRIGGER__", "1");
        C23417g c23417g2 = this.f73493N;
        if (c23417g2 != null) {
            c23417g2.mo78846a(this.f73495P, view, this.f73503a);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f73531s) {
            this.f73484E = View.MeasureSpec.getSize(i);
        }
        if (this.f73532t) {
            this.f73485F = 0;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredHeight = this.f73485F + childAt.getMeasuredHeight();
                this.f73485F = measuredHeight;
                this.f73485F = measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
        }
        setMeasuredDimension(this.f73484E, this.f73485F);
        m80758b(this.f73484E);
    }

    /* JADX INFO: renamed from: p */
    public Animation m80776p() {
        ImageView imageView = (ImageView) findViewById(ErrorInfo.Code.WM_200023);
        ImageView imageView2 = (ImageView) findViewById(ErrorInfo.Code.WM_200022);
        if (imageView != null && imageView2 != null && imageView2.getRight() != 0 && imageView.getRight() != 0 && this.f73514f0 == null && !this.f73516g0) {
            ViewGroup viewGroup = (ViewGroup) findViewById(2040001);
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            imageView.setTranslationX(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", imageView2.getRight() - imageView.getRight());
            this.f73514f0 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setStartDelay(500L);
            this.f73514f0.setDuration(1200L);
            this.f73514f0.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f73514f0.setRepeatCount(2);
            this.f73514f0.start();
            ArrayList<Animator.AnimatorListener> listeners = this.f73514f0.getListeners();
            if (listeners == null || listeners.size() == 0) {
                this.f73514f0.addListener(new c());
                this.f73514f0.addUpdateListener(new d(imageView));
            }
        }
        return null;
    }

    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73493N = (C23417g) interfaceC23412b;
    }

    public void setMuted(boolean z) {
    }
}
