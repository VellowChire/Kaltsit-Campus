package com.kwad.components.core.innerEc.live.p989b.p992c;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.base.InterfaceC13674a;
import com.kwad.components.core.innerEc.live.like.C13721b;
import com.kwad.components.core.innerEc.live.like.LikeResponse;
import com.kwad.components.core.innerEc.live.p988a.C13647e;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.widget.C13739d;
import com.kwad.components.core.innerEc.live.widget.PhotoSpeedControlFrameLayout;
import com.kwad.components.core.p1002k.InterfaceC13766a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13671h extends C13661a implements InterfaceC13766a {

    /* JADX INFO: renamed from: WF */
    private RelativeLayout f59034WF;

    /* JADX INFO: renamed from: WG */
    private PhotoSpeedControlFrameLayout f59035WG;

    /* JADX INFO: renamed from: WH */
    private C13739d f59036WH;

    /* JADX INFO: renamed from: WI */
    private GestureDetector.SimpleOnGestureListener f59037WI;

    /* JADX INFO: renamed from: WJ */
    private long f59038WJ;

    /* JADX INFO: renamed from: WK */
    private boolean f59039WK;

    /* JADX INFO: renamed from: WL */
    private C13721b f59040WL;

    /* JADX INFO: renamed from: WP */
    private Runnable f59044WP;

    /* JADX INFO: renamed from: WE */
    private final List<Integer> f59033WE = new ArrayList();

    /* JADX INFO: renamed from: WM */
    private long f59041WM = 1000;

    /* JADX INFO: renamed from: WN */
    private int f59042WN = 0;

    /* JADX INFO: renamed from: WO */
    private final Handler f59043WO = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: WQ */
    private volatile boolean f59045WQ = false;

    /* JADX INFO: renamed from: WR */
    private final Object f59046WR = new Object();

    /* JADX INFO: renamed from: WS */
    private final Runnable f59047WS = new Runnable() { // from class: com.kwad.components.core.innerEc.live.b.c.h.1
        @Override // java.lang.Runnable
        public final void run() {
            C13671h.this.f59036WH.m63822J(C13739d.f59231Yo);
        }
    };

    /* JADX INFO: renamed from: WT */
    private final InterfaceC13766a f59048WT = new InterfaceC13766a() { // from class: com.kwad.components.core.innerEc.live.b.c.h.2
    };

    /* JADX INFO: renamed from: WU */
    private final C13721b.a f59049WU = new C13721b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.h.5
        @Override // com.kwad.components.core.innerEc.live.like.C13721b.a
        /* JADX INFO: renamed from: a */
        public final void mo63669a(LikeResponse likeResponse) {
            C13671h.this.f59041WM = likeResponse.likeIntervalMs;
            synchronized (C13671h.this.f59046WR) {
                try {
                    C13671h.m63650a(C13671h.this, false);
                    if (C13671h.this.f59042WN > 0) {
                        C13671h.this.m63664sv();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.kwad.components.core.innerEc.live.like.C13721b.a
        /* JADX INFO: renamed from: sz */
        public final void mo63670sz() {
            synchronized (C13671h.this.f59046WR) {
                C13671h.m63650a(C13671h.this, false);
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63650a(C13671h c13671h, boolean z) {
        c13671h.f59045WQ = false;
        return false;
    }

    /* JADX INFO: renamed from: sp */
    private void m63658sp() {
        this.f58883Ub.f58887UB.add(this.f59048WT);
    }

    /* JADX INFO: renamed from: sq */
    private void m63659sq() {
        this.f59034WF.removeCallbacks(this.f59047WS);
        this.f59036WH.m63822J(C13739d.f59231Yo);
        this.f58883Ub.f58887UB.remove(this.f59048WT);
        RelativeLayout relativeLayout = this.f59034WF;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    /* JADX INFO: renamed from: sr */
    private void m63660sr() {
        if (this.f59037WI == null) {
            this.f59037WI = new GestureDetector.SimpleOnGestureListener() { // from class: com.kwad.components.core.innerEc.live.b.c.h.3
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public final boolean onDoubleTap(MotionEvent motionEvent) {
                    return C13671h.this.onDoubleTap(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    return super.onSingleTapConfirmed(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent motionEvent) {
                    C13671h.this.onSingleTapUp(motionEvent);
                    return super.onSingleTapUp(motionEvent);
                }
            };
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f59034WF = (RelativeLayout) findViewById(C14385R.id.ksad_slide_play_like_image);
        this.f59035WG = (PhotoSpeedControlFrameLayout) findViewById(C14385R.id.ksad_video_container);
        m63660sr();
        for (int i = -15; i < 15; i++) {
            this.f59033WE.add(Integer.valueOf(i));
        }
        this.f59035WG.setClickable(true);
        m63662st();
        m63661ss();
    }

    /* JADX INFO: renamed from: ss */
    private void m63661ss() {
        this.f59044WP = new Runnable() { // from class: com.kwad.components.core.innerEc.live.b.c.h.4
            @Override // java.lang.Runnable
            public final void run() {
                C13671h.this.m63665sw();
            }
        };
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f59035WG.m63814a(this.f59036WH);
        this.f59034WF.setVisibility(0);
        C13721b c13721b = new C13721b(this.f58883Ub.mAdTemplate);
        this.f59040WL = c13721b;
        c13721b.m63773a(this.f59049WU);
        m63658sp();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: st */
    private void m63662st() {
        if (this.f59036WH == null) {
            if (this.f59037WI == null) {
                m63660sr();
            }
            this.f59036WH = new C13739d(getContext(), this.f59037WI) { // from class: com.kwad.components.core.innerEc.live.b.c.h.6
                @Override // com.kwad.components.core.innerEc.live.widget.C13739d, android.view.GestureDetector
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() == 6) {
                        return C13671h.this.m63668g(motionEvent);
                    }
                    return super.onTouchEvent(motionEvent);
                }
            };
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onUnbind() {
        super.onUnbind();
        getRootView().setOnTouchListener(null);
        this.f59034WF.setOnTouchListener(null);
        this.f59035WG.m63815b(this.f59036WH);
        this.f58883Ub.f58887UB.remove(this.f59048WT);
        this.f59040WL.m63775b(this.f59049WU);
        m63666sx();
        m63659sq();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        RelativeLayout relativeLayout = this.f59034WF;
        if (relativeLayout != null) {
            relativeLayout.removeCallbacks(this.f59047WS);
        }
        m63666sx();
    }

    /* JADX INFO: renamed from: d */
    private boolean m63654d(float f, float f2) {
        this.f59036WH.m63822J(500L);
        this.f59034WF.removeCallbacks(this.f59047WS);
        this.f59034WF.postDelayed(this.f59047WS, 500L);
        C13662b c13662b = this.f58883Ub;
        if (c13662b.f58905UU) {
            m63657f(f, f2);
            m63663su();
        } else {
            c13662b.f58905UU = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m63656e(float f, float f2) {
        this.f59038WJ = SystemClock.elapsedRealtime();
        this.f59039WK = true;
        return m63654d(f, f2);
    }

    /* JADX INFO: renamed from: su */
    private void m63663su() {
        synchronized (this.f59046WR) {
            try {
                this.f59042WN++;
                if (!this.f59045WQ) {
                    m63664sv();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sv */
    public void m63664sv() {
        this.f59043WO.removeCallbacks(this.f59044WP);
        this.f59043WO.postDelayed(this.f59044WP, this.f59041WM);
        this.f59045WQ = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sw */
    public void m63665sw() {
        synchronized (this.f59046WR) {
            try {
                int i = this.f59042WN;
                if (i <= 0) {
                    this.f59045WQ = false;
                } else {
                    this.f59042WN = 0;
                    this.f59040WL.m63774aZ(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: sx */
    private void m63666sx() {
        Runnable runnable = this.f59044WP;
        if (runnable != null) {
            this.f59043WO.removeCallbacks(runnable);
        }
        synchronized (this.f59046WR) {
            try {
                if (this.f59042WN > 0) {
                    m63665sw();
                }
                this.f59045WQ = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m63657f(float f, float f2) {
        C14994c.m68247d("LiveLikePresenter", "playLikeImageViewAnimator: " + f + ", " + f2);
        InterfaceC13674a interfaceC13674a = this.f58883Ub.f58886UA;
        if (interfaceC13674a != null) {
            interfaceC13674a.mo63599c(f, f2);
        }
        C13647e c13647e = this.f58883Ub.f58904UT;
        if (c13647e != null) {
            c13647e.mo61228a(new InterfaceC14555b() { // from class: com.kwad.components.core.innerEc.live.b.c.h.7
                @Override // com.kwad.sdk.core.InterfaceC14555b
                public final void parseJson(@Nullable JSONObject jSONObject) {
                }

                @Override // com.kwad.sdk.core.InterfaceC14555b
                public final JSONObject toJson() {
                    return new JSONObject();
                }
            });
        }
    }

    /* JADX INFO: renamed from: sy */
    private boolean m63667sy() {
        return SystemClock.elapsedRealtime() - this.f59038WJ < ((long) ViewConfiguration.getJumpTapTimeout());
    }

    public final boolean onDoubleTap(MotionEvent motionEvent) {
        this.f59038WJ = SystemClock.elapsedRealtime();
        if (this.f59039WK) {
            return true;
        }
        m63654d(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (m63667sy()) {
            return m63656e(motionEvent.getX(), motionEvent.getY());
        }
        this.f59039WK = false;
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m63668g(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (m63667sy()) {
            return m63656e(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
        }
        return false;
    }
}
