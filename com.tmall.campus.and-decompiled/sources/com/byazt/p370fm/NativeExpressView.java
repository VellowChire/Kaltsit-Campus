package com.byazt.p370fm;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.cxp.C7462i;
import com.byazt.egh.InterfaceC7631vf;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.fdf.C7760t;
import com.byazt.fdf.InterfaceC7759a;
import com.byazt.kur.C8707vf;
import com.byazt.lgj.C8791a;
import com.byazt.lrx.SSWebView;
import com.byazt.oev.AbstractC9279vf;
import com.byazt.oev.C9278t;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7069dg;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7109r;
import com.byazt.p277be.C7169vf;
import com.byazt.p278bf.C7176vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p377fu.C7885dt;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p399gv.C8075y;
import com.byazt.p399gv.C8076z;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p454ja.InterfaceC8490dt;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8568fo;
import com.byazt.p468js.C8570i;
import com.byazt.p475kb.C8585vf;
import com.byazt.p480kh.C8613t;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p537nb.C9092g;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p537nb.InterfaceC9106y;
import com.byazt.p568on.C9321a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9393dt;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9405mj;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9411r;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p582pf.C9455vf;
import com.byazt.p584ph.C9472a;
import com.byazt.p584ph.C9474i;
import com.byazt.p584ph.C9475mj;
import com.byazt.p584ph.C9476t;
import com.byazt.p584ph.C9478w;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p702um.InterfaceC10234vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p752ws.C10532p;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p762xc.C10647a;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.C10654l;
import com.byazt.p762xc.C10657qa;
import com.byazt.p762xc.C10660w;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p762xc.InterfaceC10649fo;
import com.byazt.p762xc.InterfaceC10650g;
import com.byazt.p762xc.InterfaceC10655lg;
import com.byazt.p762xc.InterfaceC10658t;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.p777xt.C10834mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.byazt.qhs.InterfaceC9586t;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.byazt.sto.C10008a;
import com.byazt.sto.C10012vf;
import com.byazt.wwl.C10582vf;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 2236})
public class NativeExpressView extends FrameLayout implements InterfaceC10655lg, InterfaceC10661y, InterfaceC8490dt, InterfaceC10234vf, InterfaceC7837qa, InterfaceC7845z, InterfaceC7759a {

    /* JADX INFO: renamed from: tn */
    public static int f33328tn = 500;

    /* JADX INFO: renamed from: a */
    public int f33329a;

    /* JADX INFO: renamed from: ab */
    public final AtomicBoolean f33330ab;

    /* JADX INFO: renamed from: au */
    public C10660w f33331au;

    /* JADX INFO: renamed from: b */
    public List<InterfaceC10649fo> f33332b;

    /* JADX INFO: renamed from: bp */
    public final Runnable f33333bp;

    /* JADX INFO: renamed from: c */
    public boolean f33334c;

    /* JADX INFO: renamed from: cp */
    public boolean f33335cp;

    /* JADX INFO: renamed from: cz */
    public InterfaceC10658t f33336cz;

    /* JADX INFO: renamed from: d */
    public C7821cp f33337d;

    /* JADX INFO: renamed from: dd */
    public C9478w f33338dd;

    /* JADX INFO: renamed from: dg */
    public InterfaceC10648dt<? extends View> f33339dg;

    /* JADX INFO: renamed from: dh */
    public boolean f33340dh;

    /* JADX INFO: renamed from: dt */
    public Dialog f33341dt;

    /* JADX INFO: renamed from: e */
    public C10008a f33342e;

    /* JADX INFO: renamed from: em */
    public C7843ww f33343em;

    /* JADX INFO: renamed from: f */
    public FrameLayout f33344f;

    /* JADX INFO: renamed from: fj */
    public FrameLayout f33345fj;

    /* JADX INFO: renamed from: fo */
    public String f33346fo;

    /* JADX INFO: renamed from: g */
    public C7088k f33347g;

    /* JADX INFO: renamed from: gn */
    public boolean f33348gn;

    /* JADX INFO: renamed from: gq */
    public float f33349gq;

    /* JADX INFO: renamed from: gt */
    public float f33350gt;

    /* JADX INFO: renamed from: h */
    public FrameLayout f33351h;

    /* JADX INFO: renamed from: hz */
    public float f33352hz;

    /* JADX INFO: renamed from: i */
    public AbstractC7841vf f33353i;

    /* JADX INFO: renamed from: if */
    public C9475mj f33354if;

    /* JADX INFO: renamed from: jq */
    public boolean f33355jq;

    /* JADX INFO: renamed from: jr */
    public InterfaceC10649fo.vf f33356jr;

    /* JADX INFO: renamed from: ju */
    public InterfaceC8551t.t f33357ju;

    /* JADX INFO: renamed from: k */
    public final ViewTreeObserver.OnScrollChangedListener f33358k;

    /* JADX INFO: renamed from: kn */
    public SparseArray<AbstractViewOnClickListenerC10009dt.vf> f33359kn;

    /* JADX INFO: renamed from: l */
    public InterfaceC8551t.dt f33360l;

    /* JADX INFO: renamed from: lg */
    public boolean f33361lg;

    /* JADX INFO: renamed from: ls */
    public C10653ju f33362ls;

    /* JADX INFO: renamed from: m */
    public Runnable f33363m;

    /* JADX INFO: renamed from: mg */
    public InterfaceC7631vf f33364mg;

    /* JADX INFO: renamed from: mj */
    public String f33365mj;

    /* JADX INFO: renamed from: mp */
    public final AtomicBoolean f33366mp;

    /* JADX INFO: renamed from: mq */
    public long f33367mq;

    /* JADX INFO: renamed from: my */
    public float f33368my;

    /* JADX INFO: renamed from: n */
    public C7069dg f33369n;

    /* JADX INFO: renamed from: o */
    public C10657qa f33370o;

    /* JADX INFO: renamed from: oi */
    public final Runnable f33371oi;

    /* JADX INFO: renamed from: or */
    public InterfaceC9586t f33372or;

    /* JADX INFO: renamed from: ot */
    public FrameLayout f33373ot;

    /* JADX INFO: renamed from: p */
    public C10012vf f33374p;

    /* JADX INFO: renamed from: po */
    public final C8570i f33375po;

    /* JADX INFO: renamed from: pw */
    public final AtomicBoolean f33376pw;

    /* JADX INFO: renamed from: qa */
    public boolean f33377qa;

    /* JADX INFO: renamed from: r */
    public C7169vf f33378r;

    /* JADX INFO: renamed from: s */
    public FrameLayout f33379s;

    /* JADX INFO: renamed from: sh */
    public final Runnable f33380sh;

    /* JADX INFO: renamed from: t */
    public C7555a f33381t;

    /* JADX INFO: renamed from: tc */
    public InterfaceC10650g f33382tc;

    /* JADX INFO: renamed from: td */
    public float f33383td;

    /* JADX INFO: renamed from: u */
    public C10647a f33384u;

    /* JADX INFO: renamed from: vc */
    public View f33385vc;

    /* JADX INFO: renamed from: vf */
    public boolean f33386vf;

    /* JADX INFO: renamed from: w */
    public final Context f33387w;

    /* JADX INFO: renamed from: ww */
    public String f33388ww;

    /* JADX INFO: renamed from: x */
    public C7822cz f33389x;

    /* JADX INFO: renamed from: xj */
    public FrameLayout f33390xj;

    /* JADX INFO: renamed from: xp */
    public volatile C10651h f33391xp;

    /* JADX INFO: renamed from: y */
    public C7762a f33392y;

    /* JADX INFO: renamed from: yf */
    public boolean f33393yf;

    /* JADX INFO: renamed from: yq */
    public ThemeStatusBroadcastReceiver f33394yq;

    /* JADX INFO: renamed from: yz */
    public float f33395yz;

    /* JADX INFO: renamed from: z */
    public ExpressVideoView f33396z;

    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        return 0;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public void mo30475a(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30476dt() {
    }

    /* JADX INFO: renamed from: dt */
    public void mo30477dt(int i) {
    }

    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
    }

