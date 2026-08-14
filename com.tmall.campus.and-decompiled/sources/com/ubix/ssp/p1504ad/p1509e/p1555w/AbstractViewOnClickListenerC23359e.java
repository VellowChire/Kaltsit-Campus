package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import android.widget.FrameLayout;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23367f;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23382c;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1561j.C23396a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1562k.C23397a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC23359e extends FrameLayout implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public static boolean f73142a = false;

    /* JADX INFO: renamed from: b */
    public static int f73143b;

    /* JADX INFO: renamed from: c */
    public static C23367f f73144c;

    /* JADX INFO: renamed from: A */
    protected c f73145A;

    /* JADX INFO: renamed from: B */
    public InterfaceC23420j f73146B;

    /* JADX INFO: renamed from: C */
    private b f73147C;

    /* JADX INFO: renamed from: D */
    protected ArrayList<Integer> f73148D;

    /* JADX INFO: renamed from: E */
    private long f73149E;

    /* JADX INFO: renamed from: F */
    protected boolean f73150F;

    /* JADX INFO: renamed from: G */
    public a f73151G;

    /* JADX INFO: renamed from: d */
    public boolean f73152d;

    /* JADX INFO: renamed from: e */
    public boolean f73153e;

    /* JADX INFO: renamed from: f */
    public int f73154f;

    /* JADX INFO: renamed from: g */
    public int f73155g;

    /* JADX INFO: renamed from: h */
    public C23355a f73156h;

    /* JADX INFO: renamed from: i */
    public int f73157i;

    /* JADX INFO: renamed from: j */
    public int f73158j;

    /* JADX INFO: renamed from: k */
    public AbstractTextureViewSurfaceTextureListenerC23356b f73159k;

    /* JADX INFO: renamed from: l */
    public int f73160l;

    /* JADX INFO: renamed from: m */
    protected long f73161m;

    /* JADX INFO: renamed from: n */
    protected int f73162n;

    /* JADX INFO: renamed from: o */
    public C23397a f73163o;

    /* JADX INFO: renamed from: p */
    public C23396a f73164p;

    /* JADX INFO: renamed from: q */
    public boolean f73165q;

    /* JADX INFO: renamed from: r */
    public boolean f73166r;

    /* JADX INFO: renamed from: s */
    public boolean f73167s;

    /* JADX INFO: renamed from: t */
    public boolean f73168t;

    /* JADX INFO: renamed from: u */
    public int f73169u;

    /* JADX INFO: renamed from: v */
    public int f73170v;

    /* JADX INFO: renamed from: w */
    protected Timer f73171w;

    /* JADX INFO: renamed from: x */
    protected int f73172x;

    /* JADX INFO: renamed from: y */
    protected int f73173y;

    /* JADX INFO: renamed from: z */
    protected AudioManager f73174z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e$a */
    public class a {

        /* JADX INFO: renamed from: a */
        private final AbstractViewOnClickListenerC23359e f73175a;

        public a(AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e) {
            this.f73175a = abstractViewOnClickListenerC23359e;
        }

        /* JADX INFO: renamed from: a */
        public void m80369a() {
            C23329t.m80216b("onPrepared  [" + hashCode() + "] " + AbstractViewOnClickListenerC23359e.this.f73149E);
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e.f73154f = 3;
            if (!abstractViewOnClickListenerC23359e.f73166r) {
                abstractViewOnClickListenerC23359e.setState(5);
                return;
            }
            m80380f();
            C23329t.m80216b("play current url:" + AbstractViewOnClickListenerC23359e.this.f73156h.m80324a());
            if (AbstractViewOnClickListenerC23359e.this.f73156h.m80324a().toString().toLowerCase().contains("mp3") || AbstractViewOnClickListenerC23359e.this.f73156h.m80324a().toString().toLowerCase().contains("wma") || AbstractViewOnClickListenerC23359e.this.f73156h.m80324a().toString().toLowerCase().contains("aac") || AbstractViewOnClickListenerC23359e.this.f73156h.m80324a().toString().toLowerCase().contains("m4a") || AbstractViewOnClickListenerC23359e.this.f73156h.m80324a().toString().toLowerCase().contains("wav")) {
                m80375b(false);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m80370a(int i) {
        }

        /* JADX INFO: renamed from: a */
        public void m80371a(int i, int i2) {
            C23329t.m80216b("onError " + i + " - " + i2 + " [" + hashCode() + "] ");
            if (i == 38 || i2 == -38 || i == -38 || i2 == 38 || i2 == -19) {
                return;
            }
            m80378d();
        }

        /* JADX INFO: renamed from: a */
        public void m80372a(boolean z) {
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e;
            long duration;
            if (z) {
                abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
                duration = abstractViewOnClickListenerC23359e.getDuration();
            } else {
                abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
                duration = abstractViewOnClickListenerC23359e.getCurrentPositionWhenPlaying();
            }
            abstractViewOnClickListenerC23359e.f73149E = duration;
            C23329t.m80216b("onAutoCompletion  [" + hashCode() + "] " + AbstractViewOnClickListenerC23359e.this.f73149E);
            AbstractViewOnClickListenerC23359e.this.m80362g();
            m80376c();
            try {
                C23360f.m80385a(AbstractViewOnClickListenerC23359e.this.getContext()).getWindow().clearFlags(128);
                AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
                abstractViewOnClickListenerC23359e2.f73174z.abandonAudioFocus(abstractViewOnClickListenerC23359e2.f73147C);
            } catch (Exception e) {
                C23329t.m80220d(e.toString());
            }
            C23360f.m80386a(AbstractViewOnClickListenerC23359e.this.getContext(), AbstractViewOnClickListenerC23359e.this.f73156h.m80324a(), 0L);
        }

        /* JADX INFO: renamed from: b */
        public void m80373b() {
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            if (abstractViewOnClickListenerC23359e.f73150F || abstractViewOnClickListenerC23359e.getState() == 5) {
                return;
            }
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e2.f73159k.mo80330a(abstractViewOnClickListenerC23359e2.f73168t);
        }

        /* JADX INFO: renamed from: b */
        public void m80374b(int i, int i2) {
            C23329t.m80216b("onInfo what - " + i + " extra - " + i2 + ";" + AbstractViewOnClickListenerC23359e.this.f73154f);
            if (i == 3 || i == 9090) {
                AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
                if (abstractViewOnClickListenerC23359e.f73153e) {
                    InterfaceC23420j interfaceC23420j = abstractViewOnClickListenerC23359e.f73146B;
                    if (interfaceC23420j != null) {
                        interfaceC23420j.mo78868j(0);
                    }
                } else {
                    this.f73175a.f73153e = true;
                    InterfaceC23420j interfaceC23420j2 = abstractViewOnClickListenerC23359e.f73146B;
                    if (interfaceC23420j2 != null) {
                        interfaceC23420j2.mo78867h(0);
                    }
                }
                int i3 = AbstractViewOnClickListenerC23359e.this.f73154f;
                if (i3 == 3 || i3 == 4 || i3 == 2) {
                    m80375b(true);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m80375b(boolean z) {
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            if (!abstractViewOnClickListenerC23359e.m80361a(abstractViewOnClickListenerC23359e.f73148D)) {
                C23329t.m80216b("onStatePlaying  [" + hashCode() + "]   isRealPlaying " + z);
                AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
                if (abstractViewOnClickListenerC23359e2.f73154f == 3) {
                    long jM80384a = C23360f.m80384a(abstractViewOnClickListenerC23359e2.getContext(), AbstractViewOnClickListenerC23359e.this.f73156h.m80324a());
                    if (jM80384a != 0) {
                        AbstractViewOnClickListenerC23359e.this.f73159k.mo80328a(jM80384a);
                    } else {
                        AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e3 = AbstractViewOnClickListenerC23359e.this;
                        abstractViewOnClickListenerC23359e3.f73159k.mo80330a(abstractViewOnClickListenerC23359e3.f73168t);
                    }
                }
                AbstractViewOnClickListenerC23359e.this.f73154f = 4;
            }
            if (z) {
                AbstractViewOnClickListenerC23359e.this.m80368o();
                this.f73175a.f73153e = true;
                try {
                    AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e4 = AbstractViewOnClickListenerC23359e.this;
                    if (abstractViewOnClickListenerC23359e4.f73168t) {
                        return;
                    }
                    if (abstractViewOnClickListenerC23359e4.f73174z == null) {
                        abstractViewOnClickListenerC23359e4.f73174z = (AudioManager) abstractViewOnClickListenerC23359e4.getContext().getApplicationContext().getSystemService("audio");
                    }
                    AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e5 = AbstractViewOnClickListenerC23359e.this;
                    abstractViewOnClickListenerC23359e5.f73174z.requestAudioFocus(abstractViewOnClickListenerC23359e5.f73147C, 3, 2);
                    AbstractViewOnClickListenerC23359e.this.f73159k.mo80327a(1.0f, 1.0f);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m80376c() {
            C23329t.m80216b("onStateAutoComplete  [" + hashCode() + "] ");
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e.f73154f = 6;
            abstractViewOnClickListenerC23359e.m80362g();
            InterfaceC23420j interfaceC23420j = AbstractViewOnClickListenerC23359e.this.f73146B;
            if (interfaceC23420j != null) {
                interfaceC23420j.mo78865c(0);
            }
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e2.f73150F = true;
            abstractViewOnClickListenerC23359e2.f73166r = false;
        }

        /* JADX INFO: renamed from: c */
        public void m80377c(int i, int i2) {
            if (i * i2 == 0) {
                return;
            }
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            C23397a c23397a = abstractViewOnClickListenerC23359e.f73163o;
            if (c23397a != null) {
                int i3 = abstractViewOnClickListenerC23359e.f73160l;
                if (i3 != 0) {
                    c23397a.setRotation(i3);
                }
                AbstractViewOnClickListenerC23359e.this.f73163o.m80516a(i, i2);
            }
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
            C23396a c23396a = abstractViewOnClickListenerC23359e2.f73164p;
            if (c23396a != null) {
                int i4 = abstractViewOnClickListenerC23359e2.f73160l;
                if (i4 != 0) {
                    c23396a.setRotation(i4);
                }
                AbstractViewOnClickListenerC23359e.this.f73164p.m80515a(i, i2);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m80378d() {
            C23329t.m80216b("onStateError  [" + hashCode() + "] ");
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e.f73154f = 7;
            abstractViewOnClickListenerC23359e.m80362g();
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
            InterfaceC23420j interfaceC23420j = abstractViewOnClickListenerC23359e2.f73146B;
            if (interfaceC23420j != null) {
                interfaceC23420j.mo78861a(0, abstractViewOnClickListenerC23359e2.f73154f);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m80379e() {
            C23329t.m80216b("onStatePause [" + hashCode() + "] " + AbstractViewOnClickListenerC23359e.this.f73150F + " seekto" + AbstractViewOnClickListenerC23359e.this.f73149E);
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            if (abstractViewOnClickListenerC23359e.f73150F) {
                abstractViewOnClickListenerC23359e.f73159k.mo80328a(abstractViewOnClickListenerC23359e.f73149E);
                return;
            }
            abstractViewOnClickListenerC23359e.f73149E = 0 == abstractViewOnClickListenerC23359e.getCurrentPositionWhenPlaying() ? AbstractViewOnClickListenerC23359e.this.f73149E : AbstractViewOnClickListenerC23359e.this.getCurrentPositionWhenPlaying();
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e2.f73149E = abstractViewOnClickListenerC23359e2.f73149E >= 0 ? AbstractViewOnClickListenerC23359e.this.f73149E : 0L;
            C23329t.m80216b("onStatePause resumePosition=" + AbstractViewOnClickListenerC23359e.this.f73149E + " [" + hashCode() + "] ");
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e3 = AbstractViewOnClickListenerC23359e.this;
            abstractViewOnClickListenerC23359e3.f73154f = 5;
            InterfaceC23420j interfaceC23420j = abstractViewOnClickListenerC23359e3.f73146B;
            if (interfaceC23420j != null) {
                interfaceC23420j.mo78866g(0);
            }
            try {
                AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e4 = AbstractViewOnClickListenerC23359e.this;
                if (abstractViewOnClickListenerC23359e4.f73174z != null && abstractViewOnClickListenerC23359e4.f73147C != null) {
                    AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e5 = AbstractViewOnClickListenerC23359e.this;
                    abstractViewOnClickListenerC23359e5.f73174z.abandonAudioFocus(abstractViewOnClickListenerC23359e5.f73147C);
                }
                AbstractViewOnClickListenerC23359e.this.f73159k.mo80327a(0.0f, 0.0f);
            } catch (Exception e) {
                C23329t.m80220d(e.toString());
            }
        }

        /* JADX INFO: renamed from: f */
        public void m80380f() {
            C23329t.m80216b("onStatePlaying  [" + hashCode() + "] " + AbstractViewOnClickListenerC23359e.this.f73149E);
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e = AbstractViewOnClickListenerC23359e.this;
            int i = abstractViewOnClickListenerC23359e.f73154f;
            if (i == 3 || i == 5) {
                long j = abstractViewOnClickListenerC23359e.f73149E;
                if (j > 0) {
                    AbstractViewOnClickListenerC23359e.this.f73159k.mo80328a(j);
                } else {
                    AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2 = AbstractViewOnClickListenerC23359e.this;
                    abstractViewOnClickListenerC23359e2.f73159k.mo80330a(abstractViewOnClickListenerC23359e2.f73168t);
                }
            }
            AbstractViewOnClickListenerC23359e.this.f73154f = 4;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e$b */
    public static class b implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a */
        SoftReference<AbstractViewOnClickListenerC23359e> f73177a;

        public b(AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e) {
            this.f73177a = new SoftReference<>(abstractViewOnClickListenerC23359e);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            StringBuilder sb;
            String str;
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e;
            String str2;
            SoftReference<AbstractViewOnClickListenerC23359e> softReference;
            AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e2;
            if (i != -3) {
                try {
                    if (i == -2) {
                        SoftReference<AbstractViewOnClickListenerC23359e> softReference2 = this.f73177a;
                        if (softReference2 == null || (abstractViewOnClickListenerC23359e = softReference2.get()) == null) {
                            return;
                        }
                        if (abstractViewOnClickListenerC23359e.f73154f != 4 || abstractViewOnClickListenerC23359e.f73166r) {
                            str2 = "AUDIO_FOCUS_LOSS_TRANSIENT pause play -false";
                        } else {
                            abstractViewOnClickListenerC23359e.f73154f = 5;
                            str2 = "AUDIO_FOCUS_LOSS_TRANSIENT pause play true";
                        }
                        C23329t.m80216b(str2);
                        return;
                    }
                    if (i != -1) {
                        if (i != 1 || (softReference = this.f73177a) == null || (abstractViewOnClickListenerC23359e2 = softReference.get()) == null || abstractViewOnClickListenerC23359e2.f73154f == 4 || !abstractViewOnClickListenerC23359e2.f73152d) {
                            return;
                        }
                        abstractViewOnClickListenerC23359e2.f73154f = 4;
                        abstractViewOnClickListenerC23359e2.f73159k.mo80330a(this.f73177a.get().f73168t);
                        return;
                    }
                    sb = new StringBuilder();
                    str = "AUDIO_FOCUS_LOSS [";
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            } else {
                sb = new StringBuilder();
                str = "AUDIO_FOCUS_LOSS_TRANSIENT_CAN_DUCK [";
            }
            sb.append(str);
            sb.append(hashCode());
            sb.append("]");
            C23329t.m80216b(sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e$c */
    public static class c extends TimerTask {

        /* JADX INFO: renamed from: a */
        WeakReference<AbstractViewOnClickListenerC23359e> f73178a;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (c.this.m80381a() != null && c.this.m80381a().f73154f == 4 && c.this.m80381a().f73153e) {
                        long currentPositionWhenPlaying = c.this.m80381a().getCurrentPositionWhenPlaying();
                        long duration = c.this.m80381a().getDuration();
                        int i = (int) ((100 * currentPositionWhenPlaying) / (duration == 0 ? 1L : duration));
                        if (c.this.m80381a().f73146B != null) {
                            c.this.m80381a().f73146B.mo78862a(i, currentPositionWhenPlaying, duration);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public c(AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e) {
            this.f73178a = new WeakReference<>(abstractViewOnClickListenerC23359e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public AbstractViewOnClickListenerC23359e m80381a() {
            WeakReference<AbstractViewOnClickListenerC23359e> weakReference = this.f73178a;
            if (weakReference == null || weakReference.get() == null) {
                return null;
            }
            return this.f73178a.get();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (m80381a() != null) {
                m80381a().post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.e$d */
    public static class d implements InterfaceC23382c {
        @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23382c
        /* JADX INFO: renamed from: a */
        public String mo80383a(String str) {
            return str.hashCode() + "";
        }
    }

    public AbstractViewOnClickListenerC23359e(Context context, int i) {
        super(context);
        this.f73154f = -1;
        this.f73155g = -1;
        this.f73157i = 0;
        this.f73158j = 0;
        this.f73160l = 0;
        this.f73161m = 0L;
        this.f73165q = false;
        this.f73166r = false;
        this.f73167s = false;
        this.f73168t = false;
        this.f73169u = -1;
        this.f73170v = 1;
        this.f73147C = new b(this);
        this.f73148D = null;
        this.f73149E = 0L;
        this.f73150F = false;
        setDisplayViewType(i);
        m80353a(context);
        mo80349h();
    }

    /* JADX INFO: renamed from: a */
    public static void m80353a(Context context) {
        if (f73144c == null) {
            f73144c = new C23367f.b(context.getApplicationContext()).m80431a(C23319j.m80108f(context.getApplicationContext())).m80430a(new d()).m80432a();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m80355d() {
        if (this.f73164p == null) {
            this.f73164p = new C23396a(getContext());
        }
        this.f73164p.setId(900131);
        this.f73164p.setSurfaceViewCallback(this.f73159k);
        addView(this.f73164p, new FrameLayout.LayoutParams(-1, -1, 17));
        setBackgroundColor(-16777216);
    }

    /* JADX INFO: renamed from: e */
    private void m80356e() {
        C23329t.m80216b("addTextureView [" + this.f73162n + "] ");
        C23397a c23397a = this.f73163o;
        if (c23397a != null) {
            removeView(c23397a);
        }
        C23397a c23397a2 = new C23397a(getContext().getApplicationContext());
        this.f73163o = c23397a2;
        c23397a2.setId(900130);
        this.f73163o.setSurfaceTextureListener(this.f73159k);
        addView(this.f73163o, new FrameLayout.LayoutParams(-1, -1, 17));
        setBackgroundColor(-16777216);
    }

    /* JADX INFO: renamed from: a */
    public void m80357a(int i, int i2, int i3) {
        C23329t.m80216b("state:" + i);
        if (i == 0) {
            m80367n();
            return;
        }
        if (i == 4) {
            this.f73151G.m80375b(false);
            return;
        }
        if (i == 5) {
            this.f73151G.m80379e();
        } else if (i == 6) {
            this.f73151G.m80376c();
        } else {
            if (i != 7) {
                return;
            }
            this.f73151G.m80378d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80358a(C23355a c23355a, int i) {
        this.f73162n = hashCode();
        this.f73156h = c23355a;
        this.f73155g = i;
        m80367n();
        if (this.f73159k.mo80332c()) {
            return;
        }
        this.f73159k.mo80329a(c23355a);
    }

    /* JADX INFO: renamed from: a */
    public void m80359a(String str, String str2) {
        C23329t.m80216b("ori :" + str);
        if (str.startsWith("http")) {
            str = f73144c.m80426d(str);
        }
        C23329t.m80216b("new :" + str);
        m80358a(new C23355a(str, str2), 0);
    }

    /* JADX INFO: renamed from: a */
    public void m80360a(String str, String str2, int i) {
        if (str.startsWith("http")) {
            str = f73144c.m80426d(str);
        }
        m80358a(new C23355a(str, str2), i);
    }

    /* JADX INFO: renamed from: a */
    public boolean m80361a(List<Integer> list) {
        return C23334b.m80253a((View) this, true, false, list) || C23334b.m80251a(this);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo80348f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m80362g() {
        C23329t.m80216b("---cancelProgressTimer");
        Timer timer = this.f73171w;
        if (timer != null) {
            timer.cancel();
        }
        c cVar = this.f73145A;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    public long getCurrentPositionWhenPlaying() {
        int i = this.f73154f;
        if (i == 4 || i == 5) {
            try {
                return this.f73159k.mo80326a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public long getDuration() {
        try {
            return this.f73159k.mo80331b();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public a getMediaPlayerCallback() {
        return this.f73151G;
    }

    public int getState() {
        return this.f73154f;
    }

    /* JADX INFO: renamed from: h */
    public void mo80349h() {
        this.f73172x = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f73173y = getContext().getResources().getDisplayMetrics().heightPixels;
        this.f73154f = -1;
        this.f73169u = -1;
        this.f73151G = new a(this);
        m80366l();
    }

    /* JADX INFO: renamed from: i */
    public void m80363i() {
        if (this.f73159k != null) {
            try {
                int i = this.f73154f;
                if (i == 5 || i == 0) {
                    return;
                }
                setState(5);
                this.f73159k.mo80333d();
                m80362g();
            } catch (Exception e) {
                C23329t.m80216b(e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m80364j() {
        AbstractTextureViewSurfaceTextureListenerC23356b abstractTextureViewSurfaceTextureListenerC23356b = this.f73159k;
        if (abstractTextureViewSurfaceTextureListenerC23356b != null) {
            try {
                if (this.f73150F) {
                    abstractTextureViewSurfaceTextureListenerC23356b.mo80328a(this.f73149E);
                    return;
                }
                if (this.f73154f != 4) {
                    C23329t.m80216b("----state:" + getState());
                    setState(4);
                    long j = this.f73149E;
                    if (0 != j) {
                        this.f73159k.mo80328a(j);
                    } else {
                        this.f73159k.mo80330a(this.f73168t);
                    }
                    m80368o();
                }
            } catch (Exception e) {
                C23329t.m80220d(e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m80365k() {
        C23329t.m80212a("onStartPlayError");
        mo80350m();
        m80366l();
    }

    /* JADX INFO: renamed from: l */
    public void m80366l() {
        C23329t.m80216b("startVideo [" + this.f73162n + "]--");
        try {
            this.f73159k = new C23357c(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f73174z = (AudioManager) getContext().getApplicationContext().getSystemService("audio");
        if (this.f73170v == 1) {
            m80355d();
        } else {
            m80356e();
        }
        this.f73154f = 1;
        this.f73169u = 1;
        C23329t.m80216b("onStatePreparing  [" + this.f73162n + "] ");
    }

    /* JADX INFO: renamed from: m */
    public void mo80350m() {
        C23329t.m80216b("--reset  [" + this.f73162n + "] ");
        int i = this.f73154f;
        if (i == 4 || i == 5) {
            C23360f.m80386a(getContext(), this.f73156h.m80324a(), getCurrentPositionWhenPlaying());
        }
        m80362g();
        m80367n();
        ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(this.f73147C);
        AbstractTextureViewSurfaceTextureListenerC23356b abstractTextureViewSurfaceTextureListenerC23356b = this.f73159k;
        if (abstractTextureViewSurfaceTextureListenerC23356b != null) {
            abstractTextureViewSurfaceTextureListenerC23356b.mo80334e();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m80367n() {
        C23329t.m80216b("onStateNormal  [" + this.f73162n + "] ");
        this.f73154f = 0;
        this.f73169u = 0;
        m80362g();
    }

    /* JADX INFO: renamed from: o */
    public void m80368o() {
        C23329t.m80216b("---startProgressTimer" + this.f73169u);
        if (this.f73169u == 6) {
            return;
        }
        m80362g();
        this.f73171w = new Timer();
        c cVar = new c(this);
        this.f73145A = cVar;
        this.f73171w.schedule(cVar, 0L, 300L);
    }

    public void setAutoPlay(boolean z) {
        this.f73166r = z;
    }

    public void setCanRePlay(boolean z) {
        this.f73167s = z;
    }

    public void setDisplayViewType(int i) {
        this.f73170v = i;
    }

    public void setIsMuteStart(boolean z) {
        this.f73168t = z;
    }

    public void setIsShowPlayButton(boolean z) {
        this.f73165q = z;
    }

    public void setMute(boolean z) {
        b bVar;
        try {
            this.f73168t = z;
            if (!z) {
                if (this.f73174z == null) {
                    this.f73174z = (AudioManager) getContext().getApplicationContext().getSystemService("audio");
                }
                this.f73174z.requestAudioFocus(this.f73147C, 3, 2);
                this.f73159k.mo80327a(1.0f, 1.0f);
                return;
            }
            AudioManager audioManager = this.f73174z;
            if (audioManager != null && (bVar = this.f73147C) != null) {
                audioManager.abandonAudioFocus(bVar);
            }
            this.f73159k.mo80327a(0.0f, 0.0f);
        } catch (Exception e) {
            C23329t.m80220d(e.toString());
        }
    }

    public void setState(int i) {
        this.f73154f = i;
        m80357a(i, 0, 0);
    }

    public void setVideoImageDisplayType(int i) {
        f73143b = i;
    }

    public void setVideoViewListener(InterfaceC23420j interfaceC23420j) {
        this.f73146B = interfaceC23420j;
    }
}
