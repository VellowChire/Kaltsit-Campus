package com.byazt.p749wp;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.enx.C7657a;
import com.byazt.kmn.C8661a;
import com.byazt.opg.TTLottieVideoContainer;
import com.byazt.opg.UpieVideoView;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7116u;
import com.byazt.p278bf.C7178y;
import com.byazt.p309cr.C7416vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p370fm.C7835p;
import com.byazt.p386gf.C7966vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p426hy.C8189t;
import com.byazt.p427hz.C8192dt;
import com.byazt.p440im.RoundImageView;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p465jp.InterfaceC8552vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9415tn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p703uo.C10242h;
import com.byazt.p703uo.C10246lg;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p716vd.InterfaceC10318vf;
import com.byazt.p716vd.SSRenderTextureView;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p823zt.C11192a;
import com.byazt.sto.C10012vf;
import com.byazt.swg.C10068vf;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.byazt.xtd.TTViewStub;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.wp.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 82, 80})
public class C10498w implements InterfaceC8550a<C7088k>, InterfaceC10318vf, InterfaceC9804fj.vf, C10242h.vf, C10246lg.a {

    /* JADX INFO: renamed from: a */
    public InterfaceC10317a f47885a;

    /* JADX INFO: renamed from: ab */
    public TextView f47886ab;

    /* JADX INFO: renamed from: au */
    public boolean f47887au;

    /* JADX INFO: renamed from: b */
    public TextView f47888b;

    /* JADX INFO: renamed from: bp */
    public TextView f47889bp;

    /* JADX INFO: renamed from: c */
    public int f47890c;

    /* JADX INFO: renamed from: cp */
    public volatile boolean f47891cp;

    /* JADX INFO: renamed from: cz */
    public int f47892cz;

    /* JADX INFO: renamed from: dd */
    public C10012vf f47893dd;

    /* JADX INFO: renamed from: dg */
    public final int f47894dg;

    /* JADX INFO: renamed from: dt */
    public View f47895dt;

    /* JADX INFO: renamed from: e */
    public EnumSet<InterfaceC8550a.vf> f47896e;

    /* JADX INFO: renamed from: em */
    public RelativeLayout f47897em;

    /* JADX INFO: renamed from: f */
    public NativeVideoTsView.InterfaceC10491vf f47898f;

    /* JADX INFO: renamed from: fj */
    public boolean f47899fj;

    /* JADX INFO: renamed from: fo */
    public View f47900fo;

    /* JADX INFO: renamed from: g */
    public ImageView f47901g;

    /* JADX INFO: renamed from: gn */
    public InterfaceC8941t f47902gn;

    /* JADX INFO: renamed from: h */
    public TextView f47903h;

    /* JADX INFO: renamed from: i */
    public View f47904i;

    /* JADX INFO: renamed from: if */
    public RoundImageView f47905if;

    /* JADX INFO: renamed from: jq */
    public int f47906jq;

    /* JADX INFO: renamed from: jr */
    public TextView f47907jr;

    /* JADX INFO: renamed from: ju */
    public TextView f47908ju;

    /* JADX INFO: renamed from: k */
    public RoundImageView f47909k;

    /* JADX INFO: renamed from: l */
    public TextView f47910l;

    /* JADX INFO: renamed from: lg */
    public TTProgressBar f47911lg;

    /* JADX INFO: renamed from: ls */
    public final int f47912ls;

    /* JADX INFO: renamed from: m */
    public RelativeLayout f47913m;

    /* JADX INFO: renamed from: mg */
    public boolean f47914mg;

    /* JADX INFO: renamed from: mj */
    public TTViewStub f47915mj;

    /* JADX INFO: renamed from: mp */
    public TextView f47916mp;

    /* JADX INFO: renamed from: n */
    public InterfaceC8551t f47917n;

    /* JADX INFO: renamed from: o */
    public String f47918o;

    /* JADX INFO: renamed from: oi */
    public RelativeLayout f47919oi;

    /* JADX INFO: renamed from: ot */
    public boolean f47920ot;

    /* JADX INFO: renamed from: p */
    public int f47921p;

    /* JADX INFO: renamed from: po */
    public View f47922po;

    /* JADX INFO: renamed from: pw */
    public C7088k f47923pw;

    /* JADX INFO: renamed from: qa */
    public TTViewStub f47924qa;

    /* JADX INFO: renamed from: r */
    public C10012vf f47925r;

    /* JADX INFO: renamed from: s */
    public C10012vf f47926s;

    /* JADX INFO: renamed from: sh */
    public TTViewStub f47927sh;

    /* JADX INFO: renamed from: t */
    public ImageView f47928t;

    /* JADX INFO: renamed from: tc */
    public C10495mj f47929tc;

    /* JADX INFO: renamed from: td */
    public C10246lg f47930td;

    /* JADX INFO: renamed from: tn */
    public int f47931tn;

    /* JADX INFO: renamed from: u */
    public int f47932u;

    /* JADX INFO: renamed from: vf */
    public View f47933vf;

    /* JADX INFO: renamed from: w */
    public ImageView f47934w;

    /* JADX INFO: renamed from: ww */
    public Context f47935ww;

    /* JADX INFO: renamed from: x */
    public final int f47936x;

    /* JADX INFO: renamed from: xj */
    public C10068vf f47937xj;

    /* JADX INFO: renamed from: xp */
    public C7966vf.vf f47938xp;

    /* JADX INFO: renamed from: y */
    public View f47939y;

    /* JADX INFO: renamed from: yf */
    public AtomicBoolean f47940yf;

    /* JADX INFO: renamed from: yq */
    public View f47941yq;

    /* JADX INFO: renamed from: yz */
    public InterfaceC10492a f47942yz;

    /* JADX INFO: renamed from: z */
    public RoundImageView f47943z;

