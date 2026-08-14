package com.octopus.p1218ad.internal.p1264e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.badge.BadgeDrawable;
import com.octopus.p1218ad.InterfaceC17084a;
import com.octopus.p1218ad.TextureViewSurfaceTextureListenerC17138d;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17299j;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h;
import com.octopus.p1218ad.internal.utilities.ImageManager;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.C17182d;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.b */
/* JADX INFO: compiled from: AdWebView.java */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public class C17288b implements InterfaceC17289c {

    /* JADX INFO: renamed from: a */
    public AbstractViewTreeObserverOnGlobalLayoutListenerC17287a f64072a;

    /* JADX INFO: renamed from: c */
    public FrameLayout f64074c;

    /* JADX INFO: renamed from: f */
    private final Context f64077f;

    /* JADX INFO: renamed from: g */
    private int f64078g;

    /* JADX INFO: renamed from: h */
    private int f64079h;

    /* JADX INFO: renamed from: i */
    private int f64080i;

    /* JADX INFO: renamed from: j */
    private int f64081j;

    /* JADX INFO: renamed from: k */
    private int f64082k;

    /* JADX INFO: renamed from: l */
    private int f64083l;

    /* JADX INFO: renamed from: m */
    private int f64084m;

    /* JADX INFO: renamed from: n */
    private int f64085n;

    /* JADX INFO: renamed from: e */
    private boolean f64076e = false;

    /* JADX INFO: renamed from: b */
    public C17230f f64073b = null;

    /* JADX INFO: renamed from: d */
    public TextureViewSurfaceTextureListenerC17138d f64075d = null;

    /* JADX INFO: renamed from: o */
    private int f64086o = -1;

    /* JADX INFO: renamed from: p */
    private boolean f64087p = true;

    /* JADX INFO: renamed from: q */
    private boolean f64088q = false;

    /* JADX INFO: renamed from: r */
    private boolean f64089r = false;

    /* JADX INFO: renamed from: s */
    private boolean f64090s = false;

    /* JADX INFO: renamed from: t */
    private boolean f64091t = false;

    /* JADX INFO: renamed from: u */
    private int f64092u = 0;

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public C17288b getAdWebView() {
        return this;
    }

    public C17288b(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a) {
        this.f64077f = new MutableContextWrapper(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getContext());
        this.f64072a = abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.setAdWebView(this);
    }

    /* JADX INFO: renamed from: a */
    public Context m75474a() {
        return this.f64077f;
    }

    /* JADX INFO: renamed from: b */
    public HashMap<String, Object> m75478b() {
        C17230f c17230f = this.f64073b;
        if (c17230f == null) {
            return null;
        }
        return c17230f.m75026w();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC17289c m75480c() {
        TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d;
        return (!this.f64090s || (textureViewSurfaceTextureListenerC17138d = this.f64075d) == null) ? this : textureViewSurfaceTextureListenerC17138d;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: a */
    public void m75476a(C17230f c17230f) {
        int i;
        if (c17230f == null) {
            return;
        }
        this.f64073b = c17230f;
        m75473h(c17230f.m75018o());
        m75472g(c17230f.m75019p());
        m75482d(c17230f.m74952H());
        m75485e(c17230f.m74951G());
        m75487f(c17230f.m74954J());
        if (c17230f.m74948D()) {
            this.f64084m = c17230f.m74949E();
        } else {
            this.f64084m = -1;
        }
        if (c17230f.m74950F() != 0) {
            this.f64085n = c17230f.m74950F();
        } else {
            this.f64085n = -1;
        }
        if (this.f64084m == -1 && this.f64085n == -1 && c17230f.m74988af() != C17091g.a.ADP_REWARD) {
            this.f64084m = 0;
        } else {
            int i2 = this.f64084m;
            if (i2 != -1 && (i = this.f64085n) != -1 && i2 > i) {
                this.f64084m = i;
            }
        }
        this.f64087p = c17230f.m74945A();
        this.f64088q = c17230f.m75027x();
        this.f64089r = c17230f.m75028y();
        this.f64083l = c17230f.m74953I();
        this.f64091t = c17230f.m74958N();
        this.f64086o = -1;
        boolean zM74964T = c17230f.m74964T();
        FrameLayout frameLayout = new FrameLayout(this.f64077f);
        this.f64074c = frameLayout;
        this.f64074c.setOnTouchListener(new ViewOnTouchListenerC17294h(frameLayout, zM74964T, new ViewOnTouchListenerC17294h.a() { // from class: com.octopus.ad.internal.e.b.1
            @Override // com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h.a
            /* JADX INFO: renamed from: a */
            public void mo74314a(View view, C17088d c17088d) {
                C17288b c17288b = C17288b.this;
                c17288b.m75475a(c17288b.f64092u, c17088d);
            }
        }));
        m75479b(0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m75483d() {
        if (this.f64073b.m74988af() == C17091g.a.ADP_REWARD) {
            if (this.f64073b.m75017n().get(this.f64086o).first != EnumC17299j.VIDEO) {
                return false;
            }
        } else if (this.f64086o != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m75477a(int i) {
        return m75479b(this.f64086o + i);
    }

    /* JADX INFO: renamed from: b */
    public boolean m75479b(int i) {
        int creativeHeight;
        int creativeWidth;
        C17230f c17230f = this.f64073b;
        if (c17230f != null && this.f64086o != i) {
            if (c17230f.m75017n().isEmpty() || this.f64073b.m75017n().size() <= i) {
                m75493p();
            } else {
                Pair<EnumC17299j, String> pair = this.f64073b.m75017n().get(i);
                if (C17248p.m75148a((String) pair.second)) {
                    m75493p();
                    return false;
                }
                if (pair.first == EnumC17299j.VIDEO) {
                    if (this.f64075d == null) {
                        this.f64075d = new TextureViewSurfaceTextureListenerC17138d(this);
                    }
                    this.f64075d.m74298a((String) pair.second);
                    this.f64090s = true;
                } else {
                    float fM75602p = C17306q.m75560a().m75602p();
                    float fM75603q = C17306q.m75560a().m75603q();
                    float fM75604r = C17306q.m75560a().m75604r();
                    if (getCreativeWidth() == -1 && getCreativeHeight() == -1) {
                        creativeWidth = -1;
                        creativeHeight = -1;
                    } else {
                        creativeHeight = (int) ((getCreativeHeight() * fM75604r) + 0.5f);
                        creativeWidth = (int) ((getCreativeWidth() * fM75604r) + 0.5f);
                    }
                    if (m75484e() == 0 && m75486f() == 0) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, 17);
                        if (this.f64073b.m75016m() == EnumC17305p.SPLASH) {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1, 17);
                            FrameLayout frameLayout = this.f64074c;
                            if (frameLayout != null) {
                                frameLayout.setLayoutParams(layoutParams2);
                            }
                        } else {
                            m75470a(layoutParams);
                        }
                    } else {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, BadgeDrawable.TOP_START);
                        layoutParams3.setMargins((int) ((m75484e() * fM75602p) + 0.5f), (int) ((m75486f() * fM75603q) + 0.5f), 0, 0);
                        if (this.f64073b.m75016m() == EnumC17305p.SPLASH) {
                            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1, 17);
                            FrameLayout frameLayout2 = this.f64074c;
                            if (frameLayout2 != null) {
                                frameLayout2.setLayoutParams(layoutParams4);
                            }
                        } else {
                            m75470a(layoutParams3);
                        }
                    }
                    AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64072a;
                    if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
                        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.f63986o = true;
                    }
                    ImageView imageView = new ImageView(this.f64077f);
                    ImageManager.with(this.f64077f).getBitmap((String) pair.second, new AnonymousClass2(imageView));
                    FrameLayout frameLayout3 = this.f64074c;
                    if (frameLayout3 != null) {
                        frameLayout3.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                    }
                    this.f64090s = false;
                }
                this.f64086o = i;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.b$2, reason: invalid class name */
    /* JADX INFO: compiled from: AdWebView.java */
    public class AnonymousClass2 implements ImageManager.BitmapLoadedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f64094a;

        public AnonymousClass2(ImageView imageView) {
            this.f64094a = imageView;
        }

        @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
        public void onBitmapLoaded(final Bitmap bitmap) {
            C17182d.m74515a(C17288b.this.f64077f, bitmap, new C17182d.a() { // from class: com.octopus.ad.internal.e.b.2.1
                @Override // com.octopus.p1218ad.p1232d.C17182d.a
                /* JADX INFO: renamed from: a */
                public void mo74516a(final Bitmap bitmap2) {
                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.e.b.2.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (bitmap2 != null) {
                                    AnonymousClass2.this.f64094a.setBackground(new BitmapDrawable(C17288b.this.f64077f.getResources(), bitmap2));
                                }
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass2.this.f64094a.setImageBitmap(bitmap);
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = C17288b.this.f64072a;
                                if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
                                    abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75439b(true);
                                    C17288b.this.f64072a.m75457n();
                                }
                            } catch (Exception unused) {
                                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 = C17288b.this.f64072a;
                                if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 != null) {
                                    abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.m75439b(false);
                                    C17288b.this.f64072a.m75457n();
                                }
                            }
                        }
                    });
                }
            });
        }

        @Override // com.octopus.ad.internal.utilities.ImageManager.BitmapLoadedListener
        public void onBitmapLoadFailed() {
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = C17288b.this.f64072a;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75439b(false);
                C17288b.this.f64072a.m75457n();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m75470a(FrameLayout.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f64074c;
        if (frameLayout != null) {
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64072a;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a instanceof C17293g) {
                if (((C17293g) abstractViewTreeObserverOnGlobalLayoutListenerC17287a).getResizeAdToFitContainer()) {
                    this.f64074c.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    return;
                } else {
                    this.f64074c.setLayoutParams(layoutParams);
                    return;
                }
            }
            frameLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75481c(int i) {
        this.f64092u = i;
    }

    /* JADX INFO: renamed from: a */
    public void m75475a(int i, C17088d c17088d) {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
        if (this.f64073b == null || (abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64072a) == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher() == null || this.f64074c == null) {
            return;
        }
        if (this.f64072a.m75450g()) {
            this.f64072a.getAdDispatcher().mo74689b();
        }
        this.f64072a.setIsClicked(true);
        this.f64073b.m74981a(this.f64072a.getOpensNativeBrowser());
        this.f64073b.m74975a(this.f64072a.getSplashParent() == null ? this.f64074c : this.f64072a.getSplashParent(), i, this.f64072a.m75450g(), c17088d);
    }

    /* JADX INFO: renamed from: e */
    public int m75484e() {
        return this.f64078g;
    }

    /* JADX INFO: renamed from: d */
    public void m75482d(int i) {
        this.f64078g = i;
    }

    /* JADX INFO: renamed from: f */
    public int m75486f() {
        return this.f64079h;
    }

    /* JADX INFO: renamed from: e */
    public void m75485e(int i) {
        this.f64079h = i;
    }

    /* JADX INFO: renamed from: f */
    public void m75487f(int i) {
        this.f64082k = i;
    }

    /* JADX INFO: renamed from: g */
    public int m75488g() {
        return this.f64084m;
    }

    /* JADX INFO: renamed from: h */
    public int m75489h() {
        return this.f64085n;
    }

    /* JADX INFO: renamed from: i */
    public boolean m75490i() {
        return this.f64087p;
    }

    /* JADX INFO: renamed from: m */
    public boolean m75491m() {
        return this.f64088q;
    }

    /* JADX INFO: renamed from: n */
    public boolean m75492n() {
        return this.f64089r;
    }

    /* JADX INFO: renamed from: p */
    public void m75493p() {
        this.f64076e = true;
    }

    /* JADX INFO: renamed from: q */
    public int m75494q() {
        return this.f64083l;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public View getView() {
        return this.f64074c;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: j */
    public boolean mo74308j() {
        return this.f64076e;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: k */
    public void mo74309k() {
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.e.b.3
            @Override // java.lang.Runnable
            public void run() {
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
                C17288b c17288b = C17288b.this;
                if (c17288b.f64074c == null || (abstractViewTreeObserverOnGlobalLayoutListenerC17287a = c17288b.f64072a) == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType() == EnumC17305p.SPLASH) {
                    return;
                }
                C17288b.this.f64074c.removeAllViews();
                ViewUtil.removeChildFromParent(C17288b.this.f64074c);
            }
        });
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: l */
    public void mo74310l() {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
        if (this.f64074c == null || (abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64072a) == null) {
            return;
        }
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75445d() && this.f64091t) {
            this.f64072a.m75446e(this.f64074c);
        } else {
            this.f64072a.m75444d(this.f64074c);
        }
        this.f64072a.m75441c(this.f64074c);
        this.f64072a.m75448f(this.f64074c);
        EnumC17305p mediaType = this.f64072a.getMediaType();
        EnumC17305p enumC17305p = EnumC17305p.INTERSTITIAL;
        if (mediaType == enumC17305p || this.f64072a.getMediaType() == EnumC17305p.FULLSCREEN) {
            this.f64072a.m75421a(m75488g(), m75489h(), this.f64074c);
        }
        EnumC17305p mediaType2 = this.f64072a.getMediaType();
        EnumC17305p enumC17305p2 = EnumC17305p.REWARD;
        if (mediaType2 == enumC17305p2) {
            this.f64072a.m75419a(m75489h(), m75488g(), m75489h());
        }
        if (this.f64072a.getAdDispatcher() != null) {
            if (this.f64072a.getMediaType() == enumC17305p || this.f64072a.getMediaType() == EnumC17305p.FULLSCREEN || this.f64072a.getMediaType() == enumC17305p2) {
                m75495r();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m75495r() {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
        C17230f c17230f = this.f64073b;
        if (c17230f == null || (abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64072a) == null) {
            return;
        }
        c17230f.m74982a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75450g(), new InterfaceC17084a() { // from class: com.octopus.ad.internal.e.b.4
            @Override // com.octopus.p1218ad.InterfaceC17084a
            /* JADX INFO: renamed from: a */
            public void mo73445a(boolean z) {
                AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 = C17288b.this.f64072a;
                if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.getAdDispatcher() == null) {
                    return;
                }
                C17288b.this.f64072a.getAdDispatcher().mo74688a(z);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private void m75472g(int i) {
        this.f64080i = i;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public int getCreativeWidth() {
        return this.f64080i;
    }

    /* JADX INFO: renamed from: h */
    private void m75473h(int i) {
        this.f64081j = i;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public int getCreativeHeight() {
        return this.f64081j;
    }

    /* JADX INFO: renamed from: s */
    public int m75496s() {
        return this.f64082k;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: o */
    public void mo74313o() {
        mo74309k();
    }
}
