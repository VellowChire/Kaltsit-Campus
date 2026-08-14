package com.byazt.p664sv;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p308cq.C7413vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p563oi.C9300dt;
import com.byazt.p563oi.C9302mj;
import com.byazt.p563oi.C9304vf;
import com.byazt.p563oi.InterfaceC9303t;
import com.byazt.p664sv.C10046a;
import com.byazt.p664sv.C10050h;
import com.byazt.p664sv.C10052ju;
import com.byazt.p664sv.C10056vf;
import com.byazt.p664sv.RunnableC10047dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1374})
public class RecyclerView extends ViewGroup implements InterfaceC9303t {

    /* JADX INFO: renamed from: k */
    public static final Class<?>[] f45127k;

    /* JADX INFO: renamed from: po */
    public static final Interpolator f45130po;

    /* JADX INFO: renamed from: au */
    public int f45133au;

    /* JADX INFO: renamed from: b */
    public final AccessibilityManager f45134b;

    /* JADX INFO: renamed from: bp */
    public final C10032jq f45135bp;

    /* JADX INFO: renamed from: c */
    public boolean f45136c;

    /* JADX INFO: renamed from: ce */
    public InterfaceC10027dt f45137ce;

    /* JADX INFO: renamed from: cp */
    public boolean f45138cp;

    /* JADX INFO: renamed from: cz */
    public boolean f45139cz;

    /* JADX INFO: renamed from: d */
    public VelocityTracker f45140d;

    /* JADX INFO: renamed from: da */
    public float f45141da;

    /* JADX INFO: renamed from: dd */
    public C10031i f45142dd;

    /* JADX INFO: renamed from: dg */
    public EdgeEffect f45143dg;

    /* JADX INFO: renamed from: dh */
    public int f45144dh;

    /* JADX INFO: renamed from: e */
    public boolean f45145e;

    /* JADX INFO: renamed from: em */
    public int f45146em;

    /* JADX INFO: renamed from: fc */
    public List<AbstractC10030h> f45147fc;

    /* JADX INFO: renamed from: fj */
    public final List<AbstractC10038p> f45148fj;

    /* JADX INFO: renamed from: fk */
    public Runnable f45149fk;

    /* JADX INFO: renamed from: fo */
    public final Runnable f45150fo;

    /* JADX INFO: renamed from: g */
    public boolean f45151g;

    /* JADX INFO: renamed from: gn */
    public boolean f45152gn;

    /* JADX INFO: renamed from: gq */
    public AbstractC10034l f45153gq;

    /* JADX INFO: renamed from: gt */
    public int f45154gt;

    /* JADX INFO: renamed from: h */
    public AbstractC10029g f45155h;

    /* JADX INFO: renamed from: hz */
    public int f45156hz;

    /* JADX INFO: renamed from: i */
    public final C10039qa f45157i;

    /* JADX INFO: renamed from: if */
    public boolean f45158if;

    /* JADX INFO: renamed from: jq */
    public boolean f45159jq;

    /* JADX INFO: renamed from: jr */
    public int f45160jr;

    /* JADX INFO: renamed from: ju */
    public AbstractC10042vf f45161ju;

    /* JADX INFO: renamed from: kn */
    public int f45162kn;

    /* JADX INFO: renamed from: l */
    public final RectF f45163l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC10026cz f45164lg;

    /* JADX INFO: renamed from: ls */
    public EdgeEffect f45165ls;

    /* JADX INFO: renamed from: lz */
    public final int[] f45166lz;

    /* JADX INFO: renamed from: mg */
    public final C10024c f45167mg;

    /* JADX INFO: renamed from: mj */
    public C10046a f45168mj;

    /* JADX INFO: renamed from: mq */
    public final int f45169mq;

    /* JADX INFO: renamed from: my */
    public final int f45170my;

    /* JADX INFO: renamed from: n */
    public boolean f45171n;

    /* JADX INFO: renamed from: o */
    public List<InterfaceC10045z> f45172o;

    /* JADX INFO: renamed from: oi */
    public final Rect f45173oi;

    /* JADX INFO: renamed from: or */
    public int f45174or;

    /* JADX INFO: renamed from: ot */
    public boolean f45175ot;

    /* JADX INFO: renamed from: ox */
    public boolean f45176ox;

    /* JADX INFO: renamed from: p */
    public boolean f45177p;

    /* JADX INFO: renamed from: pw */
    public AbstractC10043w f45178pw;

    /* JADX INFO: renamed from: qa */
    public final ArrayList<AbstractC10044y> f45179qa;

    /* JADX INFO: renamed from: r */
    public boolean f45180r;

    /* JADX INFO: renamed from: s */
    public final int[] f45181s;

    /* JADX INFO: renamed from: sh */
    public final ArrayList<InterfaceC10033ju> f45182sh;

    /* JADX INFO: renamed from: st */
    public final C10050h.a f45183st;

    /* JADX INFO: renamed from: sx */
    public final int[] f45184sx;

    /* JADX INFO: renamed from: tc */
    public EdgeEffect f45185tc;

    /* JADX INFO: renamed from: td */
    public RunnableC10047dt f45186td;

    /* JADX INFO: renamed from: tn */
    public boolean f45187tn;

    /* JADX INFO: renamed from: u */
    public int f45188u;

    /* JADX INFO: renamed from: uh */
    public C9300dt f45189uh;

    /* JADX INFO: renamed from: vc */
    public float f45190vc;

    /* JADX INFO: renamed from: w */
    public C10056vf f45191w;

    /* JADX INFO: renamed from: wh */
    public AbstractC10030h f45192wh;

    /* JADX INFO: renamed from: ww */
    public final RunnableC10025cp f45193ww;

    /* JADX INFO: renamed from: x */
    public int f45194x;

    /* JADX INFO: renamed from: xj */
    public final int[] f45195xj;

    /* JADX INFO: renamed from: xp */
    public EdgeEffect f45196xp;

    /* JADX INFO: renamed from: xz */
    public AbstractC10043w.vf f45197xz;

    /* JADX INFO: renamed from: y */
    public final C10050h f45198y;

    /* JADX INFO: renamed from: yb */
    public final int[] f45199yb;

    /* JADX INFO: renamed from: yf */
    public int f45200yf;

    /* JADX INFO: renamed from: yq */
    public InterfaceC10033ju f45201yq;

    /* JADX INFO: renamed from: yz */
    public RunnableC10047dt.vf f45202yz;

    /* JADX INFO: renamed from: z */
    public final Rect f45203z;

    /* JADX INFO: renamed from: ab */
    public static final int[] f45124ab = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: mp */
    public static final int[] f45129mp = {R.attr.clipToPadding};

    /* JADX INFO: renamed from: vf */
    public static final boolean f45132vf = false;

    /* JADX INFO: renamed from: a */
    public static final boolean f45123a = true;

    /* JADX INFO: renamed from: t */
    public static final boolean f45131t = true;

    /* JADX INFO: renamed from: dt */
    public static final boolean f45125dt = true;

    /* JADX INFO: renamed from: f */
    public static final boolean f45126f = false;

    /* JADX INFO: renamed from: m */
    public static final boolean f45128m = false;

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$cz */
    public interface InterfaceC10026cz {
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$dt */
    public interface InterfaceC10027dt {
        /* JADX INFO: renamed from: vf */
        int m48525vf(int i, int i2);
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$h */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1056})
    public static abstract class AbstractC10030h {
        /* JADX INFO: renamed from: vf */
        public void mo47183vf(RecyclerView recyclerView, int i) {
        }

        /* JADX INFO: renamed from: vf */
        public void mo47184vf(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$ju */
    public interface InterfaceC10033ju {
        /* JADX INFO: renamed from: vf */
        boolean m48644vf(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$l */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1052})
    public static abstract class AbstractC10034l {
        /* JADX INFO: renamed from: vf */
        public abstract boolean mo48645vf(int i, int i2);
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$ot */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2413})
    public static abstract class AbstractC10037ot {
        /* JADX INFO: renamed from: vf */
        public abstract View m48659vf(C10039qa c10039qa, int i, int i2);
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1060})
    public static abstract class AbstractC10040t {
        /* JADX INFO: renamed from: vf */
        public void mo48642vf() {
        }

        /* JADX INFO: renamed from: vf */
        public void mo48643vf(int i, int i2, Object obj) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$z */
    public interface InterfaceC10045z {
        /* JADX INFO: renamed from: a */
        void mo43760a(View view);

        /* JADX INFO: renamed from: vf */
        void mo43761vf(View view);
    }