    /* JADX INFO: renamed from: a */
    public void mo51325a(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public void mo51326a(boolean z) {
    }

    /* JADX INFO: renamed from: fo */
    public boolean mo50055fo() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void mo50014h() {
    }

    public void handleMsg(Message message) {
    }

    /* JADX INFO: renamed from: i */
    public void mo51330i() {
    }

    /* JADX INFO: renamed from: t */
    public void mo51333t(boolean z) {
    }

    /* JADX INFO: renamed from: t */
    public boolean mo51334t(int i) {
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void mo51335vf(long j) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo51336vf(long j, long j2) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo50016vf(View view, boolean z) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo51338vf(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo51340vf(String str) {
    }

    /* JADX INFO: renamed from: w */
    public void mo51343w() {
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public /* bridge */ /* synthetic */ void mo39429vf(C7088k c7088k, WeakReference weakReference, boolean z) {
        mo51339vf(c7088k, (WeakReference<Context>) weakReference, z);
    }

    public C10498w(Context context, View view, boolean z, EnumSet<InterfaceC8550a.vf> enumSet, C7088k c7088k, InterfaceC8551t interfaceC8551t, boolean z2, C10012vf c10012vf) {
        this.f47920ot = true;
        this.f47914mg = true;
        this.f47899fj = true;
        this.f47894dg = 1;
        this.f47912ls = 2;
        this.f47936x = 3;
        this.f47940yf = new AtomicBoolean(false);
        if (this instanceof C10494i) {
            return;
        }
        this.f47935ww = C9390c.getContext().getApplicationContext();
        m51379dt(z2);
        this.f47933vf = view;
        this.f47920ot = z;
        this.f47896e = enumSet == null ? EnumSet.noneOf(InterfaceC8550a.vf.class) : enumSet;
        this.f47917n = interfaceC8551t;
        this.f47893dd = c10012vf;
        this.f47923pw = c7088k;
        m51358mg();
        mo51328dt(8);
        mo51337vf(context, this.f47933vf, c7088k);
        mo51327dt();
        m51387qa();
    }

    public C10498w(Context context, View view, boolean z, EnumSet<InterfaceC8550a.vf> enumSet, C7088k c7088k, InterfaceC8551t interfaceC8551t, C10012vf c10012vf) {
        this(context, view, z, enumSet, c7088k, interfaceC8551t, true, c10012vf);
    }

    /* JADX INFO: renamed from: mg */
    private void m51358mg() {
        this.f47932u = 1;
        String strM54473a = C11136po.m54473a(this.f47923pw);
        String str = "embeded_ad_landingpage";
        if (strM54473a == null) {
            strM54473a = this.f47914mg ? C7555a.AD_TAG_FEED : "embeded_ad_landingpage";
        }
        this.f47932u = C11136po.m54487dt(strM54473a);
        if (!this.f47914mg && strM54473a.equals("draw_ad")) {
            str = "draw_ad_landingpage";
        } else if (this.f47914mg || !strM54473a.equals(C7555a.AD_TAG_FEED)) {
            str = strM54473a;
        }
        this.f47918o = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gn */
    public void m51356gn() {
        C8075y.m36204vf(new AbstractRunnableC10183mj("native_video_layout_download_listener") { // from class: com.byazt.wp.w.1
            @Override // java.lang.Runnable
            public void run() {
                C10498w c10498w = C10498w.this;
                if (c10498w.f47902gn == null) {
                    c10498w.f47902gn = C7178y.m29416vf(c10498w.f47935ww, c10498w.f47923pw, c10498w.f47918o);
                }
                C10012vf c10012vf = C10498w.this.f47925r;
                if (c10012vf != null) {
                    ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(C10498w.this.f47902gn);
                }
                C10012vf c10012vf2 = C10498w.this.f47926s;
                if (c10012vf2 != null) {
                    ((C9957vf) c10012vf2.m48344vf(C9957vf.class)).m48087vf(C10498w.this.f47902gn);
                }
                if (C10498w.this.f47938xp != null) {
                    C10498w c10498w2 = C10498w.this;
                    c10498w2.f47902gn.mo41818vf(c10498w2.f47938xp);
                }
                InterfaceC8941t interfaceC8941t = C10498w.this.f47902gn;
                if (interfaceC8941t != null) {
                    interfaceC8941t.mo41813vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: qa */
    public void m51387qa() {
        View view;
        m51358mg();
        if (C10554vf.m51549vf(this.f47923pw)) {
            C10012vf c10012vf = this.f47893dd;
            if (c10012vf != null) {
                this.f47925r = c10012vf;
            } else {
                this.f47925r = new C10012vf(this.f47935ww, this.f47923pw, this.f47918o, this.f47932u);
            }
            C9957vf.vf vfVar = new C9957vf.vf() { // from class: com.byazt.wp.w.5
                @Override // com.byazt.p658so.C9957vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo29626vf(View view2, int i) {
                    if (C10498w.this.f47898f != null) {
                        C10498w.this.f47898f.mo32407vf(view2, i);
                    }
                }
            };
            ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48088vf(vfVar);
            C7088k c7088k = this.f47923pw;
            if (c7088k != null) {
                C9407ot.m44696a(c7088k.m28480vp(), vfVar, C9957vf.vf.class);
            }
            if (this.f47893dd == null && (view = this.f47933vf) != null) {
                view.setOnClickListener(this.f47925r);
                this.f47933vf.setOnTouchListener(this.f47925r);
            }
            if (C11112ab.m54238dt(this.f47919oi)) {
                this.f47919oi.setOnClickListener(this.f47925r);
                this.f47919oi.setOnTouchListener(this.f47925r);
                return;
            }
            return;
        }
        m51364r();
        C10012vf c10012vf2 = new C10012vf(this.f47935ww, this.f47923pw, this.f47918o, this.f47932u);
        this.f47925r = c10012vf2;
        ((C9957vf) c10012vf2.m48344vf(C9957vf.class)).m48076a(true);
        C9957vf.vf vfVar2 = new C9957vf.vf() { // from class: com.byazt.wp.w.6
            @Override // com.byazt.p658so.C9957vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29626vf(View view2, int i) {
                if (C10498w.this.f47898f != null) {
                    C10498w.this.f47898f.mo32407vf(view2, i);
                }
            }
        };
        ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48088vf(vfVar2);
        C7088k c7088k2 = this.f47923pw;
        if (c7088k2 != null) {
            C9407ot.m44696a(c7088k2.m28480vp(), vfVar2, C9957vf.vf.class);
        }
        m51351a(this.f47925r);
        if (this.f47914mg) {
            ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48080t(true);
        } else {
            ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48080t(false);
            ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48093vf(true);
        }
        if (m51362n()) {
            C10012vf c10012vf3 = new C10012vf(this.f47935ww, this.f47923pw, this.f47918o, this.f47932u);
            this.f47926s = c10012vf3;
            m51351a(c10012vf3);
            this.f47929tc = new C10495mj(this);
            ((C9957vf) this.f47926s.m48344vf(C9957vf.class)).m48076a(true);
            C9957vf.vf vfVar3 = new C9957vf.vf() { // from class: com.byazt.wp.w.7
                @Override // com.byazt.p658so.C9957vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo29626vf(View view2, int i) {
                    if (C10498w.this.f47898f != null) {
                        C10498w.this.f47898f.mo32407vf(view2, i);
                    }
                }
            };
            ((C9957vf) this.f47926s.m48344vf(C9957vf.class)).m48088vf(vfVar3);
            C7088k c7088k3 = this.f47923pw;
            if (c7088k3 != null) {
                C9407ot.m44696a(c7088k3.m28480vp(), vfVar3, C9957vf.vf.class);
            }
            if (this.f47914mg) {
                ((C9957vf) this.f47926s.m48344vf(C9957vf.class)).m48080t(true);
            } else {
                ((C9957vf) this.f47926s.m48344vf(C9957vf.class)).m48080t(false);
            }
            m51369vf(this.f47926s);
            View view2 = this.f47933vf;
            if (view2 != null) {
                view2.setOnClickListener(this.f47926s);
                this.f47933vf.setOnTouchListener(this.f47926s);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51369vf(C10012vf c10012vf) {
        C7088k c7088k;
        if (c10012vf == null || (c7088k = this.f47923pw) == null || !C10554vf.m51549vf(c7088k)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("click_live_element", "click_live_feed");
        ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36853vf(map);
    }

    /* JADX INFO: renamed from: n */
    private boolean m51362n() {
        C7088k c7088k = this.f47923pw;
        return c7088k != null && C7084if.m28068w(c7088k) == null && C7084if.m28058mj(this.f47923pw) == null && this.f47923pw.m28198fk() == 1 && C7088k.m28108t(this.f47923pw);
    }

    /* JADX INFO: renamed from: vf */
    public void m51400vf(NativeVideoTsView.InterfaceC10491vf interfaceC10491vf) {
        this.f47898f = interfaceC10491vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m51398vf(AbstractC9901ju abstractC9901ju) {
        m51368vf(abstractC9901ju, this.f47925r);
        m51368vf(abstractC9901ju, this.f47926s);
    }

    /* JADX INFO: renamed from: a */
    private void m51351a(C10012vf c10012vf) {
        C7088k c7088k;
        if (c10012vf == null || (c7088k = this.f47923pw) == null) {
            return;
        }
        AbstractC9899h abstractC9899hM31227vf = C7416vf.m31227vf(Integer.valueOf(c7088k.hashCode()));
        if (abstractC9899hM31227vf instanceof C7835p) {
            ((C7835p) abstractC9899hM31227vf).setAdShowCallBack((C8153t) c10012vf.m48344vf(C8153t.class));
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51368vf(AbstractC9901ju abstractC9901ju, C10012vf c10012vf) {
        C9415tn interactionManager;
        if (c10012vf == null) {
            return;
        }
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48090vf(abstractC9901ju);
        C8153t c8153t = (C8153t) c10012vf.m48344vf(C8153t.class);
        if ((abstractC9901ju instanceof C8189t) && (interactionManager = ((C8189t) abstractC9901ju).getInteractionManager()) != null) {
            interactionManager.m44808vf(c8153t);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m51364r() {
        if (this.f47935ww == null || this.f47933vf == null) {
            return;
        }
        View view = new View(this.f47935ww) { // from class: com.byazt.wp.w.8

            /* JADX INFO: renamed from: a */
            public final AtomicBoolean f47960a = new AtomicBoolean(true);

            @Override // android.view.View
            public void onMeasure(int i, int i2) {
                super.onMeasure(0, 0);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                InterfaceC8941t interfaceC8941t = C10498w.this.f47902gn;
                if (interfaceC8941t == null || !z) {
                    return;
                }
                interfaceC8941t.mo41805a();
            }

            @Override // android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                C10498w.this.f47940yf.set(false);
                m51406vf();
            }

            @Override // android.view.View
            public void onFinishTemporaryDetach() {
                super.onFinishTemporaryDetach();
                m51406vf();
            }

            /* JADX INFO: renamed from: vf */
            private void m51406vf() {
                if (C10498w.this.f47923pw == null) {
                    return;
                }
                if (this.f47960a.getAndSet(false) && (C10554vf.m51549vf(C10498w.this.f47923pw) || C10498w.this.f47923pw.mo28209g() == 4)) {
                    C10498w.this.m51356gn();
                }
                C9407ot.m44696a(C10498w.this.f47923pw.m28480vp(), C10498w.this.f47929tc, C10495mj.class);
            }

            /* JADX INFO: renamed from: a */
            private void m51405a() {
                InterfaceC8941t interfaceC8941t;
                if (this.f47960a.getAndSet(true) || (interfaceC8941t = C10498w.this.f47902gn) == null) {
                    return;
                }
                interfaceC8941t.mo41811t();
            }

            @Override // android.view.View
            public void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                C10498w.this.f47940yf.set(true);
                m51405a();
            }

            @Override // android.view.View
            public void onStartTemporaryDetach() {
                super.onStartTemporaryDetach();
                m51405a();
            }
        };
        View view2 = this.f47933vf;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    /* JADX INFO: renamed from: cz */
    public InterfaceC10317a m51378cz() {
        return this.f47885a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.byazt.vd.a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX INFO: renamed from: vf */
    public void mo51337vf(Context context, View view, C7088k c7088k) {
        ?? sSRenderTextureView;
        System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        if (C10582vf.m51629a(c7088k)) {
            sSRenderTextureView = new TTLottieVideoContainer(this.f47935ww);
        } else if (C10582vf.m51637t(c7088k)) {
            sSRenderTextureView = new UpieVideoView(context, C10582vf.m51632g(c7088k));
        } else {
            sSRenderTextureView = new SSRenderTextureView(this.f47935ww);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(sSRenderTextureView, 0, layoutParams);
            if (m51354fj()) {
                view.setBackgroundColor(0);
            } else {
                view.setBackgroundColor(-16777216);
            }
        }
        C11112ab.m54270vf((View) sSRenderTextureView, 8);
        this.f47885a = sSRenderTextureView;
        this.f47928t = (ImageView) view.findViewById(2114387626);
        this.f47911lg = (TTProgressBar) view.findViewById(2114387653);
        this.f47895dt = view.findViewById(2114387900);
        this.f47904i = view.findViewById(2114387631);
        this.f47934w = (ImageView) view.findViewById(2114387651);
        this.f47915mj = (TTViewStub) view.findViewById(2114387744);
        this.f47927sh = (TTViewStub) view.findViewById(2114387666);
        this.f47924qa = (TTViewStub) view.findViewById(2114387828);
        if (C10554vf.m51549vf(c7088k)) {
            m51349a(context, view);
        }
        System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private void m51349a(Context context, View view) {
        if (view == null) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(2114387888);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(2114387688);
        if (m51365s()) {
            C11112ab.m54270vf((View) relativeLayout, 0);
            C11112ab.m54270vf((View) relativeLayout2, 8);
            this.f47913m = relativeLayout;
        } else {
            C11112ab.m54270vf((View) relativeLayout2, 0);
            C11112ab.m54270vf((View) relativeLayout, 8);
            this.f47913m = relativeLayout2;
        }
        RelativeLayout relativeLayout3 = this.f47913m;
        if (relativeLayout3 == null) {
            return;
        }
        this.f47909k = (RoundImageView) relativeLayout3.findViewById(2114387831);
        this.f47889bp = (TextView) this.f47913m.findViewById(2114387742);
        this.f47919oi = (RelativeLayout) this.f47913m.findViewById(2114387693);
    }

    /* JADX INFO: renamed from: s */
    private boolean m51365s() {
        if (this.f47923pw == null) {
            return false;
        }
        if ("fullscreen_interstitial_ad".equals(this.f47918o) || "rewarded_video".equals(this.f47918o)) {
            int iM28362qw = this.f47923pw.m28362qw();
            float fM28183ej = this.f47923pw.m28183ej();
            if (iM28362qw == 1 && fM28183ej == 100.0f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m51393vf(Context context, View view) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.f47927sh) == null || tTViewStub.getParent() == null || this.f47941yq != null) {
            return;
        }
        this.f47941yq = this.f47927sh.m52988vf();
        this.f47897em = (RelativeLayout) view.findViewById(2114387953);
        this.f47905if = (RoundImageView) view.findViewById(2114387958);
        this.f47907jr = (TextView) view.findViewById(2114387926);
        this.f47888b = (TextView) view.findViewById(2114387877);
    }

    /* JADX INFO: renamed from: jq */
    public void m51383jq() {
        if (this.f47923pw == null) {
            return;
        }
        if (this.f47887au) {
            C11112ab.m54270vf((View) this.f47888b, 8);
        }
        if (C10554vf.m51549vf(this.f47923pw)) {
            String strM28590g = C7096mp.m28590g(this.f47923pw);
            String strM28596t = C7096mp.m28596t(this.f47923pw);
            String strM28599y = C7096mp.m28599y(this.f47923pw);
            C11112ab.m54270vf(this.f47941yq, 0);
            C11112ab.m54270vf((View) this.f47897em, 0);
            if (!TextUtils.isEmpty(strM28590g)) {
                C8661a.m40084vf(strM28590g).mo35633to(this.f47905if);
            }
            if (!TextUtils.isEmpty(strM28596t)) {
                C11112ab.m54282vf(this.f47907jr, strM28596t);
            }
            if (this.f47897em == null) {
                return;
            }
            C8661a.m40084vf(strM28599y).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wp.w.9
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap bitmapM54927vf = C11192a.m54927vf(C10498w.this.f47935ww, interfaceC10800qa.getResult(), 25);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(C10498w.this.f47897em.getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.wp.w.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C10498w.this.f47897em != null) {
                                C10498w.this.f47897em.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    /* JADX INFO: renamed from: xj */
    private void m51371xj() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C7088k c7088k = this.f47923pw;
        if (c7088k != null && C10554vf.m51549vf(c7088k)) {
            String strM28590g = C7096mp.m28590g(this.f47923pw);
            if (!TextUtils.isEmpty(strM28590g)) {
                C8661a.m40084vf(strM28590g).mo35633to(this.f47909k);
            }
            String strM28596t = C7096mp.m28596t(this.f47923pw);
            String strM28599y = C7096mp.m28599y(this.f47923pw);
            if (!TextUtils.isEmpty(strM28596t)) {
                C11112ab.m54282vf(this.f47889bp, strM28596t);
            }
            if (this.f47913m == null) {
                return;
            }
            C8661a.m40084vf(strM28599y).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wp.w.10
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap bitmapM54927vf = C11192a.m54927vf(C10498w.this.f47935ww, interfaceC10800qa.getResult(), 25);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(C10498w.this.f47913m.getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.wp.w.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C10498w.this.f47913m != null) {
                                C10498w.this.f47913m.setBackground(bitmapDrawable);
                            }
                        }
                    });
                    C10498w c10498w = C10498w.this;
                    C8567dt.m39459dt(c10498w.f47923pw, c10498w.f47918o, System.currentTimeMillis() - jCurrentTimeMillis);
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                    C10498w c10498w = C10498w.this;
                    C8567dt.m39484vf(c10498w.f47923pw, c10498w.f47918o, i, str);
                }
            }, 4);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51394vf(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.f47915mj) == null || tTViewStub.getParent() == null || this.f47939y != null) {
            return;
        }
        this.f47939y = this.f47915mj.m52988vf();
        this.f47915mj.setVisibility(0);
        this.f47901g = (ImageView) view.findViewById(2114387804);
        this.f47900fo = view.findViewById(2114387961);
        this.f47943z = (RoundImageView) view.findViewById(2114387664);
        this.f47910l = (TextView) view.findViewById(2114387957);
        this.f47908ju = (TextView) view.findViewById(2114387764);
        this.f47903h = (TextView) view.findViewById(2114387686);
    }

    /* JADX INFO: renamed from: a */
    private void m51350a(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.f47924qa) == null || tTViewStub.getParent() == null || this.f47922po != null) {
            return;
        }
        this.f47924qa.m52988vf();
        this.f47922po = view.findViewById(2114387674);
        this.f47886ab = (TextView) view.findViewById(2114387868);
        this.f47916mp = (TextView) view.findViewById(2114387842);
    }

    /* JADX INFO: renamed from: tn */
    public void m51391tn() {
        if (this.f47942yz == null || this.f47930td != null) {
            return;
        }
        System.currentTimeMillis();
        C10246lg c10246lg = new C10246lg();
        this.f47930td = c10246lg;
        c10246lg.m50050vf(this.f47935ww, this.f47933vf);
        this.f47930td.m50051vf(this.f47942yz, this);
        System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51401vf(int i, C8192dt c8192dt, boolean z) {
        C10246lg c10246lg = this.f47930td;
        return c10246lg == null || c10246lg.m50054vf(i, c8192dt, z);
    }

    /* JADX INFO: renamed from: c */
    public void m51376c() {
        C10246lg c10246lg = this.f47930td;
        if (c10246lg != null) {
            c10246lg.m50052vf(false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51397vf(InterfaceC8552vf interfaceC8552vf) {
        if (interfaceC8552vf instanceof InterfaceC10492a) {
            this.f47942yz = (InterfaceC10492a) interfaceC8552vf;
            m51391tn();
        }
    }

    /* JADX INFO: renamed from: ot */
    public boolean m51384ot() {
        if (this.f47942yz != null) {
            return true;
        }
        C8826qa.m41125dt("NewLiveViewLayout", "callback is null");
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public void mo51327dt() {
        this.f47885a.mo44079vf(this);
        ImageView imageView = this.f47928t;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.w.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10498w.this.m51384ot()) {
                        TextView textView = C10498w.this.f47903h;
                        if (textView == null || textView.getVisibility() != 0) {
                            C10498w c10498w = C10498w.this;
                            c10498w.f47942yz.mo34036vf(c10498w, view);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public void m51381i(int i) {
        C11112ab.m54270vf(this.f47933vf, 0);
        InterfaceC10317a interfaceC10317a = this.f47885a;
        if (interfaceC10317a != null) {
            interfaceC10317a.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m51379dt(boolean z) {
        this.f47914mg = z;
        if (z) {
            C10012vf c10012vf = this.f47925r;
            if (c10012vf != null) {
                ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48080t(true);
            }
            C10012vf c10012vf2 = this.f47926s;
            if (c10012vf2 != null) {
                ((C9957vf) c10012vf2.m48344vf(C9957vf.class)).m48080t(true);
                return;
            }
            return;
        }
        C10012vf c10012vf3 = this.f47925r;
        if (c10012vf3 != null) {
            ((C9957vf) c10012vf3.m48344vf(C9957vf.class)).m48080t(true);
            ((C9957vf) this.f47925r.m48344vf(C9957vf.class)).m48093vf(true);
        }
        C10012vf c10012vf4 = this.f47926s;
        if (c10012vf4 != null) {
            ((C9957vf) c10012vf4.m48344vf(C9957vf.class)).m48080t(true);
            ((C9957vf) this.f47926s.m48344vf(C9957vf.class)).m48093vf(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51392vf(int i, int i2) {
        if (i == -1) {
            i = C11112ab.m54234dt(this.f47935ww);
        }
        if (i <= 0) {
            return;
        }
        this.f47892cz = i;
        if (mo51345z() || mo50055fo() || this.f47896e.contains(InterfaceC8550a.vf.fixedSize)) {
            this.f47906jq = i2;
        } else {
            this.f47906jq = m51359mj(i);
        }
        m51374a(this.f47892cz, this.f47906jq);
    }

    /* JADX INFO: renamed from: a */
    public void m51375a(boolean z, boolean z2) {
        ImageView imageView = this.f47928t;
        if (imageView != null) {
            if (z) {
                C8819lg.m41042vf(this.f47935ww, "tt_new_play_video", imageView, 320);
            } else {
                C8819lg.m41042vf(this.f47935ww, "tt_new_pause_video", imageView, 320);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51374a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.f47933vf;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.f47933vf.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: mj */
    private int m51359mj(int i) {
        if (this.f47931tn <= 0 || this.f47890c <= 0) {
            return 0;
        }
        int iM54256t = C11112ab.m54256t(this.f47935ww, 228.0f);
        int iM54256t2 = C11112ab.m54256t(this.f47935ww, 160.0f);
        int i2 = (int) (this.f47890c * ((i * 1.0f) / this.f47931tn));
        return i2 > iM54256t ? iM54256t : i2 < iM54256t2 ? iM54256t2 : i2;
    }

    /* JADX INFO: renamed from: t */
    public void m51388t(int i, int i2) {
        this.f47931tn = i;
        this.f47890c = i2;
    }

    /* JADX INFO: renamed from: a */
    public void mo51324a(int i) {
        C8826qa.m41136vf("Progress", "setSeekProgress-percent=".concat(String.valueOf(i)));
        C11112ab.m54270vf((View) this.f47911lg, 0);
        TTProgressBar tTProgressBar = this.f47911lg;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(i);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m51389t(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f47933vf.getParent() == null) {
            viewGroup.addView(this.f47933vf);
        }
        mo51328dt(0);
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: t */
    public View mo39425t() {
        return this.f47933vf;
    }

    /* JADX INFO: renamed from: mj */
    public void mo51332mj() {
        if (C10554vf.m51549vf(this.f47923pw)) {
            m51377cp();
        } else {
            m51363po();
        }
        ImageView imageView = this.f47928t;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        C11112ab.m54270vf((View) this.f47928t, 8);
    }

    /* JADX INFO: renamed from: fj */
    private boolean m51354fj() {
        return TextUtils.equals(this.f47918o, "splash_ad") || TextUtils.equals(this.f47918o, "cache_splash_ad");
    }

    /* JADX INFO: renamed from: po */
    private void m51363po() {
        if (m51354fj()) {
            C11112ab.m54270vf((View) this.f47928t, 8);
            if (!C9390c.m44357a().m52347pb()) {
                C11112ab.m54270vf(this.f47895dt, 8);
                C11112ab.m54270vf(this.f47904i, 8);
                C11112ab.m54270vf((View) this.f47934w, 8);
                return;
            }
        }
        C11112ab.m54270vf(this.f47895dt, 0);
        C11112ab.m54270vf((View) this.f47913m, 8);
        C11112ab.m54290w(this.f47895dt);
        if (m51354fj() && C9390c.m44357a().m52347pb()) {
            C11112ab.m54270vf(this.f47904i, 8);
        } else {
            C11112ab.m54290w(this.f47904i);
        }
        if (this.f47934w == null || TextUtils.isEmpty(C7104ox.m28709a(this.f47923pw))) {
            return;
        }
        C11112ab.m54290w(this.f47934w);
        C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47934w);
        m51395vf(this.f47934w, C7104ox.m28709a(this.f47923pw));
    }

    /* JADX INFO: renamed from: cp */
    public void m51377cp() {
        C11112ab.m54270vf(this.f47895dt, 8);
        C11112ab.m54270vf((View) this.f47913m, 0);
        m51371xj();
    }

    /* JADX INFO: renamed from: p */
    public void m51385p() {
        if (C10554vf.m51549vf(this.f47923pw)) {
            m51377cp();
        } else {
            C11112ab.m54270vf((View) this.f47913m, 8);
            C11112ab.m54290w(this.f47895dt);
            C11112ab.m54290w(this.f47904i);
        }
        ImageView imageView = this.f47928t;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        C11112ab.m54270vf((View) this.f47928t, 8);
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: vf */
    public void mo39426vf() {
        mo51341vf(false, this.f47920ot);
        m51386pw();
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: e */
    public void m51380e() {
        C11112ab.m54270vf(this.f47933vf, 0);
        InterfaceC10317a interfaceC10317a = this.f47885a;
        if (interfaceC10317a != null) {
            View view = interfaceC10317a.getView();
            C11112ab.m54270vf(view, 8);
            C11112ab.m54270vf(view, 0);
        }
    }

    /* JADX INFO: renamed from: pw */
    public void m51386pw() {
        C11112ab.m54270vf(this.f47939y, 8);
        C11112ab.m54270vf((View) this.f47901g, 8);
        C11112ab.m54270vf(this.f47900fo, 8);
        C11112ab.m54270vf((View) this.f47943z, 8);
        C11112ab.m54270vf((View) this.f47910l, 8);
        C11112ab.m54270vf((View) this.f47908ju, 8);
        C11112ab.m54270vf((View) this.f47903h, 8);
        C11112ab.m54270vf(this.f47941yq, 8);
        C11112ab.m54270vf((View) this.f47897em, 8);
    }

    /* JADX INFO: renamed from: y */
    private void m51373y(int i) {
        C11112ab.m54270vf(this.f47900fo, i);
        C11112ab.m54270vf(this.f47922po, i);
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: vf */
    public void mo39430vf(boolean z) {
        this.f47899fj = z;
    }

    /* JADX INFO: renamed from: w */
    public void m51402w(int i) {
        C7088k c7088k;
        if (this.f47943z == null || (c7088k = this.f47923pw) == null || c7088k.m28385su() == null || this.f47923pw.m28385su().m28759vf() == null) {
            return;
        }
        if (i == 1) {
            int iM54256t = C11112ab.m54256t(this.f47935ww, 71.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
            layoutParams.addRule(14);
            this.f47943z.setLayoutParams(layoutParams);
            this.f47910l.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.bottomMargin = C11112ab.m54256t(this.f47935ww, 16.0f);
            layoutParams2.topMargin = C11112ab.m54256t(this.f47935ww, 8.0f);
            layoutParams2.leftMargin = C11112ab.m54256t(this.f47935ww, 16.0f);
            layoutParams2.rightMargin = C11112ab.m54256t(this.f47935ww, 16.0f);
            layoutParams2.addRule(3, this.f47943z.getId());
            layoutParams2.addRule(14);
            this.f47908ju.setLayoutParams(layoutParams2);
            this.f47908ju.setTextSize(16.0f);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, C11112ab.m54256t(this.f47935ww, 32.0f));
            layoutParams3.addRule(14);
            layoutParams3.addRule(3, this.f47908ju.getId());
            layoutParams3.leftMargin = C11112ab.m54256t(this.f47935ww, 20.0f);
            layoutParams3.rightMargin = C11112ab.m54256t(this.f47935ww, 20.0f);
            this.f47903h.setPadding(C11112ab.m54256t(this.f47935ww, 36.0f), C11112ab.m54256t(this.f47935ww, 7.0f), C11112ab.m54256t(this.f47935ww, 36.0f), C11112ab.m54256t(this.f47935ww, 8.0f));
            this.f47903h.setLayoutParams(layoutParams3);
            this.f47903h.setEllipsize(TextUtils.TruncateAt.END);
            this.f47903h.setSingleLine(true);
            this.f47903h.setTextSize(14.0f);
            return;
        }
        if (i == 2) {
            int iM54256t2 = C11112ab.m54256t(this.f47935ww, 40.0f);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iM54256t2, iM54256t2);
            layoutParams4.addRule(14);
            this.f47943z.setLayoutParams(layoutParams4);
            this.f47910l.setLayoutParams(layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.bottomMargin = C11112ab.m54256t(this.f47935ww, 8.0f);
            layoutParams5.topMargin = C11112ab.m54256t(this.f47935ww, 8.0f);
            layoutParams5.addRule(3, this.f47943z.getId());
            layoutParams5.addRule(14);
            this.f47908ju.setLayoutParams(layoutParams5);
            this.f47908ju.setTextSize(10.0f);
            C11112ab.m54270vf((View) this.f47903h, 8);
            return;
        }
        int iM54256t3 = C11112ab.m54256t(this.f47935ww, 49.0f);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(iM54256t3, iM54256t3);
        layoutParams6.addRule(14);
        this.f47943z.setLayoutParams(layoutParams6);
        this.f47910l.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.bottomMargin = C11112ab.m54256t(this.f47935ww, 8.0f);
        layoutParams7.topMargin = C11112ab.m54256t(this.f47935ww, 8.0f);
        layoutParams7.addRule(3, this.f47943z.getId());
        layoutParams7.addRule(14);
        this.f47908ju.setLayoutParams(layoutParams7);
        this.f47908ju.setTextSize(13.0f);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, C11112ab.m54256t(this.f47935ww, 28.0f));
        layoutParams8.addRule(13);
        layoutParams8.addRule(3, this.f47908ju.getId());
        int iM54256t4 = C11112ab.m54256t(this.f47935ww, 20.0f);
        int iM54256t5 = C11112ab.m54256t(this.f47935ww, 25.0f);
        int iM54256t6 = C11112ab.m54256t(this.f47935ww, 6.0f);
        TextPaint paint = this.f47903h.getPaint();
        Rect rect = new Rect();
        CharSequence text = this.f47903h.getText();
        if (TextUtils.isEmpty(text)) {
            text = "";
        }
        String string = text.toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        this.f47903h.setTextSize(13.0f);
        if (this.f47903h.getWidth() > (iM54256t5 * 2) + rect.width() && this.f47903h.getHeight() > (iM54256t6 * 2) + rect.height()) {
            layoutParams8.leftMargin = iM54256t4;
            layoutParams8.rightMargin = iM54256t4;
            this.f47903h.setPadding(iM54256t5, C11112ab.m54256t(this.f47935ww, 5.0f), iM54256t5, iM54256t6);
        }
        this.f47903h.setEllipsize(TextUtils.TruncateAt.END);
        this.f47903h.setSingleLine(true);
        this.f47903h.setLayoutParams(layoutParams8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ab */
    public void m51352ab() {
        try {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            layoutParams.addRule(15);
            View view = this.f47900fo;
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            View view2 = this.f47933vf;
            if (view2 == null) {
                return;
            }
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = this.f47933vf.getMeasuredHeight();
            int iM54256t = C11112ab.m54256t(this.f47935ww, 200.0f);
            int iM54256t2 = C11112ab.m54256t(this.f47935ww, 331.0f);
            int iM54256t3 = C11112ab.m54256t(this.f47935ww, 110.0f);
            int iM54256t4 = C11112ab.m54256t(this.f47935ww, 100.0f);
            if (measuredWidth >= iM54256t && measuredHeight >= iM54256t2) {
                m51402w(1);
                return;
            }
            if (measuredWidth > iM54256t3 && measuredHeight > iM54256t4) {
                m51402w(3);
                return;
            }
            m51402w(2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51395vf(final ImageView imageView, String str) {
        if (imageView == null || !C10582vf.m51642vf(this.f47923pw) || C10582vf.m51635mj(this.f47923pw)) {
            return;
        }
        C8661a.m40084vf(str).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wp.w.12
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                Bitmap result;
                if (interfaceC10800qa == null || (result = interfaceC10800qa.getResult()) == null) {
                    return;
                }
                final Bitmap bitmapM54927vf = C11192a.m54927vf(C10498w.this.f47935ww, result, 25);
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.wp.w.12.1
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

    /* JADX WARN: Can't rename method to resolve collision */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public void mo51339vf(C7088k c7088k, WeakReference<Context> weakReference, boolean z) {
        String strM28345pr;
        C7088k c7088k2;
        if (c7088k == null || m51354fj()) {
            return;
        }
        mo51341vf(false, this.f47920ot);
        if (C10554vf.m51549vf(c7088k)) {
            m51393vf(C9390c.getContext(), this.f47933vf);
            m51383jq();
            return;
        }
        m51394vf(this.f47933vf, C9390c.getContext());
        View view = this.f47939y;
        if (view != null) {
            C11112ab.m54270vf(view, 0);
        }
        ImageView imageView = this.f47901g;
        if (imageView != null) {
            C11112ab.m54270vf((View) imageView, 0);
        }
        if (C11136po.m54540t(this.f47923pw)) {
            m51350a(this.f47933vf, C9390c.getContext());
            C11112ab.m54270vf(this.f47900fo, 8);
            C11112ab.m54270vf((View) this.f47901g, 0);
            C11112ab.m54270vf(this.f47922po, 0);
            C11112ab.m54270vf((View) this.f47886ab, 0);
            C11112ab.m54270vf((View) this.f47916mp, 0);
            if (this.f47916mp != null && C8816jq.m41020t(C9390c.getContext()) == 0) {
                C11112ab.m54270vf((View) this.f47916mp, 8);
            }
            View view2 = this.f47939y;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wp.w.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        InterfaceC8551t interfaceC8551t = C10498w.this.f47917n;
                        if (interfaceC8551t != null) {
                            ((InterfaceC8552vf) interfaceC8551t).mo34029vf();
                            C10068vf c10068vf = C10498w.this.f47937xj;
                            if (c10068vf != null) {
                                c10068vf.m49040vf();
                            }
                        }
                    }
                });
            }
            if (this.f47901g != null && !TextUtils.isEmpty(C7104ox.m28709a(this.f47923pw))) {
                if (C10582vf.m51629a(c7088k)) {
                    C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47901g);
                    m51395vf(this.f47901g, C7104ox.m28709a(this.f47923pw));
                } else {
                    C7657a.m33237vf(2147483647L, C7104ox.m28725vf(this.f47923pw), new C7657a.a() { // from class: com.byazt.wp.w.3
                        @Override // com.byazt.enx.C7657a.a
                        /* JADX INFO: renamed from: vf */
                        public void mo33238vf(Bitmap bitmap) {
                            if (bitmap != null) {
                                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) C10498w.this.f47901g.getLayoutParams();
                                if (bitmap.getWidth() > bitmap.getHeight()) {
                                    float height = (bitmap.getHeight() * C11112ab.m54234dt(C9390c.getContext())) / bitmap.getWidth();
                                    layoutParams.width = C11112ab.m54234dt(C9390c.getContext());
                                    layoutParams.height = (int) height;
                                    layoutParams.addRule(13);
                                    C10498w.this.f47901g.setLayoutParams(layoutParams);
                                }
                                C10498w.this.f47901g.setImageBitmap(bitmap);
                                return;
                            }
                            C8661a.m40084vf(C7104ox.m28709a(C10498w.this.f47923pw)).mo35633to(C10498w.this.f47901g);
                        }
                    });
                }
            }
        } else {
            C11112ab.m54270vf(this.f47900fo, 0);
            if (this.f47901g != null && !TextUtils.isEmpty(C7104ox.m28709a(this.f47923pw))) {
                C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47901g);
                m51395vf(this.f47901g, C7104ox.m28709a(this.f47923pw));
            }
            if (m51361mp()) {
                this.f47900fo.post(new Runnable() { // from class: com.byazt.wp.w.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C10498w.this.m51352ab();
                    }
                });
            }
        }
        if (!TextUtils.isEmpty(c7088k.m28340pe())) {
            strM28345pr = c7088k.m28340pe();
        } else if (!TextUtils.isEmpty(c7088k.mo28422v_())) {
            strM28345pr = c7088k.mo28422v_();
        } else if (TextUtils.isEmpty(c7088k.m28345pr())) {
            strM28345pr = "";
        } else {
            strM28345pr = c7088k.m28345pr();
        }
        if (this.f47943z != null && (c7088k2 = this.f47923pw) != null && c7088k2.m28385su() != null && this.f47923pw.m28385su().m28759vf() != null) {
            C11112ab.m54270vf((View) this.f47943z, 0);
            C11112ab.m54270vf((View) this.f47910l, 4);
            C8661a.m40082vf(this.f47923pw.m28385su()).mo35633to(this.f47943z);
            if (m51362n()) {
                this.f47943z.setOnClickListener(this.f47926s);
                this.f47943z.setOnTouchListener(this.f47926s);
            } else {
                this.f47943z.setOnClickListener(this.f47925r);
                this.f47943z.setOnTouchListener(this.f47925r);
            }
        } else if (!TextUtils.isEmpty(strM28345pr)) {
            C11112ab.m54270vf((View) this.f47943z, 4);
            C11112ab.m54270vf((View) this.f47910l, 0);
            TextView textView = this.f47910l;
            if (textView != null) {
                textView.setText(strM28345pr.substring(0, 1));
                if (m51362n()) {
                    this.f47910l.setOnClickListener(this.f47926s);
                    this.f47910l.setOnTouchListener(this.f47926s);
                } else {
                    this.f47910l.setOnClickListener(this.f47925r);
                    this.f47910l.setOnTouchListener(this.f47925r);
                }
            }
        }
        if (this.f47908ju != null && !TextUtils.isEmpty(strM28345pr)) {
            this.f47908ju.setText(strM28345pr);
        }
        C11112ab.m54270vf((View) this.f47908ju, 0);
        C11112ab.m54270vf((View) this.f47903h, 0);
        String strM28526yr = c7088k.m28526yr();
        if (TextUtils.isEmpty(strM28526yr)) {
            int iMo28209g = c7088k.mo28209g();
            if (iMo28209g == 4) {
                strM28526yr = "立即下载";
            } else if (iMo28209g == 5) {
                strM28526yr = "立即拨打";
            } else {
                strM28526yr = "查看详情";
            }
        }
        TextView textView2 = this.f47903h;
        if (textView2 != null) {
            textView2.setText(strM28526yr);
            this.f47903h.setOnClickListener(this.f47925r);
            this.f47903h.setOnTouchListener(this.f47925r);
        }
        TextView textView3 = this.f47886ab;
        if (textView3 != null) {
            textView3.setText(strM28526yr);
            this.f47886ab.setOnClickListener(this.f47925r);
            this.f47886ab.setOnTouchListener(this.f47925r);
        }
        if (this.f47899fj) {
            return;
        }
        m51373y(4);
    }

    /* JADX INFO: renamed from: mp */
    private boolean m51361mp() {
        C7088k c7088k;
        return this.f47914mg && this.f47900fo != null && (c7088k = this.f47923pw) != null && c7088k.m28310mq() == 1;
    }

    /* JADX INFO: renamed from: ww */
    public void m51403ww() {
        C7088k c7088k = this.f47923pw;
        if (c7088k == null) {
            return;
        }
        boolean z = c7088k.m28169dl() == 1 && C7116u.m28873cz(this.f47923pw);
        if (this.f47923pw.m28169dl() == 5 || z) {
            mo51341vf(false, this.f47920ot);
            m51394vf(this.f47933vf, C9390c.getContext());
            if (this.f47901g == null || TextUtils.isEmpty(C7104ox.m28709a(this.f47923pw))) {
                return;
            }
            C11112ab.m54270vf(this.f47939y, 0);
            C11112ab.m54270vf((View) this.f47901g, 0);
            C11112ab.m54270vf(this.f47900fo, 8);
            C8661a.m40084vf(C7104ox.m28709a(this.f47923pw)).mo35633to(this.f47901g);
            m51395vf(this.f47901g, C7104ox.m28709a(this.f47923pw));
        }
    }

    /* JADX INFO: renamed from: td */
    public void m51390td() {
        if (m51354fj()) {
            C11112ab.m54270vf((View) this.f47928t, 8);
            C11112ab.m54246i(this.f47895dt);
            C11112ab.m54246i(this.f47904i);
            ImageView imageView = this.f47934w;
            if (imageView != null) {
                C11112ab.m54246i(imageView);
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: a */
    public void mo39424a() {
        if (m51354fj()) {
            C11112ab.m54270vf(this.f47895dt, 8);
            C11112ab.m54270vf(this.f47904i, 8);
            C11112ab.m54270vf((View) this.f47934w, 8);
            C11112ab.m54270vf((View) this.f47928t, 8);
            return;
        }
        C11112ab.m54270vf((View) this.f47913m, 8);
        C11112ab.m54246i(this.f47895dt);
        C11112ab.m54246i(this.f47904i);
        ImageView imageView = this.f47934w;
        if (imageView != null) {
            C11112ab.m54246i(imageView);
        }
    }

    /* JADX INFO: renamed from: y */
    public void mo51344y() {
        if (C10554vf.m51549vf(this.f47923pw)) {
            C11112ab.m54270vf((View) this.f47913m, 8);
        } else {
            C11112ab.m54246i(this.f47895dt);
        }
    }

    @Override // com.byazt.p716vd.InterfaceC10318vf
    /* JADX INFO: renamed from: vf */
    public void mo50396vf(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f47891cp = true;
        if (m51384ot()) {
            this.f47942yz.mo33212vf(this, surfaceTexture);
        }
    }

    @Override // com.byazt.p716vd.InterfaceC10318vf
    /* JADX INFO: renamed from: vf */
    public boolean mo50397vf(SurfaceTexture surfaceTexture) {
        this.f47891cp = false;
        if (!m51384ot()) {
            return true;
        }
        this.f47942yz.mo33177a(this, surfaceTexture);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void mo51329g() {
        TTProgressBar tTProgressBar = this.f47911lg;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(0);
            this.f47911lg.setSecondaryProgress(0);
        }
        mo51328dt(8);
        if (m51404yz()) {
            this.f47885a.setVisibility(8);
        }
        ImageView imageView = this.f47934w;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.f47934w.setBackground(null);
        }
        ImageView imageView2 = this.f47901g;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
            this.f47901g.setBackground(null);
        }
        mo51328dt(8);
        C11112ab.m54270vf(this.f47939y, 8);
        C11112ab.m54270vf((View) this.f47901g, 8);
        C11112ab.m54270vf(this.f47900fo, 8);
        C11112ab.m54270vf((View) this.f47943z, 8);
        C11112ab.m54270vf((View) this.f47910l, 8);
        C11112ab.m54270vf((View) this.f47908ju, 8);
        C11112ab.m54270vf(this.f47941yq, 8);
        C11112ab.m54270vf((View) this.f47897em, 8);
        C10246lg c10246lg = this.f47930td;
        if (c10246lg != null) {
            c10246lg.m50052vf(true);
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean mo51345z() {
        return this.f47920ot;
    }

    /* JADX INFO: renamed from: vf */
    public void mo51342vf(boolean z, boolean z2, boolean z3) {
        C11112ab.m54270vf((View) this.f47911lg, 0);
        C11112ab.m54270vf((View) this.f47928t, (z && (C11112ab.m54238dt(this.f47895dt) && C11112ab.m54238dt(this.f47913m))) ? 0 : 8);
    }

    /* JADX INFO: renamed from: vf */
    public void mo51341vf(boolean z, boolean z2) {
        C11112ab.m54270vf((View) this.f47911lg, z ? 0 : 8);
        C11112ab.m54270vf((View) this.f47928t, 8);
    }

    /* JADX INFO: renamed from: l */
    public void mo50056l() {
        mo51341vf(true, false);
    }

    /* JADX INFO: renamed from: ju */
    public boolean mo51331ju() {
        return this.f47891cp;
    }

    /* JADX INFO: renamed from: dt */
    public void mo51328dt(int i) {
        this.f47921p = i;
        C11112ab.m54270vf(this.f47933vf, i);
    }

    /* JADX INFO: renamed from: lg */
    public boolean mo50015lg() {
        C10246lg c10246lg = this.f47930td;
        return c10246lg != null && c10246lg.m50053vf();
    }

    /* JADX INFO: renamed from: yz */
    public boolean m51404yz() {
        return !this.f47896e.contains(InterfaceC8550a.vf.alwayShowMediaView) || this.f47920ot;
    }

    /* JADX INFO: renamed from: vf */
    public void m51399vf(C10068vf c10068vf) {
        this.f47937xj = c10068vf;
        C10012vf c10012vf = this.f47925r;
        if (c10012vf != null) {
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48089vf(c10068vf);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: vf */
    public void mo39428vf(Drawable drawable) {
        View view = this.f47933vf;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8550a
    /* JADX INFO: renamed from: vf */
    public void mo39427vf(int i) {
        C11112ab.m54270vf((View) this.f47919oi, i);
    }

    /* JADX INFO: renamed from: i */
    public void m51382i(boolean z) {
        this.f47887au = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m51396vf(C7966vf.vf vfVar) {
        this.f47938xp = vfVar;
        InterfaceC8941t interfaceC8941t = this.f47902gn;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41818vf(vfVar);
        }
    }
}