    public InterfaceC8551t getVideoController() {
        return null;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
    }

    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
    }

    public void setPauseFromExpressView(boolean z) {
    }

    public void setTimeUpdate(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public int mo30483t() {
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public void mo30484t(int i) {
    }

    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        return 0L;
    }

    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30489vf(int i, String str) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(C7088k c7088k) {
    }

    @Override // com.byazt.fdf.InterfaceC7759a
    /* JADX INFO: renamed from: vf */
    public void mo34080vf(String str) {
    }

    /* JADX INFO: renamed from: y */
    public void mo30493y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m34425w(int i) {
        if (this.f33330ab.get() && this.f33375po.m39587vf()) {
            this.f33375po.m39584vf(C9411r.m44708a(this), i);
        }
    }

    public NativeExpressView(Context context, C7088k c7088k, C7762a c7762a, String str) {
        super(context);
        this.f33386vf = true;
        this.f33329a = 0;
        this.f33365mj = C7555a.AD_TAG_FEED;
        this.f33376pw = new AtomicBoolean(false);
        this.f33388ww = null;
        this.f33377qa = false;
        this.f33355jq = false;
        this.f33334c = false;
        this.f33348gn = false;
        this.f33330ab = new AtomicBoolean(false);
        this.f33335cp = false;
        this.f33366mp = new AtomicBoolean(false);
        this.f33358k = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.fm.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m34425w(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f33333bp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f33333bp, 500L);
            }
        };
        this.f33333bp = new Runnable() { // from class: com.byazt.fm.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                if (C9411r.m44710a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m34437mj(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m34437mj(8);
                }
            }
        };
        this.f33371oi = new Runnable() { // from class: com.byazt.fm.NativeExpressView.6
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(0);
            }
        };
        this.f33380sh = new Runnable() { // from class: com.byazt.fm.NativeExpressView.7
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(8);
            }
        };
        this.f33359kn = new SparseArray<>();
        this.f33352hz = -1.0f;
        this.f33350gt = -1.0f;
        this.f33349gq = -1.0f;
        this.f33368my = -1.0f;
        this.f33367mq = 0L;
        this.f33365mj = str;
        this.f33387w = context;
        this.f33347g = c7088k;
        this.f33375po = new C8570i(c7088k, str);
        this.f33392y = c7762a;
        mo34451z();
    }

    public NativeExpressView(boolean z, Context context, C7088k c7088k, C7762a c7762a, String str, boolean z2) {
        super(context);
        this.f33386vf = true;
        this.f33329a = 0;
        this.f33365mj = C7555a.AD_TAG_FEED;
        this.f33376pw = new AtomicBoolean(false);
        this.f33388ww = null;
        this.f33377qa = false;
        this.f33355jq = false;
        this.f33334c = false;
        this.f33348gn = false;
        this.f33330ab = new AtomicBoolean(false);
        this.f33335cp = false;
        this.f33366mp = new AtomicBoolean(false);
        this.f33358k = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.fm.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m34425w(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f33333bp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f33333bp, 500L);
            }
        };
        this.f33333bp = new Runnable() { // from class: com.byazt.fm.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                if (C9411r.m44710a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m34437mj(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m34437mj(8);
                }
            }
        };
        this.f33371oi = new Runnable() { // from class: com.byazt.fm.NativeExpressView.6
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(0);
            }
        };
        this.f33380sh = new Runnable() { // from class: com.byazt.fm.NativeExpressView.7
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(8);
            }
        };
        this.f33359kn = new SparseArray<>();
        this.f33352hz = -1.0f;
        this.f33350gt = -1.0f;
        this.f33349gq = -1.0f;
        this.f33368my = -1.0f;
        this.f33367mq = 0L;
        this.f33365mj = str;
        this.f33387w = context;
        this.f33347g = c7088k;
        this.f33375po = new C8570i(c7088k, str);
        this.f33392y = c7762a;
        this.f33377qa = z;
        this.f33334c = z2;
        mo34451z();
    }

    public NativeExpressView(Context context, C7088k c7088k, C7762a c7762a, String str, boolean z) {
        super(context);
        this.f33386vf = true;
        this.f33329a = 0;
        this.f33365mj = C7555a.AD_TAG_FEED;
        this.f33376pw = new AtomicBoolean(false);
        this.f33388ww = null;
        this.f33377qa = false;
        this.f33355jq = false;
        this.f33334c = false;
        this.f33348gn = false;
        this.f33330ab = new AtomicBoolean(false);
        this.f33335cp = false;
        this.f33366mp = new AtomicBoolean(false);
        this.f33358k = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.fm.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m34425w(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f33333bp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f33333bp, 500L);
            }
        };
        this.f33333bp = new Runnable() { // from class: com.byazt.fm.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                if (C9411r.m44710a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m34437mj(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m34437mj(8);
                }
            }
        };
        this.f33371oi = new Runnable() { // from class: com.byazt.fm.NativeExpressView.6
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(0);
            }
        };
        this.f33380sh = new Runnable() { // from class: com.byazt.fm.NativeExpressView.7
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(8);
            }
        };
        this.f33359kn = new SparseArray<>();
        this.f33352hz = -1.0f;
        this.f33350gt = -1.0f;
        this.f33349gq = -1.0f;
        this.f33368my = -1.0f;
        this.f33367mq = 0L;
        this.f33365mj = str;
        this.f33387w = context;
        this.f33347g = c7088k;
        this.f33375po = new C8570i(c7088k, str);
        this.f33392y = c7762a;
        this.f33334c = z;
        if (c7762a.mo28807c() == 9) {
            this.f33377qa = c7762a.mo28819lg() == 2;
        }
        mo34451z();
    }

    public NativeExpressView(Context context, C7088k c7088k, C7762a c7762a, String str, boolean z, String str2) {
        super(context);
        this.f33386vf = true;
        this.f33329a = 0;
        this.f33365mj = C7555a.AD_TAG_FEED;
        this.f33376pw = new AtomicBoolean(false);
        this.f33388ww = null;
        this.f33377qa = false;
        this.f33355jq = false;
        this.f33334c = false;
        this.f33348gn = false;
        this.f33330ab = new AtomicBoolean(false);
        this.f33335cp = false;
        this.f33366mp = new AtomicBoolean(false);
        this.f33358k = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.fm.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m34425w(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f33333bp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f33333bp, 500L);
            }
        };
        this.f33333bp = new Runnable() { // from class: com.byazt.fm.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                if (C9411r.m44710a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m34437mj(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m34437mj(8);
                }
            }
        };
        this.f33371oi = new Runnable() { // from class: com.byazt.fm.NativeExpressView.6
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(0);
            }
        };
        this.f33380sh = new Runnable() { // from class: com.byazt.fm.NativeExpressView.7
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m34437mj(8);
            }
        };
        this.f33359kn = new SparseArray<>();
        this.f33352hz = -1.0f;
        this.f33350gt = -1.0f;
        this.f33349gq = -1.0f;
        this.f33368my = -1.0f;
        this.f33367mq = 0L;
        this.f33365mj = str;
        this.f33387w = context;
        this.f33347g = c7088k;
        this.f33375po = new C8570i(c7088k, str);
        this.f33346fo = str2;
        this.f33392y = c7762a;
        this.f33334c = z;
        if (c7762a.mo28807c() == 9) {
            this.f33377qa = c7762a.mo28819lg() == 2;
        }
        mo34451z();
    }

    /* JADX INFO: renamed from: z */
    public void mo34451z() {
        this.f33373ot = new FrameLayout(this.f33387w);
        this.f33390xj = new FrameLayout(this.f33387w);
        this.f33345fj = new FrameLayout(this.f33387w);
        addView(this.f33373ot);
        addView(this.f33390xj);
        addView(this.f33345fj);
        this.f33332b = new ArrayList();
        C7762a c7762a = this.f33392y;
        if (c7762a != null) {
            this.f33383td = c7762a.mo28830y();
            this.f33395yz = this.f33392y.mo28813g();
            m34404p();
            this.f33388ww = this.f33392y.mo28810dt();
        }
        if (!m34397h()) {
            setBackgroundColor(0);
            setBackgroundResource(R.color.transparent);
            m34400ju();
        }
        m34405pw();
        m34401mg();
        C10657qa c10657qa = this.f33370o;
        if (c10657qa != null) {
            this.f33343em = (C7843ww) c10657qa.m52093a();
        }
        if (m34427ww()) {
            this.f33389x = new C7822cz(this);
        }
    }

    public C8570i getAdShowTime() {
        return this.f33375po;
    }

    /* JADX INFO: renamed from: ju */
    private void m34400ju() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = new ThemeStatusBroadcastReceiver();
        this.f33394yq = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.m49934vf(this);
    }

    /* JADX INFO: renamed from: h */
    private boolean m34397h() {
        return m34428yz() && C7084if.m28061vf(this.f33347g) == 1;
    }

    /* JADX INFO: renamed from: p */
    private void m34404p() {
        C7762a c7762a;
        if (TextUtils.equals(this.f33365mj, "splash_ad") && (c7762a = this.f33392y) != null && this.f33395yz == c7762a.mo28820mj() && this.f33383td == this.f33392y.mo28828w()) {
            this.f33395yz = C11112ab.m54235dt(this.f33387w, this.f33395yz);
            int iM54234dt = C11112ab.m54234dt(this.f33387w);
            if (this.f33383td < iM54234dt) {
                this.f33383td = C11112ab.m54235dt(this.f33387w, r0);
            } else {
                this.f33383td = C11112ab.m54235dt(this.f33387w, r1);
            }
        }
    }

    public SSWebView getWebView() {
        C7843ww c7843ww = this.f33343em;
        if (c7843ww == null) {
            return null;
        }
        return c7843ww.mo34646vf();
    }

    /* JADX INFO: renamed from: e */
    private void m34395e() {
        try {
            if (this.f33394yq == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.openadsdk.themeTypeChangeReceiver");
            this.f33387w.registerReceiver(this.f33394yq, intentFilter, C11136po.m54542td(), null);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: pw */
    private void m34405pw() {
        C10653ju.vf vfVar;
        List<C7109r> listM28346pv;
        C7109r c7109r;
        boolean zM28069y = C7084if.m28069y(this.f33347g);
        JSONObject jSONObjectM40894vf = null;
        if (!m34397h()) {
            boolean z = C7084if.m28049a(this.f33347g) == 9 || C7084if.m28049a(this.f33347g) == 0;
            if (zM28069y) {
                jSONObjectM40894vf = C8791a.m40898vf(this.f33347g, C8791a.m40893vf(this.f33383td, this.f33395yz, this.f33377qa), C8791a.m40896vf(this.f33347g), false, this.f33346fo, z);
            } else if (C7084if.m28052fo(this.f33347g)) {
                if (C7084if.m28068w(this.f33347g) != null && !TextUtils.isEmpty(C7084if.m28068w(this.f33347g).m28016g())) {
                    jSONObjectM40894vf = C9488fo.m45374vf(C7084if.m28068w(this.f33347g).m28016g(), C7084if.m28068w(this.f33347g).m28014fo(), (InterfaceC9492t) null);
                }
            } else {
                jSONObjectM40894vf = C8791a.m40894vf(this.f33383td, this.f33395yz, this.f33377qa, this.f33347g, z);
            }
            if (C7084if.m28068w(this.f33347g) != null) {
                C9393dt.m44375vf().m44385vf(C7084if.m28068w(this.f33347g).m28010a());
            }
            if (C7084if.m28058mj(this.f33347g) != null) {
                C9393dt.m44375vf().m44385vf(C7084if.m28058mj(this.f33347g).m27997vf());
            }
        }
        this.f33364mg = m34386a(jSONObjectM40894vf);
        if (m34397h()) {
            this.f33382tc = new C7820c();
        } else {
            this.f33382tc = new C7825fo(this.f33364mg, this.f33365mj, this.f33347g, this.f33388ww);
        }
        boolean zM34410td = m34410td();
        if (C7084if.m28052fo(this.f33347g) || C7084if.m28057l(this.f33347g) || AbstractC9279vf.m43842a(this.f33347g) || m34427ww()) {
            C9472a.vf vfVar2 = new C9472a.vf();
            vfVar2.m45196i(C9488fo.m45373vf(this.f33347g, (View) this, false));
            vfVar2.m45199vf((InterfaceC9088cp) this.f33382tc);
            vfVar2.m45198vf(this.f33383td);
            vfVar2.m45194a(this.f33395yz);
            vfVar2.m45197i(m34427ww());
            vfVar2.m45201z(1);
            vfVar = vfVar2;
        } else {
            vfVar = new C10653ju.vf();
        }
        vfVar.m52076t(zM28069y);
        if (TextUtils.equals(this.f33365mj, "splash_ad")) {
            vfVar.m52085w(C8076z.m36213i());
        }
        if (C7084if.m28049a(this.f33347g) == 3 && C10582vf.m51630dt(this.f33347g) && (listM28346pv = this.f33347g.m28346pv()) != null && !listM28346pv.isEmpty() && (c7109r = listM28346pv.get(0)) != null) {
            vfVar.m52068g(c7109r.m28759vf());
            vfVar.m52078vf(new UpieImageView(this.f33387w, C10582vf.m51632g(this.f33347g), AbstractC7655vf.m33171vf(this.f33347g), C10582vf.m51631fo(this.f33347g)));
        }
        this.f33362ls = vfVar.m52080vf(this.f33365mj).m52059a(this.f33347g.mo28171dt()).m52074t(C11136po.m54545tn(this.f33347g)).m52063dt(this.f33347g.mo28488w_()).m52082vf(jSONObjectM40894vf).m52079vf(this.f33382tc).m52077vf(C9390c.m44357a().m52405vf(this.f33365mj, C7084if.m28049a(this.f33347g))).m52061a(zM34410td).m52058a(this.f33347g.m28415ud()).m52073t(this.f33347g.mo28209g()).m52070i(C8791a.m40890dt(this.f33347g)).m52081vf(C8791a.m40891i(this.f33347g)).m52062dt(getRenderThread()).m52069i(this.f33347g.m28193fb()).m52084w(this.f33347g.m28147cf()).m52071mj(this.f33347g.m28207fx()).m52060a(this.f33347g.m28508xn()).m52075t(this.f33347g.m28130am()).m52064dt(this.f33347g.m28250iu()).m52067g(this.f33347g.m28338pb()).m52086y(this.f33347g.m28137bh()).m52072mj(this.f33347g.m28404te()).m52087y("https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/").m52083vf(C9420y.m44864qa().m44888dt()).m52066fo(this.f33347g.m28315n()).m52065dt(C9390c.m44357a().m52230cf()).mo45200vf();
    }

    private int getRenderThread() {
        if ((m34428yz() && C9390c.m44357a().m52426y(C11136po.m54514l(this.f33347g)) == 4) || (C7462i.m31753vf().m31767l() & 2) == 2) {
            return 1;
        }
        return C7084if.m28051dt(this.f33347g);
    }

    /* JADX INFO: renamed from: ww */
    private boolean m34427ww() {
        C7762a c7762a = this.f33392y;
        return c7762a != null && C9414td.f41929dt >= 5900 && c7762a.mo28829ww();
    }

    /* JADX INFO: renamed from: td */
    private boolean m34410td() {
        if (TextUtils.equals(this.f33365mj, "rewarded_video") || TextUtils.equals(this.f33365mj, "fullscreen_interstitial_ad")) {
            return this.f33347g.m28492wj();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC7631vf m34386a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        C8568fo c8568fo = new C8568fo(this.f33365mj, this.f33347g, jSONObject2, jSONObject);
        c8568fo.m39564vf(jSONObject2, "webview_source", (Object) 1);
        return c8568fo;
    }

    /* JADX INFO: renamed from: yz */
    private boolean m34428yz() {
        return TextUtils.equals(this.f33365mj, "splash_ad") || TextUtils.equals(this.f33365mj, "cache_splash_ad");
    }

    /* JADX INFO: renamed from: mg */
    private void m34401mg() {
        this.f33329a = C7084if.m28049a(this.f33347g);
        if (m34428yz() && C7084if.m28061vf(this.f33347g) == 1) {
            this.f33329a = 1000;
        }
        C8585vf c8585vf = new C8585vf(this.f33347g, new WeakReference(this));
        int i = this.f33329a;
        if (i == 3) {
            C10647a c10647a = new C10647a(this.f33387w, this.f33362ls, this.f33394yq, this.f33334c, new C10834mj(), this, c8585vf);
            this.f33384u = c10647a;
            this.f33332b.add(c10647a);
            this.f33384u.m51951vf(C9390c.m44357a().m52442zv());
        } else if (i == 7) {
            C9474i c9474i = new C9474i(this.f33387w, this.f33347g, (C9472a) this.f33362ls, this);
            this.f33348gn = c9474i.m45283fo();
            C9478w c9478w = new C9478w(this.f33387w, c9474i, this, this.f33362ls, this);
            this.f33338dd = c9478w;
            this.f33332b.add(c9478w);
        } else if (i == 10) {
            C9475mj c9475mj = new C9475mj(this.f33387w, this.f33347g, (C9472a) this.f33362ls, this);
            this.f33354if = c9475mj;
            this.f33348gn = c9475mj.m45283fo();
            this.f33338dd = new C9478w(this.f33387w, this.f33354if, this, this.f33362ls, this);
            if (C7084if.m28067vf(C11136po.m54586z(this.f33347g))) {
                this.f33354if.m45296vf(new InterfaceC9106y() { // from class: com.byazt.fm.NativeExpressView.8
                    @Override // com.byazt.p537nb.InterfaceC9106y
                    /* JADX INFO: renamed from: a */
                    public void mo34452a(C9092g.vf vfVar) {
                    }

                    @Override // com.byazt.p537nb.InterfaceC9106y
                    /* JADX INFO: renamed from: vf */
                    public void mo34453vf(C9092g.vf vfVar) {
                        try {
                            C7823dt.m34515vf(vfVar.m42633i(), NativeExpressView.this.f33362ls.m52000i());
                        } catch (Exception unused) {
                        }
                    }
                });
            }
            this.f33332b.add(this.f33338dd);
        } else if (i != 1000) {
            C7843ww c7843ww = new C7843ww(this.f33387w, this.f33362ls, this.f33394yq, this.f33364mg, this.f33347g, this.f33382tc, this);
            this.f33343em = c7843ww;
            C10657qa c10657qa = new C10657qa(this.f33387w, this.f33362ls, c7843ww, this);
            this.f33370o = c10657qa;
            this.f33332b.add(c10657qa);
        }
        int iM28059t = C7084if.m28059t(this.f33347g);
        if (iM28059t > 0 && m34427ww() && TextUtils.equals(this.f33365mj, C7555a.AD_TAG_FEED)) {
            this.f33332b.add(new C9478w(this.f33387w, new C9278t(this.f33387w, this.f33347g, (C9472a) this.f33362ls, this), this, this.f33362ls, this));
        } else {
            boolean z = iM28059t == 1;
            this.f33386vf = z;
            if (z || this.f33329a == 1000) {
                C10660w c10660w = new C10660w(this.f33387w, this.f33362ls, new C7840tn(this, this.f33394yq, this.f33362ls));
                this.f33331au = c10660w;
                this.f33332b.add(c10660w);
            } else if (AbstractC9279vf.m43842a(this.f33347g)) {
                this.f33332b.add(new C9478w(this.f33387w, new C9278t(this.f33387w, this.f33347g, (C9472a) this.f33362ls, this), this, this.f33362ls, this));
            }
        }
        this.f33356jr = new C10654l(this.f33332b, this.f33382tc);
    }

    public void setVideoAdListener(InterfaceC8551t.dt dtVar) {
        this.f33360l = dtVar;
    }

    public void setVideoAdInteractionListener(InterfaceC8551t.t tVar) {
        this.f33357ju = tVar;
    }

    public void setOuterDislike(Dialog dialog) {
        BackupView backupView;
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt != null && (interfaceC10648dt instanceof C7840tn) && (backupView = (BackupView) interfaceC10648dt.mo34605mj()) != null) {
            backupView.setDislikeOuter(dialog);
        }
        this.f33341dt = dialog;
        C7088k c7088k = this.f33347g;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), dialog, Dialog.class);
        }
    }

    public void setDislike(C7555a c7555a) {
        BackupView backupView;
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt != null && (interfaceC10648dt instanceof C7840tn) && (backupView = (BackupView) interfaceC10648dt.mo34605mj()) != null) {
            backupView.setDislikeInner(c7555a);
        }
        this.f33381t = c7555a;
        C7088k c7088k = this.f33347g;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), c7555a, C7555a.class);
        }
    }

    public void setExpressInteractionListener(AbstractC7841vf abstractC7841vf) {
        this.f33353i = abstractC7841vf;
    }

    public void setClickCreativeListener(C10012vf c10012vf) {
        this.f33374p = c10012vf;
    }

    public C10012vf getClickCreativeListener() {
        return this.f33374p;
    }

    public C10008a getClickListener() {
        return this.f33342e;
    }

    public void setClickListener(C10008a c10008a) {
        this.f33342e = c10008a;
    }

    public void setBackupListener(InterfaceC10658t interfaceC10658t) {
        this.f33336cz = interfaceC10658t;
        C10660w c10660w = this.f33331au;
        if (c10660w != null) {
            c10660w.m52095vf(interfaceC10658t);
        }
    }

    /* JADX INFO: renamed from: lg */
    public void m34436lg() {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt instanceof InterfaceC7827h) {
            ((InterfaceC7827h) interfaceC10648dt).mo34526y();
        } else if (interfaceC10648dt instanceof C9474i) {
            ((C9474i) interfaceC10648dt).m45289lg();
        }
        m34396gn();
    }

    /* JADX INFO: renamed from: gn */
    private void m34396gn() {
        if (m34397h()) {
            return;
        }
        m34395e();
    }

    /* JADX INFO: renamed from: mj */
    public void m34437mj(int i) {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof InterfaceC7827h)) {
            return;
        }
        ((InterfaceC7827h) interfaceC10648dt).mo34524a(i);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        removeCallbacks(this.f33380sh);
        removeCallbacks(this.f33371oi);
        if (i == 0) {
            postDelayed(this.f33371oi, 50L);
        } else {
            postDelayed(this.f33380sh, 50L);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m34425w(z ? 53 : 54);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z ? getVisibility() : 8);
        }
        C7843ww c7843ww = this.f33343em;
        if (c7843ww != null) {
            c7843ww.m34635a(z);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m34440t(boolean z) {
        C7843ww c7843ww = this.f33343em;
        if (c7843ww != null) {
            c7843ww.m34645t(z);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m34450y(int i) {
        this.f33362ls.m52015vf(i);
    }

    /* JADX INFO: renamed from: qa */
    public void m34439qa() {
        if (C9390c.m44357a().m52395ty() && this.f33340dh) {
            if (this.f33353i != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    this.f33353i.mo30498vf(this, C9405mj.m44681vf(-16), -16);
                    return;
                } else {
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.fm.NativeExpressView.9
                        @Override // java.lang.Runnable
                        public void run() {
                            if (NativeExpressView.this.f33353i != null) {
                                NativeExpressView.this.f33353i.mo30498vf(NativeExpressView.this, C9405mj.m44681vf(-16), -16);
                            }
                        }
                    });
                    return;
                }
            }
            return;
        }
        if (C9390c.m44357a().m52442zv() && C8075y.m36208vf()) {
            C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.fm.NativeExpressView.10
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressView.this.m34403n();
                }
            });
        } else {
            m34403n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m34403n() {
        InterfaceC7631vf interfaceC7631vf = this.f33364mg;
        if (interfaceC7631vf instanceof C8568fo) {
            ((C8568fo) interfaceC7631vf).m39538a(this.f33362ls.m52018y());
        }
        this.f33364mg.mo39558vf();
        this.f33356jr.mo51957vf(this);
        this.f33356jr.mo51955vf();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C7822cz c7822cz;
        if (m34427ww() && (c7822cz = this.f33389x) != null) {
            return c7822cz.m34509vf(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C7822cz c7822cz;
        if (m34427ww() && (c7822cz = this.f33389x) != null) {
            return c7822cz.m34508a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        SparseArray<AbstractViewOnClickListenerC10009dt.vf> sparseArray;
        C10012vf c10012vf = this.f33374p;
        int i2 = 0;
        if (c10012vf != null) {
            c10012vf.m48339t(motionEvent.getDeviceId());
            this.f33374p.m48336a(motionEvent.getSource());
            this.f33374p.m48338dt(motionEvent.getToolType(0));
        }
        C10008a c10008a = this.f33342e;
        if (c10008a != null) {
            c10008a.m48339t(motionEvent.getDeviceId());
            this.f33342e.m48336a(motionEvent.getSource());
            this.f33342e.m48338dt(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f33352hz = motionEvent.getRawX();
            this.f33350gt = motionEvent.getRawY();
            this.f33367mq = System.currentTimeMillis();
        } else {
            i2 = 3;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    i2 = actionMasked != 3 ? -1 : 4;
                } else {
                    this.f33349gq += Math.abs(motionEvent.getX() - this.f33352hz);
                    this.f33368my += Math.abs(motionEvent.getY() - this.f33350gt);
                    this.f33352hz = motionEvent.getX();
                    this.f33350gt = motionEvent.getY();
                    i = (System.currentTimeMillis() - this.f33367mq <= 200 || (this.f33349gq <= 8.0f && this.f33368my <= 8.0f)) ? 2 : 1;
                }
            }
            sparseArray = this.f33359kn;
            if (sparseArray != null) {
                sparseArray.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC10009dt.vf(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        i = i2;
        sparseArray = this.f33359kn;
        if (sparseArray != null) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m34445vf(View view, int i, InterfaceC8047t interfaceC8047t, C7069dg c7069dg) {
        this.f33369n = c7069dg;
        mo30416vf(view, i, interfaceC8047t, -1);
        this.f33369n = null;
    }

    @Override // com.byazt.fdf.InterfaceC7759a
    /* JADX INFO: renamed from: vf */
    public boolean mo34081vf(String str, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C7760t c7760t) {
        str.hashCode();
        switch (str) {
            case "clickEvent":
            case "convert":
                m34421vf(abstractViewOnTouchListenerC8137t, c7760t, 2);
                return true;
            case "resumeVideo":
                mo30488vf(3);
                return true;
            case "pauseVideo":
                mo30488vf(2);
                return true;
            case "skip":
                mo30492w();
                return true;
            case "close":
                mo30482mj();
                return true;
            case "videoControl":
                m34421vf(abstractViewOnTouchListenerC8137t, c7760t, 4);
                return true;
            case "muteVideo":
                mo30491vf(!this.f33334c);
                return true;
            case "interactiveFinish":
                m34417vf(c7760t);
                return true;
            case "dislike":
                mo30479g();
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34421vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C7760t c7760t, int i) {
        CharSequence text;
        C7076fo c7076fo = (C7076fo) c7760t.m34089vf("ugen_click_event_params", C7076fo.class);
        C7072e.vf vfVarM27813vf = new C7072e.vf().m27805dt(c7076fo.m27862cz()).m27810t(c7076fo.m27873jq()).m27801a(c7076fo.m27887tn()).m27814vf(c7076fo.m27860c()).m27818vf(abstractViewOnTouchListenerC8137t.m36693n()).m27803a(c7076fo.m27876lg()).m27816vf(c7076fo.m27881qa()).m27813vf(C9475mj.m45304a(c7760t.m34091vf("v3_trigger_name")));
        JSONObject jSONObject = new JSONObject();
        int iM34088vf = c7760t.m34088vf("convert_action_type", 0);
        if (iM34088vf > 0) {
            try {
                jSONObject.put("convertActionType", iM34088vf);
            } catch (Throwable unused) {
            }
        }
        View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
        try {
            if ((viewM36677g instanceof TextView) && (text = ((TextView) viewM36677g).getText()) != null && text.toString().contains("下载")) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused2) {
        }
        vfVarM27813vf.m27819vf(jSONObject);
        mo30416vf(viewM36677g, i, vfVarM27813vf.m27821vf(), -1);
    }

    /* JADX INFO: renamed from: vf */
    public void mo30416vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        C7076fo c7076fo;
        C8154vf c8154vf;
        C10012vf c10012vf;
        C10008a c10008a;
        if (i == -1 || interfaceC8047t == null) {
            return;
        }
        C7072e c7072e = (C7072e) interfaceC8047t;
        C10012vf c10012vf2 = this.f33374p;
        if (c10012vf2 != null) {
            c10012vf2.mo34528i(getDynamicShowType());
        }
        C10008a c10008a2 = this.f33342e;
        if (c10008a2 != null) {
            c10008a2.mo34528i(getDynamicShowType());
        }
        if (i != 1 || (c10008a = this.f33342e) == null) {
            c7076fo = null;
            c8154vf = null;
        } else {
            c7076fo = c10008a.m48335a();
            c8154vf = (C8154vf) this.f33342e.m48344vf(C8154vf.class);
            c8154vf.m36853vf(c8154vf.m36847i());
        }
        if (i == 2 && (c10012vf = this.f33374p) != null) {
            c7076fo = c10012vf.m48335a();
            c8154vf = (C8154vf) this.f33374p.m48344vf(C8154vf.class);
            c8154vf.m36853vf(c8154vf.m36847i());
        }
        try {
            Object obj = c7072e.m27781vf().get("click_extra_map");
            if (c8154vf != null && (obj instanceof Map)) {
                c8154vf.m36853vf((Map<String, Object>) obj);
            }
        } catch (JSONException unused) {
        }
        if (c7076fo == null) {
            c7076fo = new C7076fo();
        }
        if (this.f33369n != null) {
            c7076fo.m27857a(this);
        }
        c7076fo.m27889vf(c7072e.f28942vf);
        c7076fo.m27854a(c7072e.f28926a);
        c7076fo.m27883t(c7072e.f28940t);
        c7076fo.m27863dt(c7072e.f28929dt);
        c7076fo.m27859a(c7072e.f28937lg);
        c7076fo.m27878mj(c7072e.f28941tn);
        c7076fo.m27894vf(C7064cp.m27658vf(this.f33347g, c7072e.f28934jq));
        c7076fo.m27858a(c7072e.f28934jq);
        c7076fo.m27888vf(c7072e.f28939qa);
        c7076fo.m27853a(getShowDLFactorsEventParams());
        SparseArray<AbstractViewOnClickListenerC10009dt.vf> sparseArray = c7072e.f28928cz;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.f33359kn;
        }
        c7076fo.m27892vf(sparseArray);
        JSONObject jSONObjectM27781vf = c7072e.m27781vf();
        c7076fo.m27865dt(jSONObjectM27781vf.optBoolean("is_compliant_download"));
        String strOptString = jSONObjectM27781vf.optString("uchain_event_name");
        c7076fo.m27885t(strOptString);
        c7076fo.m27895vf(this.f33335cp);
        int iOptInt = jSONObjectM27781vf.optInt("convertActionType", Integer.MIN_VALUE);
        if (iOptInt == 1) {
            if (i == 2) {
                C10012vf c10012vf3 = this.f33374p;
                if (c10012vf3 != null) {
                    c10012vf3.mo34529t();
                }
            } else {
                C10008a c10008a3 = this.f33342e;
                if (c10008a3 != null) {
                    c10008a3.mo34529t();
                }
            }
        } else if (iOptInt == 2) {
            if (i == 2) {
                C10012vf c10012vf4 = this.f33374p;
                if (c10012vf4 != null) {
                    c10012vf4.mo34527dt();
                }
            } else {
                C10008a c10008a4 = this.f33342e;
                if (c10008a4 != null) {
                    c10008a4.mo34527dt();
                }
            }
        }
        View view2 = view == null ? this : view;
        String str = c7072e.f28945z;
        C7088k c7088k = this.f33347g;
        int iMo28209g = c7088k != null ? c7088k.mo28209g() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.f33351h;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                m34413vf(view2, c7072e, c7076fo, 0, str, iMo28209g, i2);
                break;
            case 2:
                m34414vf(view2, c7072e, c7076fo, str, iMo28209g, i2);
                break;
            case 3:
                mo30479g();
                break;
            case 4:
                FrameLayout frameLayout2 = this.f33351h;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                C11136po.m54493e(this.f33347g);
                if (C7555a.AD_TAG_FEED.equals(this.f33365mj) && m34406r() && !this.f33361lg && C11136po.m54493e(this.f33347g)) {
                    m34414vf(view2, c7072e, c7076fo, str, iMo28209g, i2);
                } else {
                    m34413vf(view2, c7072e, c7076fo, 0, str, iMo28209g, i2);
                }
                break;
            case 5:
                mo30491vf(!this.f33334c);
                break;
            case 6:
                mo30492w();
                break;
            case 7:
                if (!C11136po.m54573vf(strOptString, this.f33347g, this.f33387w)) {
                    C11124i.m54369vf(this.f33387w, this.f33347g);
                }
                break;
            case 8:
                mo30482mj();
                break;
            case 9:
                m34389a(this.f33347g, this.f33387w, this.f33365mj);
                break;
            case 10:
                m34415vf(this.f33347g, this.f33387w, this.f33365mj);
                break;
            case 12:
                m34409t(this.f33347g, this.f33387w, this.f33365mj);
                break;
            case 13:
                String strOptString2 = jSONObjectM27781vf.optString("openCommonWebUrl", "");
                String strOptString3 = jSONObjectM27781vf.optString("openCommonWebTitle", "");
                if (!TextUtils.isEmpty(strOptString2)) {
                    TTDelegateActivity.m55471dt(this.f33387w, strOptString2, strOptString3);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34414vf(View view, C7072e c7072e, C7076fo c7076fo, String str, int i, int i2) {
        if (C7088k.m28110w(this.f33347g)) {
            return;
        }
        C10012vf c10012vf = this.f33374p;
        if (c10012vf != null) {
            c10012vf.mo34531vf(c7072e);
            m34391a(((C9957vf) this.f33342e.m48344vf(C9957vf.class)).m48081vf(), i2);
            C8154vf c8154vf = (C8154vf) this.f33374p.m48344vf(C8154vf.class);
            m34422vf(c8154vf);
            c8154vf.m36844a(str);
            this.f33374p.m48342vf(c7076fo);
            Map<String, Object> mapM45131vf = C9455vf.m45130vf().m45131vf(this.f33347g.hashCode() + this.f33347g.mo28151cp());
            mapM45131vf.put("convert_tag", c7072e.f28934jq);
            mapM45131vf.put("dpa_convert", C7064cp.m27654dt(this.f33347g.mo28264ju(), c7072e.f28934jq));
            m34446vf(c7072e, mapM45131vf);
            this.f33374p.mo30494vf(view, c7076fo);
        }
        AbstractC7841vf abstractC7841vf = this.f33353i;
        if (abstractC7841vf != null) {
            abstractC7841vf.mo30497vf(this, i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34446vf(C7072e c7072e, Map<String, Object> map) {
        try {
            map.put("live_saas_interaction_type", Integer.valueOf(c7072e.m27781vf().optInt("live_saas_param_interaction_type", -1)));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34422vf(C8154vf c8154vf) {
        C7069dg c7069dg = this.f33369n;
        if (c7069dg != null) {
            HashMap map = new HashMap();
            map.put("custom_express_gesture", 1);
            map.put("express_gesture_type", Integer.valueOf(c7069dg.m27751a()));
            map.put("express_slide_direction", Integer.valueOf(c7069dg.m27752dt()));
            map.put("express_slide_threshold", Double.valueOf(c7069dg.m27753t()));
            c8154vf.m36853vf(map);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34413vf(View view, C7072e c7072e, C7076fo c7076fo, int i, String str, int i2, int i3) {
        if (C7088k.m28110w(this.f33347g)) {
            return;
        }
        C10008a c10008a = this.f33342e;
        if (c10008a != null) {
            c10008a.mo34531vf(c7072e);
            m34391a(((C9957vf) this.f33342e.m48344vf(C9957vf.class)).m48081vf(), i3);
            C8154vf c8154vf = (C8154vf) this.f33342e.m48344vf(C8154vf.class);
            m34422vf(c8154vf);
            c8154vf.m36844a(str);
            this.f33342e.m48342vf(c7076fo);
            Map<String, Object> mapM45131vf = C9455vf.m45130vf().m45131vf(this.f33347g.hashCode() + this.f33347g.mo28151cp());
            mapM45131vf.put("convert_tag", c7072e.f28934jq);
            mapM45131vf.put("dpa_convert", C7064cp.m27654dt(this.f33347g.mo28264ju(), c7072e.f28934jq));
            m34446vf(c7072e, mapM45131vf);
            this.f33342e.mo30494vf(view, c7076fo);
        }
        AbstractC7841vf abstractC7841vf = this.f33353i;
        if (abstractC7841vf != null) {
            abstractC7841vf.mo30497vf(this, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo30415a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        if (i == -1 || interfaceC8047t == null) {
            return;
        }
        C7072e c7072e = (C7072e) interfaceC8047t;
        C7076fo c7076fo = new C7076fo();
        c7076fo.m27892vf(c7072e.f28928cz);
        c7076fo.m27889vf(c7072e.f28942vf);
        c7076fo.m27854a(c7072e.f28926a);
        c7076fo.m27883t(c7072e.f28940t);
        c7076fo.m27863dt(c7072e.f28929dt);
        c7076fo.m27859a(c7072e.f28937lg);
        JSONObject jSONObjectM27781vf = c7072e.m27781vf();
        int iOptInt = jSONObjectM27781vf.optInt("convertActionType", Integer.MIN_VALUE);
        c7076fo.m27865dt(jSONObjectM27781vf.optBoolean("is_compliant_download"));
        if (iOptInt == 1) {
            if (i == 2) {
                this.f33374p.mo34529t();
            } else {
                this.f33342e.mo34529t();
            }
        } else if (iOptInt == 2) {
            if (i == 2) {
                this.f33374p.mo34527dt();
            } else {
                this.f33342e.mo34527dt();
            }
        }
        View view2 = view == null ? this : view;
        C10012vf c10012vf = this.f33374p;
        if (c10012vf != null) {
            c10012vf.mo34528i(getDynamicShowType());
        }
        C10008a c10008a = this.f33342e;
        if (c10008a != null) {
            c10008a.mo34528i(getDynamicShowType());
        }
        C7088k c7088k = this.f33347g;
        int iMo28209g = c7088k != null ? c7088k.mo28209g() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.f33351h;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                m34412vf(view2, i2, c7072e, c7076fo, iMo28209g);
                break;
            case 2:
                m34388a(view2, i2, c7072e, c7076fo, iMo28209g);
                break;
            case 3:
                mo30479g();
                break;
            case 4:
                FrameLayout frameLayout2 = this.f33351h;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                C11136po.m54493e(this.f33347g);
                if (C7555a.AD_TAG_FEED.equals(this.f33365mj) && m34406r() && !this.f33361lg && C11136po.m54493e(this.f33347g)) {
                    m34388a(view2, i2, c7072e, c7076fo, iMo28209g);
                } else {
                    m34412vf(view2, i2, c7072e, c7076fo, iMo28209g);
                }
                break;
            case 5:
                mo30491vf(!this.f33334c);
                break;
            case 6:
                mo30492w();
                break;
            case 8:
                mo30482mj();
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34412vf(View view, int i, C7072e c7072e, C7076fo c7076fo, int i2) {
        if (C7088k.m28110w(this.f33347g)) {
            return;
        }
        C10008a c10008a = this.f33342e;
        if (c10008a != null) {
            m34423vf(((C9957vf) c10008a.m48344vf(C9957vf.class)).m48081vf(), i);
            this.f33342e.mo34531vf(c7072e);
            this.f33342e.m48342vf(c7076fo);
            this.f33342e.mo30494vf(view, c7076fo);
        }
        AbstractC7841vf abstractC7841vf = this.f33353i;
        if (abstractC7841vf != null) {
            abstractC7841vf.mo30497vf(this, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34388a(View view, int i, C7072e c7072e, C7076fo c7076fo, int i2) {
        if (C7088k.m28110w(this.f33347g)) {
            return;
        }
        C10012vf c10012vf = this.f33374p;
        if (c10012vf != null) {
            m34423vf(((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48081vf(), i);
            this.f33374p.mo34531vf(c7072e);
            this.f33374p.m48342vf(c7076fo);
            this.f33374p.mo30494vf(view, c7076fo);
        }
        AbstractC7841vf abstractC7841vf = this.f33353i;
        if (abstractC7841vf != null) {
            abstractC7841vf.mo30497vf(this, i2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34423vf(InterfaceC8941t interfaceC8941t, int i) {
        if (interfaceC8941t == null) {
            return;
        }
        if (interfaceC8941t instanceof AbstractC10633vf) {
            C8613t c8613tM51827y = ((AbstractC10633vf) interfaceC8941t).m51827y();
            c8613tM51827y.m39919a(true);
            c8613tM51827y.m39924vf(i);
        }
        interfaceC8941t.mo41807dt(this.f33366mp.get());
    }

    /* JADX INFO: renamed from: a */
    private void m34391a(InterfaceC8941t interfaceC8941t, int i) {
        if (interfaceC8941t == null) {
            return;
        }
        if (interfaceC8941t instanceof AbstractC10633vf) {
            ((AbstractC10633vf) interfaceC8941t).m51827y().m39918a(i);
        }
        interfaceC8941t.mo41807dt(this.f33366mp.get());
    }

    /* JADX INFO: renamed from: r */
    private boolean m34406r() {
        C7088k c7088k = this.f33347g;
        return c7088k != null && c7088k.m28198fk() == 1 && C7088k.m28108t(this.f33347g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8826qa.m41125dt("webviewpool", "onAttachedToWindow+++");
        m34425w(51);
        getViewTreeObserver().addOnScrollChangedListener(this.f33358k);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C8826qa.m41125dt("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m34425w(55);
    }

    /* JADX INFO: renamed from: cz */
    public void m34434cz() {
        C7843ww c7843ww = this.f33343em;
        if (c7843ww == null || c7843ww.mo34605mj() == null) {
            return;
        }
        this.f33343em.mo34640i();
    }

    /* JADX INFO: renamed from: jq */
    public void m34435jq() {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt instanceof C9474i) {
            ((C9474i) interfaceC10648dt).m45281cz();
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo34384l() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver;
        try {
            InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
            if (interfaceC10648dt instanceof C9474i) {
                ((C9474i) interfaceC10648dt).m45290qa();
            }
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            Iterator<InterfaceC10649fo> it = this.f33332b.iterator();
            while (it.hasNext()) {
                it.next().mo45323vf();
            }
            this.f33381t = null;
            this.f33341dt = null;
            this.f33392y = null;
            this.f33347g = null;
            this.f33374p = null;
            this.f33336cz = null;
            this.f33342e = null;
            this.f33360l = null;
            this.f33357ju = null;
            this.f33353i = null;
            Context context = this.f33387w;
            if (context != null && (themeStatusBroadcastReceiver = this.f33394yq) != null) {
                context.unregisterReceiver(themeStatusBroadcastReceiver);
            }
            ExpressVideoView expressVideoView = this.f33396z;
            if (expressVideoView != null) {
                expressVideoView.m51133c();
            }
            View view = this.f33385vc;
            if (view != null) {
                view.removeCallbacks(this.f33363m);
            }
            this.f33375po.m39585vf(56);
        } catch (Throwable th) {
            C8826qa.m41128t("NativeExpressView", "detach error", th);
        }
    }

    /* JADX INFO: renamed from: tn */
    public void m34441tn() {
        try {
            FrameLayout frameLayout = this.f33351h;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.f33351h);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            InterfaceC7631vf interfaceC7631vf = this.f33364mg;
            if (interfaceC7631vf != null) {
                interfaceC7631vf.mo33050a(true);
            }
            getViewTreeObserver().removeOnScrollChangedListener(this.f33358k);
        } catch (Exception unused) {
        }
        C8826qa.m41125dt("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C8826qa.m41125dt("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // com.byazt.p762xc.InterfaceC10655lg
    /* JADX INFO: renamed from: vf */
    public void mo34447vf(final InterfaceC10648dt<? extends View> interfaceC10648dt, final C10651h c10651h) {
        this.f33340dh = true;
        this.f33330ab.set(true);
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.fm.NativeExpressView.11
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mo34381a(interfaceC10648dt, c10651h);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private float m34407t(C7088k c7088k) {
        return (C10635y.m51841i(c7088k) && C7176vf.m29408dt(c7088k)) ? 56.0f : 0.0f;
    }

    /* JADX INFO: renamed from: vf */
    private void m34416vf(C7088k c7088k, C7071dt c7071dt) {
        FrameLayout frameLayout = this.f33344f;
        if (frameLayout != null && frameLayout.getParent() != null) {
            removeView(this.f33344f);
        }
        int iM54586z = C11136po.m54586z(c7088k);
        FrameLayout frameLayoutM51846vf = C10635y.m51846vf(getContext(), c7088k, c7071dt, iM54586z);
        this.f33344f = frameLayoutM51846vf;
        frameLayoutM51846vf.setBackgroundColor(Color.parseColor("#161823"));
        float fM34407t = m34407t(c7088k);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C11112ab.m54256t(getContext(), fM34407t));
        float f = this.f33395yz;
        float f2 = (f - fM34407t) / f;
        layoutParams.gravity = iM54586z == 8 ? 48 : 80;
        int iM54256t = C11112ab.m54256t(getContext(), this.f33395yz);
        this.f33344f.setVisibility(4);
        removeView(this.f33373ot);
        removeView(this.f33390xj);
        FrameLayout frameLayout2 = this.f33379s;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            removeView(this.f33379s);
        } else {
            this.f33379s = new FrameLayout(this.f33387w);
        }
        this.f33379s.addView(this.f33373ot);
        this.f33379s.addView(this.f33390xj);
        addView(this.f33379s, 0);
        this.f33379s.setBackgroundColor(0);
        this.f33379s.setPivotX(0.0f);
        if (this.f33390xj.getHeight() != 0) {
            iM54256t = this.f33390xj.getHeight();
        }
        this.f33379s.setPivotY(iM54586z == 8 ? iM54256t : 0.0f);
        this.f33379s.setScaleY(f2);
        addView(this.f33344f, layoutParams);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m34394dt(C7088k c7088k) {
        if (c7088k == null) {
            return true;
        }
        if (C11136po.m54586z(c7088k) != 8) {
            return this.f33395yz == 0.0f;
        }
        if (c7088k.m28183ej() == 0.0f || c7088k.m28183ej() == 100.0f) {
            return ((float) (this.f33390xj.getHeight() == 0 ? C11112ab.m54256t(getContext(), this.f33395yz) : this.f33390xj.getHeight())) <= 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private void m34399i(C7088k c7088k) {
        try {
            if (C10635y.m51855w(c7088k) && !m34394dt(c7088k)) {
                if (!C7176vf.m29408dt(c7088k)) {
                    m34392a(false);
                    return;
                } else {
                    m34426w(c7088k);
                    return;
                }
            }
            m34392a(false);
        } catch (Exception e) {
            C10944h.m53426vf().m53487vf("express_dl", e);
            m34392a(false);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m34426w(final C7088k c7088k) {
        if (c7088k == null) {
            m34392a(false);
            return;
        }
        if (C10635y.m51845vf(c7088k) == 0) {
            m34390a(c7088k, (C7071dt) null);
            return;
        }
        C7071dt c7071dtM29410vf = C7176vf.m29410vf(c7088k);
        if (c7071dtM29410vf != null) {
            if (c7071dtM29410vf.m27772mj()) {
                m34390a(c7088k, c7071dtM29410vf);
                return;
            } else {
                m34392a(false);
                return;
            }
        }
        final C7083i c7083iMo28284lg = c7088k.mo28284lg();
        if (c7083iMo28284lg == null) {
            m34392a(false);
        } else {
            C8075y.m36204vf(new AbstractRunnableC10183mj("pl_dlf") { // from class: com.byazt.fm.NativeExpressView.12
                @Override // java.lang.Runnable
                public void run() {
                    final C7071dt c7071dtMo44450vf = C9390c.m44358vf().mo44450vf(NativeExpressView.this.f33347g, c7083iMo28284lg.m28034a());
                    C8075y.m36205vf((Runnable) new AbstractRunnableC10183mj("pl_udlf") { // from class: com.byazt.fm.NativeExpressView.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7071dt c7071dt = c7071dtMo44450vf;
                            if (c7071dt == null || !c7071dt.m27772mj()) {
                                NativeExpressView.this.m34392a(false);
                                return;
                            }
                            try {
                                C781012 c781012 = C781012.this;
                                NativeExpressView.this.m34390a(c7088k, c7071dtMo44450vf);
                            } catch (Exception e) {
                                C10944h.m53426vf().m53487vf("express_dl", e);
                                NativeExpressView.this.m34392a(false);
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34390a(C7088k c7088k, C7071dt c7071dt) {
        m34416vf(c7088k, c7071dt);
        m34392a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34392a(final boolean z) {
        C9397gn c9397gnMo34554J_;
        this.f33366mp.set(z);
        FrameLayout frameLayout = this.f33344f;
        if (frameLayout != null) {
            frameLayout.postDelayed(new Runnable() { // from class: com.byazt.fm.NativeExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (NativeExpressView.this.f33344f != null) {
                        NativeExpressView.this.f33344f.setVisibility(z ? 0 : 8);
                    }
                }
            }, 10L);
        }
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof C7843ww) || (c9397gnMo34554J_ = ((C7843ww) interfaceC10648dt).mo34554J_()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
            c9397gnMo34554J_.mo41240a("isShow7Factors", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo34381a(InterfaceC10648dt<? extends View> interfaceC10648dt, C10651h c10651h) {
        int iM54256t;
        try {
            this.f33339dg = interfaceC10648dt;
            this.f33391xp = c10651h;
            if (interfaceC10648dt.mo34644t() != 1) {
                View viewMo34605mj = interfaceC10648dt.mo34605mj();
                this.f33385vc = viewMo34605mj;
                if (viewMo34605mj.getParent() != null) {
                    ((ViewGroup) this.f33385vc.getParent()).removeView(this.f33385vc);
                }
                this.f33390xj.addView(this.f33385vc);
                if (c10651h.m51959a() == 10) {
                    if (c10651h.m51970i() == 0.0d) {
                        int iM28060vf = (int) C7084if.m28060vf(this.f33347g, c10651h.m51964dt());
                        if (iM28060vf <= 0) {
                            iM54256t = C11112ab.m54244i(getContext());
                        } else {
                            iM54256t = C11112ab.m54256t(getContext(), iM28060vf);
                        }
                        this.f33385vc.setLayoutParams(new FrameLayout.LayoutParams(-1, iM54256t));
                    }
                    if (this.f33347g.m28379sa() == 1) {
                        Runnable runnable = new Runnable() { // from class: com.byazt.fm.NativeExpressView.3
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (NativeExpressView.this.f33385vc != null) {
                                        View childAt = ((ViewGroup) NativeExpressView.this.f33385vc).getChildAt(0);
                                        View childAt2 = ((ViewGroup) childAt).getChildAt(0);
                                        if (childAt2.getMeasuredHeight() < childAt.getMeasuredHeight()) {
                                            NativeExpressView.this.f33385vc.setLayoutParams(new FrameLayout.LayoutParams(-1, childAt2.getHeight()));
                                            NativeExpressView.this.f33390xj.requestLayout();
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        };
                        this.f33363m = runnable;
                        this.f33385vc.post(runnable);
                    }
                }
                ViewGroup.LayoutParams layoutParams = this.f33385vc.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                }
                m34399i(this.f33347g);
                if (this.f33337d != null && (interfaceC10648dt instanceof C9474i) && !(interfaceC10648dt instanceof C9475mj)) {
                    this.f33337d.m34506vf(((C9474i) interfaceC10648dt).m45284g());
                    this.f33337d.m34505vf(this);
                }
            }
            InterfaceC10650g interfaceC10650g = this.f33382tc;
            if (interfaceC10650g instanceof C7825fo) {
                ((C7825fo) interfaceC10650g).m34519h();
            }
            if (this.f33364mg != null && interfaceC10648dt.mo34644t() != 0) {
                this.f33364mg.mo33054vf(interfaceC10648dt.mo34644t(), c10651h.m51989z(), c10651h.m51967fo());
            }
            InterfaceC10648dt<? extends View> interfaceC10648dt2 = this.f33339dg;
            if ((interfaceC10648dt2 instanceof InterfaceC7832lg) && ((InterfaceC7832lg) interfaceC10648dt2).mo34554J_() != null) {
                ((InterfaceC7832lg) this.f33339dg).mo34554J_().m44588vf((InterfaceC7845z) this);
            }
            if (c10651h.m51959a() == 10 && (c10651h instanceof C9476t)) {
                this.f33378r = ((C9476t) c10651h).m45314jq();
            }
            AbstractC7841vf abstractC7841vf = this.f33353i;
            if (abstractC7841vf != null) {
                abstractC7841vf.mo30496vf(this, (float) c10651h.m51964dt(), (float) c10651h.m51970i());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34444vf(MotionEvent motionEvent) {
        View view = this.f33385vc;
        if (view != null) {
            view.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34432c() {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (!(interfaceC10648dt instanceof C9474i) || (interfaceC10648dt instanceof C9475mj)) {
            return;
        }
        ((C9474i) interfaceC10648dt).m45282dt();
    }

    @Override // com.byazt.p762xc.InterfaceC10655lg
    /* JADX INFO: renamed from: a_ */
    public void mo34431a_(final int i) {
        this.f33340dh = true;
        if (!this.f33386vf) {
            this.f33382tc.mo34499z();
        }
        this.f33382tc.mo34485l();
        InterfaceC10650g interfaceC10650g = this.f33382tc;
        if (interfaceC10650g instanceof C7825fo) {
            ((C7825fo) interfaceC10650g).m34519h();
        }
        if (this.f33353i != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.f33353i.mo30498vf(this, C9405mj.m44681vf(i), i);
            } else {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.fm.NativeExpressView.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeExpressView.this.f33353i != null) {
                            NativeExpressView.this.f33353i.mo30498vf(NativeExpressView.this, C9405mj.m44681vf(i), i);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ot */
    public boolean m34438ot() {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        return interfaceC10648dt != null && interfaceC10648dt.mo34644t() == 1;
    }

    public int getDynamicShowType() {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt != null) {
            return interfaceC10648dt.mo34644t();
        }
        return 0;
    }

    public byte getShowDLFactorsEventParams() {
        if (!C10635y.m51855w(this.f33347g)) {
            return (byte) -1;
        }
        boolean zM29408dt = C7176vf.m29408dt(this.f33347g);
        boolean z = this.f33366mp.get();
        if (zM29408dt) {
            if (z) {
                return (byte) 3;
            }
            if (!m34438ot()) {
                return (byte) 1;
            }
        } else if (z) {
            return (byte) 2;
        }
        return (byte) 0;
    }

    public int getRenderEngineCacheType() {
        C7833mj c7833mjM34643lg;
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (!(interfaceC10648dt instanceof C7843ww) || (c7833mjM34643lg = ((C7843ww) interfaceC10648dt).m34643lg()) == null) {
            return 0;
        }
        return c7833mjM34643lg.m34558vf();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.f33383td).intValue();
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.f33395yz).intValue();
    }

    public C9397gn getJsObject() {
        C7843ww c7843ww = this.f33343em;
        if (c7843ww != null) {
            return c7843ww.mo34554J_();
        }
        return null;
    }

    public C9475mj getUGenV3Render() {
        return this.f33354if;
    }

    public AbstractC7841vf getExpressInteractionListener() {
        return this.f33353i;
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    /* JADX INFO: renamed from: vf */
    public void mo34448vf(CharSequence charSequence, int i, int i2, boolean z) {
        m34443vf(Integer.parseInt(String.valueOf(charSequence)), i, z);
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    public void setSoundMute(boolean z) {
        this.f33334c = z;
        C10647a c10647a = this.f33384u;
        if (c10647a != null && c10647a.m51950a() != null) {
            this.f33384u.m51950a().setSoundMute(z);
        }
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt == null || interfaceC10648dt.mo34644t() != 7) {
            return;
        }
        InterfaceC10648dt<? extends View> interfaceC10648dt2 = this.f33339dg;
        if (interfaceC10648dt2 instanceof C9474i) {
            ((InterfaceC8490dt) interfaceC10648dt2).setSoundMute(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34443vf(int i, int i2, boolean z) {
        int iM52246dt;
        if (TextUtils.equals(this.f33365mj, "fullscreen_interstitial_ad")) {
            iM52246dt = (!C7094mg.m28579vf(this.f33347g) || C7094mg.m28576a(this.f33347g) <= 0) ? C9390c.m44357a().m52288i(Integer.parseInt(this.f33388ww)) : 0;
        } else if (!TextUtils.equals(this.f33365mj, "rewarded_video")) {
            return;
        } else {
            iM52246dt = C9390c.m44357a().m52246dt(Integer.parseInt(this.f33388ww));
        }
        int i3 = (i2 >= iM52246dt || z) ? 1 : 0;
        int i4 = i2 <= iM52246dt ? iM52246dt - i2 : 0;
        C10647a c10647a = this.f33384u;
        if (c10647a != null && c10647a.m51950a() != null) {
            this.f33384u.m51950a().mo34448vf(String.valueOf(i), i3, i4, z);
        }
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt != null) {
            if (interfaceC10648dt.mo34644t() == 7 || this.f33339dg.mo34644t() == 10) {
                InterfaceC10648dt<? extends View> interfaceC10648dt2 = this.f33339dg;
                if (interfaceC10648dt2 instanceof C9474i) {
                    ((InterfaceC8490dt) interfaceC10648dt2).mo34448vf(String.valueOf(i), i3, i4, z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34415vf(C7088k c7088k, Context context, String str) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C11124i.m54365t(c7088k, context, str);
    }

    /* JADX INFO: renamed from: a */
    private void m34389a(C7088k c7088k, Context context, String str) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C11124i.m54358a(c7088k, context, str);
    }

    /* JADX INFO: renamed from: t */
    private void m34409t(C7088k c7088k, Context context, String str) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C11124i.m54370vf(context, c7088k, str);
    }

    /* JADX INFO: renamed from: vf */
    private void m34417vf(C7760t c7760t) {
        mo30475a(C10532p.m51466vf(this.f33347g, c7760t.m34088vf("reduce_duration", 0)));
    }

    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
        if (this.f33339dg.mo34644t() == 7) {
            InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
            if (interfaceC10648dt instanceof C9474i) {
                ((InterfaceC8490dt) interfaceC10648dt).setSoundMute(z);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void mo30492w() {
        InterfaceC9586t interfaceC9586t = this.f33372or;
        if (interfaceC9586t != null) {
            interfaceC9586t.mo35345vf();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
        if (m34427ww() && TextUtils.equals(this.f33365mj, C7555a.AD_TAG_FEED)) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            C9321a c9321a = new C9321a(this.f33347g.m28288ll(), C7885dt.m34865vf());
            c9321a.m44037a(C7555a.AD_TAG_DISLIKE);
            C8707vf.m40353vf().mo34861vf(this.f33387w, c9321a, "close_success");
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo30479g() {
        Dialog dialog = this.f33341dt;
        if (dialog != null) {
            dialog.show();
            return;
        }
        C7555a c7555a = this.f33381t;
        if (c7555a != null) {
            c7555a.showDislikeDialog();
        } else {
            TTDelegateActivity.m55485vf(getContext(), this.f33347g);
        }
    }

    public ViewGroup getVideoContainer() {
        return this.f33351h;
    }

    @Override // com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof InterfaceC7827h)) {
            return;
        }
        ((InterfaceC7827h) interfaceC10648dt).m34525b_(i);
    }

    /* JADX INFO: renamed from: a */
    public void m34429a(int i, String str) {
        C9397gn c9397gnMo34554J_;
        InterfaceC10648dt<? extends View> interfaceC10648dt = this.f33339dg;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof C7843ww) || (c9397gnMo34554J_ = ((C7843ww) interfaceC10648dt).mo34554J_()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put(AgooConstants.MESSAGE_FLAG, str);
            c9397gnMo34554J_.mo41240a("onVideoPaused", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34449vf(JSONObject jSONObject) {
        boolean zM52346p = C9390c.m44357a().m52346p();
        this.f33393yf = zM52346p;
        if (zM52346p && C11136po.m54491dt(this.f33347g)) {
            this.f33337d = new C7821cp(this.f33347g, jSONObject, this);
        }
    }

    /* JADX INFO: renamed from: cp */
    public void m34433cp() {
        C7821cp c7821cp = this.f33337d;
        if (c7821cp != null) {
            c7821cp.m34501dt();
        }
    }

    public void setEasyPlayableSender(InterfaceC8722mj interfaceC8722mj) {
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView == null) {
            return;
        }
        expressVideoView.setEasyPlayableEventSender(interfaceC8722mj);
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.f33345fj;
    }

    public void setDynamicSkipListener(InterfaceC9586t interfaceC9586t) {
        this.f33372or = interfaceC9586t;
    }

    /* JADX INFO: renamed from: vf */
    public void m34442vf(int i, int i2) {
        C7169vf c7169vf = this.f33378r;
        if (c7169vf != null) {
            c7169vf.m29358vf(i, i2);
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7837qa
    /* JADX INFO: renamed from: a */
    public void mo34430a(C7088k c7088k) {
        if (c7088k != null) {
            m34399i(c7088k);
        }
    }
}
