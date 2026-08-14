package com.octopus.p1218ad.internal.p1264e;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.GravityCompat;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.material.badge.BadgeDrawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.octopus.p1218ad.AdActivity;
import com.octopus.p1218ad.AdLifeControl;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.C17094b;
import com.octopus.p1218ad.FullScreenVideoAdListener;
import com.octopus.p1218ad.IBidding;
import com.octopus.p1218ad.InterfaceC17084a;
import com.octopus.p1218ad.InterstitialAdListener;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.OnSensorListener;
import com.octopus.p1218ad.RewardVideoAdListener;
import com.octopus.p1218ad.SplashAdListener;
import com.octopus.p1218ad.TextureViewSurfaceTextureListenerC17138d;
import com.octopus.p1218ad.internal.C17232c;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17300k;
import com.octopus.p1218ad.internal.C17301l;
import com.octopus.p1218ad.internal.C17304o;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.C17309t;
import com.octopus.p1218ad.internal.C17321v;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.InterfaceC17194a;
import com.octopus.p1218ad.internal.InterfaceC17224b;
import com.octopus.p1218ad.internal.activity.EndingPageActivity;
import com.octopus.p1218ad.internal.activity.StopoverDialogActivity;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1259b.InterfaceC17226b;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1260c.C17249q;
import com.octopus.p1218ad.internal.p1261d.C17272h;
import com.octopus.p1218ad.internal.p1261d.InterfaceC17262b;
import com.octopus.p1218ad.internal.p1261d.InterfaceC17285u;
import com.octopus.p1218ad.internal.utilities.ImageManager;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.internal.video.VideoStateListener;
import com.octopus.p1218ad.listener.OnCpaListener;
import com.octopus.p1218ad.model.AdLogoInfo;
import com.octopus.p1218ad.model.ComplianceInfo;
import com.octopus.p1218ad.model.ShakeValue;
import com.octopus.p1218ad.p1219a.C17085a;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1220b.InterfaceC17096b;
import com.octopus.p1218ad.p1232d.C17183e;
import com.octopus.p1218ad.p1232d.C17187i;
import com.octopus.p1218ad.p1232d.C17188j;
import com.octopus.p1218ad.p1232d.C17189k;
import com.octopus.p1218ad.p1232d.C17190l;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.OctUtil;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.a */
/* JADX INFO: compiled from: AdViewImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractViewTreeObserverOnGlobalLayoutListenerC17287a extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener, AdLifeControl, IBidding, InterfaceC17194a {

    /* JADX INFO: renamed from: A */
    private FullScreenVideoAdListener f63886A;

    /* JADX INFO: renamed from: B */
    private RewardVideoAdListener f63887B;

    /* JADX INFO: renamed from: C */
    private C17085a f63888C;

    /* JADX INFO: renamed from: D */
    private final Handler f63889D;

    /* JADX INFO: renamed from: E */
    private b f63890E;

    /* JADX INFO: renamed from: F */
    private InterfaceC17262b f63891F;

    /* JADX INFO: renamed from: G */
    private C17272h f63892G;

    /* JADX INFO: renamed from: H */
    private boolean f63893H;

    /* JADX INFO: renamed from: I */
    private boolean f63894I;

    /* JADX INFO: renamed from: J */
    private boolean f63895J;

    /* JADX INFO: renamed from: K */
    private boolean f63896K;

    /* JADX INFO: renamed from: L */
    private boolean f63897L;

    /* JADX INFO: renamed from: M */
    private AppCompatTextView f63898M;

    /* JADX INFO: renamed from: N */
    private AppCompatTextView f63899N;

    /* JADX INFO: renamed from: O */
    private ImageView f63900O;

    /* JADX INFO: renamed from: P */
    private C17095a f63901P;

    /* JADX INFO: renamed from: Q */
    private C17095a f63902Q;

    /* JADX INFO: renamed from: R */
    private C17095a f63903R;

    /* JADX INFO: renamed from: S */
    private AppCompatImageView f63904S;

    /* JADX INFO: renamed from: T */
    private AppCompatTextView f63905T;

    /* JADX INFO: renamed from: U */
    private ProgressBar f63906U;

    /* JADX INFO: renamed from: V */
    private FrameLayout f63907V;

    /* JADX INFO: renamed from: W */
    private FrameLayout f63908W;

    /* JADX INFO: renamed from: a */
    protected a f63909a;

    /* JADX INFO: renamed from: aA */
    private boolean f63910aA;

    /* JADX INFO: renamed from: aB */
    private boolean f63911aB;

    /* JADX INFO: renamed from: aC */
    private boolean f63912aC;

    /* JADX INFO: renamed from: aD */
    private ViewGroup f63913aD;

    /* JADX INFO: renamed from: aE */
    private final String f63914aE;

    /* JADX INFO: renamed from: aF */
    private String f63915aF;

    /* JADX INFO: renamed from: aG */
    private String f63916aG;

    /* JADX INFO: renamed from: aH */
    private String f63917aH;

    /* JADX INFO: renamed from: aI */
    private String f63918aI;

    /* JADX INFO: renamed from: aJ */
    private Pair<String, Integer> f63919aJ;

    /* JADX INFO: renamed from: aK */
    private boolean f63920aK;

    /* JADX INFO: renamed from: aL */
    private boolean f63921aL;

    /* JADX INFO: renamed from: aM */
    private boolean f63922aM;

    /* JADX INFO: renamed from: aN */
    private boolean f63923aN;

    /* JADX INFO: renamed from: aO */
    private boolean f63924aO;

    /* JADX INFO: renamed from: aP */
    private float f63925aP;

    /* JADX INFO: renamed from: aQ */
    private float f63926aQ;

    /* JADX INFO: renamed from: aR */
    private int f63927aR;

    /* JADX INFO: renamed from: aS */
    private C17190l f63928aS;

    /* JADX INFO: renamed from: aT */
    private C17189k f63929aT;

    /* JADX INFO: renamed from: aU */
    private C17188j f63930aU;

    /* JADX INFO: renamed from: aV */
    private OnSensorListener f63931aV;

    /* JADX INFO: renamed from: aW */
    private OnCpaListener f63932aW;

    /* JADX INFO: renamed from: aX */
    private VideoStateListener f63933aX;

    /* JADX INFO: renamed from: aY */
    private C17300k.a f63934aY;

    /* JADX INFO: renamed from: aZ */
    private C17300k.a f63935aZ;

    /* JADX INFO: renamed from: aa */
    private LinearLayout f63936aa;

    /* JADX INFO: renamed from: ab */
    private int f63937ab;

    /* JADX INFO: renamed from: ac */
    private String f63938ac;

    /* JADX INFO: renamed from: ad */
    private String f63939ad;

    /* JADX INFO: renamed from: ae */
    private String f63940ae;

    /* JADX INFO: renamed from: af */
    private int f63941af;

    /* JADX INFO: renamed from: ag */
    private int f63942ag;

    /* JADX INFO: renamed from: ah */
    private int f63943ah;

    /* JADX INFO: renamed from: ai */
    private long f63944ai;

    /* JADX INFO: renamed from: aj */
    private long f63945aj;

    /* JADX INFO: renamed from: ak */
    private boolean f63946ak;

    /* JADX INFO: renamed from: al */
    private boolean f63947al;

    /* JADX INFO: renamed from: am */
    private boolean f63948am;

    /* JADX INFO: renamed from: an */
    private boolean f63949an;

    /* JADX INFO: renamed from: ao */
    private boolean f63950ao;

    /* JADX INFO: renamed from: ap */
    private boolean f63951ap;

    /* JADX INFO: renamed from: aq */
    private boolean f63952aq;

    /* JADX INFO: renamed from: ar */
    private boolean f63953ar;

    /* JADX INFO: renamed from: as */
    private Boolean f63954as;

    /* JADX INFO: renamed from: at */
    private boolean f63955at;

    /* JADX INFO: renamed from: au */
    private boolean f63956au;

    /* JADX INFO: renamed from: av */
    private boolean f63957av;

    /* JADX INFO: renamed from: aw */
    private boolean f63958aw;

    /* JADX INFO: renamed from: ax */
    private int f63959ax;

    /* JADX INFO: renamed from: ay */
    private TextureViewSurfaceTextureListenerC17138d f63960ay;

    /* JADX INFO: renamed from: az */
    private C17288b f63961az;

    /* JADX INFO: renamed from: b */
    protected InterfaceC17289c f63962b;

    /* JADX INFO: renamed from: ba */
    private TextView f63963ba;

    /* JADX INFO: renamed from: bb */
    private TextView f63964bb;

    /* JADX INFO: renamed from: bc */
    private ImageView f63965bc;

    /* JADX INFO: renamed from: bd */
    private TextView f63966bd;

    /* JADX INFO: renamed from: be */
    private RelativeLayout f63967be;

    /* JADX INFO: renamed from: bf */
    private String f63968bf;

    /* JADX INFO: renamed from: bg */
    private boolean f63969bg;

    /* JADX INFO: renamed from: bh */
    private boolean f63970bh;

    /* JADX INFO: renamed from: bi */
    private C17300k.a f63971bi;

    /* JADX INFO: renamed from: bj */
    private final c f63972bj;

    /* JADX INFO: renamed from: bk */
    private boolean f63973bk;

    /* JADX INFO: renamed from: c */
    protected C17253d f63974c;

    /* JADX INFO: renamed from: d */
    protected C17225a.a f63975d;

    /* JADX INFO: renamed from: e */
    public C17232c f63976e;

    /* JADX INFO: renamed from: f */
    protected EnumC17305p f63977f;

    /* JADX INFO: renamed from: g */
    protected boolean f63978g;

    /* JADX INFO: renamed from: h */
    public int f63979h;

    /* JADX INFO: renamed from: i */
    public int f63980i;

    /* JADX INFO: renamed from: j */
    public int f63981j;

    /* JADX INFO: renamed from: k */
    public int f63982k;

    /* JADX INFO: renamed from: l */
    public int f63983l;

    /* JADX INFO: renamed from: m */
    public int f63984m;

    /* JADX INFO: renamed from: n */
    protected boolean f63985n;

    /* JADX INFO: renamed from: o */
    protected boolean f63986o;

    /* JADX INFO: renamed from: p */
    protected boolean f63987p;

    /* JADX INFO: renamed from: q */
    protected boolean f63988q;

    /* JADX INFO: renamed from: r */
    protected boolean f63989r;

    /* JADX INFO: renamed from: s */
    protected Context f63990s;

    /* JADX INFO: renamed from: t */
    private ViewGroup f63991t;

    /* JADX INFO: renamed from: u */
    private C17230f f63992u;

    /* JADX INFO: renamed from: v */
    private int f63993v;

    /* JADX INFO: renamed from: w */
    private int f63994w;

    /* JADX INFO: renamed from: x */
    private float f63995x;

    /* JADX INFO: renamed from: y */
    private SplashAdListener f63996y;

    /* JADX INFO: renamed from: z */
    private InterstitialAdListener f63997z;

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.a$c */
    /* JADX INFO: compiled from: AdViewImpl.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo74908a();
    }

    /* JADX INFO: renamed from: a */
    public void mo75422a(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo75436a(InterfaceC17289c interfaceC17289c);

    /* JADX INFO: renamed from: h */
    public void m75451h() {
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo75454k();

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onCreateLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onRestartLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStartLifeCycle() {
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo75461r();

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ int m75353W(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a) {
        int i = abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63927aR;
        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63927aR = i - 1;
        return i;
    }

    public AbstractViewTreeObserverOnGlobalLayoutListenerC17287a(Context context, String str) {
        super(context, null, 0);
        this.f63909a = new a();
        this.f63889D = new Handler(Looper.getMainLooper()) { // from class: com.octopus.ad.internal.e.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.f63974c = null;
        this.f63975d = null;
        this.f63893H = false;
        this.f63896K = false;
        this.f63978g = false;
        this.f63941af = 0;
        this.f63942ag = 0;
        this.f63946ak = true;
        this.f63947al = true;
        this.f63959ax = 0;
        this.f63911aB = false;
        this.f63912aC = false;
        this.f63985n = false;
        this.f63986o = false;
        this.f63987p = false;
        this.f63988q = false;
        this.f63989r = false;
        this.f63919aJ = null;
        this.f63920aK = false;
        this.f63921aL = false;
        this.f63922aM = false;
        this.f63923aN = false;
        this.f63927aR = 2;
        this.f63972bj = new c() { // from class: com.octopus.ad.internal.e.a.32
            @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.c
            /* JADX INFO: renamed from: a */
            public void mo74908a() {
                if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63949an || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63950ao || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63951ap) {
                    return;
                }
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75410w();
            }
        };
        this.f63973bk = false;
        this.f63914aE = str;
        mo75423a(context, (AttributeSet) null);
    }

    public AbstractViewTreeObserverOnGlobalLayoutListenerC17287a(Context context, ViewGroup viewGroup, String str) {
        super(context, null, 0);
        this.f63909a = new a();
        this.f63889D = new Handler(Looper.getMainLooper()) { // from class: com.octopus.ad.internal.e.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.f63974c = null;
        this.f63975d = null;
        this.f63893H = false;
        this.f63896K = false;
        this.f63978g = false;
        this.f63941af = 0;
        this.f63942ag = 0;
        this.f63946ak = true;
        this.f63947al = true;
        this.f63959ax = 0;
        this.f63911aB = false;
        this.f63912aC = false;
        this.f63985n = false;
        this.f63986o = false;
        this.f63987p = false;
        this.f63988q = false;
        this.f63989r = false;
        this.f63919aJ = null;
        this.f63920aK = false;
        this.f63921aL = false;
        this.f63922aM = false;
        this.f63923aN = false;
        this.f63927aR = 2;
        this.f63972bj = new c() { // from class: com.octopus.ad.internal.e.a.32
            @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.c
            /* JADX INFO: renamed from: a */
            public void mo74908a() {
                if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63949an || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63950ao || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63951ap) {
                    return;
                }
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75410w();
            }
        };
        this.f63973bk = false;
        this.f63991t = viewGroup;
        this.f63914aE = str;
        mo75423a(context, (AttributeSet) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public void m75420a(int i, int i2, int i3, int i4) {
        this.f63981j = i;
        this.f63982k = i2;
        this.f63983l = i3;
        this.f63984m = i4;
    }

    /* JADX INFO: renamed from: a */
    public void mo75423a(Context context, AttributeSet attributeSet) {
        C17177f.m74453d("OctopusAd_Time", "AdViewImpl setup 开始 mRequestId : " + this.f63916aG);
        setBackgroundColor(0);
        this.f63890E = new b(this.f63889D);
        this.f63916aG = C17248p.m75147a();
        this.f63974c = new C17253d(context, this.f63916aG);
        try {
            C17238f.m75091a(getContext().getApplicationContext());
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
        setPadding(0, 0, 0, 0);
        this.f63976e = new C17232c(this);
        this.f63928aS = new C17190l(getContext());
        this.f63929aT = new C17189k(getContext());
        this.f63930aU = new C17188j(getContext());
    }

    /* JADX INFO: renamed from: b */
    public boolean m75440b() {
        return EnumC17305p.SPLASH == this.f63977f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m75443c() {
        return EnumC17305p.INTERSTITIAL == this.f63977f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m75445d() {
        return EnumC17305p.REWARD == this.f63977f;
    }

    /* JADX INFO: renamed from: e */
    public boolean m75447e() {
        return EnumC17305p.FULLSCREEN == this.f63977f;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17194a
    /* JADX INFO: renamed from: a */
    public boolean mo74627a() {
        C17253d c17253d = this.f63974c;
        return (c17253d == null || !c17253d.m75197r() || this.f63975d == null) ? false : true;
    }

    public void setIsBoost(boolean z) {
        this.f63974c.m75174b(z);
    }

    public void setIsS2SBoost(boolean z) {
        this.f63974c.m75179c(z);
    }

    public void setAdWebView(C17288b c17288b) {
        this.f63961az = c17288b;
    }

    public void setAdVideoView(TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d) {
        this.f63960ay = textureViewSurfaceTextureListenerC17138d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m75449f() {
        return this.f63911aB;
    }

    /* JADX INFO: renamed from: g */
    public boolean m75450g() {
        long jCurrentTimeMillis;
        long jM75186g;
        C17253d c17253d = this.f63974c;
        if (c17253d != null && c17253d.m75186g() > 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jM75186g = this.f63974c.m75186g();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            jM75186g = this.f63944ai;
        }
        return jCurrentTimeMillis - jM75186g <= this.f63945aj;
    }

    public void setServerResponse(C17230f c17230f) {
        this.f63992u = c17230f;
        if (c17230f != null) {
            this.f63986o = c17230f.m74961Q();
            this.f63955at = this.f63992u.m74964T();
            this.f63948am = this.f63992u.m74965U();
            this.f63954as = this.f63992u.m74963S();
            this.f63957av = this.f63992u.m74947C();
            this.f63958aw = this.f63992u.m74967W();
            this.f63956au = this.f63992u.m74958N() && m75445d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75425a(ViewGroup viewGroup) {
        try {
            if (!this.f63986o || this.f63985n) {
                if (this.f63989r) {
                    if (this.f63912aC) {
                        return;
                    }
                    this.f63912aC = true;
                    ViewUtil.removeChildFromParent(this);
                    if (viewGroup != null) {
                        this.f63991t = viewGroup;
                    }
                    if (this.f63992u != null) {
                        Log.e("OctopusAd", "enter Octopus ad show");
                        this.f63992u.m74999b();
                        this.f63992u.m74982a(m75450g(), new InterfaceC17084a() { // from class: com.octopus.ad.internal.e.a.12
                            @Override // com.octopus.p1218ad.InterfaceC17084a
                            /* JADX INFO: renamed from: a */
                            public void mo73445a(boolean z) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75434a(z);
                            }
                        });
                    }
                    m75404t();
                    return;
                }
            }
            this.f63987p = true;
            this.f63913aD = viewGroup;
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    private void m75404t() {
        try {
            m75361a(this.f63992u, this.f63972bj);
            m75420a(0, 30, 0, 0);
            int iM75489h = this.f63943ah;
            if (iM75489h < 3) {
                iM75489h = this.f63961az.m75489h();
            }
            m75418a(iM75489h);
            ViewGroup viewGroup = this.f63991t;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                this.f63991t.addView(this, new ViewGroup.LayoutParams(-1, -1));
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public void setOnSensorListener(OnSensorListener onSensorListener) {
        this.f63931aV = onSensorListener;
    }

    public void setOnCpaListener(OnCpaListener onCpaListener) {
        this.f63932aW = onCpaListener;
    }

    public void setVideoStateListener(VideoStateListener videoStateListener) {
        this.f63933aX = videoStateListener;
    }

    public VideoStateListener getVideoStateListener() {
        return this.f63933aX;
    }

    /* JADX INFO: renamed from: a */
    public void m75434a(boolean z) {
        C17230f c17230f;
        if (this.f63894I) {
            return;
        }
        this.f63894I = true;
        this.f63895J = z;
        if (z && (c17230f = this.f63992u) != null) {
            this.f63895J = c17230f.m74962R();
        }
        if (this.f63895J) {
            SplashAdListener splashAdListener = this.f63996y;
            if (splashAdListener != null) {
                splashAdListener.onAdShown();
            } else {
                InterstitialAdListener interstitialAdListener = this.f63997z;
                if (interstitialAdListener != null) {
                    interstitialAdListener.onAdShown();
                } else {
                    FullScreenVideoAdListener fullScreenVideoAdListener = this.f63886A;
                    if (fullScreenVideoAdListener != null) {
                        fullScreenVideoAdListener.onAdShown();
                    } else {
                        RewardVideoAdListener rewardVideoAdListener = this.f63887B;
                        if (rewardVideoAdListener != null) {
                            rewardVideoAdListener.onRewardVideoAdShown();
                        }
                    }
                }
            }
        }
        C17230f c17230f2 = this.f63992u;
        if (c17230f2 != null) {
            c17230f2.m74976a(this.f63888C, this.f63895J);
        }
        if (this.f63888C != null && getRequestId().equals(this.f63888C.m73446a())) {
            C17306q.m75560a().f64258m.remove(this.f63888C.m73452b());
        }
        m75324B();
    }

    /* JADX INFO: renamed from: a */
    public static void m75361a(C17230f c17230f, final c cVar) {
        C17087c.x xVarM74956L;
        C17087c.g gVarM73893a;
        if (c17230f == null || (xVarM74956L = c17230f.m74956L()) == null || (gVarM73893a = xVarM74956L.m73893a()) == null || gVarM73893a.m73654a() != 1) {
            return;
        }
        C17183e.m74517a(new Runnable() { // from class: com.octopus.ad.internal.e.a.23
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.mo74908a();
                    }
                } catch (Throwable th) {
                    C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                }
            }
        }, gVarM73893a.m73656b());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75367a(C17230f c17230f) {
        C17087c.x xVarM74956L;
        C17087c.g gVarM73893a;
        return (c17230f == null || (xVarM74956L = c17230f.m74956L()) == null || (gVarM73893a = xVarM74956L.m73893a()) == null || gVarM73893a.m73658c() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m75405u() {
        C17230f c17230f;
        C17087c.x xVarM74956L;
        C17087c.q qVarM73905c;
        if (this.f63952aq || (c17230f = this.f63992u) == null || (xVarM74956L = c17230f.m74956L()) == null || (qVarM73905c = xVarM74956L.m73905c()) == null) {
            return;
        }
        if (qVarM73905c.m73715a() == 1) {
            this.f63952aq = true;
            this.f63992u.m75005c(true);
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.e.a.33
                @Override // java.lang.Runnable
                public void run() {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75414y();
                }
            }, qVarM73905c.m73719c());
            if (qVarM73905c.m73717b() == 1) {
                final boolean z = qVarM73905c.m73723e() == 1;
                if (z) {
                    this.f63971bi = new C17300k.a() { // from class: com.octopus.ad.internal.e.a.34
                        @Override // com.octopus.p1218ad.internal.C17300k.a
                        /* JADX INFO: renamed from: a */
                        public void mo74909a(String str) {
                            if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63897L = true;
                            }
                        }
                    };
                    C17300k.m75534a().m75535a(this.f63971bi);
                }
                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.e.a.35
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63897L) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75410w();
                        }
                        if (z) {
                            C17300k.m75534a().m75537b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63971bi);
                        }
                    }
                }, qVarM73905c.m73721d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m75407v() {
        C17087c.x xVarM74956L;
        C17087c.q qVarM73905c;
        C17230f c17230f = this.f63992u;
        if (c17230f == null || (xVarM74956L = c17230f.m74956L()) == null || (qVarM73905c = xVarM74956L.m73905c()) == null) {
            return;
        }
        if (qVarM73905c.m73715a() == 1) {
            this.f63992u.m75007d(true);
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.e.a.36
                @Override // java.lang.Runnable
                public void run() {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75414y();
                }
            }, qVarM73905c.m73719c());
            if (qVarM73905c.m73717b() == 1) {
                final boolean z = qVarM73905c.m73723e() == 1;
                if (z) {
                    this.f63971bi = new C17300k.a() { // from class: com.octopus.ad.internal.e.a.37
                        @Override // com.octopus.p1218ad.internal.C17300k.a
                        /* JADX INFO: renamed from: a */
                        public void mo74909a(String str) {
                            if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63897L = true;
                            }
                        }
                    };
                    C17300k.m75534a().m75535a(this.f63971bi);
                }
                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.e.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63897L) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75410w();
                        }
                        if (z) {
                            C17300k.m75534a().m75537b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63971bi);
                        }
                    }
                }, qVarM73905c.m73721d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m75410w() {
        C17230f c17230f;
        if (this.f63961az == null || (c17230f = this.f63992u) == null) {
            return;
        }
        if (m75367a(c17230f)) {
            this.f63951ap = false;
            this.f63959ax = 0;
        } else {
            this.f63951ap = true;
            this.f63959ax = 9;
        }
        this.f63961az.m75475a(this.f63959ax, getRandomClickPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m75411x() {
        if (this.f63948am && !this.f63950ao) {
            this.f63959ax = 2;
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63960ay;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                textureViewSurfaceTextureListenerC17138d.setOpt(2);
            } else {
                C17288b c17288b = this.f63961az;
                if (c17288b != null) {
                    c17288b.m75481c(2);
                }
            }
            m75426a(getRandomClickPosition());
            return;
        }
        m75323A();
    }

    public void setIsClicked(boolean z) {
        this.f63950ao = z;
        m75334G();
    }

    /* JADX INFO: renamed from: a */
    public void m75426a(C17088d c17088d) {
        C17288b c17288b = this.f63961az;
        if (c17288b != null) {
            c17288b.m75475a(this.f63959ax, c17088d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo75435a(C17225a.a aVar) {
        C17232c c17232c;
        this.f63975d = aVar;
        if (!mo74627a()) {
            SplashAdListener splashAdListener = this.f63996y;
            if (splashAdListener != null) {
                splashAdListener.onAdFailedToLoad(MediationConstant.ErrorCode.ADN_INIT_FAIL);
            } else {
                InterstitialAdListener interstitialAdListener = this.f63997z;
                if (interstitialAdListener != null) {
                    interstitialAdListener.onAdFailedToLoad(MediationConstant.ErrorCode.ADN_INIT_FAIL);
                } else {
                    FullScreenVideoAdListener fullScreenVideoAdListener = this.f63886A;
                    if (fullScreenVideoAdListener != null) {
                        fullScreenVideoAdListener.onAdFailedToLoad(MediationConstant.ErrorCode.ADN_INIT_FAIL);
                    } else {
                        RewardVideoAdListener rewardVideoAdListener = this.f63887B;
                        if (rewardVideoAdListener != null) {
                            rewardVideoAdListener.onRewardVideoAdFailedToLoad(MediationConstant.ErrorCode.ADN_INIT_FAIL);
                        }
                    }
                }
            }
            return false;
        }
        if (getWindowVisibility() == 0 && (c17232c = this.f63976e) != null) {
            c17232c.m75040a();
            this.f63976e.m75045c();
            this.f63976e.m75042a(this.f63914aE);
            this.f63893H = true;
            this.f63979h = 1;
            this.f63980i = 0;
            return true;
        }
        C17232c c17232c2 = this.f63976e;
        if (c17232c2 != null) {
            c17232c2.m75040a();
            this.f63976e.m75045c();
            this.f63976e.m75042a(this.f63914aE);
            this.f63893H = true;
            this.f63979h = 1;
            this.f63980i = 0;
        }
        return false;
    }

    public String getAdSlotId() {
        C17253d c17253d = this.f63974c;
        if (c17253d == null) {
            return "";
        }
        return c17253d.m75175c();
    }

    public void setAdSlotId(String str) {
        C17253d c17253d = this.f63974c;
        if (c17253d != null) {
            c17253d.m75173b(str);
        }
    }

    public void setChannel(String str) {
        C17253d c17253d = this.f63974c;
        if (c17253d != null) {
            c17253d.m75178c(str);
        }
    }

    public String getRequestId() {
        C17253d c17253d = this.f63974c;
        if (c17253d != null && !TextUtils.isEmpty(c17253d.m75185f())) {
            return this.f63974c.m75185f();
        }
        return this.f63916aG;
    }

    public void setRequestId(String str) {
        C17253d c17253d = this.f63974c;
        if (c17253d != null) {
            c17253d.m75181d(str);
        }
    }

    public long getExposeTime() {
        C17253d c17253d = this.f63974c;
        if (c17253d != null) {
            return c17253d.m75188i();
        }
        return System.currentTimeMillis();
    }

    public void setCountDownTime(int i) {
        this.f63943ah = i;
    }

    public ShakeValue getShakeValue() {
        C17230f c17230f = this.f63992u;
        if (c17230f != null) {
            return c17230f.m74983aa();
        }
        return null;
    }

    public Map<String, Object> getMediaExtraInfo() {
        C17230f c17230f = this.f63992u;
        if (c17230f != null) {
            return c17230f.m74984ab();
        }
        return Collections.emptyMap();
    }

    public String getExtraData() {
        return this.f63939ad;
    }

    public void setExtraData(String str) {
        this.f63939ad = str;
    }

    public String getUserId() {
        return this.f63940ae;
    }

    public void setUserId(String str) {
        this.f63940ae = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m75414y() {
        C17230f c17230f = this.f63992u;
        if (c17230f != null) {
            c17230f.m74982a(m75450g(), (InterfaceC17084a) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public Context m75417a(View view) {
        Context context;
        if (view == null) {
            return null;
        }
        if (view.getContext() instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) view.getContext()).getBaseContext();
        } else {
            context = getContext();
        }
        if (context instanceof Activity) {
            return context;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Activity m75437b(View view) {
        return (Activity) m75417a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m75430a(AdLogoInfo adLogoInfo, AdLogoInfo adLogoInfo2, int i) {
        try {
            ViewUtil.removeChildFromParent(this.f63907V);
            ViewUtil.removeChildFromParent(this.f63908W);
            float f = 1.0f;
            float f2 = i > 0 ? i / 640.0f : 1.0f;
            if (f2 <= 1.0f) {
                f = f2;
            }
            if (!TextUtils.isEmpty(adLogoInfo.getAdurl())) {
                this.f63907V = ViewUtil.createAdImageView(new MutableContextWrapper(getContext()), adLogoInfo, 0, GravityCompat.START, f);
            }
            if (TextUtils.isEmpty(adLogoInfo2.getAdurl())) {
                return;
            }
            this.f63908W = ViewUtil.createLogoImageView(new MutableContextWrapper(getContext()), adLogoInfo2, 0, f);
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75429a(AdLogoInfo adLogoInfo, int i) {
        try {
            ViewUtil.removeChildFromParent(this.f63907V);
            ViewUtil.removeChildFromParent(this.f63908W);
            float f = 1.0f;
            float f2 = i > 0 ? i / 640.0f : 1.0f;
            if (f2 <= 1.0f) {
                f = f2;
            }
            if (!TextUtils.isEmpty(adLogoInfo.getAdurl())) {
                this.f63908W = ViewUtil.createLogoImageView(new MutableContextWrapper(getContext()), adLogoInfo, 6, f);
            }
            AdLogoInfo adLogoInfo2 = new AdLogoInfo();
            adLogoInfo2.setType(AdLogoInfo.TYPE_TEXT);
            adLogoInfo2.setAdurl("广告");
            if (TextUtils.isEmpty(adLogoInfo2.getAdurl())) {
                return;
            }
            this.f63907V = ViewUtil.createAdImageView(new MutableContextWrapper(getContext()), adLogoInfo2, 3, GravityCompat.END, f);
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75441c(View view) {
        try {
            ViewUtil.removeChildFromParent(this.f63907V);
            ViewUtil.removeChildFromParent(this.f63908W);
            ViewParent parent = view instanceof FrameLayout ? (FrameLayout) view : view.getParent();
            if (parent instanceof FrameLayout) {
                if (this.f63907V != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 42, BadgeDrawable.BOTTOM_START);
                    layoutParams.setMargins(30, 0, 0, 50);
                    ((FrameLayout) parent).addView(this.f63907V, layoutParams);
                    this.f63907V.setVisibility(0);
                }
                if (this.f63908W != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, 42, BadgeDrawable.BOTTOM_END);
                    layoutParams2.setMargins(0, 0, 30, 50);
                    ((FrameLayout) parent).addView(this.f63908W, layoutParams2);
                    this.f63908W.setVisibility(0);
                }
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public void m75444d(View view) {
        try {
            if (Octopus.getCustomController() != null && !Octopus.getCustomController().isShowFeedBack()) {
                return;
            }
            ViewUtil.removeChildFromParent(this.f63899N);
            this.f63982k = getMediaType() == EnumC17305p.INTERSTITIAL ? 10 : 30;
            this.f63981j = this.f63960ay == null ? 0 : 30;
            this.f63918aI = C17249q.m75155a("https://www.adintl.cn/sdkFeedback.html?slotId=${SLOT_ID}&sdkVersion=${SDK_VERSION}&deviceId=${DEVICE_ID}", getAdSlotId(), Octopus.getOaid(getContext()));
            AppCompatTextView appCompatTextViewCreateFeedBackButton = ViewUtil.createFeedBackButton(getContext(), "反馈", this.f63981j, this.f63982k, this.f63995x);
            this.f63899N = appCompatTextViewCreateFeedBackButton;
            appCompatTextViewCreateFeedBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewUtil.openLocalBrowser(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63918aI, 0);
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m75003c();
                    }
                }
            });
            ViewParent parent = view instanceof FrameLayout ? (FrameLayout) view : view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).addView(this.f63899N);
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75428a(final TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d, boolean z) {
        try {
            ViewUtil.removeChildFromParent(this.f63904S);
            AppCompatImageView appCompatImageViewCreateMuteButton = ViewUtil.createMuteButton(getContext(), z, this.f63982k, this.f63995x);
            this.f63904S = appCompatImageViewCreateMuteButton;
            appCompatImageViewCreateMuteButton.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d2;
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63904S == null || (textureViewSurfaceTextureListenerC17138d2 = textureViewSurfaceTextureListenerC17138d) == null) {
                        return;
                    }
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63904S.setImageResource(textureViewSurfaceTextureListenerC17138d2.m74305g() ? C17080R.drawable.oct_voice_off : C17080R.drawable.oct_voice_on);
                }
            });
            ViewParent parent = textureViewSurfaceTextureListenerC17138d.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).addView(this.f63904S);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m75446e(View view) {
        Map<String, Object> mapM74984ab;
        int i = 10;
        try {
            this.f63941af = 10;
            if (getMediaType() != EnumC17305p.INTERSTITIAL) {
                i = 30;
            }
            this.f63982k = i;
            ViewParent parent = view instanceof FrameLayout ? (FrameLayout) view : view.getParent();
            if (parent instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                View viewInflate = LayoutInflater.from(view.getContext()).inflate(C17080R.layout.oct_layout_quick_reward, (ViewGroup) null);
                ImageView imageView = (ImageView) viewInflate.findViewById(C17080R.id.iv_app_icon);
                TextView textView = (TextView) viewInflate.findViewById(C17080R.id.tv_ad_title);
                TextView textView2 = (TextView) viewInflate.findViewById(C17080R.id.tv_ad_description);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(C17080R.id.iv_click);
                WebView webView = (WebView) viewInflate.findViewById(C17080R.id.web_view);
                this.f63963ba = (TextView) viewInflate.findViewById(C17080R.id.tv_tip_time);
                this.f63964bb = (TextView) viewInflate.findViewById(C17080R.id.tv_button);
                this.f63965bc = (ImageView) viewInflate.findViewById(C17080R.id.iv_gift);
                this.f63967be = (RelativeLayout) viewInflate.findViewById(C17080R.id.rl_tip_start);
                this.f63966bd = (TextView) viewInflate.findViewById(C17080R.id.tv_tip_end);
                this.f63963ba.setText(String.format("%s秒", Integer.valueOf(this.f63941af)));
                C17230f c17230f = this.f63992u;
                if (c17230f != null && (mapM74984ab = c17230f.m74984ab()) != null && !mapM74984ab.isEmpty()) {
                    this.f63968bf = (String) mapM74984ab.get("landingPageUrl");
                    String str = (String) mapM74984ab.get(RemoteMessageConst.Notification.ICON);
                    String str2 = (String) mapM74984ab.get("title");
                    String str3 = (String) mapM74984ab.get("description");
                    ImageManager.with(getContext()).load(str).into(imageView);
                    textView.setText(str2);
                    textView2.setText(str3);
                }
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setRepeatCount(-1);
                alphaAnimation.setRepeatMode(2);
                imageView2.startAnimation(alphaAnimation);
                this.f63964bb.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63970bh) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75323A();
                            return;
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75426a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getRandomClickPosition());
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63969bg = true;
                    }
                });
                ((FrameLayout) parent).addView(viewInflate, layoutParams);
                if (webView == null || TextUtils.isEmpty(this.f63968bf)) {
                    return;
                }
                webView.loadUrl(this.f63968bf);
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: z */
    private void m75415z() {
        C17095a c17095a = this.f63903R;
        if (c17095a == null) {
            C17095a c17095a2 = new C17095a((((long) this.f63941af) * 1000) + 800, 500L);
            this.f63903R = c17095a2;
            c17095a2.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.e.a.6
                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74101a() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: b */
                public void mo74103b() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74102a(long j) {
                    try {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af = (int) (j / 1000);
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af > 0) {
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63963ba != null) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63963ba.setText(String.format("%s秒", Integer.valueOf(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af)));
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText(String.format("点击广告并浏览%s秒可领奖", Integer.valueOf(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af)));
                                return;
                            }
                            return;
                        }
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63964bb != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63964bb.setText("关闭广告");
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63965bc.setVisibility(8);
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63967be.setVisibility(8);
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63966bd.setVisibility(0);
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75459p();
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63970bh = true;
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
            });
            this.f63903R.m74093a();
            return;
        }
        c17095a.m74096c();
    }

    /* JADX INFO: renamed from: a */
    public void m75427a(TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d) {
        try {
            ProgressBar progressBar = this.f63906U;
            if (progressBar == null) {
                this.f63906U = ViewUtil.createLoadingView(getContext(), this.f63995x);
                ViewParent parent = textureViewSurfaceTextureListenerC17138d.getParent();
                if (parent instanceof FrameLayout) {
                    ((FrameLayout) parent).addView(this.f63906U);
                }
            } else {
                progressBar.setVisibility(0);
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m75452i() {
        ProgressBar progressBar = this.f63906U;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75431a(ComplianceInfo complianceInfo, float f) {
        this.f63905T = ViewUtil.createComplianceView(getContext(), complianceInfo, f, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m75448f(View view) {
        int i;
        try {
            AppCompatTextView appCompatTextView = this.f63905T;
            if (appCompatTextView != null) {
                ViewUtil.removeChildFromParent(appCompatTextView);
                ViewParent parent = view instanceof FrameLayout ? (FrameLayout) view : view.getParent();
                if (parent instanceof FrameLayout) {
                    C17230f c17230f = this.f63992u;
                    if (c17230f != null) {
                        int iM75019p = c17230f.m75019p();
                        if (!getMediaType().equals(EnumC17305p.INTERSTITIAL) || iM75019p <= 0) {
                            i = -1;
                        } else {
                            i = (int) (iM75019p * C17306q.m75560a().f64263u);
                            int screenWidth = ViewUtil.getScreenWidth(getContext());
                            if (i > screenWidth) {
                                i = screenWidth;
                            }
                        }
                    }
                    ((FrameLayout) parent).addView(this.f63905T, new FrameLayout.LayoutParams(i, -2, 80));
                }
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75421a(int i, int i2, View view) {
        try {
            ViewUtil.removeChildFromParent(this.f63900O);
            ViewUtil.removeChildFromParent(this.f63898M);
            if (this.f63900O == null) {
                ImageView imageViewCreateImageCloseButton = ViewUtil.createImageCloseButton(getContext(), this.f63982k, this.f63995x);
                this.f63900O = imageViewCreateImageCloseButton;
                imageViewCreateImageCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75411x();
                    }
                });
            }
            if (i2 > 0) {
                this.f63941af = i2;
            } else if (i > 0) {
                this.f63941af = i;
            }
            if (this.f63941af > 0) {
                this.f63900O.setVisibility(8);
                this.f63898M = ViewUtil.createInterstitialCountDown(getContext(), this.f63982k, this.f63995x);
                C17095a c17095a = new C17095a(((long) this.f63941af) * 1000, 50L);
                this.f63901P = c17095a;
                c17095a.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.e.a.8
                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: b */
                    public void mo74103b() {
                    }

                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: a */
                    public void mo74102a(long j) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M == null) {
                            return;
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText(String.valueOf((int) ((j / 1000) + 1)));
                    }

                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: a */
                    public void mo74101a() {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63957av) {
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M != null) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText("0");
                            }
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75323A();
                        } else {
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M == null || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O == null) {
                                return;
                            }
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setVisibility(8);
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O.setVisibility(0);
                        }
                    }
                });
                this.f63901P.m74093a();
            }
            ViewParent parent = view instanceof FrameLayout ? (FrameLayout) view : view.getParent();
            if (parent instanceof FrameLayout) {
                ImageView imageView = this.f63900O;
                if (imageView != null) {
                    ((FrameLayout) parent).addView(imageView);
                }
                AppCompatTextView appCompatTextView = this.f63898M;
                if (appCompatTextView != null) {
                    ((FrameLayout) parent).addView(appCompatTextView);
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75418a(int i) {
        try {
            C17095a c17095a = this.f63901P;
            if (c17095a != null) {
                c17095a.m74097d();
            }
            if (i <= 0) {
                this.f63941af = 5;
            } else {
                this.f63941af = i;
            }
            this.f63898M = ViewUtil.createCountDown(getContext(), this.f63941af, this.f63982k, this.f63983l, this.f63995x);
            C17095a c17095a2 = new C17095a(((long) this.f63941af) * 1000, 50L);
            this.f63901P = c17095a2;
            c17095a2.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.e.a.9
                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: b */
                public void mo74103b() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74102a(long j) {
                    try {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M == null) {
                            return;
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getAdDispatcher().mo74685a(j);
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText(String.format(Locale.US, "跳过 %d", Integer.valueOf((int) ((j / 1000) + 1))));
                    } catch (Exception unused) {
                    }
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74101a() {
                    try {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText("跳过 0");
                        }
                        a aVar = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a;
                        if (aVar != null) {
                            aVar.m75464a(true);
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a.m75465a()) {
                                if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a.m75467c() == a.EnumC26227a.UNCHANGE || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a.m75467c() == a.EnumC26227a.STATE_PREPARE_CHANGE) {
                                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63957av = true;
                                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getAdDispatcher() != null) {
                                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getAdDispatcher().mo74683a();
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            });
            this.f63901P.m74093a();
            C17230f c17230f = this.f63992u;
            if (c17230f != null) {
                c17230f.m74977a(this.f63901P);
            }
            this.f63898M.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75411x();
                }
            });
            AppCompatTextView appCompatTextView = this.f63898M;
            if (appCompatTextView != null) {
                ViewUtil.removeChildFromParent(appCompatTextView);
                addView(this.f63898M);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getAdView() {
        TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63960ay;
        if (textureViewSurfaceTextureListenerC17138d != null) {
            return textureViewSurfaceTextureListenerC17138d;
        }
        C17288b c17288b = this.f63961az;
        if (c17288b != null) {
            return c17288b.f64074c;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m75419a(int i, int i2, int i3) {
        try {
            ViewUtil.removeChildFromParent(this.f63900O);
            ViewUtil.removeChildFromParent(this.f63898M);
            C17095a c17095a = this.f63901P;
            if (c17095a != null) {
                c17095a.m74097d();
            }
            if (this.f63900O == null) {
                ImageView imageViewCreateImageCloseButton = ViewUtil.createImageCloseButton(getContext(), this.f63982k, 1.0f);
                this.f63900O = imageViewCreateImageCloseButton;
                imageViewCreateImageCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.11
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63920aK) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75411x();
                            return;
                        }
                        View adView = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getAdView();
                        if (adView == null) {
                            return;
                        }
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af > 0 || (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63956au && !AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63970bh)) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75373b(adView.getContext());
                        } else {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75411x();
                        }
                    }
                });
            }
            if (this.f63956au) {
                this.f63898M = ViewUtil.createFeedBackButton(getContext(), "点击广告并浏览" + this.f63941af + "秒可领奖", 0, this.f63982k, this.f63995x);
            } else if (i != -1 && this.f63898M == null) {
                this.f63983l = 30;
                this.f63941af = Math.min(i, i3);
                this.f63898M = ViewUtil.createCountDown(getContext(), this.f63941af, this.f63982k, this.f63983l, this.f63995x);
                if (i2 > 0) {
                    this.f63900O.setVisibility(8);
                    int i4 = this.f63941af;
                    if (i4 > i2) {
                        this.f63942ag = i4 - i2;
                    }
                }
                C17095a c17095a2 = new C17095a(((long) this.f63941af) * 1000, 50L);
                this.f63901P = c17095a2;
                c17095a2.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.e.a.13
                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: b */
                    public void mo74103b() {
                    }

                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: a */
                    public void mo74102a(long j) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63988q || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63898M == null || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O == null || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63920aK) {
                            return;
                        }
                        int i5 = (int) ((j / 1000) + 1);
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63898M.setText(String.format(Locale.US, "奖励将于 %d 秒后发放", Integer.valueOf(i5)));
                        if (i5 <= AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63942ag && AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O.getVisibility() == 8) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O.setVisibility(0);
                        }
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63941af - i5 == 2 && AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63946ak) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75336H();
                        }
                    }

                    @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                    /* JADX INFO: renamed from: a */
                    public void mo74101a() {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63988q) {
                            return;
                        }
                        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63900O != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O.setVisibility(0);
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75459p();
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75458o();
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63957av) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75323A();
                        } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63960ay == null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75462s();
                        }
                    }
                });
                this.f63901P.m74093a();
                TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63960ay;
                if (textureViewSurfaceTextureListenerC17138d != null) {
                    textureViewSurfaceTextureListenerC17138d.setCountDownTimer(this.f63901P);
                }
            }
            View adView = getAdView();
            if (adView == null) {
                return;
            }
            ViewParent parent = adView instanceof FrameLayout ? (FrameLayout) adView : adView.getParent();
            if (parent instanceof FrameLayout) {
                ImageView imageView = this.f63900O;
                if (imageView != null) {
                    ((FrameLayout) parent).addView(imageView);
                }
                AppCompatTextView appCompatTextView = this.f63898M;
                if (appCompatTextView != null) {
                    ((FrameLayout) parent).addView(appCompatTextView);
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m75373b(Context context) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(context, C17080R.style.OctopusAlertDialogStyle);
            View viewInflate = LayoutInflater.from(context).inflate(C17080R.layout.oct_dialog_close_confirm, (ViewGroup) null);
            builder.setView(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(C17080R.id.tv_title);
            TextView textView2 = (TextView) viewInflate.findViewById(C17080R.id.tv_quit);
            TextView textView3 = (TextView) viewInflate.findViewById(C17080R.id.tv_wait);
            if (this.f63956au) {
                textView.setText(String.format(Locale.US, "体验%d秒就能领奖~\n确定要退出吗？", Integer.valueOf(this.f63941af)));
            } else {
                textView.setText(String.format(Locale.US, "观看满%d秒即可获得奖励\n确认离开吗？", Integer.valueOf(this.f63941af)));
            }
            final AlertDialog alertDialogCreate = builder.create();
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    alertDialogCreate.dismiss();
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75411x();
                }
            });
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            alertDialogCreate.show();
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63960ay;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                textureViewSurfaceTextureListenerC17138d.m74311m();
            } else {
                C17095a c17095a = this.f63901P;
                if (c17095a != null) {
                    c17095a.m74095b();
                }
            }
            alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.octopus.ad.internal.e.a.16
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63960ay != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63960ay.m74312n();
                    } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63901P != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63901P.m74096c();
                    }
                }
            });
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m75323A() {
        this.f63988q = true;
        m75334G();
        if (getAdDispatcher() != null) {
            getAdDispatcher().mo74683a();
        }
        C17095a c17095a = this.f63901P;
        if (c17095a != null) {
            c17095a.m74097d();
        }
        C17288b c17288b = this.f63961az;
        if (c17288b != null) {
            Activity activityM75437b = m75437b(c17288b.getView());
            if (!mo75454k() || activityM75437b == null || activityM75437b.isFinishing() || !(activityM75437b instanceof AdActivity)) {
                return;
            }
            activityM75437b.finish();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m75324B() {
        if (!this.f63958aw || this.f63922aM) {
            return;
        }
        this.f63922aM = true;
        OctUtil.m75641a().m75642a(getContext().getApplicationContext(), 1004);
        C17306q.m75560a().m75581a(getAdSlotId(), getRequestId(), System.currentTimeMillis() - getExposeTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m75326C() {
        if (!this.f63958aw || this.f63923aN || getContext() == null) {
            return;
        }
        this.f63923aN = true;
        OctUtil.m75641a().m75642a(getContext().getApplicationContext(), 1005);
    }

    /* JADX INFO: renamed from: j */
    public boolean m75453j() {
        return this.f63893H;
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void destroy() {
        C17238f.m75098b(C17238f.f63732a, "called destroy() on AdView");
        m75334G();
        if (this.f63934aY != null) {
            C17300k.m75534a().m75537b(this.f63934aY);
        }
        if (this.f63935aZ != null) {
            C17300k.m75534a().m75537b(this.f63935aZ);
        }
        C17230f c17230f = this.f63992u;
        if (c17230f != null) {
            c17230f.m74994al();
        }
        C17232c c17232c = this.f63976e;
        if (c17232c != null) {
            c17232c.m75043b();
            this.f63976e.m75040a();
            this.f63976e = null;
        }
        InterfaceC17289c interfaceC17289c = this.f63962b;
        if (interfaceC17289c != null) {
            interfaceC17289c.mo74309k();
            this.f63962b = null;
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void cancel() {
        destroy();
    }

    public C17094b getAdSize() {
        return new C17094b(this.f63993v, this.f63994w);
    }

    public void setSplashAdListener(SplashAdListener splashAdListener) {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.set_splash_ad_listener));
        this.f63996y = splashAdListener;
    }

    public void setInterstitialAdListener(InterstitialAdListener interstitialAdListener) {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.set_interstitial_ad_listener));
        this.f63997z = interstitialAdListener;
    }

    public void setFullScreenVideoAdListener(FullScreenVideoAdListener fullScreenVideoAdListener) {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.set_full_screen_video_ad_listener));
        this.f63886A = fullScreenVideoAdListener;
    }

    public void setRewardVideoAdListener(RewardVideoAdListener rewardVideoAdListener) {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.set_reward_video_ad_listener));
        this.f63887B = rewardVideoAdListener;
    }

    /* JADX INFO: renamed from: b */
    public void m75438b(int i) {
        if (this.f63973bk) {
            return;
        }
        SplashAdListener splashAdListener = this.f63996y;
        if (splashAdListener != null) {
            splashAdListener.onAdFailedToLoad(i);
        } else {
            InterstitialAdListener interstitialAdListener = this.f63997z;
            if (interstitialAdListener != null) {
                interstitialAdListener.onAdFailedToLoad(i);
            } else {
                FullScreenVideoAdListener fullScreenVideoAdListener = this.f63886A;
                if (fullScreenVideoAdListener != null) {
                    fullScreenVideoAdListener.onAdFailedToLoad(i);
                } else {
                    RewardVideoAdListener rewardVideoAdListener = this.f63887B;
                    if (rewardVideoAdListener != null) {
                        rewardVideoAdListener.onRewardVideoAdFailedToLoad(i);
                    }
                }
            }
        }
        this.f63973bk = true;
    }

    public boolean getOpensNativeBrowser() {
        return this.f63974c.m75195p();
    }

    public void setOpensNativeBrowser(boolean z) {
        this.f63974c.m75182d(z);
    }

    public void setClickBackClose(boolean z) {
        this.f63910aA = z;
    }

    public C17253d getAdParameters() {
        return this.f63974c;
    }

    public C17225a.a getAdRequest() {
        return this.f63975d;
    }

    public void setCreativeWidth(int i) {
        this.f63993v = i;
        if (m75443c()) {
            int i2 = this.f63993v;
            float f = i2 > 0 ? i2 / 640.0f : 1.0f;
            this.f63995x = f;
            if (f > 1.0f) {
                this.f63995x = 1.0f;
                return;
            }
            return;
        }
        this.f63995x = 1.0f;
    }

    public void setCreativeHeight(int i) {
        this.f63994w = i;
    }

    public int getPrice() {
        return this.f63937ab;
    }

    public void setPrice(int i) {
        this.f63937ab = i;
    }

    public String getTagId() {
        return this.f63938ac;
    }

    public void setTagId(String str) {
        this.f63938ac = str;
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        try {
            C17230f c17230f = this.f63992u;
            if (c17230f != null) {
                c17230f.m75000b(i);
            }
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        try {
            C17230f c17230f = this.f63992u;
            if (c17230f != null) {
                c17230f.m74973a(i, str, str2);
            }
            m75405u();
            if (this.f63952aq) {
                return;
            }
            C17225a.m74712b(this.f63992u);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    public void setValidTime(long j) {
        C17306q.f64216y = j;
        this.f63945aj = j;
    }

    public ViewGroup getSplashParent() {
        return this.f63991t;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.a$b */
    /* JADX INFO: compiled from: AdViewImpl.java */
    public class b implements InterfaceC17224b {

        /* JADX INFO: renamed from: b */
        private final Handler f64063b;

        /* JADX INFO: renamed from: c */
        private InterfaceC17226b f64064c;

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: c */
        public void mo74690c() {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: d */
        public void mo74691d() {
        }

        public b(Handler handler) {
            this.f64063b = handler;
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74686a(InterfaceC17226b interfaceC17226b) {
            this.f64064c = interfaceC17226b;
            if (!interfaceC17226b.mo74737a().equals(EnumC17305p.NATIVE) && !interfaceC17226b.mo74737a().equals(EnumC17305p.DRAW) && !interfaceC17226b.mo74737a().equals(EnumC17305p.BANNER)) {
                C17253d c17253d = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63974c;
                if (c17253d == null || !c17253d.m75191l()) {
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u == null || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m75021r() != 1) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.setPrice(interfaceC17226b.mo74739c());
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.setTagId(interfaceC17226b.mo74740d());
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.setValidTime(interfaceC17226b.mo74741e());
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75455l();
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m75016m() == EnumC17305p.REWARD) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75433a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63992u.m75026w());
                            }
                            this.f64063b.post(new Runnable() { // from class: com.octopus.ad.internal.e.a.b.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    View adView = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getAdView();
                                    if (adView == null) {
                                        return;
                                    }
                                    adView.getViewTreeObserver().addOnGlobalLayoutListener(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this);
                                }
                            });
                            return;
                        }
                        mo74684a(80100);
                        return;
                    }
                    mo74684a(80100);
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75405u();
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63952aq) {
                        return;
                    }
                    C17225a.m74712b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u);
                    return;
                }
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63953ar = true;
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75407v();
                return;
            }
            mo74684a(80103);
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74687a(InterfaceC17289c interfaceC17289c) {
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.setCreativeWidth(interfaceC17289c.getCreativeWidth());
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.setCreativeHeight(interfaceC17289c.getCreativeHeight());
            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.mo75436a(interfaceC17289c)) {
                C17177f.m74453d("OctopusAd_Time", "Displayable");
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63989r = true;
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75331E();
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75457n();
            }
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74688a(boolean z) {
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75434a(z);
            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u != null) {
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m74999b();
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75361a(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u, AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63972bj);
            }
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74684a(final int i) {
            this.f64063b.post(new Runnable() { // from class: com.octopus.ad.internal.e.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75438b(i);
                }
            });
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74683a() {
            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63949an) {
                return;
            }
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63949an = true;
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75326C();
            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u != null && !AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63957av) {
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m74985ac();
            }
            this.f64063b.post(new Runnable() { // from class: com.octopus.ad.internal.e.a.b.3
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y.onAdClosed();
                    } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63997z != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63997z.onAdClosed();
                    } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63886A != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63886A.onAdClosed();
                    } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63887B != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63887B.onRewardVideoAdClosed();
                    }
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a.m75466b();
                }
            });
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: b */
        public void mo74689b() {
            this.f64063b.post(new Runnable() { // from class: com.octopus.ad.internal.e.a.b.4
                @Override // java.lang.Runnable
                public void run() {
                    Log.i("OctopusAd", "enter Octopus ad click");
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75326C();
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63909a.m75463a(a.EnumC26227a.STATE_PREPARE_CHANGE);
                    boolean z = Boolean.TRUE == AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63954as || !(Boolean.FALSE == AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63954as || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63951ap || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63955at || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63948am);
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u != null) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63895J && z) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m74978a(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63932aW);
                        }
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63992u.m75002b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63895J && z);
                    }
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63895J && z) {
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y.onAdClicked();
                            return;
                        }
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63997z != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63997z.onAdClicked();
                        } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63886A != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63886A.onAdClicked();
                        } else if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63887B != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63887B.onRewardVideoAdClicked();
                        }
                    }
                }
            });
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74685a(final long j) {
            this.f64063b.post(new Runnable() { // from class: com.octopus.ad.internal.e.a.b.5
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y == null || b.this.f64064c == null || !b.this.f64064c.mo74737a().equals(EnumC17305p.SPLASH)) {
                        return;
                    }
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63996y.onAdTick(j);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public void m75455l() {
        if (this.f63911aB) {
            return;
        }
        this.f63911aB = true;
        this.f63944ai = System.currentTimeMillis();
        SplashAdListener splashAdListener = this.f63996y;
        if (splashAdListener != null) {
            splashAdListener.onAdLoaded();
        } else {
            InterstitialAdListener interstitialAdListener = this.f63997z;
            if (interstitialAdListener != null) {
                interstitialAdListener.onAdLoaded();
            } else {
                FullScreenVideoAdListener fullScreenVideoAdListener = this.f63886A;
                if (fullScreenVideoAdListener != null) {
                    fullScreenVideoAdListener.onAdLoaded();
                } else {
                    RewardVideoAdListener rewardVideoAdListener = this.f63887B;
                    if (rewardVideoAdListener != null) {
                        rewardVideoAdListener.onRewardVideoAdLoaded();
                    }
                }
            }
        }
        m75329D();
    }

    /* JADX INFO: renamed from: D */
    private void m75329D() {
        C17087c.l lVarM75013j;
        if (this.f63992u == null || !C17306q.m75560a().m75592f() || (lVarM75013j = this.f63992u.m75013j()) == null || TextUtils.isEmpty(lVarM75013j.m73694c())) {
            return;
        }
        C17306q.m75560a().m75578a(this.f63992u.m74989ag());
        if (lVarM75013j.m73691b() == 1) {
            this.f63888C = C17306q.m75560a().f64258m.get(lVarM75013j.m73694c());
        }
        C17085a c17085a = this.f63888C;
        if (c17085a == null || !c17085a.m73469j() || this.f63888C.m73463f() < getPrice()) {
            C17085a c17085a2 = new C17085a();
            this.f63888C = c17085a2;
            c17085a2.m73447a(getPrice());
            this.f63888C.m73448a(this.f63944ai);
            this.f63888C.m73454b(this.f63945aj);
            this.f63888C.m73449a(getRequestId());
            this.f63888C.m73453b(lVarM75013j.m73688a());
            this.f63888C.m73455b(lVarM75013j.m73694c());
            this.f63888C.m73458c(lVarM75013j.m73695d());
            this.f63888C.m73451a(this.f63992u.m74966V());
            this.f63888C.m73461e(this.f63992u.m74970Z());
            C17230f c17230f = this.f63992u;
            if (c17230f != null && c17230f.m74971a() != null) {
                this.f63888C.m73460d(this.f63992u.m74969Y());
                this.f63888C.m73450a(this.f63992u.m74971a().m73590v());
            }
            C17306q.m75560a().f64258m.put(lVarM75013j.m73694c(), this.f63888C);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m75456m() {
        if (this.f63924aO || this.f63992u == null) {
            return;
        }
        if (m75445d() || m75447e()) {
            this.f63924aO = true;
            C17087c.z zVarM75014k = this.f63992u.m75014k();
            if (zVarM75014k == null || zVarM75014k.m73907a() != 1) {
                return;
            }
            m75377c(zVarM75014k.m73909b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m75331E() {
        TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63960ay;
        if (textureViewSurfaceTextureListenerC17138d == null) {
            return;
        }
        String videoUrl = textureViewSurfaceTextureListenerC17138d.getVideoUrl();
        this.f63915aF = videoUrl;
        if (TextUtils.isEmpty(videoUrl)) {
            m75439b(false);
            return;
        }
        C17230f c17230f = this.f63992u;
        if (c17230f != null && (!c17230f.m75029z() || "m3u8".equalsIgnoreCase(this.f63992u.m75011h()))) {
            m75439b(true);
            return;
        }
        C17272h c17272hM75584b = C17306q.m75560a().m75584b();
        this.f63892G = c17272hM75584b;
        if (c17272hM75584b == null) {
            m75439b(false);
            return;
        }
        if (c17272hM75584b.m75261b(this.f63915aF)) {
            m75439b(true);
            return;
        }
        if (this.f63992u != null) {
            InterfaceC17262b interfaceC17262b = new InterfaceC17262b() { // from class: com.octopus.ad.internal.e.a.17
                @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17262b
                /* JADX INFO: renamed from: a */
                public void mo75222a(File file, String str, int i) {
                    if (i == 100) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75439b(true);
                    }
                }
            };
            this.f63891F = interfaceC17262b;
            this.f63892G.m75259a(interfaceC17262b, this.f63915aF);
            m75366a(this.f63915aF, new InterfaceC17285u() { // from class: com.octopus.ad.internal.e.a.18
                @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17285u
                /* JADX INFO: renamed from: a */
                public void mo75321a(boolean z, String str) {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75439b(z);
                }
            });
            return;
        }
        m75439b(false);
    }

    /* JADX INFO: renamed from: a */
    public static void m75366a(final String str, final InterfaceC17285u interfaceC17285u) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.e.a.19
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003a -> B:36:0x0074). Please report as a decompilation issue!!! */
            @Override // java.lang.Runnable
            public void run() {
                C17272h c17272hM75584b = C17306q.m75560a().m75584b();
                if (c17272hM75584b == null || c17272hM75584b.m75261b(str)) {
                    return;
                }
                InputStream inputStreamOpenStream = null;
                try {
                    try {
                        try {
                            inputStreamOpenStream = new URL(c17272hM75584b.m75257a(str)).openStream();
                            while (inputStreamOpenStream.read(new byte[1024]) != -1) {
                            }
                            inputStreamOpenStream.close();
                            inputStreamOpenStream.close();
                        } catch (Exception unused) {
                            InterfaceC17285u interfaceC17285u2 = interfaceC17285u;
                            if (interfaceC17285u2 != null) {
                                interfaceC17285u2.mo75321a(false, str);
                            }
                            C17238f.m75095a(C17238f.f63732a, "preload fail:" + str);
                            if (inputStreamOpenStream == null) {
                            } else {
                                inputStreamOpenStream.close();
                            }
                        }
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                } catch (Throwable th) {
                    if (inputStreamOpenStream != null) {
                        try {
                            inputStreamOpenStream.close();
                        } catch (Exception e2) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                        }
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m75433a(HashMap map) {
        if (!map.isEmpty() && map.containsKey("REWARD_ITEM")) {
            String str = (String) map.get("REWARD_ITEM");
            try {
                if (str == null) {
                    this.f63919aJ = Pair.create("", 0);
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                this.f63917aH = jSONObject.optString("callback_url");
                this.f63919aJ = Pair.create(jSONObject.optString("name"), Integer.valueOf(jSONObject.optInt("amount")));
                if (TextUtils.isEmpty(this.f63917aH) || getAdParameters() == null) {
                    return;
                }
                String extraData = getExtraData();
                if (!TextUtils.isEmpty(extraData)) {
                    this.f63917aH += "&extra=" + extraData;
                }
                String userId = getUserId();
                if (TextUtils.isEmpty(userId)) {
                    return;
                }
                this.f63917aH += "&userId=" + userId;
            } catch (JSONException unused) {
                C17238f.m75102e(C17238f.f63739h, "Error parse reward item: " + str);
                this.f63919aJ = Pair.create("", 0);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75439b(boolean z) {
        C17230f c17230f;
        if (this.f63985n || (c17230f = this.f63992u) == null || c17230f.m75021r() != 0) {
            return;
        }
        this.f63985n = true;
        SplashAdListener splashAdListener = this.f63996y;
        if (splashAdListener != null) {
            splashAdListener.onAdCacheLoaded(z);
            return;
        }
        InterstitialAdListener interstitialAdListener = this.f63997z;
        if (interstitialAdListener != null) {
            interstitialAdListener.onAdCacheLoaded(z);
            return;
        }
        FullScreenVideoAdListener fullScreenVideoAdListener = this.f63886A;
        if (fullScreenVideoAdListener != null) {
            fullScreenVideoAdListener.onAdCacheLoaded(z);
            return;
        }
        RewardVideoAdListener rewardVideoAdListener = this.f63887B;
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onRewardVideoCached(z);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m75457n() {
        if (this.f63987p) {
            if (this.f63977f == EnumC17305p.SPLASH) {
                m75425a(this.f63913aD);
            } else {
                mo75422a(this.f63990s);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m75458o() {
        RewardVideoAdListener rewardVideoAdListener;
        if (this.f63921aL || !this.f63895J || (rewardVideoAdListener = this.f63887B) == null) {
            return;
        }
        this.f63921aL = true;
        rewardVideoAdListener.onRewardVideoAdComplete();
    }

    /* JADX INFO: renamed from: p */
    public void m75459p() {
        if (this.f63920aK || this.f63919aJ == null) {
            return;
        }
        this.f63920aK = true;
        AppCompatTextView appCompatTextView = this.f63898M;
        if (appCompatTextView != null) {
            appCompatTextView.setText("恭喜获得奖励");
        }
        if (TextUtils.isEmpty(this.f63917aH)) {
            Pair<String, Integer> pair = this.f63919aJ;
            m75432a((String) pair.first, ((Integer) pair.second).intValue());
        } else {
            m75460q();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75432a(String str, int i) {
        RewardVideoAdListener rewardVideoAdListener;
        if (!this.f63895J || (rewardVideoAdListener = this.f63887B) == null) {
            return;
        }
        rewardVideoAdListener.onRewarded(new C17321v(str, i));
    }

    /* JADX INFO: renamed from: q */
    public void m75460q() {
        new C17309t(this.f63917aH).m75611a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.e.a.20
            @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
            /* JADX INFO: renamed from: a */
            public void mo74910a(int i, boolean z, String str) {
                if (!z || TextUtils.isEmpty(str)) {
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63927aR > 0) {
                        new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.e.a.20.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75460q();
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75353W(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this);
                            }
                        }, 200L);
                    }
                } else {
                    try {
                        if (new JSONObject(str).optBoolean("isValid") && AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63919aJ != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75432a((String) abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63919aJ.first, ((Integer) AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63919aJ.second).intValue());
                        }
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
                if (z || AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63927aR == 0) {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75381d(z);
                }
            }
        }).m75079b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m75381d(boolean z) {
        C17304o.m75556a(new C17301l("REWARD", getAdSlotId(), getRequestId(), System.currentTimeMillis() - getExposeTime(), z ? 1 : 0, this.f63917aH));
    }

    public InterfaceC17224b getAdDispatcher() {
        return this.f63890E;
    }

    /* JADX INFO: renamed from: c */
    public void m75442c(boolean z) {
        setOpensNativeBrowser(z);
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onResumeLifeCycle() {
        C17230f c17230f;
        C17095a c17095a = this.f63903R;
        if (c17095a != null) {
            c17095a.m74095b();
        }
        a aVar = this.f63909a;
        a.EnumC26227a enumC26227a = a.EnumC26227a.FINISHCLOSE;
        aVar.m75463a(enumC26227a);
        if (this.f63909a.m75467c() == enumC26227a) {
            getAdDispatcher().mo74683a();
        }
        if ((this.f63910aA || ((c17230f = this.f63992u) != null && c17230f.m74968X())) && this.f63950ao && getMediaType() == EnumC17305p.INTERSTITIAL) {
            m75323A();
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onPauseLifeCycle() {
        if (this.f63969bg) {
            m75415z();
            this.f63969bg = false;
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStopLifeCycle() {
        this.f63909a.m75463a(a.EnumC26227a.STATE_BACKGROUND);
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onDestroyLifeCycle() {
        C17232c c17232c = this.f63976e;
        if (c17232c != null) {
            c17232c.m75040a();
        }
        m75326C();
        m75332F();
        m75338I();
        mo75461r();
    }

    /* JADX INFO: renamed from: F */
    private void m75332F() {
        if (this.f63892G == null || this.f63891F == null || TextUtils.isEmpty(this.f63915aF)) {
            return;
        }
        this.f63892G.m75260b(this.f63891F, this.f63915aF);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.a$a */
    /* JADX INFO: compiled from: AdViewImpl.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public EnumC26227a f64055a = EnumC26227a.UNCHANGE;

        /* JADX INFO: renamed from: b */
        public boolean f64056b = false;

        /* JADX INFO: renamed from: com.octopus.ad.internal.e.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdViewImpl.java */
        public enum EnumC26227a {
            UNCHANGE,
            STATE_PREPARE_CHANGE,
            STATE_BACKGROUND,
            FINISHCLOSE
        }

        /* JADX INFO: renamed from: a */
        public boolean m75465a() {
            return this.f64056b;
        }

        /* JADX INFO: renamed from: a */
        public void m75464a(boolean z) {
            this.f64056b = z;
        }

        /* JADX INFO: renamed from: b */
        public void m75466b() {
            this.f64055a = EnumC26227a.UNCHANGE;
        }

        /* JADX INFO: renamed from: c */
        public EnumC26227a m75467c() {
            return this.f64055a;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m75463a(EnumC26227a enumC26227a) {
            try {
                EnumC26227a enumC26227a2 = EnumC26227a.STATE_PREPARE_CHANGE;
                if (enumC26227a == enumC26227a2 && this.f64055a == EnumC26227a.UNCHANGE) {
                    this.f64055a = enumC26227a2;
                }
                EnumC26227a enumC26227a3 = EnumC26227a.STATE_BACKGROUND;
                if (enumC26227a == enumC26227a3 && this.f64055a == enumC26227a2) {
                    this.f64055a = enumC26227a3;
                }
                EnumC26227a enumC26227a4 = EnumC26227a.FINISHCLOSE;
                if (enumC26227a == enumC26227a4 && this.f64055a == enumC26227a3 && this.f64056b) {
                    this.f64055a = enumC26227a4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C17087c.p pVarM74955K;
        View adView = getAdView();
        if (adView == null) {
            return;
        }
        adView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        C17230f c17230f = this.f63992u;
        if (c17230f == null || this.f63956au || (pVarM74955K = c17230f.m74955K()) == null) {
            return;
        }
        C17087c.n nVarM73707a = pVarM74955K.m73707a();
        if (nVarM73707a != null) {
            m75384e(nVarM73707a.m73702a() == 1);
        } else if (m75440b() || m75445d()) {
            m75384e(false);
        }
        C17087c.v vVarM73713c = pVarM74955K.m73713c();
        if (vVarM73713c != null && vVarM73713c.m73791a() == 1) {
            m75360a(vVarM73713c);
        }
        C17087c.t tVarM73714d = pVarM74955K.m73714d();
        if (tVarM73714d != null && tVarM73714d.m73731a() == 1) {
            m75364a(tVarM73714d.m73734b());
        }
        C17087c.s sVarM73712b = pVarM74955K.m73712b();
        if (sVarM73712b != null && sVarM73712b.m73727a() == 1) {
            m75374b(sVarM73712b.m73730b());
        }
        if (this.f63960ay == null) {
            m75456m();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m75360a(C17087c.v vVar) {
        View adView;
        try {
            if (this.f63928aS == null || vVar == null || (adView = getAdView()) == null) {
                return;
            }
            this.f63928aS.m74600a(vVar);
            this.f63928aS.m74599a(adView);
            View viewM74595a = this.f63928aS.m74595a(adView, adView, 12.0f, vVar.m73802e(), getMediaType(), false);
            if (viewM74595a != null) {
                if (vVar.m73795b() == 1) {
                    this.f63959ax = 7;
                }
                this.f63928aS.m74602a(new C17190l.a() { // from class: com.octopus.ad.internal.e.a.21
                    @Override // com.octopus.p1218ad.p1232d.C17190l.a
                    /* JADX INFO: renamed from: a */
                    public void mo74610a(C17088d c17088d) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75426a(c17088d);
                        if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63931aV != null) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63931aV.onShakeTrigger(1, c17088d.m73937o(), c17088d.m73938p());
                        }
                    }
                });
                final C17088d c17088d = new C17088d(1);
                if (vVar.m73809i() == 1) {
                    viewM74595a.setOnTouchListener(new View.OnTouchListener() { // from class: com.octopus.ad.internal.e.a.22
                        @Override // android.view.View.OnTouchListener
                        @SuppressLint({"ClickableViewAccessibility"})
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75359a(motionEvent, abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63955at, c17088d);
                            return true;
                        }
                    });
                } else {
                    viewM74595a.setOnClickListener(null);
                }
                ViewParent parent = adView instanceof FrameLayout ? (FrameLayout) adView : adView.getParent();
                if ((parent instanceof FrameLayout) && vVar.m73806g() == 1) {
                    ((FrameLayout) parent).addView(viewM74595a);
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75359a(MotionEvent motionEvent, boolean z, C17088d c17088d) {
        try {
            if (motionEvent.getAction() == 0) {
                this.f63925aP = motionEvent.getRawX();
                this.f63926aQ = motionEvent.getRawY();
                c17088d.m73913a((int) motionEvent.getRawX());
                c17088d.m73917b((int) motionEvent.getRawY());
                c17088d.m73915a(String.valueOf(System.currentTimeMillis()));
                c17088d.m73924d(String.valueOf(System.currentTimeMillis()));
                c17088d.m73921c(String.valueOf(System.currentTimeMillis() / 1000));
                if (!z || this.f63896K) {
                    return;
                }
                int iM74540a = C17187i.m74540a(150) + 50;
                c17088d.m73920c((int) motionEvent.getRawX());
                c17088d.m73923d((int) motionEvent.getRawY());
                c17088d.m73918b(String.valueOf(System.currentTimeMillis() + ((long) iM74540a)));
                View adView = getAdView();
                if (adView != null) {
                    c17088d.m73926e(adView.getWidth());
                    c17088d.m73928f(adView.getHeight());
                }
                m75426a(c17088d);
                this.f63896K = true;
                return;
            }
            if (motionEvent.getAction() == 1 && motionEvent.getRawX() - this.f63925aP <= 100.0f && motionEvent.getRawY() - this.f63926aQ <= 100.0f) {
                c17088d.m73920c((int) motionEvent.getRawX());
                c17088d.m73923d((int) motionEvent.getRawY());
                c17088d.m73918b(String.valueOf(System.currentTimeMillis()));
                View adView2 = getAdView();
                if (adView2 != null) {
                    c17088d.m73926e(adView2.getWidth());
                    c17088d.m73928f(adView2.getHeight());
                }
                m75426a(c17088d);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C17088d getRandomClickPosition() {
        int screenWidth;
        int screenHeight;
        try {
            if (this.f63952aq || this.f63953ar) {
                screenWidth = ViewUtil.getScreenWidth(getContext());
                screenHeight = ViewUtil.getScreenHeight(getContext());
            } else {
                View adView = getAdView();
                if (adView != null) {
                    screenWidth = adView.getWidth();
                    screenHeight = adView.getHeight();
                } else {
                    screenWidth = 0;
                    screenHeight = 0;
                }
                if (screenWidth == 0 || screenHeight == 0) {
                    screenWidth = ViewUtil.getScreenWidth(getContext());
                    screenHeight = ViewUtil.getScreenWidth(getContext());
                }
            }
            int iM74540a = C17187i.m74540a(screenWidth);
            int iM74540a2 = C17187i.m74540a(screenHeight);
            int iM74540a3 = C17187i.m74540a(150) + 50;
            C17088d c17088d = new C17088d(1);
            c17088d.m73913a(iM74540a);
            c17088d.m73917b(iM74540a2);
            c17088d.m73915a(String.valueOf(System.currentTimeMillis()));
            c17088d.m73924d(String.valueOf(System.currentTimeMillis()));
            c17088d.m73921c(String.valueOf(System.currentTimeMillis() / 1000));
            c17088d.m73920c(iM74540a);
            c17088d.m73923d(iM74540a2);
            c17088d.m73918b(String.valueOf(System.currentTimeMillis() + ((long) iM74540a3)));
            c17088d.m73926e(screenWidth);
            c17088d.m73928f(screenHeight);
            return c17088d;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m75384e(boolean z) {
        C17177f.m74449a("OctopusAd", "octopus clickable = " + z);
        if (z) {
            return;
        }
        m75424a(new View.OnTouchListener() { // from class: com.octopus.ad.internal.e.a.24
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m75364a(String str) {
        View viewM74546a;
        try {
            C17189k c17189k = this.f63929aT;
            if (c17189k != null) {
                c17189k.m74547a();
                View adView = getAdView();
                if (adView == null || (viewM74546a = this.f63929aT.m74546a(ViewUtil.px2dip(getContext(), adView.getWidth()), ViewUtil.px2dip(getContext(), adView.getHeight()), str)) == null) {
                    return;
                }
                m75365a(ScrollClickView.DIR_UP, 100, new C17189k.a() { // from class: com.octopus.ad.internal.e.a.25
                    @Override // com.octopus.p1218ad.p1232d.C17189k.a
                    /* JADX INFO: renamed from: a */
                    public void mo74552a(C17088d c17088d) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75426a(c17088d);
                    }
                });
                ViewParent parent = adView instanceof FrameLayout ? (FrameLayout) adView : adView.getParent();
                if (parent instanceof FrameLayout) {
                    ((FrameLayout) parent).addView(viewM74546a);
                }
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75374b(String str) {
        View adView;
        View viewM74542a;
        try {
            if (this.f63930aU == null || (adView = getAdView()) == null || (viewM74542a = this.f63930aU.m74542a(ViewUtil.px2dip(getContext(), adView.getWidth()), ViewUtil.px2dip(getContext(), adView.getHeight()), str, true)) == null) {
                return;
            }
            final C17088d c17088d = new C17088d(1);
            viewM74542a.setOnTouchListener(new View.OnTouchListener() { // from class: com.octopus.ad.internal.e.a.26
                @Override // android.view.View.OnTouchListener
                @SuppressLint({"ClickableViewAccessibility"})
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                    abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75359a(motionEvent, abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63955at, c17088d);
                    return true;
                }
            });
            ViewParent parent = adView instanceof FrameLayout ? (FrameLayout) adView : adView.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).addView(viewM74542a);
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m75377c(int i) {
        try {
            View adView = getAdView();
            if (adView == null) {
                return;
            }
            ViewParent parent = adView instanceof FrameLayout ? (FrameLayout) adView : adView.getParent();
            View viewInflate = LayoutInflater.from(getContext()).inflate(C17080R.layout.oct_countdown_click, (ViewGroup) null);
            this.f63936aa = (LinearLayout) viewInflate.findViewById(C17080R.id.rl_auto);
            final TextView textView = (TextView) viewInflate.findViewById(C17080R.id.tv_auto);
            TextView textView2 = (TextView) viewInflate.findViewById(C17080R.id.tv_stop);
            this.f63936aa.setVisibility(0);
            C17095a c17095a = new C17095a(((long) i) * 1000, 50L);
            this.f63902Q = c17095a;
            c17095a.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.internal.e.a.27
                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: b */
                public void mo74103b() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74102a(long j) {
                    int i2 = (int) ((j / 1000) + 1);
                    textView.setText(String.format(Locale.US, "%d秒后自动跳转详情页", Integer.valueOf(i2)));
                    if (i2 <= 3) {
                        textView.setBackgroundResource(C17080R.drawable.oct_bg_common_orange);
                    }
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74101a() {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63959ax = 3;
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63951ap = true;
                    if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63961az != null) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63961az.m75475a(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63959ax, AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.getRandomClickPosition());
                    }
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75334G();
                }
            });
            this.f63902Q.m74093a();
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.e.a.28
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75334G();
                }
            });
            viewInflate.findViewById(C17080R.id.rl_auto).setVisibility(0);
            C17306q c17306qM75560a = C17306q.m75560a();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
            layoutParams.setMargins(0, 0, 0, (int) TypedValue.applyDimension(1, 50.0f, c17306qM75560a.m75605s()));
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).addView(viewInflate, layoutParams);
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "An Exception Caught: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m75334G() {
        C17095a c17095a = this.f63902Q;
        if (c17095a != null) {
            c17095a.m74097d();
        }
        LinearLayout linearLayout = this.f63936aa;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m75365a(final String str, int i, final C17189k.a aVar) {
        if (aVar != null) {
            this.f63929aT.m74549a(aVar);
        }
        final int iDip2px = ViewUtil.dip2px(getContext(), i);
        final C17088d c17088d = new C17088d(3);
        View adView = getAdView();
        if (adView == null) {
            return;
        }
        c17088d.m73926e(adView.getWidth());
        c17088d.m73928f(adView.getHeight());
        setScrollClick(new View.OnTouchListener() { // from class: com.octopus.ad.internal.e.a.29

            /* JADX INFO: renamed from: a */
            float f64027a;

            /* JADX INFO: renamed from: b */
            float f64028b;

            /* JADX INFO: renamed from: c */
            float f64029c;

            /* JADX INFO: renamed from: d */
            float f64030d;

            /* JADX INFO: renamed from: e */
            float f64031e;

            /* JADX INFO: renamed from: f */
            float f64032f;

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                C17189k.a aVar2;
                C17189k.a aVar3;
                C17189k.a aVar4;
                C17189k.a aVar5;
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f64027a = motionEvent.getX();
                    this.f64028b = motionEvent.getY();
                    this.f64029c = motionEvent.getX();
                    this.f64030d = motionEvent.getY();
                    this.f64031e = motionEvent.getRawX();
                    this.f64032f = motionEvent.getRawY();
                    c17088d.m73913a((int) motionEvent.getRawX());
                    c17088d.m73917b((int) motionEvent.getRawY());
                    c17088d.m73915a(String.valueOf(System.currentTimeMillis()));
                    c17088d.m73924d(String.valueOf(System.currentTimeMillis()));
                    c17088d.m73921c(String.valueOf(System.currentTimeMillis() / 1000));
                } else if (action == 1) {
                    c17088d.m73920c((int) motionEvent.getRawX());
                    c17088d.m73923d((int) motionEvent.getRawY());
                    c17088d.m73918b(String.valueOf(System.currentTimeMillis()));
                    float f = this.f64030d;
                    float f2 = this.f64028b;
                    if (f - f2 > 0.0f && Math.abs(f - f2) > iDip2px) {
                        if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(str) && (aVar5 = aVar) != null) {
                            aVar5.mo74552a(c17088d);
                        }
                    } else {
                        float f3 = this.f64030d;
                        float f4 = this.f64028b;
                        if (f3 - f4 < 0.0f && Math.abs(f3 - f4) > iDip2px) {
                            if (ScrollClickView.DIR_UP.equalsIgnoreCase(str) && (aVar4 = aVar) != null) {
                                aVar4.mo74552a(c17088d);
                            }
                        } else {
                            float f5 = this.f64029c;
                            float f6 = this.f64027a;
                            if (f5 - f6 < 0.0f && Math.abs(f5 - f6) > iDip2px) {
                                if ("left".equalsIgnoreCase(str) && (aVar3 = aVar) != null) {
                                    aVar3.mo74552a(c17088d);
                                }
                            } else {
                                float f7 = this.f64029c;
                                float f8 = this.f64027a;
                                if (f7 - f8 < 0.0f && Math.abs(f7 - f8) > iDip2px && "right".equalsIgnoreCase(str) && (aVar2 = aVar) != null) {
                                    aVar2.mo74552a(c17088d);
                                }
                            }
                        }
                    }
                } else if (action == 2) {
                    this.f64029c = motionEvent.getX();
                    this.f64030d = motionEvent.getY();
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m75424a(View.OnTouchListener onTouchListener) {
        View adView = getAdView();
        if (adView == null) {
            return;
        }
        adView.setOnTouchListener(onTouchListener);
    }

    public void setScrollClick(View.OnTouchListener onTouchListener) {
        View adView = getAdView();
        if (adView == null) {
            return;
        }
        adView.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m75336H() {
        C17230f c17230f = this.f63992u;
        if (c17230f != null && c17230f.m74957M() && this.f63946ak) {
            Map<String, Object> mapM74984ab = this.f63992u.m74984ab();
            if (mapM74984ab != null && !mapM74984ab.isEmpty()) {
                Intent intent = new Intent(getContext(), (Class<?>) StopoverDialogActivity.class);
                intent.setFlags(268435456);
                Bundle bundle = new Bundle();
                bundle.putSerializable("mapData", (Serializable) mapM74984ab);
                intent.putExtra("bundleData", bundle);
                getContext().startActivity(intent);
                this.f63934aY = new C17300k.a() { // from class: com.octopus.ad.internal.e.a.30
                    @Override // com.octopus.p1218ad.internal.C17300k.a
                    /* JADX INFO: renamed from: a */
                    public void mo74909a(String str) {
                        if ("adClick".equals(str)) {
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75426a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getRandomClickPosition());
                            return;
                        }
                        if ("getReward".equals(str)) {
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O != null) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63900O.setVisibility(0);
                            }
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.m75459p();
                        } else if ("StopoverFinish".equals(str)) {
                            if (AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63901P != null) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63901P.m74096c();
                            }
                            C17300k.m75534a().m75537b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63934aY);
                            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63934aY = null;
                        }
                    }
                };
                C17300k.m75534a().m75535a(this.f63934aY);
                C17095a c17095a = this.f63901P;
                if (c17095a != null) {
                    c17095a.m74095b();
                }
            }
            this.f63946ak = false;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m75462s() {
        C17230f c17230f;
        if (this.f63956au || this.f63988q || (c17230f = this.f63992u) == null || !c17230f.m74959O() || this.f63957av || !this.f63947al) {
            return;
        }
        Map<String, Object> mapM74984ab = this.f63992u.m74984ab();
        if (mapM74984ab != null && !mapM74984ab.isEmpty()) {
            Intent intent = new Intent(getContext(), (Class<?>) EndingPageActivity.class);
            intent.setFlags(268435456);
            Bundle bundle = new Bundle();
            bundle.putSerializable("mapData", (Serializable) mapM74984ab);
            intent.putExtra("bundleData", bundle);
            getContext().startActivity(intent);
            this.f63935aZ = new C17300k.a() { // from class: com.octopus.ad.internal.e.a.31
                @Override // com.octopus.p1218ad.internal.C17300k.a
                /* JADX INFO: renamed from: a */
                public void mo74909a(String str) {
                    if ("adClick".equals(str)) {
                        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this;
                        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75426a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getRandomClickPosition());
                    } else {
                        if (!"feedBackClick".equals(str) || TextUtils.isEmpty(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63918aI)) {
                            return;
                        }
                        ViewUtil.openLocalBrowser(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a.this.f63918aI, 0);
                    }
                }
            };
            C17300k.m75534a().m75535a(this.f63935aZ);
        }
        this.f63947al = false;
    }

    /* JADX INFO: renamed from: I */
    private void m75338I() {
        C17190l c17190l = this.f63928aS;
        if (c17190l != null) {
            c17190l.m74596a();
            this.f63928aS = null;
        }
        C17188j c17188j = this.f63930aU;
        if (c17188j != null) {
            c17188j.m74543a();
        }
        C17189k c17189k = this.f63929aT;
        if (c17189k != null) {
            c17189k.m74550b();
        }
    }
}
