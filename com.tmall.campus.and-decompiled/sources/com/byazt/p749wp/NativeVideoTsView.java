package com.byazt.p749wp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7091lg;
import com.byazt.p271az.C7104ox;
import com.byazt.p334dt.C7555a;
import com.byazt.p349el.C7646t;
import com.byazt.p370fm.NativeExpressVideoView;
import com.byazt.p391gm.C7993i;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8075y;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8567dt;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9411r;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p767xh.C10726dt;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p797yu.GifView;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11138qa;
import com.byazt.p818zo.C11152cz;
import com.byazt.p823zt.C11192a;
import com.byazt.swg.C10068vf;
import com.byazt.wwl.C10582vf;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.xtd.TTViewStub;
import com.byazt.yvs.C11012y;
import com.google.android.material.badge.BadgeDrawable;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 82, 2485})
public class NativeVideoTsView extends FrameLayout implements InterfaceC8551t.vf, InterfaceC9804fj.vf, C10493dt.vf {

    /* JADX INFO: renamed from: a */
    public boolean f47688a;

    /* JADX INFO: renamed from: ab */
    public boolean f47689ab;

    /* JADX INFO: renamed from: au */
    public boolean f47690au;

    /* JADX INFO: renamed from: b */
    public InterfaceC10751t f47691b;

    /* JADX INFO: renamed from: bp */
    public boolean f47692bp;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f47693c;

    /* JADX INFO: renamed from: cp */
    public boolean f47694cp;

    /* JADX INFO: renamed from: cz */
    public AtomicBoolean f47695cz;

    /* JADX INFO: renamed from: dd */
    public boolean f47696dd;

    /* JADX INFO: renamed from: dg */
    public AtomicBoolean f47697dg;

    /* JADX INFO: renamed from: dt */
    public C7088k f47698dt;

    /* JADX INFO: renamed from: e */
    public boolean f47699e;

    /* JADX INFO: renamed from: em */
    public View.OnAttachStateChangeListener f47700em;

    /* JADX INFO: renamed from: f */
    public int f47701f;

    /* JADX INFO: renamed from: fj */
    public InterfaceC8551t.t f47702fj;

    /* JADX INFO: renamed from: fo */
    public RelativeLayout f47703fo;

    /* JADX INFO: renamed from: g */
    public boolean f47704g;

    /* JADX INFO: renamed from: gn */
    public final HandlerC8813gn f47705gn;

    /* JADX INFO: renamed from: h */
    public boolean f47706h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8551t f47707i;

    /* JADX INFO: renamed from: if */
    public ViewGroup f47708if;

    /* JADX INFO: renamed from: jq */
    public boolean f47709jq;

    /* JADX INFO: renamed from: jr */
    public InterfaceC8722mj f47710jr;

    /* JADX INFO: renamed from: ju */
    public ImageView f47711ju;

    /* JADX INFO: renamed from: k */
    public boolean f47712k;

    /* JADX INFO: renamed from: l */
    public ImageView f47713l;

    /* JADX INFO: renamed from: lg */
    public String f47714lg;

    /* JADX INFO: renamed from: m */
    public boolean f47715m;

    /* JADX INFO: renamed from: mg */
    public long f47716mg;

    /* JADX INFO: renamed from: mj */
    public FrameLayout f47717mj;

    /* JADX INFO: renamed from: mp */
    public int f47718mp;

    /* JADX INFO: renamed from: n */
    public boolean f47719n;

    /* JADX INFO: renamed from: o */
    public RunnableC10488a f47720o;

    /* JADX INFO: renamed from: oi */
    public C10490t f47721oi;

    /* JADX INFO: renamed from: ot */
    public String f47722ot;

    /* JADX INFO: renamed from: p */
    public boolean f47723p;

    /* JADX INFO: renamed from: po */
    public boolean f47724po;

    /* JADX INFO: renamed from: pw */
    public boolean f47725pw;

    /* JADX INFO: renamed from: qa */
    public int f47726qa;

    /* JADX INFO: renamed from: r */
    public TTViewStub f47727r;

    /* JADX INFO: renamed from: s */
    public long f47728s;

    /* JADX INFO: renamed from: sh */
    public ViewTreeObserver.OnGlobalLayoutListener f47729sh;

    /* JADX INFO: renamed from: t */
    public final Context f47730t;

    /* JADX INFO: renamed from: tc */
    public volatile boolean f47731tc;

    /* JADX INFO: renamed from: td */
    public NativeExpressVideoView f47732td;

    /* JADX INFO: renamed from: tn */
    public InterfaceC10489dt f47733tn;

    /* JADX INFO: renamed from: u */
    public boolean f47734u;

    /* JADX INFO: renamed from: vf */
    public boolean f47735vf;

    /* JADX INFO: renamed from: w */
    public ViewGroup f47736w;

    /* JADX INFO: renamed from: ww */
    public boolean f47737ww;

    /* JADX INFO: renamed from: xj */
    public long f47738xj;

    /* JADX INFO: renamed from: xp */
    public boolean f47739xp;

    /* JADX INFO: renamed from: y */
    public boolean f47740y;

    /* JADX INFO: renamed from: yq */
    public ViewTreeObserver f47741yq;

    /* JADX INFO: renamed from: yz */
    public boolean f47742yz;

    /* JADX INFO: renamed from: z */
    public ImageView f47743z;

    /* JADX INFO: renamed from: com.byazt.wp.NativeVideoTsView$dt */
    public interface InterfaceC10489dt {
        /* JADX INFO: renamed from: vf */
        void mo32408vf(boolean z, long j, long j2, long j3, boolean z2, boolean z3);
    }

    /* JADX INFO: renamed from: com.byazt.wp.NativeVideoTsView$vf */
    public interface InterfaceC10491vf {
        /* JADX INFO: renamed from: vf */
        void mo32407vf(View view, int i);
    }