    static {
        Class cls = Integer.TYPE;
        f45127k = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f45130po = new Interpolator() { // from class: com.byazt.sv.RecyclerView.6
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f45135bp = new C10032jq();
        this.f45157i = new C10039qa();
        this.f45198y = new C10050h();
        this.f45150fo = new Runnable() { // from class: com.byazt.sv.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.f45187tn || recyclerView.isLayoutRequested()) {
                    return;
                }
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.f45139cz) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.f45175ot) {
                    recyclerView2.f45136c = true;
                } else {
                    recyclerView2.m48420dt();
                }
            }
        };
        this.f45203z = new Rect();
        this.f45173oi = new Rect();
        this.f45163l = new RectF();
        this.f45179qa = new ArrayList<>();
        this.f45182sh = new ArrayList<>();
        this.f45146em = 0;
        this.f45177p = false;
        this.f45145e = false;
        this.f45188u = 0;
        this.f45133au = 0;
        this.f45142dd = new C10031i();
        this.f45178pw = new C10055t();
        this.f45194x = 0;
        this.f45200yf = -1;
        this.f45190vc = Float.MIN_VALUE;
        this.f45141da = Float.MIN_VALUE;
        this.f45176ox = true;
        this.f45193ww = new RunnableC10025cp();
        this.f45202yz = f45125dt ? new RunnableC10047dt.vf() : null;
        this.f45167mg = new C10024c();
        this.f45152gn = false;
        this.f45171n = false;
        this.f45197xz = new C10036mj();
        this.f45180r = false;
        this.f45184sx = new int[2];
        this.f45199yb = new int[2];
        this.f45181s = new int[2];
        this.f45166lz = new int[2];
        this.f45195xj = new int[2];
        this.f45148fj = new ArrayList();
        this.f45149fk = new Runnable() { // from class: com.byazt.sv.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10043w abstractC10043w = RecyclerView.this.f45178pw;
                if (abstractC10043w != null) {
                    abstractC10043w.mo48778vf();
                }
                RecyclerView.this.f45180r = false;
            }
        };
        this.f45183st = new C10050h.a() { // from class: com.byazt.sv.RecyclerView.3
            @Override // com.byazt.p664sv.C10050h.a
            /* JADX INFO: renamed from: vf */
            public void mo48486vf(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar, AbstractC10043w.a aVar2) {
                RecyclerView.this.f45157i.m48718t(abstractC10038p);
                RecyclerView.this.m48410a(abstractC10038p, aVar, aVar2);
            }

            @Override // com.byazt.p664sv.C10050h.a
            /* JADX INFO: renamed from: a */
            public void mo48483a(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar, AbstractC10043w.a aVar2) {
                RecyclerView.this.m48462vf(abstractC10038p, aVar, aVar2);
            }

            @Override // com.byazt.p664sv.C10050h.a
            /* JADX INFO: renamed from: t */
            public void mo48484t(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar, AbstractC10043w.a aVar2) {
                abstractC10038p.m48691vf(false);
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f45177p) {
                    if (recyclerView.f45178pw.mo48780vf(abstractC10038p, abstractC10038p, aVar, aVar2)) {
                        RecyclerView.this.m48435lg();
                    }
                } else if (recyclerView.f45178pw.mo48775t(abstractC10038p, aVar, aVar2)) {
                    RecyclerView.this.m48435lg();
                }
            }

            @Override // com.byazt.p664sv.C10050h.a
            /* JADX INFO: renamed from: vf */
            public void mo48485vf(AbstractC10038p abstractC10038p) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f45155h.m48608vf(abstractC10038p.f45280vf, recyclerView.f45157i);
            }
        };
        if (attributeSet != null) {
            try {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f45129mp, i, 0);
                this.f45151g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        } else {
            this.f45151g = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f45154gt = viewConfiguration.getScaledTouchSlop();
        this.f45190vc = C9302mj.m43960vf(viewConfiguration, context);
        this.f45141da = C9302mj.m43950a(viewConfiguration, context);
        this.f45170my = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f45169mq = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f45178pw.m48779vf(this.f45197xz);
        m48407a();
        m48383pw();
        m48369e();
        if (C9302mj.m43951a(this) == 0) {
            C9302mj.m43962vf(this, 1);
        }
        this.f45134b = (AccessibilityManager) getContext().getSystemService("accessibility");
        try {
            if (attributeSet != null) {
                setDescendantFocusability(262144);
            } else {
                setDescendantFocusability(262144);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        setNestedScrollingEnabled(true);
    }

    /* JADX INFO: renamed from: vf */
    public String m48452vf() {
        return TextNode.PADDING_TEXT + super.toString() + ", adapter:" + this.f45161ju + ", layout:" + this.f45155h + ", context:" + getContext();
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: e */
    private void m48369e() {
        if (C9302mj.m43955g(this) == 0) {
            C9302mj.m43952a(this, 8);
        }
    }

    /* JADX INFO: renamed from: pw */
    private void m48383pw() {
        this.f45168mj = new C10046a(new C10046a.a() { // from class: com.byazt.sv.RecyclerView.4
            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: vf */
            public int mo48493vf() {
                return RecyclerView.this.getChildCount();
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: vf */
            public void mo48496vf(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.m48434l(view);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: vf */
            public int mo48494vf(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: vf */
            public void mo48495vf(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.m48482z(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: a */
            public View mo48487a(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: a */
            public void mo48489a() {
                int iMo48493vf = mo48493vf();
                for (int i = 0; i < iMo48493vf; i++) {
                    View viewMo48487a = mo48487a(i);
                    RecyclerView.this.m48482z(viewMo48487a);
                    viewMo48487a.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: a */
            public AbstractC10038p mo48488a(View view) {
                return RecyclerView.m48375i(view);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: vf */
            public void mo48497vf(View view, int i, ViewGroup.LayoutParams layoutParams) {
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
                if (abstractC10038pM48375i != null) {
                    if (!abstractC10038pM48375i.m48674jq() && !abstractC10038pM48375i.m48661R_()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC10038pM48375i + RecyclerView.this.m48452vf());
                    }
                    abstractC10038pM48375i.m48675ju();
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: t */
            public void mo48491t(int i) {
                AbstractC10038p abstractC10038pM48375i;
                View viewMo48487a = mo48487a(i);
                if (viewMo48487a != null && (abstractC10038pM48375i = RecyclerView.m48375i(viewMo48487a)) != null) {
                    if (abstractC10038pM48375i.m48674jq() && !abstractC10038pM48375i.m48661R_()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + abstractC10038pM48375i + RecyclerView.this.m48452vf());
                    }
                    abstractC10038pM48375i.m48663a(256);
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: t */
            public void mo48492t(View view) {
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
                if (abstractC10038pM48375i != null) {
                    abstractC10038pM48375i.m48689vf(RecyclerView.this);
                }
            }

            @Override // com.byazt.p664sv.C10046a.a
            /* JADX INFO: renamed from: dt */
            public void mo48490dt(View view) {
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
                if (abstractC10038pM48375i != null) {
                    abstractC10038pM48375i.m48664a(RecyclerView.this);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m48407a() {
        this.f45191w = new C10056vf(new C10056vf.vf() { // from class: com.byazt.sv.RecyclerView.5
            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: vf */
            public AbstractC10038p mo48501vf(int i) {
                AbstractC10038p abstractC10038pM48450vf = RecyclerView.this.m48450vf(i, true);
                if (abstractC10038pM48450vf == null || RecyclerView.this.f45168mj.m48801t(abstractC10038pM48450vf.f45280vf)) {
                    return null;
                }
                return abstractC10038pM48450vf;
            }

            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo48502vf(int i, int i2) {
                RecyclerView.this.m48457vf(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f45152gn = true;
                recyclerView.f45167mg.f45221t += i2;
            }

            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: a */
            public void mo48498a(int i, int i2) {
                RecyclerView.this.m48457vf(i, i2, false);
                RecyclerView.this.f45152gn = true;
            }

            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo48503vf(int i, int i2, Object obj) {
                RecyclerView.this.m48456vf(i, i2, obj);
                RecyclerView.this.f45171n = true;
            }

            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: t */
            public void mo48500t(int i, int i2) {
                RecyclerView.this.m48439mj(i, i2);
                RecyclerView.this.f45152gn = true;
            }

            @Override // com.byazt.p664sv.C10056vf.vf
            /* JADX INFO: renamed from: dt */
            public void mo48499dt(int i, int i2) {
                RecyclerView.this.m48476w(i, i2);
                RecyclerView.this.f45152gn = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.f45159jq = z;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f45151g) {
            m48481z();
        }
        this.f45151g = z;
        super.setClipToPadding(z);
        if (this.f45187tn) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f45151g;
    }

    public void setAdapter(AbstractC10042vf abstractC10042vf) {
        setLayoutFrozen(false);
        m48395vf(abstractC10042vf, false, true);
        m48447t(false);
        requestLayout();
    }

    /* JADX INFO: renamed from: t */
    public void m48445t() {
        AbstractC10043w abstractC10043w = this.f45178pw;
        if (abstractC10043w != null) {
            abstractC10043w.mo48768dt();
        }
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.m48591t(this.f45157i);
            this.f45155h.m48544a(this.f45157i);
        }
        this.f45157i.m48722vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m48395vf(AbstractC10042vf abstractC10042vf, boolean z, boolean z2) {
        AbstractC10042vf abstractC10042vf2 = this.f45161ju;
        if (abstractC10042vf2 != null) {
            abstractC10042vf2.m48758a(this.f45135bp);
        }
        if (!z || z2) {
            m48445t();
        }
        this.f45191w.m48979vf();
        AbstractC10042vf abstractC10042vf3 = this.f45161ju;
        this.f45161ju = abstractC10042vf;
        if (abstractC10042vf != null) {
            abstractC10042vf.m48764vf(this.f45135bp);
        }
        this.f45157i.m48730vf(abstractC10042vf3, this.f45161ju, z);
        this.f45167mg.f45223w = true;
    }

    public AbstractC10042vf getAdapter() {
        return this.f45161ju;
    }

    public void setRecyclerListener(InterfaceC10026cz interfaceC10026cz) {
        this.f45164lg = interfaceC10026cz;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC10029g abstractC10029g = this.f45155h;
        return abstractC10029g != null ? abstractC10029g.m48570jq() : super.getBaseline();
    }

    /* JADX INFO: renamed from: vf */
    public void m48465vf(InterfaceC10045z interfaceC10045z) {
        if (this.f45172o == null) {
            this.f45172o = new ArrayList();
        }
        this.f45172o.add(interfaceC10045z);
    }

    public void setLayoutManager(AbstractC10029g abstractC10029g) {
        if (abstractC10029g != this.f45155h) {
            m48474w();
            if (this.f45155h != null) {
                AbstractC10043w abstractC10043w = this.f45178pw;
                if (abstractC10043w != null) {
                    abstractC10043w.mo48768dt();
                }
                this.f45155h.m48591t(this.f45157i);
                this.f45155h.m48544a(this.f45157i);
                this.f45157i.m48722vf();
                if (this.f45139cz) {
                    this.f45155h.m48547a(this, this.f45157i);
                }
                this.f45155h.m48614vf((RecyclerView) null);
                this.f45155h = null;
            } else {
                this.f45157i.m48722vf();
            }
            this.f45168mj.m48802vf();
            this.f45155h = abstractC10029g;
            if (abstractC10029g != null) {
                if (abstractC10029g.f45241g != null) {
                    throw new IllegalArgumentException("LayoutManager " + abstractC10029g + " is already attached to a RecyclerView:" + abstractC10029g.f45241g.m48452vf());
                }
                abstractC10029g.m48614vf(this);
                if (this.f45139cz) {
                    this.f45155h.m48546a(this);
                }
            }
            this.f45157i.m48702a();
            requestLayout();
        }
    }

    public void setOnFlingListener(AbstractC10034l abstractC10034l) {
        this.f45153gq = abstractC10034l;
    }

    public AbstractC10034l getOnFlingListener() {
        return this.f45153gq;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    /* JADX INFO: renamed from: i */
    private void m48376i(AbstractC10038p abstractC10038p) {
        View view = abstractC10038p.f45280vf;
        boolean z = view.getParent() == this;
        this.f45157i.m48718t(m48406a(view));
        if (abstractC10038p.m48674jq()) {
            this.f45168mj.m48805vf(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.f45168mj.m48807vf(view, true);
        } else {
            this.f45168mj.m48796dt(view);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48471vf(View view) {
        m48428i();
        boolean zM48808w = this.f45168mj.m48808w(view);
        if (zM48808w) {
            AbstractC10038p abstractC10038pM48375i = m48375i(view);
            this.f45157i.m48718t(abstractC10038pM48375i);
            this.f45157i.m48705a(abstractC10038pM48375i);
        }
        m48467vf(!zM48808w);
        return zM48808w;
    }

    public AbstractC10029g getLayoutManager() {
        return this.f45155h;
    }

    public C10035lg getRecycledViewPool() {
        return this.f45157i.m48713mj();
    }

    public void setRecycledViewPool(C10035lg c10035lg) {
        this.f45157i.m48727vf(c10035lg);
    }

    public void setViewCacheExtension(AbstractC10037ot abstractC10037ot) {
        this.f45157i.m48728vf(abstractC10037ot);
    }

    public void setItemViewCacheSize(int i) {
        this.f45157i.m48723vf(i);
    }

    public int getScrollState() {
        return this.f45194x;
    }

    public void setScrollState(int i) {
        if (i != this.f45194x) {
            this.f45194x = i;
            if (i != 2) {
                m48388td();
            }
            m48438mj(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48464vf(AbstractC10044y abstractC10044y, int i) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.mo48616vf("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f45179qa.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f45179qa.add(abstractC10044y);
        } else {
            this.f45179qa.add(i, abstractC10044y);
        }
        m48416cz();
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    public void m48463vf(AbstractC10044y abstractC10044y) {
        m48464vf(abstractC10044y, -1);
    }

    public int getItemDecorationCount() {
        return this.f45179qa.size();
    }

    public void setChildDrawingOrderCallback(InterfaceC10027dt interfaceC10027dt) {
        if (interfaceC10027dt != this.f45137ce) {
            this.f45137ce = interfaceC10027dt;
            setChildrenDrawingOrderEnabled(interfaceC10027dt != null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48460vf(AbstractC10030h abstractC10030h) {
        if (this.f45147fc == null) {
            this.f45147fc = new ArrayList();
        }
        this.f45147fc.add(abstractC10030h);
    }

    /* JADX INFO: renamed from: a */
    public void m48409a(AbstractC10030h abstractC10030h) {
        List<AbstractC10030h> list = this.f45147fc;
        if (list != null) {
            list.remove(abstractC10030h);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48453vf(int i) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.mo48554dt(i);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48408a(int i) {
        if (this.f45175ot) {
            return;
        }
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            C8826qa.m41125dt("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC10029g.mo48615vf(this, this.f45167mg, i);
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            C8826qa.m41125dt("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f45175ot) {
            return;
        }
        boolean zMo48592t = abstractC10029g.mo48592t();
        boolean zMo48557dt = this.f45155h.mo48557dt();
        if (zMo48592t || zMo48557dt) {
            if (!zMo48592t) {
                i = 0;
            }
            if (!zMo48557dt) {
                i2 = 0;
            }
            m48469vf(i, i2, (MotionEvent) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48458vf(int i, int i2, int[] iArr) {
        m48428i();
        m48433l();
        C7413vf.m31204vf("RV Scroll");
        m48459vf(this.f45167mg);
        int iMo43756vf = i != 0 ? this.f45155h.mo43756vf(i, this.f45157i, this.f45167mg) : 0;
        int iMo43753a = i2 != 0 ? this.f45155h.mo43753a(i2, this.f45157i, this.f45167mg) : 0;
        C7413vf.m31203vf();
        m48415cp();
        m48432ju();
        m48467vf(false);
        if (iArr != null) {
            iArr[0] = iMo43756vf;
            iArr[1] = iMo43753a;
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m48420dt() {
        if (this.f45187tn && !this.f45177p) {
            if (!this.f45191w.m48974dt()) {
                return;
            }
            if (this.f45191w.m48982vf(4) && !this.f45191w.m48982vf(11)) {
                C7413vf.m31204vf("RV PartialInvalidate");
                m48428i();
                m48433l();
                this.f45191w.m48973a();
                if (!this.f45136c) {
                    if (m48403ww()) {
                        m48442qa();
                    } else {
                        this.f45191w.m48977t();
                    }
                }
                m48467vf(true);
                m48432ju();
                C7413vf.m31203vf();
                return;
            }
            if (!this.f45191w.m48974dt()) {
                return;
            }
        }
        C7413vf.m31204vf("RV FullInvalidate");
        m48442qa();
        C7413vf.m31203vf();
    }

    /* JADX INFO: renamed from: ww */
    private boolean m48403ww() {
        int iM48792a = this.f45168mj.m48792a();
        for (int i = 0; i < iM48792a; i++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48794a(i));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48661R_() && abstractC10038pM48375i.m48694ww()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48469vf(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        m48420dt();
        if (this.f45161ju != null) {
            m48458vf(i, i2, this.f45195xj);
            int[] iArr = this.f45195xj;
            int i7 = iArr[0];
            int i8 = iArr[1];
            i4 = i8;
            i5 = i7;
            i6 = i - i7;
            i3 = i2 - i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.f45179qa.isEmpty()) {
            invalidate();
        }
        int i9 = i3;
        if (m48468vf(i5, i4, i6, i3, this.f45199yb, 0)) {
            int i10 = this.f45162kn;
            int[] iArr2 = this.f45199yb;
            int i11 = iArr2[0];
            this.f45162kn = i10 - i11;
            int i12 = this.f45156hz;
            int i13 = iArr2[1];
            this.f45156hz = i12 - i13;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i11, i13);
            }
            int[] iArr3 = this.f45166lz;
            int i14 = iArr3[0];
            int[] iArr4 = this.f45199yb;
            iArr3[0] = i14 + iArr4[0];
            iArr3[1] = iArr3[1] + iArr4[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C9302mj.m43965vf(motionEvent, 8194)) {
                m48390vf(motionEvent.getX(), i6, motionEvent.getY(), i9);
            }
            m48446t(i, i2);
        }
        if (i5 != 0 || i4 != 0) {
            m48480y(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i5 == 0 && i4 == 0) ? false : true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48592t()) {
            return this.f45155h.mo48587t(this.f45167mg);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48592t()) {
            return this.f45155h.mo48568i(this.f45167mg);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48592t()) {
            return this.f45155h.mo48578mj(this.f45167mg);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48557dt()) {
            return this.f45155h.mo48552dt(this.f45167mg);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48557dt()) {
            return this.f45155h.mo48626w(this.f45167mg);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null && abstractC10029g.mo48557dt()) {
            return this.f45155h.mo48630y(this.f45167mg);
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public void m48428i() {
        int i = this.f45146em + 1;
        this.f45146em = i;
        if (i != 1 || this.f45175ot) {
            return;
        }
        this.f45136c = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m48467vf(boolean z) {
        if (this.f45146em <= 0) {
            this.f45146em = 1;
        }
        if (!z && !this.f45175ot) {
            this.f45136c = false;
        }
        if (this.f45146em == 1) {
            if (z && this.f45136c && !this.f45175ot && this.f45155h != null && this.f45161ju != null) {
                m48442qa();
            }
            if (!this.f45175ot) {
                this.f45136c = false;
            }
        }
        this.f45146em--;
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.f45175ot) {
            m48466vf("Do not setLayoutFrozen in layout or scroll");
            if (!z) {
                this.f45175ot = false;
                if (this.f45136c && this.f45155h != null && this.f45161ju != null) {
                    requestLayout();
                }
                this.f45136c = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f45175ot = true;
            this.f45158if = true;
            m48474w();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48454vf(int i, int i2) {
        m48455vf(i, i2, (Interpolator) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m48455vf(int i, int i2, Interpolator interpolator) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            C8826qa.m41125dt("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f45175ot) {
            return;
        }
        if (!abstractC10029g.mo48592t()) {
            i = 0;
        }
        if (!this.f45155h.mo48557dt()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f45193ww.m48524vf(i, i2, interpolator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: a */
    public boolean m48412a(int i, int i2) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            C8826qa.m41125dt("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f45175ot) {
            return false;
        }
        int iMo48592t = abstractC10029g.mo48592t();
        boolean zMo48557dt = this.f45155h.mo48557dt();
        if (iMo48592t == 0 || Math.abs(i) < this.f45170my) {
            i = 0;
        }
        if (!zMo48557dt || Math.abs(i2) < this.f45170my) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iMo48592t != 0 || zMo48557dt;
            dispatchNestedFling(f, f2, z);
            AbstractC10034l abstractC10034l = this.f45153gq;
            if (abstractC10034l != null && abstractC10034l.mo48645vf(i, i2)) {
                return true;
            }
            if (z) {
                if (zMo48557dt) {
                    iMo48592t = (iMo48592t == true ? 1 : 0) | 2;
                }
                m48426g(iMo48592t, 1);
                int i3 = this.f45169mq;
                int iMax = Math.max(-i3, Math.min(i, i3));
                int i4 = this.f45169mq;
                this.f45193ww.m48520vf(iMax, Math.max(-i4, Math.min(i2, i4)));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public void m48474w() {
        setScrollState(0);
        m48388td();
    }

    /* JADX INFO: renamed from: td */
    private void m48388td() {
        this.f45193ww.m48517a();
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.m48585r();
        }
    }

    public int getMinFlingVelocity() {
        return this.f45170my;
    }

    public int getMaxFlingVelocity() {
        return this.f45169mq;
    }

    /* JADX INFO: renamed from: vf */
    private void m48390vf(float f, float f2, float f3, float f4) {
        boolean z = true;
        if (f2 < 0.0f) {
            m48437mj();
            C9304vf.m43968vf(this.f45196xp, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
        } else if (f2 > 0.0f) {
            m48478y();
            C9304vf.m43968vf(this.f45143dg, f2 / getWidth(), f3 / getHeight());
        } else {
            z = false;
        }
        if (f4 < 0.0f) {
            m48424g();
            C9304vf.m43968vf(this.f45185tc, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            m48422fo();
            C9304vf.m43968vf(this.f45165ls, f4 / getHeight(), 1.0f - (f / getWidth()));
        } else if (!z && f2 == 0.0f && f4 == 0.0f) {
            return;
        }
        C9302mj.m43959t(this);
    }

    /* JADX INFO: renamed from: yz */
    private void m48405yz() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f45196xp;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f45196xp.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f45185tc;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f45185tc.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f45143dg;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f45143dg.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f45165ls;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f45165ls.isFinished();
        }
        if (zIsFinished) {
            C9302mj.m43959t(this);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m48446t(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f45196xp;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.f45196xp.onRelease();
            zIsFinished = this.f45196xp.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f45143dg;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f45143dg.onRelease();
            zIsFinished |= this.f45143dg.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f45185tc;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f45185tc.onRelease();
            zIsFinished |= this.f45185tc.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f45165ls;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f45165ls.onRelease();
            zIsFinished |= this.f45165ls.isFinished();
        }
        if (zIsFinished) {
            C9302mj.m43959t(this);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m48421dt(int i, int i2) {
        if (i < 0) {
            m48437mj();
            this.f45196xp.onAbsorb(-i);
        } else if (i > 0) {
            m48478y();
            this.f45143dg.onAbsorb(i);
        }
        if (i2 < 0) {
            m48424g();
            this.f45185tc.onAbsorb(-i2);
        } else if (i2 > 0) {
            m48422fo();
            this.f45165ls.onAbsorb(i2);
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        C9302mj.m43959t(this);
    }

    /* JADX INFO: renamed from: mj */
    public void m48437mj() {
        if (this.f45196xp == null) {
            EdgeEffect edgeEffectM48640vf = this.f45142dd.m48640vf(this, 0);
            this.f45196xp = edgeEffectM48640vf;
            if (this.f45151g) {
                edgeEffectM48640vf.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffectM48640vf.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m48478y() {
        if (this.f45143dg == null) {
            EdgeEffect edgeEffectM48640vf = this.f45142dd.m48640vf(this, 2);
            this.f45143dg = edgeEffectM48640vf;
            if (this.f45151g) {
                edgeEffectM48640vf.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffectM48640vf.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m48424g() {
        if (this.f45185tc == null) {
            EdgeEffect edgeEffectM48640vf = this.f45142dd.m48640vf(this, 1);
            this.f45185tc = edgeEffectM48640vf;
            if (this.f45151g) {
                edgeEffectM48640vf.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffectM48640vf.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* JADX INFO: renamed from: fo */
    public void m48422fo() {
        if (this.f45165ls == null) {
            EdgeEffect edgeEffectM48640vf = this.f45142dd.m48640vf(this, 3);
            this.f45165ls = edgeEffectM48640vf;
            if (this.f45151g) {
                edgeEffectM48640vf.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffectM48640vf.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m48481z() {
        this.f45165ls = null;
        this.f45185tc = null;
        this.f45143dg = null;
        this.f45196xp = null;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> T m48389vf(T t) {
        t.getClass();
        return t;
    }

    public void setEdgeEffectFactory(C10031i c10031i) {
        m48389vf(c10031i);
        this.f45142dd = c10031i;
        m48481z();
    }

    public C10031i getEdgeEffectFactory() {
        return this.f45142dd;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewMo48595vf;
        boolean z;
        View viewM48553dt = this.f45155h.m48553dt(view, i);
        if (viewM48553dt != null) {
            return viewM48553dt;
        }
        boolean z2 = (this.f45161ju == null || this.f45155h == null || m48427h() || this.f45175ot) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.f45155h.mo48557dt()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f45126f) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f45155h.mo48592t()) {
                int i3 = (this.f45155h.m48550cz() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (f45126f) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                m48420dt();
                if (m48443t(view) == null) {
                    return null;
                }
                m48428i();
                this.f45155h.mo48595vf(view, i, this.f45157i, this.f45167mg);
                m48467vf(false);
            }
            viewMo48595vf = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                m48420dt();
                if (m48443t(view) == null) {
                    return null;
                }
                m48428i();
                viewMo48595vf = this.f45155h.mo48595vf(view, i, this.f45157i, this.f45167mg);
                m48467vf(false);
            } else {
                viewMo48595vf = viewFindNextFocus;
            }
        }
        if (viewMo48595vf == null || viewMo48595vf.hasFocusable()) {
            return m48401vf(view, viewMo48595vf, i) ? viewMo48595vf : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        m48393vf(viewMo48595vf, (View) null);
        return view;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48401vf(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || m48443t(view2) == null) {
            return false;
        }
        if (view == null || m48443t(view) == null) {
            return true;
        }
        this.f45203z.set(0, 0, view.getWidth(), view.getHeight());
        this.f45173oi.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f45203z);
        offsetDescendantRectToMyCoords(view2, this.f45173oi);
        byte b = -1;
        int i3 = this.f45155h.m48550cz() == 1 ? -1 : 1;
        Rect rect = this.f45203z;
        int i4 = rect.left;
        Rect rect2 = this.f45173oi;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            b = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                b = 0;
            }
        }
        if (i == 1) {
            return b < 0 || (b == 0 && i2 * i3 <= 0);
        }
        if (i == 2) {
            return b > 0 || (b == 0 && i2 * i3 >= 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return b < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return b > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + m48452vf());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f45155h.m48623vf(this, this.f45167mg, view, view2) && view2 != null) {
            m48393vf(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    /* JADX INFO: renamed from: vf */
    private void m48393vf(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f45203z.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C10028fo) {
            C10028fo c10028fo = (C10028fo) layoutParams;
            if (!c10028fo.f45235t) {
                Rect rect = c10028fo.f45233a;
                Rect rect2 = this.f45203z;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f45203z);
            offsetRectIntoDescendantCoords(view, this.f45203z);
        }
        this.f45155h.m48621vf(this, view, this.f45203z, !this.f45187tn, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f45155h.m48620vf(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null || !abstractC10029g.m48624vf(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m48427h()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f45188u = 0;
        this.f45139cz = true;
        this.f45187tn = this.f45187tn && !isLayoutRequested();
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.m48546a(this);
        }
        this.f45180r = false;
        if (f45125dt) {
            ThreadLocal<RunnableC10047dt> threadLocal = RunnableC10047dt.f45326vf;
            RunnableC10047dt runnableC10047dt = threadLocal.get();
            this.f45186td = runnableC10047dt;
            if (runnableC10047dt == null) {
                this.f45186td = new RunnableC10047dt();
                Display displayM43957mj = C9302mj.m43957mj(this);
                if (!isInEditMode() && displayM43957mj != null) {
                    refreshRate = displayM43957mj.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                    RunnableC10047dt runnableC10047dt2 = this.f45186td;
                    runnableC10047dt2.f45328dt = (long) (1.0E9f / refreshRate);
                    threadLocal.set(runnableC10047dt2);
                } else {
                    refreshRate = 60.0f;
                    RunnableC10047dt runnableC10047dt22 = this.f45186td;
                    runnableC10047dt22.f45328dt = (long) (1.0E9f / refreshRate);
                    threadLocal.set(runnableC10047dt22);
                }
            }
            this.f45186td.m48824vf(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC10047dt runnableC10047dt;
        super.onDetachedFromWindow();
        AbstractC10043w abstractC10043w = this.f45178pw;
        if (abstractC10043w != null) {
            abstractC10043w.mo48768dt();
        }
        m48474w();
        this.f45139cz = false;
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.m48547a(this, this.f45157i);
        }
        this.f45148fj.clear();
        removeCallbacks(this.f45149fk);
        this.f45198y.m48848a();
        if (!f45125dt || (runnableC10047dt = this.f45186td) == null) {
            return;
        }
        runnableC10047dt.m48822a(this);
        this.f45186td = null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f45139cz;
    }

    /* JADX INFO: renamed from: vf */
    public void m48466vf(String str) {
        if (m48427h()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m48452vf());
            }
            throw new IllegalStateException(str);
        }
        if (this.f45133au > 0) {
            C8826qa.m41122a("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(m48452vf()));
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48400vf(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.f45201yq = null;
        }
        int size = this.f45182sh.size();
        for (int i = 0; i < size; i++) {
            InterfaceC10033ju interfaceC10033ju = this.f45182sh.get(i);
            if (interfaceC10033ju.m48644vf(this, motionEvent) && action != 3) {
                this.f45201yq = interfaceC10033ju;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m48367a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.f45201yq != null) {
            if (action != 0) {
                if (action == 3 || action == 1) {
                    this.f45201yq = null;
                }
                return true;
            }
            this.f45201yq = null;
        }
        if (action != 0) {
            int size = this.f45182sh.size();
            for (int i = 0; i < size; i++) {
                InterfaceC10033ju interfaceC10033ju = this.f45182sh.get(i);
                if (interfaceC10033ju.m48644vf(this, motionEvent)) {
                    this.f45201yq = interfaceC10033ju;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f45175ot) {
            return false;
        }
        if (m48400vf(motionEvent)) {
            m48374gn();
            return true;
        }
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            return false;
        }
        boolean zMo48592t = abstractC10029g.mo48592t();
        boolean zMo48557dt = this.f45155h.mo48557dt();
        if (this.f45140d == null) {
            this.f45140d = VelocityTracker.obtain();
        }
        this.f45140d.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f45158if) {
                this.f45158if = false;
            }
            this.f45200yf = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f45162kn = x;
            this.f45174or = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f45156hz = y;
            this.f45144dh = y;
            if (this.f45194x == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.f45166lz;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zMo48592t;
            if (zMo48557dt) {
                i = (zMo48592t ? 1 : 0) | 2;
            }
            m48426g(i, 0);
        } else if (actionMasked == 1) {
            this.f45140d.clear();
            m48479y(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f45200yf);
            if (iFindPointerIndex < 0) {
                C8826qa.m41125dt("RecyclerView", "Error processing scroll; pointer index for id " + this.f45200yf + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f45194x != 1) {
                int i2 = x2 - this.f45174or;
                int i3 = y2 - this.f45144dh;
                if (!zMo48592t || Math.abs(i2) <= this.f45154gt) {
                    z = false;
                } else {
                    this.f45162kn = x2;
                    z = true;
                }
                if (zMo48557dt && Math.abs(i3) > this.f45154gt) {
                    this.f45156hz = y2;
                } else if (z) {
                }
                setScrollState(1);
            }
        } else if (actionMasked == 3) {
            m48374gn();
        } else if (actionMasked == 5) {
            this.f45200yf = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f45162kn = x3;
            this.f45174or = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f45156hz = y3;
            this.f45144dh = y3;
        } else if (actionMasked == 6) {
            m48386t(motionEvent);
        }
        return this.f45194x == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f45182sh.size();
        for (int i = 0; i < size; i++) {
            this.f45182sh.get(i);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f45175ot || this.f45158if) {
            return false;
        }
        if (m48367a(motionEvent)) {
            m48374gn();
            return true;
        }
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            return false;
        }
        boolean zMo48592t = abstractC10029g.mo48592t();
        boolean zMo48557dt = this.f45155h.mo48557dt();
        if (this.f45140d == null) {
            this.f45140d = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f45166lz;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.f45166lz;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.f45200yf = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f45162kn = x;
            this.f45174or = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f45156hz = y;
            this.f45144dh = y;
            int i = zMo48592t;
            if (zMo48557dt) {
                i = (zMo48592t ? 1 : 0) | 2;
            }
            m48426g(i, 0);
        } else {
            if (actionMasked == 1) {
                this.f45140d.addMovement(motionEventObtain);
                this.f45140d.computeCurrentVelocity(1000, this.f45169mq);
                float f = zMo48592t ? -this.f45140d.getXVelocity(this.f45200yf) : 0.0f;
                float f2 = zMo48557dt ? -this.f45140d.getYVelocity(this.f45200yf) : 0.0f;
                if ((f == 0.0f && f2 == 0.0f) || !m48412a((int) f, (int) f2)) {
                    setScrollState(0);
                }
                m48379mg();
                motionEventObtain.recycle();
                return true;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f45200yf);
                if (iFindPointerIndex < 0) {
                    C8826qa.m41125dt("RecyclerView", "Error processing scroll; pointer index for id " + this.f45200yf + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int i2 = this.f45162kn - x2;
                int i3 = this.f45156hz - y2;
                if (m48470vf(i2, i3, this.f45181s, this.f45199yb, 0)) {
                    int[] iArr3 = this.f45181s;
                    i2 -= iArr3[0];
                    i3 -= iArr3[1];
                    int[] iArr4 = this.f45199yb;
                    motionEventObtain.offsetLocation(iArr4[0], iArr4[1]);
                    int[] iArr5 = this.f45166lz;
                    int i4 = iArr5[0];
                    int[] iArr6 = this.f45199yb;
                    iArr5[0] = i4 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                }
                if (this.f45194x != 1) {
                    if (zMo48592t) {
                        int iAbs = Math.abs(i2);
                        int i5 = this.f45154gt;
                        if (iAbs > i5) {
                            i2 = i2 > 0 ? i2 - i5 : i2 + i5;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zMo48557dt) {
                            int iAbs2 = Math.abs(i3);
                            int i6 = this.f45154gt;
                            if (iAbs2 > i6) {
                                i3 = i3 > 0 ? i3 - i6 : i3 + i6;
                                z = true;
                            }
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                if (this.f45194x == 1) {
                    int[] iArr7 = this.f45199yb;
                    this.f45162kn = x2 - iArr7[0];
                    this.f45156hz = y2 - iArr7[1];
                    if (m48469vf(zMo48592t ? i2 : 0, zMo48557dt ? i3 : 0, motionEventObtain)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC10047dt runnableC10047dt = this.f45186td;
                    if (runnableC10047dt != null && (i2 != 0 || i3 != 0)) {
                        runnableC10047dt.m48825vf(this, i2, i3);
                    }
                }
            } else if (actionMasked == 3) {
                m48374gn();
            } else if (actionMasked == 5) {
                this.f45200yf = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f45162kn = x3;
                this.f45174or = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f45156hz = y3;
                this.f45144dh = y3;
            } else if (actionMasked == 6) {
                m48386t(motionEvent);
            }
        }
        this.f45140d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: mg */
    private void m48379mg() {
        VelocityTracker velocityTracker = this.f45140d;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m48479y(0);
        m48405yz();
    }

    /* JADX INFO: renamed from: gn */
    private void m48374gn() {
        m48379mg();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: t */
    private void m48386t(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f45200yf) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f45200yf = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f45162kn = x;
            this.f45174or = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f45156hz = y;
            this.f45144dh = y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.f45155h != null && !this.f45175ot && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.f45155h.mo48557dt() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f45155h.mo48592t() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f != 0.0f || axisValue != 0.0f) {
                    m48469vf((int) (axisValue * this.f45190vc), (int) (f * this.f45141da), motionEvent);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                axisValue = motionEvent.getAxisValue(26);
                if (this.f45155h.mo48557dt()) {
                    f = -axisValue;
                    if (f != 0.0f) {
                        m48469vf((int) (axisValue * this.f45190vc), (int) (f * this.f45141da), motionEvent);
                    }
                } else {
                    if (this.f45155h.mo48592t()) {
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                        axisValue = 0.0f;
                    }
                    if (f != 0.0f) {
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            m48430i(i, i2);
            return;
        }
        if (!abstractC10029g.mo48617vf()) {
            if (this.f45159jq) {
                this.f45155h.m48612vf(this.f45157i, this.f45167mg, i, i2);
                return;
            }
            if (this.f45138cp) {
                m48428i();
                m48433l();
                m48385s();
                m48432ju();
                C10024c c10024c = this.f45167mg;
                if (c10024c.f45225z) {
                    c10024c.f45219mj = true;
                } else {
                    this.f45191w.m48975i();
                    this.f45167mg.f45219mj = false;
                }
                this.f45138cp = false;
                m48467vf(false);
            } else if (this.f45167mg.f45225z) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC10042vf abstractC10042vf = this.f45161ju;
            if (abstractC10042vf != null) {
                this.f45167mg.f45215i = abstractC10042vf.mo43765vf();
            } else {
                this.f45167mg.f45215i = 0;
            }
            m48428i();
            this.f45155h.m48612vf(this.f45157i, this.f45167mg, i, i2);
            m48467vf(false);
            this.f45167mg.f45219mj = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.f45155h.m48612vf(this.f45157i, this.f45167mg, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.f45161ju == null) {
            return;
        }
        if (this.f45167mg.f45211dt == 1) {
            m48380mp();
        }
        this.f45155h.m48540a(i, i2);
        this.f45167mg.f45213g = true;
        m48370f();
        this.f45155h.m48588t(i, i2);
        if (this.f45155h.mo48563g()) {
            this.f45155h.m48540a(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            this.f45167mg.f45213g = true;
            m48370f();
            this.f45155h.m48588t(i, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m48430i(int i, int i2) {
        setMeasuredDimension(AbstractC10029g.m48532vf(i, getPaddingLeft() + getPaddingRight(), C9302mj.m43953dt(this)), AbstractC10029g.m48532vf(i2, getPaddingTop() + getPaddingBottom(), C9302mj.m43956i(this)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        m48481z();
    }

    public void setItemAnimator(AbstractC10043w abstractC10043w) {
        AbstractC10043w abstractC10043w2 = this.f45178pw;
        if (abstractC10043w2 != null) {
            abstractC10043w2.mo48768dt();
            this.f45178pw.m48779vf(null);
        }
        this.f45178pw = abstractC10043w;
        if (abstractC10043w != null) {
            abstractC10043w.m48779vf(this.f45197xz);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m48433l() {
        this.f45188u++;
    }

    /* JADX INFO: renamed from: ju */
    public void m48432ju() {
        m48411a(true);
    }

    /* JADX INFO: renamed from: a */
    public void m48411a(boolean z) {
        int i = this.f45188u - 1;
        this.f45188u = i;
        if (i <= 0) {
            this.f45188u = 0;
            if (z) {
                m48381n();
                m48441p();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m48381n() {
        this.f45160jr = 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m48427h() {
        return this.f45188u > 0;
    }

    public AbstractC10043w getItemAnimator() {
        return this.f45178pw;
    }

    /* JADX INFO: renamed from: lg */
    public void m48435lg() {
        if (this.f45180r || !this.f45139cz) {
            return;
        }
        C9302mj.m43963vf(this, this.f45149fk);
        this.f45180r = true;
    }

    /* JADX INFO: renamed from: r */
    private boolean m48384r() {
        return this.f45178pw != null && this.f45155h.mo48574l();
    }

    /* JADX INFO: renamed from: s */
    private void m48385s() {
        boolean z;
        if (this.f45177p) {
            this.f45191w.m48979vf();
        }
        if (m48384r()) {
            this.f45191w.m48973a();
        } else {
            this.f45191w.m48975i();
        }
        boolean z2 = this.f45152gn || this.f45171n;
        this.f45167mg.f45212fo = this.f45187tn && this.f45178pw != null && ((z = this.f45177p) || z2 || this.f45155h.f45245ju) && (!z || this.f45161ju.m48759a());
        C10024c c10024c = this.f45167mg;
        c10024c.f45225z = c10024c.f45212fo && z2 && !this.f45177p && m48384r();
    }

    /* JADX INFO: renamed from: qa */
    public void m48442qa() {
        if (this.f45161ju == null) {
            C8826qa.m41125dt("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f45155h == null) {
            C8826qa.m41125dt("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        C10024c c10024c = this.f45167mg;
        c10024c.f45213g = false;
        if (c10024c.f45211dt == 1) {
            m48380mp();
        } else {
            if (!this.f45191w.m48984w() && this.f45155h.m48549cp() == getWidth() && this.f45155h.m48582p() == getHeight()) {
                this.f45155h.m48556dt(this);
            }
            m48378m();
        }
        this.f45155h.m48556dt(this);
        m48370f();
        m48378m();
    }

    /* JADX INFO: renamed from: xj */
    private void m48404xj() {
        View focusedChild = (this.f45176ox && hasFocus() && this.f45161ju != null) ? getFocusedChild() : null;
        AbstractC10038p abstractC10038pM48419dt = focusedChild != null ? m48419dt(focusedChild) : null;
        if (abstractC10038pM48419dt == null) {
            m48371fj();
            return;
        }
        this.f45167mg.f45216ju = this.f45161ju.m48759a() ? abstractC10038pM48419dt.m48678mj() : -1L;
        this.f45167mg.f45217l = this.f45177p ? -1 : abstractC10038pM48419dt.m48667cz() ? abstractC10038pM48419dt.f45267dt : abstractC10038pM48419dt.m48673i();
        this.f45167mg.f45214h = m48377ju(abstractC10038pM48419dt.f45280vf);
    }

    /* JADX INFO: renamed from: fj */
    private void m48371fj() {
        C10024c c10024c = this.f45167mg;
        c10024c.f45216ju = -1L;
        c10024c.f45217l = -1;
        c10024c.f45214h = -1;
    }

    /* JADX INFO: renamed from: po */
    private View m48382po() {
        AbstractC10038p abstractC10038pM48418dt;
        C10024c c10024c = this.f45167mg;
        int i = c10024c.f45217l;
        if (i == -1) {
            i = 0;
        }
        int iM48508dt = c10024c.m48508dt();
        for (int i2 = i; i2 < iM48508dt; i2++) {
            AbstractC10038p abstractC10038pM48418dt2 = m48418dt(i2);
            if (abstractC10038pM48418dt2 == null) {
                break;
            }
            if (abstractC10038pM48418dt2.f45280vf.hasFocusable()) {
                return abstractC10038pM48418dt2.f45280vf;
            }
        }
        int iMin = Math.min(iM48508dt, i);
        do {
            iMin--;
            if (iMin < 0 || (abstractC10038pM48418dt = m48418dt(iMin)) == null) {
                return null;
            }
        } while (!abstractC10038pM48418dt.f45280vf.hasFocusable());
        return abstractC10038pM48418dt.f45280vf;
    }

    /* JADX INFO: renamed from: ab */
    private void m48368ab() {
        View viewFindViewById;
        if (!this.f45176ox || this.f45161ju == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (f45128m && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                if (this.f45168mj.m48792a() == 0) {
                    requestFocus();
                    return;
                }
            } else if (!this.f45168mj.m48801t(focusedChild)) {
                return;
            }
        }
        View viewM48382po = null;
        AbstractC10038p abstractC10038pM48451vf = (this.f45167mg.f45216ju == -1 || !this.f45161ju.m48759a()) ? null : m48451vf(this.f45167mg.f45216ju);
        if (abstractC10038pM48451vf != null && !this.f45168mj.m48801t(abstractC10038pM48451vf.f45280vf) && abstractC10038pM48451vf.f45280vf.hasFocusable()) {
            viewM48382po = abstractC10038pM48451vf.f45280vf;
        } else if (this.f45168mj.m48792a() > 0) {
            viewM48382po = m48382po();
        }
        if (viewM48382po != null) {
            int i = this.f45167mg.f45214h;
            if (i != -1 && (viewFindViewById = viewM48382po.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewM48382po = viewFindViewById;
            }
            viewM48382po.requestFocus();
        }
    }

    /* JADX INFO: renamed from: ju */
    private int m48377ju(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* JADX INFO: renamed from: vf */
    public final void m48459vf(C10024c c10024c) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f45193ww.f45231vf;
            c10024c.f45218lg = overScroller.getFinalX() - overScroller.getCurrX();
            c10024c.f45220qa = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            c10024c.f45218lg = 0;
            c10024c.f45220qa = 0;
        }
    }

    /* JADX INFO: renamed from: mp */
    private void m48380mp() {
        this.f45167mg.m48510vf(1);
        m48459vf(this.f45167mg);
        this.f45167mg.f45213g = false;
        m48428i();
        this.f45198y.m48856vf();
        m48433l();
        m48385s();
        m48404xj();
        C10024c c10024c = this.f45167mg;
        c10024c.f45224y = c10024c.f45212fo && this.f45171n;
        this.f45171n = false;
        this.f45152gn = false;
        c10024c.f45219mj = c10024c.f45225z;
        c10024c.f45215i = this.f45161ju.mo43765vf();
        m48399vf(this.f45184sx);
        if (this.f45167mg.f45212fo) {
            int iM48792a = this.f45168mj.m48792a();
            for (int i = 0; i < iM48792a; i++) {
                AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48794a(i));
                if (!abstractC10038pM48375i.m48661R_() && (!abstractC10038pM48375i.m48672h() || this.f45161ju.m48759a())) {
                    this.f45198y.m48858vf(abstractC10038pM48375i, this.f45178pw.m48777vf(this.f45167mg, abstractC10038pM48375i, AbstractC10043w.m48765i(abstractC10038pM48375i), abstractC10038pM48375i.m48679ot()));
                    if (this.f45167mg.f45224y && abstractC10038pM48375i.m48694ww() && !abstractC10038pM48375i.m48667cz() && !abstractC10038pM48375i.m48661R_() && !abstractC10038pM48375i.m48672h()) {
                        this.f45198y.m48857vf(m48449vf(abstractC10038pM48375i), abstractC10038pM48375i);
                    }
                }
            }
        }
        if (this.f45167mg.f45225z) {
            m48431jq();
            C10024c c10024c2 = this.f45167mg;
            boolean z = c10024c2.f45223w;
            c10024c2.f45223w = false;
            this.f45155h.mo48611vf(this.f45157i, c10024c2);
            this.f45167mg.f45223w = z;
            for (int i2 = 0; i2 < this.f45168mj.m48792a(); i2++) {
                AbstractC10038p abstractC10038pM48375i2 = m48375i(this.f45168mj.m48794a(i2));
                if (!abstractC10038pM48375i2.m48661R_() && !this.f45198y.m48850dt(abstractC10038pM48375i2)) {
                    int iM48765i = AbstractC10043w.m48765i(abstractC10038pM48375i2);
                    boolean zM48692vf = abstractC10038pM48375i2.m48692vf(8192);
                    if (!zM48692vf) {
                        iM48765i |= 4096;
                    }
                    AbstractC10043w.a aVarM48777vf = this.f45178pw.m48777vf(this.f45167mg, abstractC10038pM48375i2, iM48765i, abstractC10038pM48375i2.m48679ot());
                    if (zM48692vf) {
                        m48461vf(abstractC10038pM48375i2, aVarM48777vf);
                    } else {
                        this.f45198y.m48849a(abstractC10038pM48375i2, aVarM48777vf);
                    }
                }
            }
            m48448tn();
        } else {
            m48448tn();
        }
        m48432ju();
        m48467vf(false);
        this.f45167mg.f45211dt = 2;
    }

    /* JADX INFO: renamed from: f */
    private void m48370f() {
        m48428i();
        m48433l();
        this.f45167mg.m48510vf(6);
        this.f45191w.m48975i();
        this.f45167mg.f45215i = this.f45161ju.mo43765vf();
        C10024c c10024c = this.f45167mg;
        c10024c.f45221t = 0;
        c10024c.f45219mj = false;
        this.f45155h.mo48611vf(this.f45157i, c10024c);
        C10024c c10024c2 = this.f45167mg;
        c10024c2.f45223w = false;
        c10024c2.f45212fo = c10024c2.f45212fo && this.f45178pw != null;
        c10024c2.f45211dt = 4;
        m48432ju();
        m48467vf(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m48378m() {
        this.f45167mg.m48510vf(4);
        m48428i();
        m48433l();
        C10024c c10024c = this.f45167mg;
        c10024c.f45211dt = 1;
        if (c10024c.f45212fo) {
            for (int iM48792a = this.f45168mj.m48792a() - 1; iM48792a >= 0; iM48792a--) {
                AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48794a(iM48792a));
                if (!abstractC10038pM48375i.m48661R_()) {
                    long jM48449vf = m48449vf(abstractC10038pM48375i);
                    AbstractC10043w.a aVarM48776vf = this.f45178pw.m48776vf(this.f45167mg, abstractC10038pM48375i);
                    AbstractC10038p abstractC10038pM48855vf = this.f45198y.m48855vf(jM48449vf);
                    if (abstractC10038pM48855vf != null && !abstractC10038pM48855vf.m48661R_()) {
                        boolean zM48860vf = this.f45198y.m48860vf(abstractC10038pM48855vf);
                        boolean zM48860vf2 = this.f45198y.m48860vf(abstractC10038pM48375i);
                        if (!zM48860vf || abstractC10038pM48855vf != abstractC10038pM48375i) {
                            AbstractC10043w.a aVarM48847a = this.f45198y.m48847a(abstractC10038pM48855vf);
                            this.f45198y.m48854t(abstractC10038pM48375i, aVarM48776vf);
                            AbstractC10043w.a aVarM48853t = this.f45198y.m48853t(abstractC10038pM48375i);
                            if (aVarM48847a == null) {
                                m48391vf(jM48449vf, abstractC10038pM48375i, abstractC10038pM48855vf);
                            } else {
                                m48394vf(abstractC10038pM48855vf, abstractC10038pM48375i, aVarM48847a, aVarM48853t, zM48860vf, zM48860vf2);
                            }
                        }
                    } else {
                        this.f45198y.m48854t(abstractC10038pM48375i, aVarM48776vf);
                    }
                }
            }
            this.f45198y.m48859vf(this.f45183st);
        }
        this.f45155h.m48544a(this.f45157i);
        C10024c c10024c2 = this.f45167mg;
        c10024c2.f45209a = c10024c2.f45215i;
        this.f45177p = false;
        this.f45145e = false;
        c10024c2.f45212fo = false;
        c10024c2.f45225z = false;
        this.f45155h.f45245ju = false;
        ArrayList<AbstractC10038p> arrayList = this.f45157i.f45284a;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g.f45238cz) {
            abstractC10029g.f45249qa = 0;
            abstractC10029g.f45238cz = false;
            this.f45157i.m48702a();
        }
        this.f45155h.mo48543a(this.f45167mg);
        m48432ju();
        m48467vf(false);
        this.f45198y.m48856vf();
        int[] iArr = this.f45184sx;
        if (m48373fo(iArr[0], iArr[1])) {
            m48480y(0, 0);
        }
        m48368ab();
        m48371fj();
    }

    /* JADX INFO: renamed from: vf */
    private void m48391vf(long j, AbstractC10038p abstractC10038p, AbstractC10038p abstractC10038p2) {
        int iM48792a = this.f45168mj.m48792a();
        for (int i = 0; i < iM48792a; i++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48794a(i));
            if (abstractC10038pM48375i != abstractC10038p && m48449vf(abstractC10038pM48375i) == j) {
                AbstractC10042vf abstractC10042vf = this.f45161ju;
                if (abstractC10042vf != null && abstractC10042vf.m48759a()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC10038pM48375i + " \n View Holder 2:" + abstractC10038p + m48452vf());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC10038pM48375i + " \n View Holder 2:" + abstractC10038p + m48452vf());
            }
        }
        C8826qa.m41125dt("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC10038p2 + " cannot be found but it is necessary for " + abstractC10038p + m48452vf());
    }

    /* JADX INFO: renamed from: vf */
    public void m48461vf(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar) {
        abstractC10038p.m48685vf(0, 8192);
        if (this.f45167mg.f45224y && abstractC10038p.m48694ww() && !abstractC10038p.m48667cz() && !abstractC10038p.m48661R_()) {
            this.f45198y.m48857vf(m48449vf(abstractC10038p), abstractC10038p);
        }
        this.f45198y.m48858vf(abstractC10038p, aVar);
    }

    /* JADX INFO: renamed from: vf */
    private void m48399vf(int[] iArr) {
        int iM48792a = this.f45168mj.m48792a();
        if (iM48792a == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iM48792a; i3++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48794a(i3));
            if (!abstractC10038pM48375i.m48661R_()) {
                int iM48668dt = abstractC10038pM48375i.m48668dt();
                if (iM48668dt < i) {
                    i = iM48668dt;
                }
                if (iM48668dt > i2) {
                    i2 = iM48668dt;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* JADX INFO: renamed from: fo */
    private boolean m48373fo(int i, int i2) {
        m48399vf(this.f45184sx);
        int[] iArr = this.f45184sx;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        AbstractC10038p abstractC10038pM48375i = m48375i(view);
        if (abstractC10038pM48375i != null) {
            if (abstractC10038pM48375i.m48674jq()) {
                abstractC10038pM48375i.m48675ju();
            } else if (!abstractC10038pM48375i.m48661R_()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC10038pM48375i + m48452vf());
            }
        }
        view.clearAnimation();
        m48482z(view);
        super.removeDetachedView(view, z);
    }

    /* JADX INFO: renamed from: vf */
    public long m48449vf(AbstractC10038p abstractC10038p) {
        return this.f45161ju.m48759a() ? abstractC10038p.m48678mj() : abstractC10038p.f45278t;
    }

    /* JADX INFO: renamed from: vf */
    public void m48462vf(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar, AbstractC10043w.a aVar2) {
        abstractC10038p.m48691vf(false);
        if (this.f45178pw.mo48767a(abstractC10038p, aVar, aVar2)) {
            m48435lg();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48410a(AbstractC10038p abstractC10038p, AbstractC10043w.a aVar, AbstractC10043w.a aVar2) {
        m48376i(abstractC10038p);
        abstractC10038p.m48691vf(false);
        if (this.f45178pw.mo48781vf(abstractC10038p, aVar, aVar2)) {
            m48435lg();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48394vf(AbstractC10038p abstractC10038p, AbstractC10038p abstractC10038p2, AbstractC10043w.a aVar, AbstractC10043w.a aVar2, boolean z, boolean z2) {
        abstractC10038p.m48691vf(false);
        if (z) {
            m48376i(abstractC10038p);
        }
        if (abstractC10038p != abstractC10038p2) {
            if (z2) {
                m48376i(abstractC10038p2);
            }
            abstractC10038p.f45282y = abstractC10038p2;
            m48376i(abstractC10038p);
            this.f45157i.m48718t(abstractC10038p);
            abstractC10038p2.m48691vf(false);
            abstractC10038p2.f45269g = abstractC10038p;
        }
        if (this.f45178pw.mo48780vf(abstractC10038p, abstractC10038p2, aVar, aVar2)) {
            m48435lg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C7413vf.m31204vf("RV OnLayout");
        m48442qa();
        C7413vf.m31203vf();
        this.f45187tn = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f45146em == 0 && !this.f45175ot) {
            super.requestLayout();
        } else {
            this.f45136c = true;
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m48416cz() {
        int iM48799t = this.f45168mj.m48799t();
        for (int i = 0; i < iM48799t; i++) {
            ((C10028fo) this.f45168mj.m48795dt(i).getLayoutParams()).f45235t = true;
        }
        this.f45157i.m48709fo();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.f45179qa.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            this.f45179qa.get(i);
        }
        EdgeEffect edgeEffect = this.f45196xp;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f45151g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f45196xp;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f45185tc;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f45151g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f45185tc;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f45143dg;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f45151g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f45143dg;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f45165ls;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f45151g) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f45165ls;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.f45178pw == null || this.f45179qa.size() <= 0 || !this.f45178pw.mo48766a()) && !z) {
            return;
        }
        C9302mj.m43959t(this);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f45179qa.size();
        for (int i = 0; i < size; i++) {
            this.f45179qa.get(i);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C10028fo) && this.f45155h.m48619vf((C10028fo) layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + m48452vf());
        }
        return abstractC10029g.mo48539a();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + m48452vf());
        }
        return abstractC10029g.m48596vf(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + m48452vf());
        }
        return abstractC10029g.m48597vf(layoutParams);
    }

    /* JADX INFO: renamed from: jq */
    public void m48431jq() {
        int iM48799t = this.f45168mj.m48799t();
        for (int i = 0; i < iM48799t; i++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i));
            if (!abstractC10038pM48375i.m48661R_()) {
                abstractC10038pM48375i.m48662a();
            }
        }
    }

    /* JADX INFO: renamed from: tn */
    public void m48448tn() {
        int iM48799t = this.f45168mj.m48799t();
        for (int i = 0; i < iM48799t; i++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i));
            if (!abstractC10038pM48375i.m48661R_()) {
                abstractC10038pM48375i.m48684vf();
            }
        }
        this.f45157i.m48710g();
    }

    /* JADX INFO: renamed from: w */
    public void m48476w(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM48799t = this.f45168mj.m48799t();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iM48799t; i7++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i7));
            if (abstractC10038pM48375i != null && (i6 = abstractC10038pM48375i.f45278t) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    abstractC10038pM48375i.m48687vf(i2 - i, false);
                } else {
                    abstractC10038pM48375i.m48687vf(i5, false);
                }
                this.f45167mg.f45223w = true;
            }
        }
        this.f45157i.m48724vf(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: mj */
    public void m48439mj(int i, int i2) {
        int iM48799t = this.f45168mj.m48799t();
        for (int i3 = 0; i3 < iM48799t; i3++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i3));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48661R_() && abstractC10038pM48375i.f45278t >= i) {
                abstractC10038pM48375i.m48687vf(i2, false);
                this.f45167mg.f45223w = true;
            }
        }
        this.f45157i.m48703a(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    public void m48457vf(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iM48799t = this.f45168mj.m48799t();
        for (int i4 = 0; i4 < iM48799t; i4++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i4));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48661R_()) {
                int i5 = abstractC10038pM48375i.f45278t;
                if (i5 >= i3) {
                    abstractC10038pM48375i.m48687vf(-i2, z);
                    this.f45167mg.f45223w = true;
                } else if (i5 >= i) {
                    abstractC10038pM48375i.m48686vf(i - 1, -i2, z);
                    this.f45167mg.f45223w = true;
                }
            }
        }
        this.f45157i.m48725vf(i, i2, z);
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    public void m48456vf(int i, int i2, Object obj) {
        int i3;
        int iM48799t = this.f45168mj.m48799t();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iM48799t; i5++) {
            View viewM48795dt = this.f45168mj.m48795dt(i5);
            AbstractC10038p abstractC10038pM48375i = m48375i(viewM48795dt);
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48661R_() && (i3 = abstractC10038pM48375i.f45278t) >= i && i3 < i4) {
                abstractC10038pM48375i.m48663a(2);
                abstractC10038pM48375i.m48690vf(obj);
                ((C10028fo) viewM48795dt.getLayoutParams()).f45235t = true;
            }
        }
        this.f45157i.m48716t(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m48413a(AbstractC10038p abstractC10038p) {
        AbstractC10043w abstractC10043w = this.f45178pw;
        return abstractC10043w == null || abstractC10043w.mo48782vf(abstractC10038p, abstractC10038p.m48679ot());
    }

    /* JADX INFO: renamed from: t */
    public void m48447t(boolean z) {
        this.f45145e = z | this.f45145e;
        this.f45177p = true;
        m48414c();
    }

    /* JADX INFO: renamed from: c */
    public void m48414c() {
        int iM48799t = this.f45168mj.m48799t();
        for (int i = 0; i < iM48799t; i++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48661R_()) {
                abstractC10038pM48375i.m48663a(6);
            }
        }
        m48416cz();
        this.f45157i.m48733y();
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f45176ox;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f45176ox = z;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC10038p m48406a(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return m48375i(view);
    }

    /* JADX INFO: renamed from: t */
    public View m48443t(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public AbstractC10038p m48419dt(View view) {
        View viewM48443t = m48443t(view);
        if (viewM48443t == null) {
            return null;
        }
        return m48406a(viewM48443t);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC10038p m48375i(View view) {
        if (view == null) {
            return null;
        }
        return ((C10028fo) view.getLayoutParams()).f45236vf;
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    public int m48473w(View view) {
        return m48436mj(view);
    }

    /* JADX INFO: renamed from: mj */
    public int m48436mj(View view) {
        AbstractC10038p abstractC10038pM48375i = m48375i(view);
        if (abstractC10038pM48375i != null) {
            return abstractC10038pM48375i.m48673i();
        }
        return -1;
    }

    /* JADX INFO: renamed from: y */
    public int m48477y(View view) {
        AbstractC10038p abstractC10038pM48375i = m48375i(view);
        if (abstractC10038pM48375i != null) {
            return abstractC10038pM48375i.m48668dt();
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public AbstractC10038p m48444t(int i) {
        return m48450vf(i, false);
    }

    /* JADX INFO: renamed from: dt */
    public AbstractC10038p m48418dt(int i) {
        AbstractC10038p abstractC10038p = null;
        if (this.f45177p) {
            return null;
        }
        int iM48799t = this.f45168mj.m48799t();
        for (int i2 = 0; i2 < iM48799t; i2++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i2));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48667cz() && m48417dt(abstractC10038pM48375i) == i) {
                if (!this.f45168mj.m48801t(abstractC10038pM48375i.f45280vf)) {
                    return abstractC10038pM48375i;
                }
                abstractC10038p = abstractC10038pM48375i;
            }
        }
        return abstractC10038p;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC10038p m48450vf(int i, boolean z) {
        int iM48799t = this.f45168mj.m48799t();
        AbstractC10038p abstractC10038p = null;
        for (int i2 = 0; i2 < iM48799t; i2++) {
            AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i2));
            if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48667cz()) {
                if (z) {
                    if (abstractC10038pM48375i.f45278t != i) {
                        continue;
                    } else {
                        if (!this.f45168mj.m48801t(abstractC10038pM48375i.f45280vf)) {
                            return abstractC10038pM48375i;
                        }
                        abstractC10038p = abstractC10038pM48375i;
                    }
                } else if (abstractC10038pM48375i.m48668dt() != i) {
                    continue;
                }
            }
        }
        return abstractC10038p;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC10038p m48451vf(long j) {
        AbstractC10042vf abstractC10042vf = this.f45161ju;
        AbstractC10038p abstractC10038p = null;
        if (abstractC10042vf != null && abstractC10042vf.m48759a()) {
            int iM48799t = this.f45168mj.m48799t();
            for (int i = 0; i < iM48799t; i++) {
                AbstractC10038p abstractC10038pM48375i = m48375i(this.f45168mj.m48795dt(i));
                if (abstractC10038pM48375i != null && !abstractC10038pM48375i.m48667cz() && abstractC10038pM48375i.m48678mj() == j) {
                    if (!this.f45168mj.m48801t(abstractC10038pM48375i.f45280vf)) {
                        return abstractC10038pM48375i;
                    }
                    abstractC10038p = abstractC10038pM48375i;
                }
            }
        }
        return abstractC10038p;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* JADX INFO: renamed from: i */
    public void m48429i(int i) {
        int iM48792a = this.f45168mj.m48792a();
        for (int i2 = 0; i2 < iM48792a; i2++) {
            this.f45168mj.m48794a(i2).offsetTopAndBottom(i);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m48475w(int i) {
        int iM48792a = this.f45168mj.m48792a();
        for (int i2 = 0; i2 < iM48792a; i2++) {
            this.f45168mj.m48794a(i2).offsetLeftAndRight(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m48392vf(View view, Rect rect) {
        C10028fo c10028fo = (C10028fo) view.getLayoutParams();
        Rect rect2 = c10028fo.f45233a;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c10028fo).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin);
    }

    /* JADX INFO: renamed from: g */
    public Rect m48423g(View view) {
        C10028fo c10028fo = (C10028fo) view.getLayoutParams();
        if (!c10028fo.f45235t) {
            return c10028fo.f45233a;
        }
        if (this.f45167mg.m48512vf() && (c10028fo.m48528t() || c10028fo.m48529vf())) {
            return c10028fo.f45233a;
        }
        Rect rect = c10028fo.f45233a;
        rect.set(0, 0, 0, 0);
        int size = this.f45179qa.size();
        for (int i = 0; i < size; i++) {
            this.f45203z.set(0, 0, 0, 0);
            this.f45179qa.get(i).mo47229vf(this.f45203z, view, this, this.f45167mg);
            int i2 = rect.left;
            Rect rect2 = this.f45203z;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c10028fo.f45235t = false;
        return rect;
    }

    /* JADX INFO: renamed from: y */
    public void m48480y(int i, int i2) {
        this.f45133au++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        AbstractC10030h abstractC10030h = this.f45192wh;
        if (abstractC10030h != null) {
            abstractC10030h.mo47184vf(this, i, i2);
        }
        List<AbstractC10030h> list = this.f45147fc;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f45147fc.get(size).mo47184vf(this, i, i2);
            }
        }
        this.f45133au--;
    }

    /* JADX INFO: renamed from: mj */
    public void m48438mj(int i) {
        AbstractC10029g abstractC10029g = this.f45155h;
        if (abstractC10029g != null) {
            abstractC10029g.mo43759z(i);
        }
        AbstractC10030h abstractC10030h = this.f45192wh;
        if (abstractC10030h != null) {
            abstractC10030h.mo47183vf(this, i);
        }
        List<AbstractC10030h> list = this.f45147fc;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f45147fc.get(size).mo47183vf(this, i);
            }
        }
    }

    /* JADX INFO: renamed from: ot */
    public boolean m48440ot() {
        return !this.f45187tn || this.f45177p || this.f45191w.m48974dt();
    }

    /* JADX INFO: renamed from: cp */
    public void m48415cp() {
        AbstractC10038p abstractC10038p;
        int iM48792a = this.f45168mj.m48792a();
        for (int i = 0; i < iM48792a; i++) {
            View viewM48794a = this.f45168mj.m48794a(i);
            AbstractC10038p abstractC10038pM48406a = m48406a(viewM48794a);
            if (abstractC10038pM48406a != null && (abstractC10038p = abstractC10038pM48406a.f45269g) != null) {
                View view = abstractC10038p.f45280vf;
                int left = viewM48794a.getLeft();
                int top2 = viewM48794a.getTop();
                if (left != view.getLeft() || top2 != view.getTop()) {
                    view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: fo */
    public static RecyclerView m48372fo(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewM48372fo = m48372fo(viewGroup.getChildAt(i));
            if (recyclerViewM48372fo != null) {
                return recyclerViewM48372fo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static void m48387t(AbstractC10038p abstractC10038p) {
        WeakReference<RecyclerView> weakReference = abstractC10038p.f45266a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC10038p.f45280vf) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC10038p.f45266a = null;
        }
    }

    public long getNanoTime() {
        if (f45125dt) {
            return System.nanoTime();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: z */
    public void m48482z(View view) {
        m48375i(view);
        List<InterfaceC10045z> list = this.f45172o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f45172o.get(size).mo43760a(view);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m48434l(View view) {
        m48375i(view);
        List<InterfaceC10045z> list = this.f45172o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f45172o.get(size).mo43761vf(view);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48472vf(AbstractC10038p abstractC10038p, int i) {
        if (m48427h()) {
            abstractC10038p.f45275lg = i;
            this.f45148fj.add(abstractC10038p);
            return false;
        }
        C9302mj.m43962vf(abstractC10038p.f45280vf, i);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m48441p() {
        int i;
        for (int size = this.f45148fj.size() - 1; size >= 0; size--) {
            AbstractC10038p abstractC10038p = this.f45148fj.get(size);
            if (abstractC10038p.f45280vf.getParent() == this && !abstractC10038p.m48661R_() && (i = abstractC10038p.f45275lg) != -1) {
                C9302mj.m43962vf(abstractC10038p.f45280vf, i);
                abstractC10038p.f45275lg = -1;
            }
        }
        this.f45148fj.clear();
    }

    /* JADX INFO: renamed from: dt */
    public int m48417dt(AbstractC10038p abstractC10038p) {
        if (abstractC10038p.m48692vf(524) || !abstractC10038p.m48682qa()) {
            return -1;
        }
        return this.f45191w.m48976t(abstractC10038p.f45278t);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m43940vf(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m43941vf();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m43937a(i);
    }

    /* JADX INFO: renamed from: g */
    public boolean m48426g(int i, int i2) {
        return getScrollingChildHelper().m43945vf(i, i2);
    }

    @Override // android.view.View, com.byazt.p563oi.InterfaceC9299a
    public void stopNestedScroll() {
        getScrollingChildHelper().m43938t();
    }

    /* JADX INFO: renamed from: y */
    public void m48479y(int i) {
        getScrollingChildHelper().m43939t(i);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m43936a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m48425g(int i) {
        return getScrollingChildHelper().m43944vf(i);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m43946vf(i, i2, i3, i4, iArr);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48468vf(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m43947vf(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m43948vf(i, i2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48470vf(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m43949vf(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m43943vf(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m43942vf(f, f2);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        InterfaceC10027dt interfaceC10027dt = this.f45137ce;
        return interfaceC10027dt == null ? super.getChildDrawingOrder(i, i2) : interfaceC10027dt.m48525vf(i, i2);
    }

    private C9300dt getScrollingChildHelper() {
        if (this.f45189uh == null) {
            this.f45189uh = new C9300dt(this);
        }
        return this.f45189uh;
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$w */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1061})
    public static abstract class AbstractC10043w {

        /* JADX INFO: renamed from: vf */
        public vf f45314vf = null;

        /* JADX INFO: renamed from: a */
        public ArrayList<Object> f45310a = new ArrayList<>();

        /* JADX INFO: renamed from: t */
        public long f45313t = 120;

        /* JADX INFO: renamed from: dt */
        public long f45311dt = 120;

        /* JADX INFO: renamed from: i */
        public long f45312i = 250;

        /* JADX INFO: renamed from: w */
        public long f45315w = 250;

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$w$vf */
        public interface vf {
            /* JADX INFO: renamed from: vf */
            void mo48658vf(AbstractC10038p abstractC10038p);
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo48766a();

        /* JADX INFO: renamed from: a */
        public abstract boolean mo48767a(AbstractC10038p abstractC10038p, a aVar, a aVar2);

        /* JADX INFO: renamed from: dt */
        public abstract void mo48768dt();

        /* JADX INFO: renamed from: dt */
        public abstract void mo48769dt(AbstractC10038p abstractC10038p);

        /* JADX INFO: renamed from: mj */
        public boolean mo48774mj(AbstractC10038p abstractC10038p) {
            return true;
        }

        /* JADX INFO: renamed from: t */
        public abstract boolean mo48775t(AbstractC10038p abstractC10038p, a aVar, a aVar2);

        /* JADX INFO: renamed from: vf */
        public abstract void mo48778vf();

        /* JADX INFO: renamed from: vf */
        public abstract boolean mo48780vf(AbstractC10038p abstractC10038p, AbstractC10038p abstractC10038p2, a aVar, a aVar2);

        /* JADX INFO: renamed from: vf */
        public abstract boolean mo48781vf(AbstractC10038p abstractC10038p, a aVar, a aVar2);

        /* JADX INFO: renamed from: i */
        public long m48772i() {
            return this.f45312i;
        }

        /* JADX INFO: renamed from: w */
        public long m48783w() {
            return this.f45313t;
        }

        /* JADX INFO: renamed from: mj */
        public long m48773mj() {
            return this.f45311dt;
        }

        /* JADX INFO: renamed from: y */
        public long m48785y() {
            return this.f45315w;
        }

        /* JADX INFO: renamed from: vf */
        public void m48779vf(vf vfVar) {
            this.f45314vf = vfVar;
        }

        /* JADX INFO: renamed from: vf */
        public a m48777vf(C10024c c10024c, AbstractC10038p abstractC10038p, int i, List<Object> list) {
            return m48770fo().m48786vf(abstractC10038p);
        }

        /* JADX INFO: renamed from: vf */
        public a m48776vf(C10024c c10024c, AbstractC10038p abstractC10038p) {
            return m48770fo().m48786vf(abstractC10038p);
        }

        /* JADX INFO: renamed from: i */
        public static int m48765i(AbstractC10038p abstractC10038p) {
            int i = abstractC10038p.f45268fo;
            int i2 = i & 14;
            if (abstractC10038p.m48672h()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i2;
            }
            int iM48693w = abstractC10038p.m48693w();
            int iM48673i = abstractC10038p.m48673i();
            return (iM48693w == -1 || iM48673i == -1 || iM48693w == iM48673i) ? i2 : i2 | 2048;
        }

        /* JADX INFO: renamed from: w */
        public final void m48784w(AbstractC10038p abstractC10038p) {
            vf vfVar = this.f45314vf;
            if (vfVar != null) {
                vfVar.mo48658vf(abstractC10038p);
            }
        }

        /* JADX INFO: renamed from: vf */
        public boolean mo48782vf(AbstractC10038p abstractC10038p, List<Object> list) {
            return mo48774mj(abstractC10038p);
        }

        /* JADX INFO: renamed from: g */
        public final void m48771g() {
            int size = this.f45310a.size();
            for (int i = 0; i < size; i++) {
                this.f45310a.get(i);
            }
            this.f45310a.clear();
        }

        /* JADX INFO: renamed from: fo */
        public a m48770fo() {
            return new a();
        }

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$w$a */
        @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1290})
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f45316a;

            /* JADX INFO: renamed from: dt */
            public int f45317dt;

            /* JADX INFO: renamed from: t */
            public int f45318t;

            /* JADX INFO: renamed from: vf */
            public int f45319vf;

            /* JADX INFO: renamed from: vf */
            public a m48786vf(AbstractC10038p abstractC10038p) {
                return m48787vf(abstractC10038p, 0);
            }

            /* JADX INFO: renamed from: vf */
            public a m48787vf(AbstractC10038p abstractC10038p, int i) {
                View view = abstractC10038p.f45280vf;
                this.f45319vf = view.getLeft();
                this.f45316a = view.getTop();
                this.f45318t = view.getRight();
                this.f45317dt = view.getBottom();
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$mj */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2410})
    public class C10036mj implements AbstractC10043w.vf {
        public C10036mj() {
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w.vf
        /* JADX INFO: renamed from: vf */
        public void mo48658vf(AbstractC10038p abstractC10038p) {
            abstractC10038p.m48691vf(true);
            if (abstractC10038p.f45282y != null && abstractC10038p.f45269g == null) {
                abstractC10038p.f45282y = null;
            }
            abstractC10038p.f45269g = null;
            if (abstractC10038p.m48669e() || RecyclerView.this.m48471vf(abstractC10038p.f45280vf) || !abstractC10038p.m48674jq()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC10038p.f45280vf, false);
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$c */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1054})
    public static class C10024c {

        /* JADX INFO: renamed from: cz */
        public SparseArray<Object> f45210cz;

        /* JADX INFO: renamed from: h */
        public int f45214h;

        /* JADX INFO: renamed from: ju */
        public long f45216ju;

        /* JADX INFO: renamed from: l */
        public int f45217l;

        /* JADX INFO: renamed from: lg */
        public int f45218lg;

        /* JADX INFO: renamed from: qa */
        public int f45220qa;

        /* JADX INFO: renamed from: vf */
        public int f45222vf = -1;

        /* JADX INFO: renamed from: a */
        public int f45209a = 0;

        /* JADX INFO: renamed from: t */
        public int f45221t = 0;

        /* JADX INFO: renamed from: dt */
        public int f45211dt = 1;

        /* JADX INFO: renamed from: i */
        public int f45215i = 0;

        /* JADX INFO: renamed from: w */
        public boolean f45223w = false;

        /* JADX INFO: renamed from: mj */
        public boolean f45219mj = false;

        /* JADX INFO: renamed from: y */
        public boolean f45224y = false;

        /* JADX INFO: renamed from: g */
        public boolean f45213g = false;

        /* JADX INFO: renamed from: fo */
        public boolean f45212fo = false;

        /* JADX INFO: renamed from: z */
        public boolean f45225z = false;

        /* JADX INFO: renamed from: vf */
        public void m48510vf(int i) {
            if ((this.f45211dt & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f45211dt));
        }

        /* JADX INFO: renamed from: vf */
        public void m48511vf(AbstractC10042vf abstractC10042vf) {
            this.f45211dt = 1;
            this.f45215i = abstractC10042vf.mo43765vf();
            this.f45219mj = false;
            this.f45224y = false;
            this.f45213g = false;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48512vf() {
            return this.f45219mj;
        }

        /* JADX INFO: renamed from: a */
        public boolean m48507a() {
            return this.f45225z;
        }

        /* JADX INFO: renamed from: t */
        public boolean m48509t() {
            return this.f45222vf != -1;
        }

        /* JADX INFO: renamed from: dt */
        public int m48508dt() {
            return this.f45219mj ? this.f45209a - this.f45221t : this.f45215i;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f45222vf + ", mData=" + this.f45210cz + ", mItemCount=" + this.f45215i + ", mIsMeasuring=" + this.f45213g + ", mPreviousLayoutItemCount=" + this.f45209a + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f45221t + ", mStructureChanged=" + this.f45223w + ", mInPreLayout=" + this.f45219mj + ", mRunSimpleAnimations=" + this.f45212fo + ", mRunPredictiveAnimations=" + this.f45225z + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1067})
    public static class C10023a extends Observable<AbstractC10040t> {
        /* JADX INFO: renamed from: vf */
        public void m48504vf() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC10040t) ((Observable) this).mObservers.get(size)).mo48642vf();
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48505vf(int i, int i2) {
            m48506vf(i, i2, null);
        }

        /* JADX INFO: renamed from: vf */
        public void m48506vf(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC10040t) ((Observable) this).mObservers.get(size)).mo48643vf(i, i2, obj);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$tn */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2489})
    public static abstract class AbstractC10041tn {

        /* JADX INFO: renamed from: a */
        public RecyclerView f45293a;

        /* JADX INFO: renamed from: dt */
        public boolean f45294dt;

        /* JADX INFO: renamed from: i */
        public boolean f45295i;

        /* JADX INFO: renamed from: t */
        public AbstractC10029g f45297t;

        /* JADX INFO: renamed from: w */
        public View f45299w;

        /* JADX INFO: renamed from: y */
        public boolean f45300y;

        /* JADX INFO: renamed from: vf */
        public int f45298vf = -1;

        /* JADX INFO: renamed from: mj */
        public final vf f45296mj = new vf(0, 0);

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$tn$a */
        public interface a {
            /* JADX INFO: renamed from: t */
            PointF mo48751t(int i);
        }

        /* JADX INFO: renamed from: vf */
        public abstract void mo48743vf();

        /* JADX INFO: renamed from: vf */
        public abstract void mo48745vf(int i, int i2, C10024c c10024c, vf vfVar);

        /* JADX INFO: renamed from: vf */
        public abstract void mo48747vf(View view, C10024c c10024c, vf vfVar);

        /* JADX INFO: renamed from: vf */
        public void m48748vf(RecyclerView recyclerView, AbstractC10029g abstractC10029g) {
            if (this.f45300y) {
                C8826qa.m41121a("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f45293a = recyclerView;
            this.f45297t = abstractC10029g;
            int i = this.f45298vf;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f45167mg.f45222vf = i;
            this.f45295i = true;
            this.f45294dt = true;
            this.f45299w = m48738i(m48750y());
            this.f45293a.f45193ww.m48519vf();
            this.f45300y = true;
        }

        /* JADX INFO: renamed from: t */
        public void m48741t(int i) {
            this.f45298vf = i;
        }

        /* JADX INFO: renamed from: dt */
        public PointF m48735dt(int i) {
            Object objM48736dt = m48736dt();
            if (objM48736dt instanceof a) {
                return ((a) objM48736dt).mo48751t(i);
            }
            C8826qa.m41121a("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + a.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: dt */
        public AbstractC10029g m48736dt() {
            return this.f45297t;
        }

        /* JADX INFO: renamed from: i */
        public final void m48739i() {
            if (this.f45295i) {
                this.f45295i = false;
                mo48743vf();
                this.f45293a.f45167mg.f45222vf = -1;
                this.f45299w = null;
                this.f45298vf = -1;
                this.f45294dt = false;
                this.f45297t.m48545a(this);
                this.f45297t = null;
                this.f45293a = null;
            }
        }

        /* JADX INFO: renamed from: w */
        public boolean m48749w() {
            return this.f45294dt;
        }

        /* JADX INFO: renamed from: mj */
        public boolean m48740mj() {
            return this.f45295i;
        }

        /* JADX INFO: renamed from: y */
        public int m48750y() {
            return this.f45298vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m48744vf(int i, int i2) {
            PointF pointFM48735dt;
            RecyclerView recyclerView = this.f45293a;
            if (!this.f45295i || this.f45298vf == -1 || recyclerView == null) {
                m48739i();
            }
            if (this.f45294dt && this.f45299w == null && this.f45297t != null && (pointFM48735dt = m48735dt(this.f45298vf)) != null) {
                float f = pointFM48735dt.x;
                if (f != 0.0f || pointFM48735dt.y != 0.0f) {
                    recyclerView.m48458vf((int) Math.signum(f), (int) Math.signum(pointFM48735dt.y), (int[]) null);
                }
            }
            this.f45294dt = false;
            View view = this.f45299w;
            if (view != null) {
                if (m48742vf(view) == this.f45298vf) {
                    mo48747vf(this.f45299w, recyclerView.f45167mg, this.f45296mj);
                    this.f45296mj.m48754vf(recyclerView);
                    m48739i();
                } else {
                    C8826qa.m41125dt("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f45299w = null;
                }
            }
            if (this.f45295i) {
                mo48745vf(i, i2, recyclerView.f45167mg, this.f45296mj);
                boolean zM48755vf = this.f45296mj.m48755vf();
                this.f45296mj.m48754vf(recyclerView);
                if (zM48755vf) {
                    if (this.f45295i) {
                        this.f45294dt = true;
                        recyclerView.f45193ww.m48519vf();
                    } else {
                        m48739i();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public int m48742vf(View view) {
            return this.f45293a.m48477y(view);
        }

        /* JADX INFO: renamed from: g */
        public int m48737g() {
            return this.f45293a.f45155h.m48594tn();
        }

        /* JADX INFO: renamed from: i */
        public View m48738i(int i) {
            return this.f45293a.f45155h.mo48538a(i);
        }

        /* JADX INFO: renamed from: a */
        public void m48734a(View view) {
            if (m48742vf(view) == m48750y()) {
                this.f45299w = view;
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48746vf(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$tn$vf */
        @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1188})
        public static class vf {

            /* JADX INFO: renamed from: a */
            public int f45301a;

            /* JADX INFO: renamed from: dt */
            public int f45302dt;

            /* JADX INFO: renamed from: i */
            public Interpolator f45303i;

            /* JADX INFO: renamed from: mj */
            public int f45304mj;

            /* JADX INFO: renamed from: t */
            public int f45305t;

            /* JADX INFO: renamed from: vf */
            public int f45306vf;

            /* JADX INFO: renamed from: w */
            public boolean f45307w;

            public vf(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public vf(int i, int i2, int i3, Interpolator interpolator) {
                this.f45302dt = -1;
                this.f45307w = false;
                this.f45304mj = 0;
                this.f45306vf = i;
                this.f45301a = i2;
                this.f45305t = i3;
                this.f45303i = interpolator;
            }

            /* JADX INFO: renamed from: vf */
            public void m48753vf(int i) {
                this.f45302dt = i;
            }

            /* JADX INFO: renamed from: vf */
            public boolean m48755vf() {
                return this.f45302dt >= 0;
            }

            /* JADX INFO: renamed from: vf */
            public void m48754vf(RecyclerView recyclerView) {
                int i = this.f45302dt;
                if (i >= 0) {
                    this.f45302dt = -1;
                    recyclerView.m48453vf(i);
                    this.f45307w = false;
                    return;
                }
                if (this.f45307w) {
                    m48752a();
                    Interpolator interpolator = this.f45303i;
                    if (interpolator == null) {
                        int i2 = this.f45305t;
                        if (i2 == Integer.MIN_VALUE) {
                            recyclerView.f45193ww.m48518a(this.f45306vf, this.f45301a);
                        } else {
                            recyclerView.f45193ww.m48521vf(this.f45306vf, this.f45301a, i2);
                        }
                    } else {
                        recyclerView.f45193ww.m48523vf(this.f45306vf, this.f45301a, this.f45305t, interpolator);
                    }
                    int i3 = this.f45304mj + 1;
                    this.f45304mj = i3;
                    if (i3 > 10) {
                        C8826qa.m41125dt("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f45307w = false;
                    return;
                }
                this.f45304mj = 0;
            }

            /* JADX INFO: renamed from: a */
            private void m48752a() {
                if (this.f45303i != null && this.f45305t <= 0) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f45305t <= 0) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void update(int i, int i2, int i3, Interpolator interpolator) {
                this.f45306vf = i;
                this.f45301a = i2;
                this.f45305t = i3;
                this.f45303i = interpolator;
                this.f45307w = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$fo */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2377})
    public static class C10028fo extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public final Rect f45233a;

        /* JADX INFO: renamed from: dt */
        public boolean f45234dt;

        /* JADX INFO: renamed from: t */
        public boolean f45235t;

        /* JADX INFO: renamed from: vf */
        public AbstractC10038p f45236vf;

        public C10028fo(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f45233a = new Rect();
            this.f45235t = true;
            this.f45234dt = false;
        }

        public C10028fo(int i, int i2) {
            super(i, i2);
            this.f45233a = new Rect();
            this.f45235t = true;
            this.f45234dt = false;
        }

        public C10028fo(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f45233a = new Rect();
            this.f45235t = true;
            this.f45234dt = false;
        }

        public C10028fo(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f45233a = new Rect();
            this.f45235t = true;
            this.f45234dt = false;
        }

        public C10028fo(C10028fo c10028fo) {
            super((ViewGroup.MarginLayoutParams) c10028fo);
            this.f45233a = new Rect();
            this.f45235t = true;
            this.f45234dt = false;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48529vf() {
            return this.f45236vf.m48672h();
        }

        /* JADX INFO: renamed from: a */
        public boolean m48526a() {
            return this.f45236vf.m48667cz();
        }

        /* JADX INFO: renamed from: t */
        public boolean m48528t() {
            return this.f45236vf.m48694ww();
        }

        /* JADX INFO: renamed from: dt */
        public int m48527dt() {
            return this.f45236vf.m48668dt();
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$p */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1053})
    public static abstract class AbstractC10038p {

        /* JADX INFO: renamed from: cz */
        public static final List<Object> f45265cz = Collections.emptyList();

        /* JADX INFO: renamed from: a */
        public WeakReference<RecyclerView> f45266a;

        /* JADX INFO: renamed from: fo */
        public int f45268fo;

        /* JADX INFO: renamed from: qa */
        public RecyclerView f45277qa;

        /* JADX INFO: renamed from: vf */
        public final View f45280vf;

        /* JADX INFO: renamed from: t */
        public int f45278t = -1;

        /* JADX INFO: renamed from: dt */
        public int f45267dt = -1;

        /* JADX INFO: renamed from: i */
        public long f45271i = -1;

        /* JADX INFO: renamed from: w */
        public int f45281w = -1;

        /* JADX INFO: renamed from: mj */
        public int f45276mj = -1;

        /* JADX INFO: renamed from: y */
        public AbstractC10038p f45282y = null;

        /* JADX INFO: renamed from: g */
        public AbstractC10038p f45269g = null;

        /* JADX INFO: renamed from: z */
        public List<Object> f45283z = null;

        /* JADX INFO: renamed from: l */
        public List<Object> f45274l = null;

        /* JADX INFO: renamed from: jq */
        public int f45272jq = 0;

        /* JADX INFO: renamed from: ju */
        public C10039qa f45273ju = null;

        /* JADX INFO: renamed from: h */
        public boolean f45270h = false;

        /* JADX INFO: renamed from: tn */
        public int f45279tn = 0;

        /* JADX INFO: renamed from: lg */
        public int f45275lg = -1;

        public AbstractC10038p(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f45280vf = view;
        }

        /* JADX INFO: renamed from: vf */
        public void m48686vf(int i, int i2, boolean z) {
            m48663a(8);
            m48687vf(i2, z);
            this.f45278t = i;
        }

        /* JADX INFO: renamed from: vf */
        public void m48687vf(int i, boolean z) {
            if (this.f45267dt == -1) {
                this.f45267dt = this.f45278t;
            }
            if (this.f45276mj == -1) {
                this.f45276mj = this.f45278t;
            }
            if (z) {
                this.f45276mj += i;
            }
            this.f45278t += i;
            if (this.f45280vf.getLayoutParams() != null) {
                ((C10028fo) this.f45280vf.getLayoutParams()).f45235t = true;
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48684vf() {
            this.f45267dt = -1;
            this.f45276mj = -1;
        }

        /* JADX INFO: renamed from: a */
        public void m48662a() {
            if (this.f45267dt == -1) {
                this.f45267dt = this.f45278t;
            }
        }

        /* JADX INFO: renamed from: R_ */
        public boolean m48661R_() {
            return (this.f45268fo & 128) != 0;
        }

        /* JADX INFO: renamed from: dt */
        public final int m48668dt() {
            int i = this.f45276mj;
            return i == -1 ? this.f45278t : i;
        }

        /* JADX INFO: renamed from: i */
        public final int m48673i() {
            RecyclerView recyclerView = this.f45277qa;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m48417dt(this);
        }

        /* JADX INFO: renamed from: w */
        public final int m48693w() {
            return this.f45267dt;
        }

        /* JADX INFO: renamed from: mj */
        public final long m48678mj() {
            return this.f45271i;
        }

        /* JADX INFO: renamed from: y */
        public final int m48695y() {
            return this.f45281w;
        }

        /* JADX INFO: renamed from: g */
        public boolean m48671g() {
            return this.f45273ju != null;
        }

        /* JADX INFO: renamed from: fo */
        public void m48670fo() {
            this.f45273ju.m48718t(this);
        }

        /* JADX INFO: renamed from: z */
        public boolean m48696z() {
            return (this.f45268fo & 32) != 0;
        }

        /* JADX INFO: renamed from: l */
        public void m48676l() {
            this.f45268fo &= -33;
        }

        /* JADX INFO: renamed from: ju */
        public void m48675ju() {
            this.f45268fo &= -257;
        }

        /* JADX INFO: renamed from: vf */
        public void m48688vf(C10039qa c10039qa, boolean z) {
            this.f45273ju = c10039qa;
            this.f45270h = z;
        }

        /* JADX INFO: renamed from: h */
        public boolean m48672h() {
            return (this.f45268fo & 4) != 0;
        }

        /* JADX INFO: renamed from: lg */
        public boolean m48677lg() {
            return (this.f45268fo & 2) != 0;
        }

        /* JADX INFO: renamed from: qa */
        public boolean m48682qa() {
            return (this.f45268fo & 1) != 0;
        }

        /* JADX INFO: renamed from: cz */
        public boolean m48667cz() {
            return (this.f45268fo & 8) != 0;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48692vf(int i) {
            return (i & this.f45268fo) != 0;
        }

        /* JADX INFO: renamed from: jq */
        public boolean m48674jq() {
            return (this.f45268fo & 256) != 0;
        }

        /* JADX INFO: renamed from: tn */
        public boolean m48683tn() {
            return (this.f45268fo & 512) != 0 || m48672h();
        }

        /* JADX INFO: renamed from: vf */
        public void m48685vf(int i, int i2) {
            this.f45268fo = (i & i2) | (this.f45268fo & (~i2));
        }

        /* JADX INFO: renamed from: a */
        public void m48663a(int i) {
            this.f45268fo = i | this.f45268fo;
        }

        /* JADX INFO: renamed from: vf */
        public void m48690vf(Object obj) {
            if (obj == null) {
                m48663a(1024);
            } else if ((1024 & this.f45268fo) == 0) {
                m48660td();
                this.f45283z.add(obj);
            }
        }

        /* JADX INFO: renamed from: td */
        private void m48660td() {
            if (this.f45283z == null) {
                ArrayList arrayList = new ArrayList();
                this.f45283z = arrayList;
                this.f45274l = Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m48665c() {
            List<Object> list = this.f45283z;
            if (list != null) {
                list.clear();
            }
            this.f45268fo &= -1025;
        }

        /* JADX INFO: renamed from: ot */
        public List<Object> m48679ot() {
            if ((this.f45268fo & 1024) == 0) {
                List<Object> list = this.f45283z;
                return (list == null || list.size() == 0) ? f45265cz : this.f45274l;
            }
            return f45265cz;
        }

        /* JADX INFO: renamed from: cp */
        public void m48666cp() {
            this.f45268fo = 0;
            this.f45278t = -1;
            this.f45267dt = -1;
            this.f45271i = -1L;
            this.f45276mj = -1;
            this.f45272jq = 0;
            this.f45282y = null;
            this.f45269g = null;
            m48665c();
            this.f45279tn = 0;
            this.f45275lg = -1;
            RecyclerView.m48387t(this);
        }

        /* JADX INFO: renamed from: vf */
        public void m48689vf(RecyclerView recyclerView) {
            int i = this.f45275lg;
            if (i != -1) {
                this.f45279tn = i;
            } else {
                this.f45279tn = C9302mj.m43951a(this.f45280vf);
            }
            recyclerView.m48472vf(this, 4);
        }

        /* JADX INFO: renamed from: a */
        public void m48664a(RecyclerView recyclerView) {
            recyclerView.m48472vf(this, this.f45279tn);
            this.f45279tn = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.f45278t + " id=" + this.f45271i + ", oldPos=" + this.f45267dt + ", pLpos:" + this.f45276mj);
            if (m48671g()) {
                sb.append(" scrap ");
                sb.append(this.f45270h ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m48672h()) {
                sb.append(" invalid");
            }
            if (!m48682qa()) {
                sb.append(" unbound");
            }
            if (m48677lg()) {
                sb.append(" update");
            }
            if (m48667cz()) {
                sb.append(" removed");
            }
            if (m48661R_()) {
                sb.append(" ignored");
            }
            if (m48674jq()) {
                sb.append(" tmpDetached");
            }
            if (!m48680p()) {
                sb.append(" not recyclable(" + this.f45272jq + ")");
            }
            if (m48683tn()) {
                sb.append(" undefined adapter position");
            }
            if (this.f45280vf.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append(C3781i.f5608d);
            return sb.toString();
        }

        /* JADX INFO: renamed from: vf */
        public final void m48691vf(boolean z) {
            int i = this.f45272jq;
            int i2 = z ? i - 1 : i + 1;
            this.f45272jq = i2;
            if (i2 < 0) {
                this.f45272jq = 0;
                C8826qa.m41125dt("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.f45268fo |= 16;
            } else if (z && i2 == 0) {
                this.f45268fo &= -17;
            }
        }

        /* JADX INFO: renamed from: p */
        public final boolean m48680p() {
            return (this.f45268fo & 16) == 0 && !C9302mj.m43966w(this.f45280vf);
        }

        /* JADX INFO: renamed from: e */
        public boolean m48669e() {
            return (this.f45268fo & 16) != 0;
        }

        /* JADX INFO: renamed from: pw */
        public boolean m48681pw() {
            return (this.f45268fo & 16) == 0 && C9302mj.m43966w(this.f45280vf);
        }

        /* JADX INFO: renamed from: ww */
        public boolean m48694ww() {
            return (this.f45268fo & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$y */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1062})
    public static abstract class AbstractC10044y {
        @Deprecated
        /* JADX INFO: renamed from: vf */
        public void m48788vf(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: vf */
        public void mo47229vf(Rect rect, View view, RecyclerView recyclerView, C10024c c10024c) {
            m48788vf(rect, ((C10028fo) view.getLayoutParams()).m48527dt(), recyclerView);
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$g */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1055})
    public static abstract class AbstractC10029g {

        /* JADX INFO: renamed from: a */
        public final C10052ju.a f45237a;

        /* JADX INFO: renamed from: cz */
        public boolean f45238cz;

        /* JADX INFO: renamed from: dt */
        public boolean f45239dt;

        /* JADX INFO: renamed from: fo */
        public C10052ju f45240fo;

        /* JADX INFO: renamed from: g */
        public RecyclerView f45241g;

        /* JADX INFO: renamed from: h */
        public boolean f45242h;

        /* JADX INFO: renamed from: i */
        public int f45243i;

        /* JADX INFO: renamed from: jq */
        public int f45244jq;

        /* JADX INFO: renamed from: ju */
        public boolean f45245ju;

        /* JADX INFO: renamed from: l */
        public AbstractC10041tn f45246l;

        /* JADX INFO: renamed from: lg */
        public boolean f45247lg;

        /* JADX INFO: renamed from: mj */
        public int f45248mj;

        /* JADX INFO: renamed from: qa */
        public int f45249qa;

        /* JADX INFO: renamed from: t */
        public boolean f45250t;

        /* JADX INFO: renamed from: vf */
        public final C10052ju.a f45251vf;

        /* JADX INFO: renamed from: w */
        public int f45252w;

        /* JADX INFO: renamed from: y */
        public C10046a f45253y;

        /* JADX INFO: renamed from: z */
        public C10052ju f45254z;

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$g$vf */
        public interface vf {
            /* JADX INFO: renamed from: a */
            void mo48639a(int i, int i2);
        }

        /* JADX INFO: renamed from: a */
        public int mo43753a(int i, C10039qa c10039qa, C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public abstract C10028fo mo48539a();

        /* JADX INFO: renamed from: a */
        public void mo48543a(C10024c c10024c) {
        }

        /* JADX INFO: renamed from: dt */
        public int mo48552dt(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: dt */
        public View m48553dt(View view, int i) {
            return null;
        }

        /* JADX INFO: renamed from: dt */
        public void mo48554dt(int i) {
        }

        /* JADX INFO: renamed from: dt */
        public boolean mo48557dt() {
            return false;
        }

        /* JADX INFO: renamed from: g */
        public boolean mo48563g() {
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int mo48568i(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: jq */
        public int m48570jq() {
            return -1;
        }

        /* JADX INFO: renamed from: l */
        public boolean mo48574l() {
            return false;
        }

        /* JADX INFO: renamed from: mj */
        public int mo48578mj(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: t */
        public int mo48587t(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: t */
        public void mo43755t(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: t */
        public boolean mo48592t() {
            return false;
        }

        /* JADX INFO: renamed from: vf */
        public int mo43756vf(int i, C10039qa c10039qa, C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: vf */
        public View mo48595vf(View view, int i, C10039qa c10039qa, C10024c c10024c) {
            return null;
        }

        /* JADX INFO: renamed from: vf */
        public void mo48598vf(int i, int i2, C10024c c10024c, vf vfVar) {
        }

        /* JADX INFO: renamed from: vf */
        public void mo48599vf(int i, vf vfVar) {
        }

        /* JADX INFO: renamed from: vf */
        public void mo43758vf(RecyclerView recyclerView, C10039qa c10039qa) {
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48619vf(C10028fo c10028fo) {
            return c10028fo != null;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48624vf(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* JADX INFO: renamed from: w */
        public int mo48626w(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: y */
        public int mo48630y(C10024c c10024c) {
            return 0;
        }

        /* JADX INFO: renamed from: z */
        public void mo43759z(int i) {
        }

        public AbstractC10029g() {
            C10052ju.a aVar = new C10052ju.a() { // from class: com.byazt.sv.RecyclerView.g.1
                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public View mo48638vf(int i) {
                    return AbstractC10029g.this.m48631y(i);
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public int mo48636vf() {
                    return AbstractC10029g.this.m48558e();
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: a */
                public int mo48634a() {
                    return AbstractC10029g.this.m48549cp() - AbstractC10029g.this.m48628ww();
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public int mo48637vf(View view) {
                    return AbstractC10029g.this.m48577mj(view) - ((ViewGroup.MarginLayoutParams) ((C10028fo) view.getLayoutParams())).leftMargin;
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: a */
                public int mo48635a(View view) {
                    return AbstractC10029g.this.m48561g(view) + ((ViewGroup.MarginLayoutParams) ((C10028fo) view.getLayoutParams())).rightMargin;
                }
            };
            this.f45251vf = aVar;
            C10052ju.a aVar2 = new C10052ju.a() { // from class: com.byazt.sv.RecyclerView.g.2
                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public View mo48638vf(int i) {
                    return AbstractC10029g.this.m48631y(i);
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public int mo48636vf() {
                    return AbstractC10029g.this.m48583pw();
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: a */
                public int mo48634a() {
                    return AbstractC10029g.this.m48582p() - AbstractC10029g.this.m48593td();
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: vf */
                public int mo48637vf(View view) {
                    return AbstractC10029g.this.m48629y(view) - ((ViewGroup.MarginLayoutParams) ((C10028fo) view.getLayoutParams())).topMargin;
                }

                @Override // com.byazt.p664sv.C10052ju.a
                /* JADX INFO: renamed from: a */
                public int mo48635a(View view) {
                    return AbstractC10029g.this.m48559fo(view) + ((ViewGroup.MarginLayoutParams) ((C10028fo) view.getLayoutParams())).bottomMargin;
                }
            };
            this.f45237a = aVar2;
            this.f45240fo = new C10052ju(aVar);
            this.f45254z = new C10052ju(aVar2);
            this.f45245ju = false;
            this.f45242h = false;
            this.f45247lg = false;
            this.f45250t = true;
            this.f45239dt = true;
        }

        /* JADX INFO: renamed from: vf */
        public void m48614vf(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f45241g = null;
                this.f45253y = null;
                this.f45248mj = 0;
                this.f45244jq = 0;
            } else {
                this.f45241g = recyclerView;
                this.f45253y = recyclerView.f45168mj;
                this.f45248mj = recyclerView.getWidth();
                this.f45244jq = recyclerView.getHeight();
            }
            this.f45243i = 1073741824;
            this.f45252w = 1073741824;
        }

        /* JADX INFO: renamed from: a */
        public void m48540a(int i, int i2) {
            this.f45248mj = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.f45243i = mode;
            if (mode == 0 && !RecyclerView.f45123a) {
                this.f45248mj = 0;
            }
            this.f45244jq = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f45252w = mode2;
            if (mode2 != 0 || RecyclerView.f45123a) {
                return;
            }
            this.f45244jq = 0;
        }

        /* JADX INFO: renamed from: t */
        public void m48588t(int i, int i2) {
            int iM48594tn = m48594tn();
            if (iM48594tn == 0) {
                this.f45241g.m48430i(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iM48594tn; i7++) {
                View viewM48631y = m48631y(i7);
                Rect rect = this.f45241g.f45203z;
                m48607vf(viewM48631y, rect);
                int i8 = rect.left;
                if (i8 < i6) {
                    i6 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i5) {
                    i5 = i11;
                }
            }
            this.f45241g.f45203z.set(i6, i4, i3, i5);
            m48601vf(this.f45241g.f45203z, i, i2);
        }

        /* JADX INFO: renamed from: vf */
        public void m48601vf(Rect rect, int i, int i2) {
            m48569i(m48532vf(i, rect.width() + m48558e() + m48628ww(), m48564gn()), m48532vf(i2, rect.height() + m48583pw() + m48593td(), m48580n()));
        }

        /* JADX INFO: renamed from: ju */
        public void m48572ju() {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: vf */
        public static int m48532vf(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX INFO: renamed from: vf */
        public void mo48616vf(String str) {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                recyclerView.m48466vf(str);
            }
        }

        /* JADX INFO: renamed from: vf */
        public boolean mo48617vf() {
            return this.f45247lg;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m48566h() {
            return this.f45239dt;
        }

        /* JADX INFO: renamed from: a */
        public void m48546a(RecyclerView recyclerView) {
            this.f45242h = true;
            mo43755t(recyclerView);
        }

        /* JADX INFO: renamed from: a */
        public void m48547a(RecyclerView recyclerView, C10039qa c10039qa) {
            this.f45242h = false;
            mo43758vf(recyclerView, c10039qa);
        }

        /* JADX INFO: renamed from: lg */
        public boolean m48575lg() {
            RecyclerView recyclerView = this.f45241g;
            return recyclerView != null && recyclerView.f45151g;
        }

        /* JADX INFO: renamed from: vf */
        public void mo48611vf(C10039qa c10039qa, C10024c c10024c) {
            C8826qa.m41125dt("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* JADX INFO: renamed from: vf */
        public C10028fo m48597vf(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C10028fo) {
                return new C10028fo((C10028fo) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C10028fo((ViewGroup.MarginLayoutParams) layoutParams) : new C10028fo(layoutParams);
        }

        /* JADX INFO: renamed from: vf */
        public C10028fo m48596vf(Context context, AttributeSet attributeSet) {
            return new C10028fo(context, attributeSet);
        }

        /* JADX INFO: renamed from: vf */
        public void mo48615vf(RecyclerView recyclerView, C10024c c10024c, int i) {
            C8826qa.m41125dt("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* JADX INFO: renamed from: vf */
        public void m48613vf(AbstractC10041tn abstractC10041tn) {
            AbstractC10041tn abstractC10041tn2 = this.f45246l;
            if (abstractC10041tn2 != null && abstractC10041tn != abstractC10041tn2 && abstractC10041tn2.m48740mj()) {
                this.f45246l.m48739i();
            }
            this.f45246l = abstractC10041tn;
            abstractC10041tn.m48748vf(this.f45241g, this);
        }

        /* JADX INFO: renamed from: qa */
        public boolean m48584qa() {
            AbstractC10041tn abstractC10041tn = this.f45246l;
            return abstractC10041tn != null && abstractC10041tn.m48740mj();
        }

        /* JADX INFO: renamed from: cz */
        public int m48550cz() {
            return C9302mj.m43961vf(this.f45241g);
        }

        /* JADX INFO: renamed from: vf */
        public void m48602vf(View view) {
            m48603vf(view, -1);
        }

        /* JADX INFO: renamed from: vf */
        public void m48603vf(View view, int i) {
            m48535vf(view, i, true);
        }

        /* JADX INFO: renamed from: a */
        public void m48541a(View view) {
            m48542a(view, -1);
        }

        /* JADX INFO: renamed from: a */
        public void m48542a(View view, int i) {
            m48535vf(view, i, false);
        }

        /* JADX INFO: renamed from: vf */
        private void m48535vf(View view, int i, boolean z) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            if (!z && !abstractC10038pM48375i.m48667cz()) {
                this.f45241g.f45198y.m48861w(abstractC10038pM48375i);
            } else {
                this.f45241g.f45198y.m48851i(abstractC10038pM48375i);
            }
            C10028fo c10028fo = (C10028fo) view.getLayoutParams();
            if (!abstractC10038pM48375i.m48696z() && !abstractC10038pM48375i.m48671g()) {
                if (view.getParent() == this.f45241g) {
                    int iM48793a = this.f45253y.m48793a(view);
                    if (i == -1) {
                        i = this.f45253y.m48792a();
                    }
                    if (iM48793a == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f45241g.indexOfChild(view) + this.f45241g.m48452vf());
                    }
                    if (iM48793a != i) {
                        this.f45241g.f45155h.m48555dt(iM48793a, i);
                    }
                } else {
                    this.f45253y.m48806vf(view, i, false);
                    c10028fo.f45235t = true;
                    AbstractC10041tn abstractC10041tn = this.f45246l;
                    if (abstractC10041tn != null && abstractC10041tn.m48740mj()) {
                        this.f45246l.m48734a(view);
                    }
                }
            } else {
                if (abstractC10038pM48375i.m48671g()) {
                    abstractC10038pM48375i.m48670fo();
                } else {
                    abstractC10038pM48375i.m48676l();
                }
                this.f45253y.m48805vf(view, i, view.getLayoutParams(), false);
            }
            if (c10028fo.f45234dt) {
                abstractC10038pM48375i.f45280vf.invalidate();
                c10028fo.f45234dt = false;
            }
        }

        /* JADX INFO: renamed from: t */
        public void m48589t(View view) {
            this.f45253y.m48804vf(view);
        }

        /* JADX INFO: renamed from: w */
        public void m48627w(int i) {
            if (m48631y(i) != null) {
                this.f45253y.m48803vf(i);
            }
        }

        /* JADX INFO: renamed from: dt */
        public int m48551dt(View view) {
            return ((C10028fo) view.getLayoutParams()).m48527dt();
        }

        /* JADX INFO: renamed from: a */
        public View mo48538a(int i) {
            int iM48594tn = m48594tn();
            for (int i2 = 0; i2 < iM48594tn; i2++) {
                View viewM48631y = m48631y(i2);
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(viewM48631y);
                if (abstractC10038pM48375i != null && abstractC10038pM48375i.m48668dt() == i && !abstractC10038pM48375i.m48661R_() && (this.f45241g.f45167mg.m48512vf() || !abstractC10038pM48375i.m48667cz())) {
                    return viewM48631y;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: mj */
        public void m48579mj(int i) {
            m48534vf(i, m48631y(i));
        }

        /* JADX INFO: renamed from: vf */
        private void m48534vf(int i, View view) {
            this.f45253y.m48797i(i);
        }

        /* JADX INFO: renamed from: vf */
        public void m48606vf(View view, int i, C10028fo c10028fo) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            if (abstractC10038pM48375i.m48667cz()) {
                this.f45241g.f45198y.m48851i(abstractC10038pM48375i);
            } else {
                this.f45241g.f45198y.m48861w(abstractC10038pM48375i);
            }
            this.f45253y.m48805vf(view, i, c10028fo, abstractC10038pM48375i.m48667cz());
        }

        /* JADX INFO: renamed from: t */
        public void m48590t(View view, int i) {
            m48606vf(view, i, (C10028fo) view.getLayoutParams());
        }

        /* JADX INFO: renamed from: dt */
        public void m48555dt(int i, int i2) {
            View viewM48631y = m48631y(i);
            if (viewM48631y == null) {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f45241g.toString());
            }
            m48579mj(i);
            m48590t(viewM48631y, i2);
        }

        /* JADX INFO: renamed from: vf */
        public void m48608vf(View view, C10039qa c10039qa) {
            m48589t(view);
            c10039qa.m48726vf(view);
        }

        /* JADX INFO: renamed from: vf */
        public void m48600vf(int i, C10039qa c10039qa) {
            View viewM48631y = m48631y(i);
            m48627w(i);
            c10039qa.m48726vf(viewM48631y);
        }

        /* JADX INFO: renamed from: tn */
        public int m48594tn() {
            C10046a c10046a = this.f45253y;
            if (c10046a != null) {
                return c10046a.m48792a();
            }
            return 0;
        }

        /* JADX INFO: renamed from: y */
        public View m48631y(int i) {
            C10046a c10046a = this.f45253y;
            if (c10046a != null) {
                return c10046a.m48794a(i);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m48548c() {
            return this.f45243i;
        }

        /* JADX INFO: renamed from: ot */
        public int m48581ot() {
            return this.f45252w;
        }

        /* JADX INFO: renamed from: cp */
        public int m48549cp() {
            return this.f45248mj;
        }

        /* JADX INFO: renamed from: p */
        public int m48582p() {
            return this.f45244jq;
        }

        /* JADX INFO: renamed from: e */
        public int m48558e() {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: pw */
        public int m48583pw() {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ww */
        public int m48628ww() {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: td */
        public int m48593td() {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* JADX INFO: renamed from: yz */
        public View m48632yz() {
            View focusedChild;
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f45253y.m48801t(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: mg */
        public int m48576mg() {
            RecyclerView recyclerView = this.f45241g;
            AbstractC10042vf adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo43765vf();
            }
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public void m48562g(int i) {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                recyclerView.m48475w(i);
            }
        }

        /* JADX INFO: renamed from: fo */
        public void m48560fo(int i) {
            RecyclerView recyclerView = this.f45241g;
            if (recyclerView != null) {
                recyclerView.m48429i(i);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48610vf(C10039qa c10039qa) {
            for (int iM48594tn = m48594tn() - 1; iM48594tn >= 0; iM48594tn--) {
                m48536vf(c10039qa, iM48594tn, m48631y(iM48594tn));
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m48536vf(C10039qa c10039qa, int i, View view) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            if (abstractC10038pM48375i.m48661R_()) {
                return;
            }
            if (abstractC10038pM48375i.m48672h() && !abstractC10038pM48375i.m48667cz() && !this.f45241g.f45161ju.m48759a()) {
                m48627w(i);
                c10039qa.m48705a(abstractC10038pM48375i);
            } else {
                m48579mj(i);
                c10039qa.m48717t(view);
                this.f45241g.f45198y.m48862y(abstractC10038pM48375i);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48544a(C10039qa c10039qa) {
            int iM48711i = c10039qa.m48711i();
            for (int i = iM48711i - 1; i >= 0; i--) {
                View viewM48706dt = c10039qa.m48706dt(i);
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(viewM48706dt);
                if (!abstractC10038pM48375i.m48661R_()) {
                    abstractC10038pM48375i.m48691vf(false);
                    if (abstractC10038pM48375i.m48674jq()) {
                        this.f45241g.removeDetachedView(viewM48706dt, false);
                    }
                    AbstractC10043w abstractC10043w = this.f45241g.f45178pw;
                    if (abstractC10043w != null) {
                        abstractC10043w.mo48769dt(abstractC10038pM48375i);
                    }
                    abstractC10038pM48375i.m48691vf(true);
                    c10039qa.m48704a(viewM48706dt);
                }
            }
            c10039qa.m48732w();
            if (iM48711i > 0) {
                this.f45241g.invalidate();
            }
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48618vf(View view, int i, int i2, C10028fo c10028fo) {
            return (!view.isLayoutRequested() && this.f45250t && m48530a(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c10028fo).width) && m48530a(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c10028fo).height)) ? false : true;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m48530a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        /* JADX INFO: renamed from: vf */
        public void m48604vf(View view, int i, int i2) {
            C10028fo c10028fo = (C10028fo) view.getLayoutParams();
            Rect rectM48423g = this.f45241g.m48423g(view);
            int i3 = i + rectM48423g.left + rectM48423g.right;
            int i4 = i2 + rectM48423g.top + rectM48423g.bottom;
            int iM48533vf = m48533vf(m48549cp(), m48548c(), m48558e() + m48628ww() + ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin + ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin + i3, ((ViewGroup.MarginLayoutParams) c10028fo).width, mo48592t());
            int iM48533vf2 = m48533vf(m48582p(), m48581ot(), m48583pw() + m48593td() + ((ViewGroup.MarginLayoutParams) c10028fo).topMargin + ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) c10028fo).height, mo48557dt());
            if (m48618vf(view, iM48533vf, iM48533vf2, c10028fo)) {
                view.measure(iM48533vf, iM48533vf2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int m48533vf(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 == -1 && (i2 == Integer.MIN_VALUE || i2 == 1073741824)) {
                        i4 = iMax;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i2 = 1073741824;
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1) {
                if (i4 == -2) {
                    if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                        i4 = iMax;
                        i2 = Integer.MIN_VALUE;
                    } else {
                        i4 = iMax;
                        i2 = 0;
                    }
                }
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        /* JADX INFO: renamed from: i */
        public int m48567i(View view) {
            Rect rect = ((C10028fo) view.getLayoutParams()).f45233a;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: w */
        public int m48625w(View view) {
            Rect rect = ((C10028fo) view.getLayoutParams()).f45233a;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: vf */
        public void m48605vf(View view, int i, int i2, int i3, int i4) {
            C10028fo c10028fo = (C10028fo) view.getLayoutParams();
            Rect rect = c10028fo.f45233a;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c10028fo).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin);
        }

        /* JADX INFO: renamed from: vf */
        public void m48609vf(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C10028fo) view.getLayoutParams()).f45233a;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f45241g != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f45241g.f45163l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: vf */
        public void m48607vf(View view, Rect rect) {
            RecyclerView.m48392vf(view, rect);
        }

        /* JADX INFO: renamed from: mj */
        public int m48577mj(View view) {
            return view.getLeft() - m48571ju(view);
        }

        /* JADX INFO: renamed from: y */
        public int m48629y(View view) {
            return view.getTop() - m48633z(view);
        }

        /* JADX INFO: renamed from: g */
        public int m48561g(View view) {
            return view.getRight() + m48565h(view);
        }

        /* JADX INFO: renamed from: fo */
        public int m48559fo(View view) {
            return view.getBottom() + m48573l(view);
        }

        /* JADX INFO: renamed from: z */
        public int m48633z(View view) {
            return ((C10028fo) view.getLayoutParams()).f45233a.top;
        }

        /* JADX INFO: renamed from: l */
        public int m48573l(View view) {
            return ((C10028fo) view.getLayoutParams()).f45233a.bottom;
        }

        /* JADX INFO: renamed from: ju */
        public int m48571ju(View view) {
            return ((C10028fo) view.getLayoutParams()).f45233a.left;
        }

        /* JADX INFO: renamed from: h */
        public int m48565h(View view) {
            return ((C10028fo) view.getLayoutParams()).f45233a.right;
        }

        /* JADX INFO: renamed from: a */
        private int[] m48531a(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int iM48558e = m48558e();
            int iM48583pw = m48583pw();
            int iM48549cp = m48549cp() - m48628ww();
            int iM48582p = m48582p() - m48593td();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top2 = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top2;
            int i = left - iM48558e;
            int iMin = Math.min(0, i);
            int i2 = top2 - iM48583pw;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iM48549cp;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iM48582p);
            if (m48550cz() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48620vf(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return m48621vf(recyclerView, view, rect, z, false);
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48621vf(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrM48531a = m48531a(recyclerView, view, rect, z);
            int i = iArrM48531a[0];
            int i2 = iArrM48531a[1];
            if ((z2 && !m48537vf(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.m48454vf(i, i2);
            }
            return true;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m48537vf(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM48558e = m48558e();
            int iM48583pw = m48583pw();
            int iM48549cp = m48549cp() - m48628ww();
            int iM48582p = m48582p() - m48593td();
            Rect rect = this.f45241g.f45203z;
            m48607vf(focusedChild, rect);
            return rect.left - i < iM48549cp && rect.right - i > iM48558e && rect.top - i2 < iM48582p && rect.bottom - i2 > iM48583pw;
        }

        @Deprecated
        /* JADX INFO: renamed from: vf */
        public boolean m48622vf(RecyclerView recyclerView, View view, View view2) {
            return m48584qa() || recyclerView.m48427h();
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48623vf(RecyclerView recyclerView, C10024c c10024c, View view, View view2) {
            return m48622vf(recyclerView, view, view2);
        }

        /* JADX INFO: renamed from: vf */
        public void m48612vf(C10039qa c10039qa, C10024c c10024c, int i, int i2) {
            this.f45241g.m48430i(i, i2);
        }

        /* JADX INFO: renamed from: i */
        public void m48569i(int i, int i2) {
            this.f45241g.setMeasuredDimension(i, i2);
        }

        /* JADX INFO: renamed from: gn */
        public int m48564gn() {
            return C9302mj.m43953dt(this.f45241g);
        }

        /* JADX INFO: renamed from: n */
        public int m48580n() {
            return C9302mj.m43956i(this.f45241g);
        }

        /* JADX INFO: renamed from: r */
        public void m48585r() {
            AbstractC10041tn abstractC10041tn = this.f45246l;
            if (abstractC10041tn != null) {
                abstractC10041tn.m48739i();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48545a(AbstractC10041tn abstractC10041tn) {
            if (this.f45246l == abstractC10041tn) {
                this.f45246l = null;
            }
        }

        /* JADX INFO: renamed from: t */
        public void m48591t(C10039qa c10039qa) {
            for (int iM48594tn = m48594tn() - 1; iM48594tn >= 0; iM48594tn--) {
                if (!RecyclerView.m48375i(m48631y(iM48594tn)).m48661R_()) {
                    m48600vf(iM48594tn, c10039qa);
                }
            }
        }

        /* JADX INFO: renamed from: dt */
        public void m48556dt(RecyclerView recyclerView) {
            m48540a(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: s */
        public boolean m48586s() {
            int iM48594tn = m48594tn();
            for (int i = 0; i < iM48594tn; i++) {
                ViewGroup.LayoutParams layoutParams = m48631y(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2495})
    public static abstract class AbstractC10042vf<VH extends AbstractC10038p> {

        /* JADX INFO: renamed from: vf */
        public final C10023a f45309vf = new C10023a();

        /* JADX INFO: renamed from: a */
        public boolean f45308a = false;

        /* JADX INFO: renamed from: a */
        public long mo43762a(int i) {
            return -1L;
        }

        /* JADX INFO: renamed from: a */
        public boolean m48760a(VH vh) {
            return false;
        }

        /* JADX INFO: renamed from: vf */
        public abstract int mo43765vf();

        /* JADX INFO: renamed from: vf */
        public int mo47188vf(int i) {
            return 0;
        }

        /* JADX INFO: renamed from: vf */
        public abstract VH mo43766vf(ViewGroup viewGroup, int i);

        /* JADX INFO: renamed from: vf */
        public void mo43769vf(VH vh) {
        }

        /* JADX INFO: renamed from: vf */
        public abstract void mo43770vf(VH vh, int i);

        /* JADX INFO: renamed from: vf */
        public void mo47196vf(VH vh, int i, List<Object> list) {
            mo43770vf(vh, i);
        }

        /* JADX INFO: renamed from: a */
        public final VH m48756a(ViewGroup viewGroup, int i) {
            try {
                C7413vf.m31204vf("RV CreateView");
                VH vh = (VH) mo43766vf(viewGroup, i);
                if (vh.f45280vf.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.f45281w = i;
                return vh;
            } finally {
                C7413vf.m31203vf();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m48757a(VH vh, int i) {
            vh.f45278t = i;
            if (m48759a()) {
                vh.f45271i = mo43762a(i);
            }
            vh.m48685vf(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX);
            C7413vf.m31204vf("RV OnBindView");
            mo47196vf(vh, i, vh.m48679ot());
            vh.m48665c();
            ViewGroup.LayoutParams layoutParams = vh.f45280vf.getLayoutParams();
            if (layoutParams instanceof C10028fo) {
                ((C10028fo) layoutParams).f45235t = true;
            }
            C7413vf.m31203vf();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m48759a() {
            return this.f45308a;
        }

        /* JADX INFO: renamed from: vf */
        public void m48764vf(AbstractC10040t abstractC10040t) {
            this.f45309vf.registerObserver(abstractC10040t);
        }

        /* JADX INFO: renamed from: a */
        public void m48758a(AbstractC10040t abstractC10040t) {
            this.f45309vf.unregisterObserver(abstractC10040t);
        }

        /* JADX INFO: renamed from: t */
        public final void m48761t() {
            this.f45309vf.m48504vf();
        }

        /* JADX INFO: renamed from: vf */
        public final void m48763vf(int i, Object obj) {
            this.f45309vf.m48506vf(i, 1, obj);
        }

        /* JADX INFO: renamed from: vf */
        public final void m48762vf(int i, int i2) {
            this.f45309vf.m48505vf(i, i2);
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$qa */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2486})
    public final class C10039qa {

        /* JADX INFO: renamed from: a */
        public ArrayList<AbstractC10038p> f45284a;

        /* JADX INFO: renamed from: dt */
        public int f45285dt;

        /* JADX INFO: renamed from: g */
        public AbstractC10037ot f45286g;

        /* JADX INFO: renamed from: i */
        public C10035lg f45287i;

        /* JADX INFO: renamed from: mj */
        public final List<AbstractC10038p> f45288mj;

        /* JADX INFO: renamed from: t */
        public final ArrayList<AbstractC10038p> f45289t;

        /* JADX INFO: renamed from: vf */
        public final ArrayList<AbstractC10038p> f45290vf;

        /* JADX INFO: renamed from: y */
        public int f45292y;

        public C10039qa() {
            ArrayList<AbstractC10038p> arrayList = new ArrayList<>();
            this.f45290vf = arrayList;
            this.f45284a = null;
            this.f45289t = new ArrayList<>();
            this.f45288mj = Collections.unmodifiableList(arrayList);
            this.f45292y = 2;
            this.f45285dt = 2;
        }

        /* JADX INFO: renamed from: vf */
        public void m48722vf() {
            this.f45290vf.clear();
            m48707dt();
        }

        /* JADX INFO: renamed from: vf */
        public void m48723vf(int i) {
            this.f45292y = i;
            m48702a();
        }

        /* JADX INFO: renamed from: a */
        public void m48702a() {
            AbstractC10029g abstractC10029g = RecyclerView.this.f45155h;
            this.f45285dt = this.f45292y + (abstractC10029g != null ? abstractC10029g.f45249qa : 0);
            for (int size = this.f45289t.size() - 1; size >= 0 && this.f45289t.size() > this.f45285dt; size--) {
                m48715t(size);
            }
        }

        /* JADX INFO: renamed from: t */
        public List<AbstractC10038p> m48714t() {
            return this.f45288mj;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48731vf(AbstractC10038p abstractC10038p) {
            if (abstractC10038p.m48667cz()) {
                return RecyclerView.this.f45167mg.m48512vf();
            }
            int i = abstractC10038p.f45278t;
            if (i >= 0 && i < RecyclerView.this.f45161ju.mo43765vf()) {
                if (RecyclerView.this.f45167mg.m48512vf() || RecyclerView.this.f45161ju.mo47188vf(abstractC10038p.f45278t) == abstractC10038p.m48695y()) {
                    return !RecyclerView.this.f45161ju.m48759a() || abstractC10038p.m48678mj() == RecyclerView.this.f45161ju.mo43762a(abstractC10038p.f45278t);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC10038p + RecyclerView.this.m48452vf());
        }

        /* JADX INFO: renamed from: vf */
        private boolean m48699vf(AbstractC10038p abstractC10038p, int i, int i2, long j) {
            abstractC10038p.f45277qa = RecyclerView.this;
            int iM48695y = abstractC10038p.m48695y();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != LongCompanionObject.MAX_VALUE && !this.f45287i.m48649a(iM48695y, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.f45161ju.m48757a(abstractC10038p, i);
            this.f45287i.m48648a(abstractC10038p.m48695y(), RecyclerView.this.getNanoTime() - nanoTime);
            if (!RecyclerView.this.f45167mg.m48512vf()) {
                return true;
            }
            abstractC10038p.f45276mj = i2;
            return true;
        }

        /* JADX INFO: renamed from: a */
        public View m48700a(int i) {
            return m48719vf(i, false);
        }

        /* JADX INFO: renamed from: vf */
        public View m48719vf(int i, boolean z) {
            return m48720vf(i, z, LongCompanionObject.MAX_VALUE).f45280vf;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0220 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0144 A[PHI: r1 r4
  0x0144: PHI (r1v12 com.byazt.sv.RecyclerView$p) = (r1v11 com.byazt.sv.RecyclerView$p), (r1v31 com.byazt.sv.RecyclerView$p) binds: [B:28:0x005d, B:59:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:59:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x019a  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01c6  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01f6  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC10038p m48720vf(int i, boolean z, long j) {
            AbstractC10038p abstractC10038pM48406a;
            boolean z2;
            AbstractC10038p abstractC10038p;
            boolean z3;
            boolean zM48699vf;
            ViewGroup.LayoutParams layoutParams;
            C10028fo c10028fo;
            RecyclerView recyclerViewM48372fo;
            AbstractC10037ot abstractC10037ot;
            View viewM48659vf;
            if (i >= 0 && i < RecyclerView.this.f45167mg.m48508dt()) {
                if (RecyclerView.this.f45167mg.m48512vf()) {
                    abstractC10038pM48406a = m48712i(i);
                    if (abstractC10038pM48406a != null) {
                        z2 = true;
                    }
                    if (abstractC10038pM48406a == null && (abstractC10038pM48406a = m48701a(i, z)) != null) {
                        if (m48731vf(abstractC10038pM48406a)) {
                            if (!z) {
                                abstractC10038pM48406a.m48663a(4);
                                if (abstractC10038pM48406a.m48671g()) {
                                    RecyclerView.this.removeDetachedView(abstractC10038pM48406a.f45280vf, false);
                                    abstractC10038pM48406a.m48670fo();
                                } else if (abstractC10038pM48406a.m48696z()) {
                                    abstractC10038pM48406a.m48676l();
                                }
                                m48705a(abstractC10038pM48406a);
                            }
                            abstractC10038pM48406a = null;
                        } else {
                            z2 = true;
                        }
                    }
                    if (abstractC10038pM48406a != null) {
                        abstractC10038p = abstractC10038pM48406a;
                    } else {
                        int iM48972a = RecyclerView.this.f45191w.m48972a(i);
                        if (iM48972a < 0 || iM48972a >= RecyclerView.this.f45161ju.mo43765vf()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM48972a + ").state:" + RecyclerView.this.f45167mg.m48508dt() + RecyclerView.this.m48452vf());
                        }
                        int iMo47188vf = RecyclerView.this.f45161ju.mo47188vf(iM48972a);
                        if (RecyclerView.this.f45161ju.m48759a() && (abstractC10038pM48406a = m48721vf(RecyclerView.this.f45161ju.mo43762a(iM48972a), iMo47188vf, z)) != null) {
                            abstractC10038pM48406a.f45278t = iM48972a;
                            z2 = true;
                        }
                        if (abstractC10038pM48406a == null && (abstractC10037ot = this.f45286g) != null && (viewM48659vf = abstractC10037ot.m48659vf(this, i, iMo47188vf)) != null) {
                            abstractC10038pM48406a = RecyclerView.this.m48406a(viewM48659vf);
                            if (abstractC10038pM48406a == null) {
                                throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.m48452vf());
                            }
                            if (abstractC10038pM48406a.m48661R_()) {
                                throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.m48452vf());
                            }
                        }
                        if (abstractC10038pM48406a == null) {
                            AbstractC10038p abstractC10038pM48652vf = m48713mj().m48652vf(iMo47188vf);
                            if (abstractC10038pM48652vf != null) {
                                abstractC10038pM48652vf.m48666cp();
                                if (RecyclerView.f45132vf) {
                                    m48697i(abstractC10038pM48652vf);
                                }
                            }
                            abstractC10038pM48406a = abstractC10038pM48652vf;
                        }
                        if (abstractC10038pM48406a == null) {
                            long nanoTime = RecyclerView.this.getNanoTime();
                            if (j != LongCompanionObject.MAX_VALUE && !this.f45287i.m48657vf(iMo47188vf, nanoTime, j)) {
                                return null;
                            }
                            RecyclerView recyclerView = RecyclerView.this;
                            AbstractC10038p abstractC10038pM48756a = recyclerView.f45161ju.m48756a(recyclerView, iMo47188vf);
                            if (RecyclerView.f45125dt && (recyclerViewM48372fo = RecyclerView.m48372fo(abstractC10038pM48756a.f45280vf)) != null) {
                                abstractC10038pM48756a.f45266a = new WeakReference<>(recyclerViewM48372fo);
                            }
                            this.f45287i.m48654vf(iMo47188vf, RecyclerView.this.getNanoTime() - nanoTime);
                            abstractC10038p = abstractC10038pM48756a;
                        }
                    }
                    z3 = z2;
                    if (z3 && !RecyclerView.this.f45167mg.m48512vf() && abstractC10038p.m48692vf(8192)) {
                        abstractC10038p.m48685vf(0, 8192);
                        if (RecyclerView.this.f45167mg.f45212fo) {
                            int iM48765i = AbstractC10043w.m48765i(abstractC10038p) | 4096;
                            RecyclerView recyclerView2 = RecyclerView.this;
                            RecyclerView.this.m48461vf(abstractC10038p, recyclerView2.f45178pw.m48777vf(recyclerView2.f45167mg, abstractC10038p, iM48765i, abstractC10038p.m48679ot()));
                        }
                    }
                    if (!RecyclerView.this.f45167mg.m48512vf() && abstractC10038p.m48682qa()) {
                        abstractC10038p.f45276mj = i;
                    } else {
                        if (abstractC10038p.m48682qa() || abstractC10038p.m48677lg() || abstractC10038p.m48672h()) {
                            zM48699vf = m48699vf(abstractC10038p, RecyclerView.this.f45191w.m48972a(i), i, j);
                        }
                        layoutParams = abstractC10038p.f45280vf.getLayoutParams();
                        if (layoutParams == null) {
                            c10028fo = (C10028fo) RecyclerView.this.generateDefaultLayoutParams();
                            abstractC10038p.f45280vf.setLayoutParams(c10028fo);
                        } else if (!RecyclerView.this.checkLayoutParams(layoutParams)) {
                            c10028fo = (C10028fo) RecyclerView.this.generateLayoutParams(layoutParams);
                            abstractC10038p.f45280vf.setLayoutParams(c10028fo);
                        } else {
                            c10028fo = (C10028fo) layoutParams;
                        }
                        c10028fo.f45236vf = abstractC10038p;
                        c10028fo.f45234dt = z3 && zM48699vf;
                        return abstractC10038p;
                    }
                    zM48699vf = false;
                    layoutParams = abstractC10038p.f45280vf.getLayoutParams();
                    if (layoutParams == null) {
                    }
                    c10028fo.f45236vf = abstractC10038p;
                    c10028fo.f45234dt = z3 && zM48699vf;
                    return abstractC10038p;
                }
                abstractC10038pM48406a = null;
                z2 = false;
                if (abstractC10038pM48406a == null) {
                    if (m48731vf(abstractC10038pM48406a)) {
                    }
                }
                if (abstractC10038pM48406a != null) {
                }
                z3 = z2;
                if (z3) {
                    abstractC10038p.m48685vf(0, 8192);
                    if (RecyclerView.this.f45167mg.f45212fo) {
                    }
                }
                if (!RecyclerView.this.f45167mg.m48512vf()) {
                    if (abstractC10038p.m48682qa()) {
                    }
                    zM48699vf = m48699vf(abstractC10038p, RecyclerView.this.f45191w.m48972a(i), i, j);
                }
                layoutParams = abstractC10038p.f45280vf.getLayoutParams();
                if (layoutParams == null) {
                }
                c10028fo.f45236vf = abstractC10038p;
                c10028fo.f45234dt = z3 && zM48699vf;
                return abstractC10038p;
            }
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.f45167mg.m48508dt() + RecyclerView.this.m48452vf());
        }

        /* JADX INFO: renamed from: i */
        private void m48697i(AbstractC10038p abstractC10038p) {
            View view = abstractC10038p.f45280vf;
            if (view instanceof ViewGroup) {
                m48698vf((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m48698vf(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m48698vf((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48726vf(View view) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            if (abstractC10038pM48375i.m48674jq()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC10038pM48375i.m48671g()) {
                abstractC10038pM48375i.m48670fo();
            } else if (abstractC10038pM48375i.m48696z()) {
                abstractC10038pM48375i.m48676l();
            }
            m48705a(abstractC10038pM48375i);
        }

        /* JADX INFO: renamed from: dt */
        public void m48707dt() {
            for (int size = this.f45289t.size() - 1; size >= 0; size--) {
                m48715t(size);
            }
            this.f45289t.clear();
            if (RecyclerView.f45125dt) {
                RecyclerView.this.f45202yz.m48828vf();
            }
        }

        /* JADX INFO: renamed from: t */
        public void m48715t(int i) {
            m48729vf(this.f45289t.get(i), true);
            this.f45289t.remove(i);
        }

        /* JADX INFO: renamed from: a */
        public void m48705a(AbstractC10038p abstractC10038p) {
            boolean z;
            boolean z2 = true;
            if (!abstractC10038p.m48671g() && abstractC10038p.f45280vf.getParent() == null) {
                if (abstractC10038p.m48674jq()) {
                    throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC10038p + RecyclerView.this.m48452vf());
                }
                if (abstractC10038p.m48661R_()) {
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m48452vf());
                }
                boolean zM48681pw = abstractC10038p.m48681pw();
                AbstractC10042vf abstractC10042vf = RecyclerView.this.f45161ju;
                if ((abstractC10042vf != null && zM48681pw && abstractC10042vf.m48760a(abstractC10038p)) || abstractC10038p.m48680p()) {
                    if (this.f45285dt <= 0 || abstractC10038p.m48692vf(526)) {
                        z = false;
                    } else {
                        int size = this.f45289t.size();
                        if (size >= this.f45285dt && size > 0) {
                            m48715t(0);
                            size--;
                        }
                        if (RecyclerView.f45125dt && size > 0 && !RecyclerView.this.f45202yz.m48831vf(abstractC10038p.f45278t)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.f45202yz.m48831vf(this.f45289t.get(i).f45278t)) {
                                    break;
                                } else {
                                    i--;
                                }
                            }
                            size = i + 1;
                        }
                        this.f45289t.add(size, abstractC10038p);
                        z = true;
                    }
                    if (z) {
                        z2 = false;
                    } else {
                        m48729vf(abstractC10038p, true);
                    }
                    z = z;
                } else {
                    z2 = false;
                }
                RecyclerView.this.f45198y.m48852mj(abstractC10038p);
                if (z || z2 || !zM48681pw) {
                    return;
                }
                abstractC10038p.f45277qa = null;
                return;
            }
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(abstractC10038p.m48671g());
            sb.append(" isAttached:");
            sb.append(abstractC10038p.f45280vf.getParent() != null);
            sb.append(RecyclerView.this.m48452vf());
            throw new IllegalArgumentException(sb.toString());
        }

        /* JADX INFO: renamed from: vf */
        public void m48729vf(AbstractC10038p abstractC10038p, boolean z) {
            RecyclerView.m48387t(abstractC10038p);
            if (abstractC10038p.m48692vf(16384)) {
                abstractC10038p.m48685vf(0, 16384);
            }
            if (z) {
                m48708dt(abstractC10038p);
            }
            abstractC10038p.f45277qa = null;
            m48713mj().m48655vf(abstractC10038p);
        }

        /* JADX INFO: renamed from: a */
        public void m48704a(View view) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            abstractC10038pM48375i.f45273ju = null;
            abstractC10038pM48375i.f45270h = false;
            abstractC10038pM48375i.m48676l();
            m48705a(abstractC10038pM48375i);
        }

        /* JADX INFO: renamed from: t */
        public void m48717t(View view) {
            AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(view);
            if (!abstractC10038pM48375i.m48692vf(12) && abstractC10038pM48375i.m48694ww() && !RecyclerView.this.m48413a(abstractC10038pM48375i)) {
                if (this.f45284a == null) {
                    this.f45284a = new ArrayList<>();
                }
                abstractC10038pM48375i.m48688vf(this, true);
                this.f45284a.add(abstractC10038pM48375i);
                return;
            }
            if (abstractC10038pM48375i.m48672h() && !abstractC10038pM48375i.m48667cz() && !RecyclerView.this.f45161ju.m48759a()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m48452vf());
            }
            abstractC10038pM48375i.m48688vf(this, false);
            this.f45290vf.add(abstractC10038pM48375i);
        }

        /* JADX INFO: renamed from: t */
        public void m48718t(AbstractC10038p abstractC10038p) {
            if (abstractC10038p.f45270h) {
                this.f45284a.remove(abstractC10038p);
            } else {
                this.f45290vf.remove(abstractC10038p);
            }
            abstractC10038p.f45273ju = null;
            abstractC10038p.f45270h = false;
            abstractC10038p.m48676l();
        }

        /* JADX INFO: renamed from: i */
        public int m48711i() {
            return this.f45290vf.size();
        }

        /* JADX INFO: renamed from: dt */
        public View m48706dt(int i) {
            return this.f45290vf.get(i).f45280vf;
        }

        /* JADX INFO: renamed from: w */
        public void m48732w() {
            this.f45290vf.clear();
            ArrayList<AbstractC10038p> arrayList = this.f45284a;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: i */
        public AbstractC10038p m48712i(int i) {
            int size;
            int iM48972a;
            ArrayList<AbstractC10038p> arrayList = this.f45284a;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC10038p abstractC10038p = this.f45284a.get(i2);
                    if (!abstractC10038p.m48696z() && abstractC10038p.m48668dt() == i) {
                        abstractC10038p.m48663a(32);
                        return abstractC10038p;
                    }
                }
                if (RecyclerView.this.f45161ju.m48759a() && (iM48972a = RecyclerView.this.f45191w.m48972a(i)) > 0 && iM48972a < RecyclerView.this.f45161ju.mo43765vf()) {
                    long jMo43762a = RecyclerView.this.f45161ju.mo43762a(iM48972a);
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC10038p abstractC10038p2 = this.f45284a.get(i3);
                        if (!abstractC10038p2.m48696z() && abstractC10038p2.m48678mj() == jMo43762a) {
                            abstractC10038p2.m48663a(32);
                            return abstractC10038p2;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public AbstractC10038p m48701a(int i, boolean z) {
            View viewM48800t;
            int size = this.f45290vf.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC10038p abstractC10038p = this.f45290vf.get(i2);
                if (!abstractC10038p.m48696z() && abstractC10038p.m48668dt() == i && !abstractC10038p.m48672h() && (RecyclerView.this.f45167mg.f45219mj || !abstractC10038p.m48667cz())) {
                    abstractC10038p.m48663a(32);
                    return abstractC10038p;
                }
            }
            if (!z && (viewM48800t = RecyclerView.this.f45168mj.m48800t(i)) != null) {
                AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(viewM48800t);
                RecyclerView.this.f45168mj.m48798i(viewM48800t);
                int iM48793a = RecyclerView.this.f45168mj.m48793a(viewM48800t);
                if (iM48793a == -1) {
                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC10038pM48375i + RecyclerView.this.m48452vf());
                }
                RecyclerView.this.f45168mj.m48797i(iM48793a);
                m48717t(viewM48800t);
                abstractC10038pM48375i.m48663a(8224);
                return abstractC10038pM48375i;
            }
            int size2 = this.f45289t.size();
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractC10038p abstractC10038p2 = this.f45289t.get(i3);
                if (!abstractC10038p2.m48672h() && abstractC10038p2.m48668dt() == i) {
                    if (!z) {
                        this.f45289t.remove(i3);
                    }
                    return abstractC10038p2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: vf */
        public AbstractC10038p m48721vf(long j, int i, boolean z) {
            for (int size = this.f45290vf.size() - 1; size >= 0; size--) {
                AbstractC10038p abstractC10038p = this.f45290vf.get(size);
                if (abstractC10038p.m48678mj() == j && !abstractC10038p.m48696z()) {
                    if (i == abstractC10038p.m48695y()) {
                        abstractC10038p.m48663a(32);
                        if (abstractC10038p.m48667cz() && !RecyclerView.this.f45167mg.m48512vf()) {
                            abstractC10038p.m48685vf(2, 14);
                        }
                        return abstractC10038p;
                    }
                    if (!z) {
                        this.f45290vf.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC10038p.f45280vf, false);
                        m48704a(abstractC10038p.f45280vf);
                    }
                }
            }
            int size2 = this.f45289t.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC10038p abstractC10038p2 = this.f45289t.get(size2);
                if (abstractC10038p2.m48678mj() == j) {
                    if (i == abstractC10038p2.m48695y()) {
                        if (!z) {
                            this.f45289t.remove(size2);
                        }
                        return abstractC10038p2;
                    }
                    if (!z) {
                        m48715t(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: dt */
        public void m48708dt(AbstractC10038p abstractC10038p) {
            AbstractC10042vf abstractC10042vf = RecyclerView.this.f45161ju;
            if (abstractC10042vf != null) {
                abstractC10042vf.mo43769vf(abstractC10038p);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f45167mg != null) {
                recyclerView.f45198y.m48852mj(abstractC10038p);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48730vf(AbstractC10042vf abstractC10042vf, AbstractC10042vf abstractC10042vf2, boolean z) {
            m48722vf();
            m48713mj().m48656vf(abstractC10042vf, abstractC10042vf2, z);
        }

        /* JADX INFO: renamed from: vf */
        public void m48724vf(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f45289t.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC10038p abstractC10038p = this.f45289t.get(i7);
                if (abstractC10038p != null && (i6 = abstractC10038p.f45278t) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        abstractC10038p.m48687vf(i2 - i, false);
                    } else {
                        abstractC10038p.m48687vf(i3, false);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48703a(int i, int i2) {
            int size = this.f45289t.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC10038p abstractC10038p = this.f45289t.get(i3);
                if (abstractC10038p != null && abstractC10038p.f45278t >= i) {
                    abstractC10038p.m48687vf(i2, true);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48725vf(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f45289t.size() - 1; size >= 0; size--) {
                AbstractC10038p abstractC10038p = this.f45289t.get(size);
                if (abstractC10038p != null) {
                    int i4 = abstractC10038p.f45278t;
                    if (i4 >= i3) {
                        abstractC10038p.m48687vf(-i2, z);
                    } else if (i4 >= i) {
                        abstractC10038p.m48663a(8);
                        m48715t(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48728vf(AbstractC10037ot abstractC10037ot) {
            this.f45286g = abstractC10037ot;
        }

        /* JADX INFO: renamed from: vf */
        public void m48727vf(C10035lg c10035lg) {
            C10035lg c10035lg2 = this.f45287i;
            if (c10035lg2 != null) {
                c10035lg2.m48650t();
            }
            this.f45287i = c10035lg;
            if (c10035lg == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f45287i.m48647a();
        }

        /* JADX INFO: renamed from: mj */
        public C10035lg m48713mj() {
            if (this.f45287i == null) {
                this.f45287i = new C10035lg();
            }
            return this.f45287i;
        }

        /* JADX INFO: renamed from: t */
        public void m48716t(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f45289t.size() - 1; size >= 0; size--) {
                AbstractC10038p abstractC10038p = this.f45289t.get(size);
                if (abstractC10038p != null && (i3 = abstractC10038p.f45278t) >= i && i3 < i4) {
                    abstractC10038p.m48663a(2);
                    m48715t(size);
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public void m48733y() {
            int size = this.f45289t.size();
            for (int i = 0; i < size; i++) {
                AbstractC10038p abstractC10038p = this.f45289t.get(i);
                if (abstractC10038p != null) {
                    abstractC10038p.m48663a(6);
                    abstractC10038p.m48690vf((Object) null);
                }
            }
            AbstractC10042vf abstractC10042vf = RecyclerView.this.f45161ju;
            if (abstractC10042vf == null || !abstractC10042vf.m48759a()) {
                m48707dt();
            }
        }

        /* JADX INFO: renamed from: g */
        public void m48710g() {
            int size = this.f45289t.size();
            for (int i = 0; i < size; i++) {
                this.f45289t.get(i).m48684vf();
            }
            int size2 = this.f45290vf.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f45290vf.get(i2).m48684vf();
            }
            ArrayList<AbstractC10038p> arrayList = this.f45284a;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f45284a.get(i3).m48684vf();
                }
            }
        }

        /* JADX INFO: renamed from: fo */
        public void m48709fo() {
            int size = this.f45289t.size();
            for (int i = 0; i < size; i++) {
                C10028fo c10028fo = (C10028fo) this.f45289t.get(i).f45280vf.getLayoutParams();
                if (c10028fo != null) {
                    c10028fo.f45235t = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$lg */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2397})
    public static class C10035lg {

        /* JADX INFO: renamed from: vf */
        public SparseArray<vf> f45259vf = new SparseArray<>();

        /* JADX INFO: renamed from: a */
        public int f45258a = 0;

        /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$lg$vf */
        @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 959})
        public static class vf {

            /* JADX INFO: renamed from: vf */
            public final ArrayList<AbstractC10038p> f45263vf = new ArrayList<>();

            /* JADX INFO: renamed from: a */
            public int f45260a = 5;

            /* JADX INFO: renamed from: t */
            public long f45262t = 0;

            /* JADX INFO: renamed from: dt */
            public long f45261dt = 0;
        }

        /* JADX INFO: renamed from: vf */
        public void m48653vf() {
            for (int i = 0; i < this.f45259vf.size(); i++) {
                this.f45259vf.valueAt(i).f45263vf.clear();
            }
        }

        /* JADX INFO: renamed from: vf */
        public AbstractC10038p m48652vf(int i) {
            vf vfVar = this.f45259vf.get(i);
            if (vfVar == null || vfVar.f45263vf.isEmpty()) {
                return null;
            }
            return vfVar.f45263vf.remove(r2.size() - 1);
        }

        /* JADX INFO: renamed from: vf */
        public void m48655vf(AbstractC10038p abstractC10038p) {
            int iM48695y = abstractC10038p.m48695y();
            ArrayList<AbstractC10038p> arrayList = m48646a(iM48695y).f45263vf;
            if (this.f45259vf.get(iM48695y).f45260a > arrayList.size()) {
                abstractC10038p.m48666cp();
                arrayList.add(abstractC10038p);
            }
        }

        /* JADX INFO: renamed from: vf */
        public long m48651vf(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* JADX INFO: renamed from: vf */
        public void m48654vf(int i, long j) {
            vf vfVarM48646a = m48646a(i);
            vfVarM48646a.f45262t = m48651vf(vfVarM48646a.f45262t, j);
        }

        /* JADX INFO: renamed from: a */
        public void m48648a(int i, long j) {
            vf vfVarM48646a = m48646a(i);
            vfVarM48646a.f45261dt = m48651vf(vfVarM48646a.f45261dt, j);
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48657vf(int i, long j, long j2) {
            long j3 = m48646a(i).f45262t;
            return j3 == 0 || j + j3 < j2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m48649a(int i, long j, long j2) {
            long j3 = m48646a(i).f45261dt;
            return j3 == 0 || j + j3 < j2;
        }

        /* JADX INFO: renamed from: a */
        public void m48647a() {
            this.f45258a++;
        }

        /* JADX INFO: renamed from: t */
        public void m48650t() {
            this.f45258a--;
        }

        /* JADX INFO: renamed from: vf */
        public void m48656vf(AbstractC10042vf abstractC10042vf, AbstractC10042vf abstractC10042vf2, boolean z) {
            if (abstractC10042vf != null) {
                m48650t();
            }
            if (!z && this.f45258a == 0) {
                m48653vf();
            }
            if (abstractC10042vf2 != null) {
                m48647a();
            }
        }

        /* JADX INFO: renamed from: a */
        private vf m48646a(int i) {
            vf vfVar = this.f45259vf.get(i);
            if (vfVar != null) {
                return vfVar;
            }
            vf vfVar2 = new vf();
            this.f45259vf.put(i, vfVar2);
            return vfVar2;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$i */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1057})
    public static class C10031i {
        /* JADX INFO: renamed from: vf */
        public EdgeEffect m48640vf(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$jq */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNKONWN_ERROR})
    public class C10032jq extends AbstractC10040t {
        public C10032jq() {
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10040t
        /* JADX INFO: renamed from: vf */
        public void mo48642vf() {
            RecyclerView.this.m48466vf((String) null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f45167mg.f45223w = true;
            recyclerView.m48447t(true);
            if (RecyclerView.this.f45191w.m48974dt()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10040t
        /* JADX INFO: renamed from: vf */
        public void mo48643vf(int i, int i2, Object obj) {
            RecyclerView.this.m48466vf((String) null);
            if (RecyclerView.this.f45191w.m48983vf(i, i2, obj)) {
                m48641a();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48641a() {
            if (RecyclerView.f45131t) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f45159jq && recyclerView.f45139cz) {
                    C9302mj.m43963vf(recyclerView, recyclerView.f45150fo);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f45138cp = true;
            recyclerView2.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.RecyclerView$cp */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 2349})
    public class RunnableC10025cp implements Runnable {

        /* JADX INFO: renamed from: a */
        public Interpolator f45226a;

        /* JADX INFO: renamed from: dt */
        public int f45227dt;

        /* JADX INFO: renamed from: i */
        public int f45228i;

        /* JADX INFO: renamed from: mj */
        public boolean f45229mj;

        /* JADX INFO: renamed from: vf */
        public OverScroller f45231vf;

        /* JADX INFO: renamed from: w */
        public boolean f45232w;

        public RunnableC10025cp() {
            Interpolator interpolator = RecyclerView.f45130po;
            this.f45226a = interpolator;
            this.f45232w = false;
            this.f45229mj = false;
            this.f45231vf = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            if (RecyclerView.this.f45155h == null) {
                m48517a();
                return;
            }
            m48515t();
            RecyclerView.this.m48420dt();
            OverScroller overScroller = this.f45231vf;
            AbstractC10041tn abstractC10041tn = RecyclerView.this.f45155h.f45246l;
            if (overScroller.computeScrollOffset()) {
                int[] iArr = RecyclerView.this.f45181s;
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.f45227dt;
                int i7 = currY - this.f45228i;
                this.f45227dt = currX;
                this.f45228i = currY;
                if (RecyclerView.this.m48470vf(i6, i7, iArr, null, 1)) {
                    i6 -= iArr[0];
                    i7 -= iArr[1];
                }
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f45161ju != null) {
                    recyclerView.m48458vf(i6, i7, recyclerView.f45195xj);
                    int[] iArr2 = RecyclerView.this.f45195xj;
                    i2 = iArr2[0];
                    i = iArr2[1];
                    i3 = i6 - i2;
                    i4 = i7 - i;
                    if (abstractC10041tn != null && !abstractC10041tn.m48749w() && abstractC10041tn.m48740mj()) {
                        int iM48508dt = RecyclerView.this.f45167mg.m48508dt();
                        if (iM48508dt == 0) {
                            abstractC10041tn.m48739i();
                        } else {
                            if (abstractC10041tn.m48750y() >= iM48508dt) {
                                abstractC10041tn.m48741t(iM48508dt - 1);
                            }
                            abstractC10041tn.m48744vf(i6 - i3, i7 - i4);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                if (!RecyclerView.this.f45179qa.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m48446t(i6, i7);
                }
                if (!RecyclerView.this.m48468vf(i2, i, i3, i4, (int[]) null, 1) && (i3 != 0 || i4 != 0)) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i3 == currX) {
                        i5 = 0;
                        if (i4 == currY) {
                            currVelocity = 0;
                            if (RecyclerView.this.getOverScrollMode() != 2) {
                                RecyclerView.this.m48421dt(i5, currVelocity);
                            }
                            if ((i5 == 0 || i3 == currX || overScroller.getFinalX() == 0) && (currVelocity != 0 || i4 == currY || overScroller.getFinalY() == 0)) {
                                overScroller.abortAnimation();
                            }
                        } else {
                            if (i4 < 0) {
                                currVelocity = -currVelocity;
                            } else if (i4 <= 0) {
                            }
                            if (RecyclerView.this.getOverScrollMode() != 2) {
                            }
                            if (i5 == 0) {
                                overScroller.abortAnimation();
                            } else {
                                overScroller.abortAnimation();
                            }
                        }
                    } else {
                        if (i3 < 0) {
                            i5 = -currVelocity;
                        } else if (i3 > 0) {
                            i5 = currVelocity;
                        }
                        if (i4 == currY) {
                        }
                    }
                }
                if (i2 != 0 || i != 0) {
                    RecyclerView.this.m48480y(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = (i6 == 0 && i7 == 0) || (i6 != 0 && RecyclerView.this.f45155h.mo48592t() && i2 == i6) || (i7 != 0 && RecyclerView.this.f45155h.mo48557dt() && i == i7);
                if (overScroller.isFinished() || (!z && !RecyclerView.this.m48425g(1))) {
                    RecyclerView.this.setScrollState(0);
                    if (RecyclerView.f45125dt) {
                        RecyclerView.this.f45202yz.m48828vf();
                    }
                    RecyclerView.this.m48479y(1);
                } else {
                    m48519vf();
                    RecyclerView recyclerView2 = RecyclerView.this;
                    RunnableC10047dt runnableC10047dt = recyclerView2.f45186td;
                    if (runnableC10047dt != null) {
                        runnableC10047dt.m48825vf(recyclerView2, i6, i7);
                    }
                }
            }
            if (abstractC10041tn != null) {
                if (abstractC10041tn.m48749w()) {
                    abstractC10041tn.m48744vf(0, 0);
                }
                if (!this.f45229mj) {
                    abstractC10041tn.m48739i();
                }
            }
            m48514dt();
        }

        /* JADX INFO: renamed from: t */
        private void m48515t() {
            this.f45229mj = false;
            this.f45232w = true;
        }

        /* JADX INFO: renamed from: dt */
        private void m48514dt() {
            this.f45232w = false;
            if (this.f45229mj) {
                m48519vf();
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48519vf() {
            if (this.f45232w) {
                this.f45229mj = true;
            } else {
                RecyclerView.this.removeCallbacks(this);
                C9302mj.m43963vf(RecyclerView.this, this);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m48520vf(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f45228i = 0;
            this.f45227dt = 0;
            this.f45231vf.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m48519vf();
        }

        /* JADX INFO: renamed from: a */
        public void m48518a(int i, int i2) {
            m48522vf(i, i2, 0, 0);
        }

        /* JADX INFO: renamed from: vf */
        public void m48522vf(int i, int i2, int i3, int i4) {
            m48521vf(i, i2, m48513a(i, i2, i3, i4));
        }

        /* JADX INFO: renamed from: vf */
        private float m48516vf(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* JADX INFO: renamed from: a */
        private int m48513a(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fM48516vf = f2 + (m48516vf(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fM48516vf / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        /* JADX INFO: renamed from: vf */
        public void m48521vf(int i, int i2, int i3) {
            m48523vf(i, i2, i3, RecyclerView.f45130po);
        }

        /* JADX INFO: renamed from: vf */
        public void m48524vf(int i, int i2, Interpolator interpolator) {
            int iM48513a = m48513a(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.f45130po;
            }
            m48523vf(i, i2, iM48513a, interpolator);
        }

        /* JADX INFO: renamed from: vf */
        public void m48523vf(int i, int i2, int i3, Interpolator interpolator) {
            if (this.f45226a != interpolator) {
                this.f45226a = interpolator;
                this.f45231vf = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.f45228i = 0;
            this.f45227dt = 0;
            this.f45231vf.startScroll(0, 0, i, i2, i3);
            m48519vf();
        }

        /* JADX INFO: renamed from: a */
        public void m48517a() {
            RecyclerView.this.removeCallbacks(this);
            this.f45231vf.abortAnimation();
        }
    }
}