    public void setNativeRenderAd(boolean z) {
        this.f47690au = z;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m51136fo() {
        return this.f47690au;
    }

    public void setEasyPlayableEventSender(InterfaceC8722mj interfaceC8722mj) {
        this.f47710jr = interfaceC8722mj;
    }

    public void setDrawVideoListener(C10068vf c10068vf) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            ((C10493dt) interfaceC8551t).m51311vf(c10068vf);
        }
    }

    public void setAdCreativeClickListener(InterfaceC10491vf interfaceC10491vf) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            ((C10493dt) interfaceC8551t).m51312vf(interfaceC10491vf);
        }
    }

    public void setVideoAdClickListenerTTNativeAd(AbstractC9901ju abstractC9901ju) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            ((C10493dt) interfaceC8551t).m51310vf(abstractC9901ju);
        }
    }

    public void setControllerStatusCallBack(InterfaceC10489dt interfaceC10489dt) {
        this.f47733tn = interfaceC10489dt;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.vf
    /* JADX INFO: renamed from: vf */
    public void mo39434vf(long j, int i) {
        this.f47734u = true;
        InterfaceC8551t.t tVar = this.f47702fj;
        if (tVar != null) {
            tVar.onVideoComplete();
        }
    }

    /* JADX INFO: renamed from: y */
    private void m51129y() {
        mo39434vf(0L, 0);
        this.f47702fj = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo39432a(long j, int i) {
        this.f47723p = true;
    }

    public boolean getVideoError() {
        return this.f47723p;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.vf
    /* JADX INFO: renamed from: vf */
    public void mo39433vf() {
        if (this.f47702fj == null || !m51116pw()) {
            return;
        }
        this.f47702fj.onVideoComplete();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.vf
    /* JADX INFO: renamed from: vf */
    public void mo39435vf(long j, long j2) {
        InterfaceC8551t interfaceC8551t;
        if (j != j2) {
            this.f47734u = false;
        }
        InterfaceC8551t.t tVar = this.f47702fj;
        if (tVar != null) {
            tVar.onProgressUpdate(j, j2);
        }
        if (m51120td() || (interfaceC8551t = this.f47707i) == null) {
            return;
        }
        interfaceC8551t.mo34045w();
    }

    public NativeVideoTsView(Context context, C7088k c7088k) {
        this(context, c7088k, false, false);
    }

    public NativeVideoTsView(Context context) {
        this(context, null, false, false);
    }

    public NativeVideoTsView(Context context, C7088k c7088k, boolean z, boolean z2) {
        this(context, c7088k, z, z2, C7555a.AD_TAG_FEED, false, false);
    }

    public NativeVideoTsView(Context context, C7088k c7088k, String str, boolean z, boolean z2) {
        this(context, c7088k, false, false, str, z, z2);
    }

    public NativeVideoTsView(Context context, C7088k c7088k, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        super(context);
        this.f47735vf = true;
        this.f47740y = true;
        this.f47688a = false;
        this.f47694cp = false;
        this.f47723p = false;
        this.f47699e = false;
        this.f47725pw = true;
        this.f47737ww = false;
        this.f47706h = true;
        this.f47714lg = C7555a.AD_TAG_FEED;
        this.f47726qa = 50;
        this.f47742yz = true;
        this.f47695cz = new AtomicBoolean(false);
        this.f47719n = false;
        this.f47709jq = false;
        this.f47728s = 50L;
        this.f47738xj = 500L;
        this.f47724po = true;
        this.f47689ab = false;
        this.f47715m = true;
        this.f47712k = true;
        this.f47734u = false;
        this.f47693c = new AtomicBoolean(false);
        this.f47696dd = true;
        this.f47731tc = false;
        this.f47697dg = new AtomicBoolean(false);
        this.f47714lg = str;
        this.f47730t = context;
        this.f47698dt = c7088k;
        this.f47688a = z;
        this.f47737ww = z2;
        this.f47699e = z3;
        this.f47725pw = z4;
        this.f47705gn = new HandlerC8813gn(C8075y.m36199a(), this);
        setContentDescription("NativeVideoAdView");
        mo51102mj();
        m51114ot();
        C8075y.m36200a(new Runnable() { // from class: com.byazt.wp.NativeVideoTsView.1
            @Override // java.lang.Runnable
            public void run() {
                if (NativeVideoTsView.this.f47691b == null) {
                    NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                    nativeVideoTsView.f47691b = nativeVideoTsView.getKvCache();
                }
            }
        });
    }

    public void setEnableBlur(boolean z) {
        this.f47704g = z;
    }

    public void setMaterialMeta(C7088k c7088k) {
        this.f47698dt = c7088k;
    }

    /* JADX INFO: renamed from: mj */
    public void mo51102mj() {
        C7088k c7088k = this.f47698dt;
        if (c7088k == null) {
            return;
        }
        int iM52411w = C9390c.m44357a().m52411w(C11136po.m54514l(c7088k));
        if (iM52411w == 1) {
            this.f47735vf = C8816jq.m41017dt(this.f47730t);
        } else if (iM52411w == 2) {
            this.f47735vf = C8816jq.m41018i(this.f47730t) || C8816jq.m41017dt(this.f47730t) || C8816jq.m41023w(this.f47730t) || C8816jq.m41020t(C9390c.getContext()) == 1;
        } else if (iM52411w == 3) {
            this.f47735vf = false;
        } else if (iM52411w == 4) {
            this.f47709jq = true;
        } else if (iM52411w == 5) {
            this.f47735vf = C8816jq.m41017dt(this.f47730t) || C8816jq.m41023w(this.f47730t);
        }
        if (!this.f47688a) {
            this.f47740y = this.f47698dt.m28388sz() == 1;
        } else {
            this.f47740y = false;
        }
        if ("splash_ad".equals(this.f47714lg)) {
            this.f47735vf = true;
            this.f47740y = true;
        }
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34008dt(this.f47735vf);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m51152z();
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: z */
    public void m51152z() {
        InterfaceC10489dt interfaceC10489dt;
        InterfaceC8551t interfaceC8551t;
        if (this.f47688a || (interfaceC10489dt = this.f47733tn) == null || (interfaceC8551t = this.f47707i) == null) {
            return;
        }
        interfaceC10489dt.mo32408vf(interfaceC8551t.mo33182c(), this.f47707i.mo33190h(), this.f47707i.mo33190h() + this.f47707i.mo33193l(), this.f47707i.mo33219z(), this.f47735vf, this.f47740y);
    }

    /* JADX INFO: renamed from: vf */
    private View m51121vf(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(2114387848);
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.f47736w = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(2114387756);
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.f47717mj = frameLayout2;
        TTViewStub tTViewStub = new TTViewStub(context, new C7993i());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387607);
        tTViewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(tTViewStub);
        this.f47727r = tTViewStub;
        return frameLayout;
    }

    /* JADX INFO: renamed from: ot */
    private void m51114ot() {
        addView(m51121vf(this.f47730t));
        mo50398H_();
    }

    /* JADX INFO: renamed from: vf */
    public void m51149vf(final ImageView imageView, String str) {
        if (imageView == null || !C10582vf.m51642vf(this.f47698dt) || C10582vf.m51635mj(this.f47698dt)) {
            return;
        }
        C8661a.m40084vf(str).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wp.NativeVideoTsView.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                Bitmap result;
                if (interfaceC10800qa == null || (result = interfaceC10800qa.getResult()) == null) {
                    return;
                }
                final Bitmap bitmapM54927vf = C11192a.m54927vf(NativeVideoTsView.this.f47730t, result, 25);
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.wp.NativeVideoTsView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (bitmapM54927vf != null) {
                            imageView.setBackground(new BitmapDrawable(bitmapM54927vf));
                        }
                    }
                });
            }
        }, 4);
    }

    /* JADX INFO: renamed from: l */
    public void m51141l() {
        TTViewStub tTViewStub;
        if (m51116pw() || this.f47730t == null || (tTViewStub = this.f47727r) == null || tTViewStub.getParent() == null || this.f47698dt == null || this.f47703fo != null) {
            return;
        }
        if (this.f47727r.getParent() != null && (this.f47727r.getParent() instanceof ViewGroup)) {
            this.f47703fo = (RelativeLayout) this.f47727r.m52988vf();
        }
        this.f47743z = (ImageView) findViewById(2114387954);
        ImageView imageView = (ImageView) findViewById(2114387847);
        this.f47711ju = imageView;
        if (this.f47706h) {
            C11112ab.m54270vf((View) imageView, 0);
        }
        if (!TextUtils.isEmpty(C7104ox.m28709a(this.f47698dt))) {
            C8661a.m40084vf(C7104ox.m28709a(this.f47698dt)).mo35633to(this.f47743z);
            m51149vf(this.f47743z, C7104ox.m28709a(this.f47698dt));
        }
        m51107cp();
    }

    /* JADX INFO: renamed from: vf */
    public void m51150vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f47727r.getParent() != null && (this.f47727r.getParent() instanceof ViewGroup)) {
            this.f47703fo = (RelativeLayout) this.f47727r.m52988vf();
        }
        ImageView imageView = (ImageView) findViewById(2114387954);
        this.f47743z = imageView;
        imageView.setImageDrawable(null);
        this.f47711ju = (ImageView) findViewById(2114387847);
        C8661a.m40084vf(str).mo35633to(this.f47743z);
        m51149vf(this.f47743z, str);
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51105a(int i, int i2) {
        if (m51134cz()) {
            return;
        }
        C7088k c7088k = this.f47698dt;
        C7091lg c7091lgM28369ri = c7088k == null ? null : c7088k.m28369ri();
        if (c7091lgM28369ri != null && i2 > 0) {
            if (!c7091lgM28369ri.m28562y()) {
                C8567dt.m39482vf(this.f47698dt, this.f47714lg, 1);
                return;
            }
            this.f47718mp = i;
            this.f47701f = i2;
            if (this.f47721oi == null) {
                this.f47721oi = new C10490t(c7091lgM28369ri, this.f47736w, this.f47698dt, this.f47714lg, i, i2);
            }
            C8661a.m40084vf(c7091lgM28369ri.m28553i()).type(3).config(Bitmap.Config.RGB_565).mo35634to(this.f47721oi);
        }
    }

    /* JADX INFO: renamed from: com.byazt.wp.NativeVideoTsView$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 82, 982})
    public static class C10490t implements InterfaceC10782e {

        /* JADX INFO: renamed from: a */
        public WeakReference<ViewGroup> f47759a;

        /* JADX INFO: renamed from: dt */
        public C7088k f47760dt;

        /* JADX INFO: renamed from: i */
        public String f47761i;

        /* JADX INFO: renamed from: mj */
        public int f47762mj;

        /* JADX INFO: renamed from: t */
        public WeakReference<GifView> f47763t = new WeakReference<>(null);

        /* JADX INFO: renamed from: vf */
        public C7091lg f47764vf;

        /* JADX INFO: renamed from: w */
        public int f47765w;

        public C10490t(C7091lg c7091lg, ViewGroup viewGroup, C7088k c7088k, String str, int i, int i2) {
            this.f47764vf = c7091lg;
            this.f47759a = new WeakReference<>(viewGroup);
            this.f47760dt = c7088k;
            this.f47761i = str;
            this.f47765w = i;
            this.f47762mj = i2;
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(final InterfaceC10800qa interfaceC10800qa) {
            try {
                ViewGroup viewGroup = this.f47759a.get();
                if (viewGroup == null) {
                    return;
                }
                viewGroup.postDelayed(new Runnable() { // from class: com.byazt.wp.NativeVideoTsView.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewGroup viewGroup2 = (ViewGroup) C10490t.this.f47759a.get();
                            if (viewGroup2 == null) {
                                return;
                            }
                            Context context = viewGroup2.getContext();
                            C10490t c10490t = C10490t.this;
                            c10490t.m51158vf(context, c10490t.f47764vf, interfaceC10800qa, viewGroup2);
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }, 100L);
            } catch (Exception e) {
                onFailed(1002, "", e);
            }
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(int i, String str, Throwable th) {
            C8826qa.m41125dt("copflg", "fail: ".concat(String.valueOf(str)));
            GifView gifView = this.f47763t.get();
            if (gifView != null) {
                gifView.setVisibility(8);
            }
            C8567dt.m39482vf(this.f47760dt, this.f47761i, 2);
        }

        /* JADX INFO: renamed from: vf */
        private int m51155vf() {
            if (this.f47764vf.m28561w() > 0.0d) {
                return (int) (((double) this.f47762mj) * this.f47764vf.m28561w());
            }
            return this.f47762mj / 2;
        }

        /* JADX INFO: renamed from: vf */
        private void m51157vf(Context context, FrameLayout.LayoutParams layoutParams, int i) {
            if (this.f47764vf.m28555t() == 2) {
                layoutParams.gravity = BadgeDrawable.BOTTOM_END;
                layoutParams.rightMargin = i;
                layoutParams.bottomMargin = i;
            } else {
                layoutParams.gravity = BadgeDrawable.TOP_START;
                layoutParams.leftMargin = i;
                layoutParams.topMargin = C11112ab.m54256t(context, 19.0f);
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m51161vf(Object obj, InterfaceC10800qa interfaceC10800qa, GifView gifView) {
            if (obj instanceof byte[]) {
                if (interfaceC10800qa.isGif()) {
                    gifView.m53632vf((byte[]) obj, false);
                    gifView.setRepeatConfig(false);
                } else {
                    gifView.setImageDrawable(C11138qa.m54612vf((byte[]) obj, 0));
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m51160vf(GifView gifView) {
            if (gifView == null || gifView.getParent() == null) {
                return;
            }
            ((ViewGroup) gifView.getParent()).removeView(gifView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m51158vf(Context context, C7091lg c7091lg, InterfaceC10800qa interfaceC10800qa, ViewGroup viewGroup) {
            FrameLayout.LayoutParams layoutParams;
            GifView gifView = new GifView(context);
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            int iM54256t = C11112ab.m54256t(context, 12.0f);
            this.f47765w = viewGroup.getWidth() <= 0 ? this.f47765w : viewGroup.getWidth();
            this.f47762mj = viewGroup.getHeight() <= 0 ? this.f47762mj : viewGroup.getHeight();
            int iM51155vf = m51155vf();
            if (c7091lg.m28557vf() == 3) {
                if (iM51155vf > C11112ab.m54256t(context, 88.0f)) {
                    iM51155vf = C11112ab.m54256t(context, 88.0f);
                }
            } else if (c7091lg.m28557vf() == 4 && iM51155vf > C11112ab.m54256t(context, 178.0f)) {
                iM51155vf = C11112ab.m54256t(context, 178.0f);
            }
            int i = this.f47765w - iM54256t;
            int iM28554mj = (int) (((double) iM51155vf) * c7091lg.m28554mj());
            if (iM28554mj > i && iM28554mj > 0 && i > 0) {
                layoutParams = new FrameLayout.LayoutParams(i, -2);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, iM51155vf);
            }
            m51157vf(context, layoutParams, iM54256t);
            gifView.setVisibility(0);
            m51161vf(interfaceC10800qa.getResult(), interfaceC10800qa, gifView);
            m51160vf(this.f47763t.get());
            viewGroup.addView(gifView, layoutParams);
            this.f47763t = new WeakReference<>(gifView);
            C8567dt.m39482vf(this.f47760dt, this.f47761i, 0);
        }
    }

    /* JADX INFO: renamed from: cp */
    private void m51107cp() {
        if (!(this instanceof NativeDrawVideoTsView) || this.f47695cz.get() || C9420y.m44864qa().m44891f() == null) {
            return;
        }
        this.f47711ju.setImageBitmap(C9420y.m44864qa().m44891f());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f47711ju.getLayoutParams();
        int iM54256t = C11112ab.m54256t(getContext(), this.f47726qa);
        layoutParams.width = iM54256t;
        layoutParams.height = iM54256t;
        this.f47711ju.setLayoutParams(layoutParams);
        this.f47695cz.set(true);
    }

    /* JADX INFO: renamed from: H_ */
    public void mo50398H_() {
        this.f47707i = mo34363vf(this.f47730t, this.f47717mj, this.f47698dt, this.f47714lg, !m51134cz(), this.f47699e, this.f47725pw);
        m51109e();
        this.f47700em = new View.OnAttachStateChangeListener() { // from class: com.byazt.wp.NativeVideoTsView.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                nativeVideoTsView.f47741yq = nativeVideoTsView.f47736w.getViewTreeObserver();
                if (NativeVideoTsView.this.f47741yq == null || NativeVideoTsView.this.f47729sh == null) {
                    return;
                }
                NativeVideoTsView.this.f47741yq.addOnGlobalLayoutListener(NativeVideoTsView.this.f47729sh);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                NativeVideoTsView.this.m51115p();
            }
        };
        this.f47729sh = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.wp.NativeVideoTsView.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = NativeVideoTsView.this.f47736w.getWidth();
                int height = NativeVideoTsView.this.f47736w.getHeight();
                ((C10493dt) NativeVideoTsView.this.f47707i).mo51307vf(width, height);
                NativeVideoTsView.this.m51115p();
                NativeVideoTsView.this.m51105a(width, height);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m51115p() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        ViewTreeObserver viewTreeObserver = this.f47741yq;
        if (viewTreeObserver == null || (onGlobalLayoutListener = this.f47729sh) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8551t mo34363vf(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        return new C10493dt(context, viewGroup, c7088k, str, z, z2, z3);
    }

    public void setVideoAdLoadListener(InterfaceC8551t.dt dtVar) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34039vf(dtVar);
        }
    }

    public void setNativeVideoAdListener(InterfaceC8551t.vf vfVar) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34040vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo50405vf(long j, boolean z, boolean z2) {
        boolean zM51151vf = false;
        this.f47736w.setVisibility(0);
        if (this.f47707i == null) {
            this.f47707i = new C10493dt(this.f47730t, this.f47717mj, this.f47698dt, this.f47714lg, this.f47699e, this.f47725pw);
            m51109e();
        }
        this.f47716mg = j;
        if (m51134cz()) {
            this.f47707i.mo33214vf(false);
            if (C7104ox.m28719lg(this.f47698dt) != null) {
                C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
                c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
                c8196wM28724vf.setWidth(this.f47736w.getWidth());
                c8196wM28724vf.setHeight(this.f47736w.getHeight());
                c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
                c8196wM28724vf.setCurrent(j);
                c8196wM28724vf.setQuiet(m51143qa());
                if (z2) {
                    this.f47707i.mo33999a(c8196wM28724vf);
                    return true;
                }
                zM51151vf = m51151vf(c8196wM28724vf);
            }
            if (((j > 0 && !z && !z2) || (j > 0 && z && !this.f47737ww)) && (this.f47707i instanceof AbstractC7655vf)) {
                C11152cz.vf vfVar = new C11152cz.vf();
                vfVar.m54757vf(this.f47707i.mo33219z());
                vfVar.m54753t(this.f47707i.mo33190h());
                vfVar.m54737a(this.f47707i.mo33193l());
                InterfaceC8551t interfaceC8551t = this.f47707i;
                ((AbstractC7655vf) interfaceC8551t).m33176a(interfaceC8551t.mo33192jq(), vfVar);
            }
            return zM51151vf;
        }
        if (m51140ju() || this.f47704g) {
            m51148vf(this.f47730t, 25, C7104ox.m28709a(this.f47698dt));
        }
        return true;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m51140ju() {
        C7088k c7088k = this.f47698dt;
        return c7088k != null && c7088k.m28383sm() == 4 && C7084if.m28061vf(this.f47698dt) == 1 && !TextUtils.equals("draw_ad", this.f47714lg);
    }

    /* JADX INFO: renamed from: e */
    private void m51109e() {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null) {
            return;
        }
        interfaceC8551t.mo34008dt(this.f47735vf);
        ((C10493dt) this.f47707i).m51313vf((C10493dt.vf) this);
        this.f47707i.mo34040vf(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onAttachedToWindow();
        if (this.f47715m) {
            ViewGroup viewGroup = this.f47736w;
            if (viewGroup != null && (onAttachStateChangeListener = this.f47700em) != null) {
                viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            mo50401dt();
            C11012y.m53799vf(this);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f47715m) {
            mo50401dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void mo50401dt() {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null) {
            mo50398H_();
        } else if ((interfaceC8551t instanceof C10493dt) && !m51134cz()) {
            ((C10493dt) this.f47707i).m51301f();
        }
        if (this.f47707i == null || !this.f47693c.get()) {
            return;
        }
        this.f47693c.set(false);
        mo51102mj();
        if (m51142lg()) {
            ImageView imageView = this.f47713l;
            if (imageView != null) {
                C11112ab.m54270vf((View) imageView, 8);
            }
            if (C7104ox.m28719lg(this.f47698dt) != null) {
                C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
                c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
                c8196wM28724vf.setWidth(this.f47736w.getWidth());
                c8196wM28724vf.setHeight(this.f47736w.getHeight());
                c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
                c8196wM28724vf.setCurrent(0L);
                c8196wM28724vf.setAudio(C8070l.m36175vf(this.f47698dt));
                c8196wM28724vf.setQuiet(m51143qa());
                if (m51116pw()) {
                    String splashCacheDir = C8076z.m36216vf(0).getSplashCacheDir();
                    if (this.f47698dt.m28254ja()) {
                        splashCacheDir = C8076z.m36217vf();
                    }
                    c8196wM28724vf.setCacheParentDir(splashCacheDir);
                }
                m51151vf(c8196wM28724vf);
                this.f47707i.mo33204t(false);
                return;
            }
            C8826qa.m41125dt("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        if (this.f47707i.mo33182c()) {
            m51135dt(true);
            return;
        }
        C8826qa.m41136vf("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
        m51141l();
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    /* JADX INFO: renamed from: pw */
    private boolean m51116pw() {
        return TextUtils.equals(this.f47714lg, "splash_ad") || TextUtils.equals(this.f47714lg, "cache_splash_ad");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onDetachedFromWindow();
        ViewGroup viewGroup = this.f47736w;
        if (viewGroup != null && (onAttachStateChangeListener = this.f47700em) != null) {
            viewGroup.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        mo50402i();
        this.f47721oi = null;
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        mo50402i();
    }

    /* JADX INFO: renamed from: i */
    public void mo50402i() {
        this.f47733tn = null;
        m51139jq();
        m51138h();
    }

    /* JADX INFO: renamed from: h */
    public void m51138h() {
        if (!this.f47693c.get()) {
            this.f47693c.set(true);
            if (this.f47707i != null) {
                HandlerC8813gn handlerC8813gn = this.f47705gn;
                if (handlerC8813gn != null) {
                    handlerC8813gn.removeCallbacksAndMessages(null);
                }
                this.f47707i.mo34043vf(true, 3);
            }
        }
        this.f47697dg.set(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            m51138h();
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 1) {
            return;
        }
        m51127ww();
    }

    public void setNativeExpressVideoView(NativeExpressVideoView nativeExpressVideoView) {
        this.f47732td = nativeExpressVideoView;
    }

    /* JADX INFO: renamed from: ww */
    private void m51127ww() {
        boolean zM51120td = m51120td();
        if (this.f47731tc && zM51120td) {
            InterfaceC8551t interfaceC8551t = this.f47707i;
            if (interfaceC8551t instanceof C10493dt) {
                ((C10493dt) interfaceC8551t).m33194mg();
            }
            this.f47731tc = false;
        } else {
            if (this.f47720o == null) {
                this.f47720o = new RunnableC10488a();
            } else {
                C8811fo.m40998a().removeCallbacks(this.f47720o);
            }
            this.f47720o.m51153vf(zM51120td);
            C8811fo.m40998a().post(this.f47720o);
        }
        this.f47705gn.sendEmptyMessageDelayed(1, this.f47728s);
    }

    /* JADX INFO: renamed from: td */
    private boolean m51120td() {
        View view;
        if (!C8070l.m36175vf(this.f47698dt)) {
            view = this;
        } else if (C7084if.m28061vf(this.f47698dt) == 2) {
            view = this.f47732td;
        } else {
            ViewParent parent = getParent();
            view = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        }
        return C9411r.m44710a(view, C7646t.m33134vf().m33145vf(50, this.f47698dt), 5);
    }

    /* JADX INFO: renamed from: yz */
    private boolean m51130yz() {
        if (m51134cz()) {
            return false;
        }
        if (this.f47691b == null) {
            this.f47691b = getKvCache();
        }
        return this.f47691b.get("key_video_is_from_detail_page", false) || this.f47691b.get("key_video_isfromvideodetailpage", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC10751t getKvCache() {
        C7088k c7088k = this.f47698dt;
        return C10726dt.m52709vf(c7088k == null ? null : c7088k.m28184el(), "sp_multi_native_video_data");
    }

    /* JADX INFO: renamed from: mg */
    private void m51112mg() {
        if (m51134cz()) {
            return;
        }
        if (this.f47691b == null) {
            this.f47691b = getKvCache();
        }
        this.f47691b.put("key_video_isfromvideodetailpage", false);
        this.f47691b.put("key_video_is_from_detail_page", false);
    }

    /* JADX INFO: renamed from: t */
    public void m51144t(boolean z) {
        InterfaceC8722mj interfaceC8722mj = this.f47710jr;
        if (interfaceC8722mj != null) {
            interfaceC8722mj.mo38868vf(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51106a(boolean z) {
        if (this.f47734u || this.f47694cp == z) {
            return;
        }
        if (!z) {
            C8811fo.m40998a().removeCallbacks(this.f47720o);
        }
        this.f47694cp = z;
        m51144t(z);
        if (this.f47698dt == null || this.f47707i == null) {
            return;
        }
        boolean zM51130yz = m51130yz();
        m51112mg();
        if (zM51130yz && this.f47707i.mo33182c()) {
            m51135dt(true);
            m51129y();
            return;
        }
        if (z && !this.f47707i.mo33182c() && !this.f47707i.mo33197qa()) {
            if (this.f47707i.mo33183cz() != null && this.f47707i.mo33183cz().isPaused()) {
                if (this.f47735vf) {
                    if ("ALP-AL00".equals(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDeviceModel())) {
                        this.f47707i.mo34047y();
                    } else {
                        ((C10493dt) this.f47707i).m51314w(zM51130yz);
                    }
                    InterfaceC8551t.t tVar = this.f47702fj;
                    if (tVar != null) {
                        tVar.onVideoAdContinuePlay();
                        return;
                    }
                    return;
                }
                this.f47694cp = false;
                return;
            }
            if (this.f47735vf && this.f47707i.mo33183cz() == null) {
                if (!this.f47693c.get()) {
                    this.f47693c.set(true);
                }
                this.f47697dg.set(false);
                mo50401dt();
                return;
            }
            return;
        }
        if (this.f47707i.mo33183cz() == null || !this.f47707i.mo33183cz().isPlaying()) {
            return;
        }
        this.f47707i.mo34045w();
        InterfaceC8551t.t tVar2 = this.f47702fj;
        if (tVar2 != null) {
            tVar2.onVideoAdPaused();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        InterfaceC8551t interfaceC8551t;
        InterfaceC8551t interfaceC8551t2;
        InterfaceC8551t interfaceC8551t3;
        InterfaceC8551t interfaceC8551t4;
        super.onWindowFocusChanged(z);
        if (this.f47715m) {
            this.f47724po = z;
            m51113n();
            if (m51130yz() && (interfaceC8551t4 = this.f47707i) != null && interfaceC8551t4.mo33182c()) {
                m51112mg();
                C11112ab.m54270vf((View) this.f47703fo, 8);
                m51135dt(true);
                m51129y();
                return;
            }
            mo51102mj();
            if (m51134cz() || !m51142lg() || (interfaceC8551t2 = this.f47707i) == null || interfaceC8551t2.mo33197qa()) {
                if (m51142lg()) {
                    return;
                }
                if (!z && (interfaceC8551t = this.f47707i) != null && interfaceC8551t.mo33183cz() != null && this.f47707i.mo33183cz().isPlaying()) {
                    this.f47705gn.removeMessages(1);
                    m51106a(false);
                    return;
                } else {
                    if (z) {
                        this.f47705gn.obtainMessage(1).sendToTarget();
                        return;
                    }
                    return;
                }
            }
            if (this.f47705gn != null) {
                if (z && (interfaceC8551t3 = this.f47707i) != null && !interfaceC8551t3.mo33182c()) {
                    this.f47705gn.obtainMessage(1).sendToTarget();
                } else {
                    this.f47705gn.removeMessages(1);
                    m51106a(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: gn */
    private void m51110gn() {
        if (this.f47708if == null) {
            return;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipChildren(false);
                if (viewGroup.hashCode() == this.f47708if.hashCode()) {
                    this.f47708if.hashCode();
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        InterfaceC8551t interfaceC8551t;
        InterfaceC8551t interfaceC8551t2;
        InterfaceC8551t interfaceC8551t3;
        super.onWindowVisibilityChanged(i);
        if (this.f47715m) {
            m51110gn();
            m51113n();
            if (this.f47696dd) {
                this.f47696dd = i == 0;
            }
            if (m51130yz() && (interfaceC8551t3 = this.f47707i) != null && interfaceC8551t3.mo33182c()) {
                m51112mg();
                C11112ab.m54270vf((View) this.f47703fo, 8);
                m51135dt(true);
                m51129y();
                return;
            }
            mo51102mj();
            if (m51134cz() || !m51142lg() || (interfaceC8551t = this.f47707i) == null || interfaceC8551t.mo33197qa() || this.f47698dt == null) {
                return;
            }
            boolean zM44710a = C9411r.m44710a(this, C7646t.m33134vf().m33145vf(20, this.f47698dt), 5);
            isShown();
            if (!this.f47742yz || C7104ox.m28719lg(this.f47698dt) == null || !zM44710a) {
                try {
                    StringBuilder sb = new StringBuilder("onWindowVisibilityChanged materialMeta.getVideo() is null ");
                    sb.append(this.f47703fo == null);
                    sb.append(TextNode.PADDING_TEXT);
                    sb.append(this.f47696dd);
                    sb.append(TextNode.PADDING_TEXT);
                    sb.append(hashCode());
                    C8826qa.m41125dt("NativeVideoAdView", sb.toString());
                    if (this.f47696dd && this.f47703fo == null) {
                        m51141l();
                        C11112ab.m54270vf((View) this.f47703fo, 0);
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            } else {
                C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
                c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
                c8196wM28724vf.setWidth(this.f47736w.getWidth());
                c8196wM28724vf.setHeight(this.f47736w.getHeight());
                c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
                c8196wM28724vf.setCurrent(this.f47716mg);
                c8196wM28724vf.setQuiet(m51143qa());
                m51151vf(c8196wM28724vf);
                C11112ab.m54270vf((View) this.f47703fo, 8);
            }
            if (i != 0 || !this.f47724po || this.f47705gn == null || (interfaceC8551t2 = this.f47707i) == null || interfaceC8551t2.mo33182c()) {
                return;
            }
            this.f47705gn.obtainMessage(1).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51151vf(C8196w c8196w) {
        if (this.f47707i == null) {
            return false;
        }
        this.f47742yz = false;
        this.f47728s = this.f47738xj;
        if (this.f47692bp) {
            c8196w.setQuiet(this.f47712k);
        }
        return this.f47707i.mo34044vf(c8196w);
    }

    /* JADX INFO: renamed from: n */
    private void m51113n() {
        if (this.f47691b == null) {
            this.f47691b = getKvCache();
        }
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null || m51134cz() || !this.f47691b.get("key_video_is_update_flag", false)) {
            return;
        }
        boolean z = this.f47691b.get("key_native_video_complete", false);
        long j = this.f47691b.get("key_video_current_play_position", -1L);
        long j2 = this.f47691b.get("key_video_total_play_duration", interfaceC8551t.mo33190h() + interfaceC8551t.mo33193l());
        long j3 = this.f47691b.get("key_video_duration", interfaceC8551t.mo33190h());
        interfaceC8551t.mo33204t(z);
        if (z) {
            interfaceC8551t.mo33175a(j3);
        } else {
            interfaceC8551t.mo33175a(j);
        }
        interfaceC8551t.mo33201t(j2);
        interfaceC8551t.mo33184dt(j3);
        this.f47691b.put("key_video_is_update_flag", false);
    }

    public void setNativeVideoController(InterfaceC8551t interfaceC8551t) {
        this.f47707i = interfaceC8551t;
    }

    public InterfaceC8551t getNativeVideoController() {
        return this.f47707i;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m51142lg() {
        return this.f47735vf;
    }

    public void setIsAutoPlay(boolean z) {
        C7088k c7088k;
        if (this.f47719n || (c7088k = this.f47698dt) == null) {
            return;
        }
        int iM52411w = C9390c.m44357a().m52411w(C11136po.m54514l(c7088k));
        if (z && iM52411w != 4 && (!C8816jq.m41018i(this.f47730t) ? !(!C8816jq.m41023w(this.f47730t) ? C8816jq.m41017dt(this.f47730t) : m51117r() || m51118s()) : !m51117r())) {
            z = false;
        }
        this.f47735vf = z;
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34008dt(z);
        }
        if (!this.f47735vf) {
            m51141l();
            RelativeLayout relativeLayout = this.f47703fo;
            if (relativeLayout != null) {
                C11112ab.m54270vf((View) relativeLayout, 0);
                if (C7104ox.m28719lg(this.f47698dt) != null) {
                    C8661a.m40084vf(C7104ox.m28709a(this.f47698dt)).mo35633to(this.f47743z);
                    m51149vf(this.f47743z, C7104ox.m28709a(this.f47698dt));
                } else {
                    C8826qa.m41125dt("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
                }
            }
        } else {
            C11112ab.m54270vf((View) this.f47703fo, 8);
        }
        this.f47719n = true;
    }

    /* JADX INFO: renamed from: r */
    private boolean m51117r() {
        return 2 == C9390c.m44357a().m52411w(C11136po.m54514l(this.f47698dt));
    }

    /* JADX INFO: renamed from: s */
    private boolean m51118s() {
        return 5 == C9390c.m44357a().m52411w(C11136po.m54514l(this.f47698dt));
    }

    /* JADX INFO: renamed from: qa */
    public boolean m51143qa() {
        return this.f47740y;
    }

    /* JADX INFO: renamed from: a */
    public void m51132a(boolean z, boolean z2) {
        this.f47712k = z;
        this.f47692bp = z2;
    }

    public void setIsQuiet(boolean z) {
        this.f47740y = z;
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33180a(z);
        }
    }

    public void setEnableAutoCheck(boolean z) {
        this.f47715m = z;
    }

    /* JADX INFO: renamed from: cz */
    public boolean m51134cz() {
        return this.f47688a;
    }

    public void setVideoAdInteractionListener(InterfaceC8551t.t tVar) {
        this.f47702fj = tVar;
    }

    /* JADX INFO: renamed from: I_ */
    public void mo50399I_() {
        C11112ab.m54270vf((View) this.f47703fo, 8);
        InterfaceC8551t.t tVar = this.f47702fj;
        if (tVar != null && !this.f47739xp) {
            this.f47739xp = true;
            tVar.onVideoAdStartPlay();
        }
        C11112ab.m54270vf((View) this.f47703fo, 8);
        InterfaceC8722mj interfaceC8722mj = this.f47710jr;
        if (interfaceC8722mj != null) {
            interfaceC8722mj.mo38866vf();
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.f47706h = z;
    }

    @Override // com.byazt.p749wp.C10493dt.vf
    /* JADX INFO: renamed from: vf */
    public void mo51146vf(int i) {
        mo51102mj();
    }

    @Override // com.byazt.p749wp.C10493dt.vf
    /* JADX INFO: renamed from: g */
    public void mo51137g() {
        this.f47731tc = true;
        if (this.f47705gn.hasMessages(1)) {
            return;
        }
        this.f47705gn.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: a */
    public void m51131a(int i) {
        if (C8816jq.m41020t(C9390c.getContext()) == 0) {
            return;
        }
        if (this.f47707i.mo33183cz() != null) {
            if (this.f47707i.mo33183cz().isPlaying() && i == 2) {
                m51106a(false);
                HandlerC8813gn handlerC8813gn = this.f47705gn;
                if (handlerC8813gn != null) {
                    handlerC8813gn.removeMessages(1);
                }
                mo34364vf(true);
                return;
            }
            if (this.f47707i.mo33183cz().isPaused() && i == 3) {
                this.f47735vf = true;
                m51106a(true);
                mo51102mj();
                HandlerC8813gn handlerC8813gn2 = this.f47705gn;
                if (handlerC8813gn2 != null) {
                    handlerC8813gn2.sendEmptyMessageDelayed(1, this.f47728s);
                }
                mo34364vf(false);
                return;
            }
        }
        if (m51142lg() || this.f47697dg.get()) {
            return;
        }
        this.f47697dg.set(true);
        if (C7104ox.m28719lg(this.f47698dt) != null) {
            m51128xj();
            C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
            c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
            c8196wM28724vf.setWidth(this.f47736w.getWidth());
            c8196wM28724vf.setHeight(this.f47736w.getHeight());
            c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
            c8196wM28724vf.setCurrent(this.f47716mg);
            c8196wM28724vf.setQuiet(m51143qa());
            c8196wM28724vf.setCacheParentDir(C8076z.m36216vf(this.f47698dt.m28133ay()).getOtherCacheDir());
            m51151vf(c8196wM28724vf);
        } else {
            C8826qa.m41125dt("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        HandlerC8813gn handlerC8813gn3 = this.f47705gn;
        if (handlerC8813gn3 != null) {
            handlerC8813gn3.sendEmptyMessageDelayed(1, this.f47728s);
        }
        mo34364vf(false);
    }

    /* JADX INFO: renamed from: a */
    public void mo34360a() {
        if (C8816jq.m41020t(C9390c.getContext()) == 0) {
            return;
        }
        if (this.f47707i.mo33183cz() != null) {
            if (this.f47707i.mo33183cz().isPlaying()) {
                m51106a(false);
                HandlerC8813gn handlerC8813gn = this.f47705gn;
                if (handlerC8813gn != null) {
                    handlerC8813gn.removeMessages(1);
                }
                mo34364vf(true);
                return;
            }
            if (this.f47707i.mo33183cz().isPaused()) {
                this.f47735vf = true;
                m51106a(true);
                mo51102mj();
                HandlerC8813gn handlerC8813gn2 = this.f47705gn;
                if (handlerC8813gn2 != null) {
                    handlerC8813gn2.sendEmptyMessageDelayed(1, this.f47728s);
                }
                mo34364vf(false);
                return;
            }
        }
        if (m51142lg() || this.f47697dg.get()) {
            return;
        }
        this.f47697dg.set(true);
        if (C7104ox.m28719lg(this.f47698dt) != null) {
            m51128xj();
            C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
            c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
            c8196wM28724vf.setWidth(this.f47736w.getWidth());
            c8196wM28724vf.setHeight(this.f47736w.getHeight());
            c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
            c8196wM28724vf.setCurrent(this.f47716mg);
            c8196wM28724vf.setQuiet(m51143qa());
            m51151vf(c8196wM28724vf);
        } else {
            C8826qa.m41125dt("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        HandlerC8813gn handlerC8813gn3 = this.f47705gn;
        if (handlerC8813gn3 != null) {
            handlerC8813gn3.sendEmptyMessageDelayed(1, this.f47728s);
        }
        mo34364vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public void mo34364vf(boolean z) {
        if (this.f47713l == null) {
            this.f47713l = new ImageView(getContext());
            if (C9420y.m44864qa().m44891f() != null) {
                this.f47713l.setImageBitmap(C9420y.m44864qa().m44891f());
            } else {
                C8819lg.m41042vf(C9390c.getContext(), "tt_new_play_video", this.f47713l, 320);
            }
            this.f47713l.setScaleType(ImageView.ScaleType.FIT_XY);
            int iM54256t = C11112ab.m54256t(getContext(), this.f47726qa);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM54256t, iM54256t);
            layoutParams.gravity = 17;
            this.f47736w.addView(this.f47713l, layoutParams);
        }
        if (z) {
            this.f47713l.setVisibility(0);
        } else {
            this.f47713l.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m51135dt(boolean z) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33204t(z);
            InterfaceC8550a interfaceC8550aMo33192jq = this.f47707i.mo33192jq();
            if (interfaceC8550aMo33192jq != null) {
                interfaceC8550aMo33192jq.mo39424a();
                View viewMo39425t = interfaceC8550aMo33192jq.mo39425t();
                if (viewMo39425t != null) {
                    if (viewMo39425t.getParent() != null) {
                        ((ViewGroup) viewMo39425t.getParent()).removeView(viewMo39425t);
                    }
                    viewMo39425t.setVisibility(0);
                    addView(viewMo39425t);
                    interfaceC8550aMo33192jq.mo39429vf(this.f47698dt, new WeakReference<>(this.f47730t), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m51139jq() {
        InterfaceC8550a interfaceC8550aMo33192jq;
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null || (interfaceC8550aMo33192jq = interfaceC8551t.mo33192jq()) == null) {
            return;
        }
        interfaceC8550aMo33192jq.mo39426vf();
        View viewMo39425t = interfaceC8550aMo33192jq.mo39425t();
        if (viewMo39425t != null) {
            viewMo39425t.setVisibility(8);
            if (viewMo39425t.getParent() != null) {
                ((ViewGroup) viewMo39425t.getParent()).removeView(viewMo39425t);
            }
        }
    }

    /* JADX INFO: renamed from: xj */
    private void m51128xj() {
        C11112ab.m54246i(this.f47713l);
        C11112ab.m54246i(this.f47703fo);
    }

    /* JADX INFO: renamed from: vf */
    public void m51147vf(int i, int i2) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            ((C10493dt) interfaceC8551t).mo51307vf(i, i2);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.f47722ot = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m51148vf(final Context context, final int i, String str) {
        final InterfaceC8550a interfaceC8550aMo33192jq;
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null || (interfaceC8550aMo33192jq = interfaceC8551t.mo33192jq()) == null) {
            return;
        }
        C8661a.m40084vf(str).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wp.NativeVideoTsView.5
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i2, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                Bitmap bitmapM54927vf = C11192a.m54927vf(context, interfaceC10800qa.getResult(), i);
                if (bitmapM54927vf == null) {
                    return;
                }
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(NativeVideoTsView.this.getResources(), bitmapM54927vf);
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.wp.NativeVideoTsView.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InterfaceC8550a interfaceC8550a = interfaceC8550aMo33192jq;
                        if (interfaceC8550a != null) {
                            interfaceC8550a.mo39428vf(bitmapDrawable);
                        }
                    }
                });
            }
        }, 4);
    }

    /* JADX INFO: renamed from: tn */
    public void m51145tn() {
        if (this.f47707i != null) {
            m51128xj();
            this.f47707i.mo33998a();
        }
    }

    public void setComplete(boolean z) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33204t(z);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m51133c() {
        HandlerC8813gn handlerC8813gn = this.f47705gn;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: com.byazt.wp.NativeVideoTsView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 82, 976})
    public class RunnableC10488a implements Runnable {

        /* JADX INFO: renamed from: a */
        public volatile boolean f47757a;

        private RunnableC10488a() {
        }

        /* JADX INFO: renamed from: vf */
        public Runnable m51153vf(boolean z) {
            this.f47757a = z;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeVideoTsView.this.m51106a(this.f47757a);
        }
    }
}
