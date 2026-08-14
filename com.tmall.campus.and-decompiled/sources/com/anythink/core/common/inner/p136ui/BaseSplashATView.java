package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p203a.C5169f;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSplashATView extends BaseATView {

    /* JADX INFO: renamed from: A */
    boolean f14181A;

    /* JADX INFO: renamed from: B */
    boolean f14182B;

    /* JADX INFO: renamed from: C */
    boolean f14183C;

    /* JADX INFO: renamed from: D */
    boolean f14184D;

    /* JADX INFO: renamed from: a */
    private C5169f.b f14185a;

    /* JADX INFO: renamed from: b */
    private long f14186b;

    /* JADX INFO: renamed from: c */
    private Map<String, Object> f14187c;

    /* JADX INFO: renamed from: q */
    protected TextView f14188q;

    /* JADX INFO: renamed from: r */
    protected CloseFrameLayout f14189r;
    public int ranDom;

    /* JADX INFO: renamed from: s */
    protected CloseShadeView f14190s;

    /* JADX INFO: renamed from: t */
    protected String f14191t;

    /* JADX INFO: renamed from: u */
    protected Timer f14192u;

    /* JADX INFO: renamed from: v */
    protected volatile boolean f14193v;

    /* JADX INFO: renamed from: w */
    protected InterfaceC4701a f14194w;

    /* JADX INFO: renamed from: x */
    final long f14195x;

    /* JADX INFO: renamed from: y */
    protected C4787a f14196y;

    /* JADX INFO: renamed from: z */
    protected int f14197z;

    /* JADX INFO: renamed from: i */
    private static void m11116i() {
    }

    /* JADX INFO: renamed from: j */
    private static boolean m11117j() {
        return false;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11048a(boolean z) {
    }

    public BaseSplashATView(Context context) {
        super(context);
        this.f14191t = "Skip";
        this.f14195x = 1000L;
        this.f14186b = 5000L;
        this.f14181A = false;
        this.f14182B = false;
        this.f14183C = false;
    }

    public BaseSplashATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4701a interfaceC4701a) {
        super(context, c4682x, abstractC4681w);
        this.f14191t = "Skip";
        this.f14195x = 1000L;
        this.f14186b = 5000L;
        this.f14181A = false;
        this.f14182B = false;
        this.f14183C = false;
        this.f14185a = new C5169f.b((abstractC4681w == null || abstractC4681w.m10490g() == null) ? 1 : abstractC4681w.m10490g().m10701ac());
        this.f14194w = interfaceC4701a;
        this.f14191t = getResources().getString(C5202p.m14641a(getContext(), "myoffer_splash_skip_text", "string"));
        this.f14188q = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_skip", "id"));
        this.f14189r = (CloseFrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_skip_area", "id"));
        this.f14190s = (CloseShadeView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_skip_shade_area", "id"));
        this.f14186b = this.f14086f.f13661t.m10761i();
        this.f14193v = false;
        C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
        this.f14196y = c4787a;
        c4787a.m11221b(this);
        this.ranDom = new Random().nextInt(100) + 1;
        this.f14197z = this.f14086f.f13661t.m10684a();
        int i = this.f14086f.f13651j;
        if (i == 34 || i == 58 || i == 2 || i == 39) {
            this.f14197z = -1;
        }
    }

    public void checkSkipViewLocation() {
        try {
            ViewGroup.LayoutParams layoutParams = this.f14188q.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int iM14658b = ((FrameLayout.LayoutParams) layoutParams).topMargin + C5202p.m14658b(getContext());
                int[] iArr = new int[2];
                this.f14188q.getLocationOnScreen(iArr);
                int i = iArr[1];
                if (i < iM14658b) {
                    int i2 = iM14658b - i;
                    ViewParent parent = this.f14188q.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).setPadding(((ViewGroup) parent).getPaddingLeft(), ((ViewGroup) parent).getPaddingTop() + i2, ((ViewGroup) parent).getPaddingRight(), ((ViewGroup) parent).getPaddingBottom());
                    }
                    View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_btn_mute_id", "id"));
                    if (viewFindViewById != null && (viewFindViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        layoutParams2.topMargin += i2;
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                    View viewFindViewById2 = findViewById(C5202p.m14641a(getContext(), "myoffer_feedback_ll_id", "id"));
                    if (viewFindViewById2 == null || !(viewFindViewById2.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                    layoutParams3.topMargin += i2;
                    viewFindViewById2.setLayoutParams(layoutParams3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0 || this.f14182B) {
            return;
        }
        this.f14182B = true;
        if (this.f14184D) {
            return;
        }
        this.f14189r.setVisibility(0);
        this.f14189r.setOnClickListener(new ViewOnClickListenerC47551());
        if (this.f14197z >= this.ranDom) {
            CloseFrameLayout closeFrameLayout = this.f14189r;
            if (closeFrameLayout != null) {
                closeFrameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC47562());
            }
            CloseShadeView closeShadeView = this.f14190s;
            if (closeShadeView != null) {
                closeShadeView.setVisibility(0);
            }
        } else {
            CloseShadeView closeShadeView2 = this.f14190s;
            if (closeShadeView2 != null) {
                closeShadeView2.setVisibility(8);
            }
        }
        this.f14183C = false;
        Timer timer = new Timer();
        this.f14192u = timer;
        timer.schedule(new C47573(), 1000L, 1000L);
        m11108a(this.f14186b);
        this.f14186b -= 1000;
    }

    public void setDontCountDown(boolean z) {
        this.f14184D = z;
        if (z) {
            CloseFrameLayout closeFrameLayout = this.f14189r;
            if (closeFrameLayout != null) {
                closeFrameLayout.setVisibility(8);
            }
            CloseShadeView closeShadeView = this.f14190s;
            if (closeShadeView != null) {
                closeShadeView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11112b() {
        if (this.f14182B) {
            return;
        }
        this.f14182B = true;
        if (this.f14184D) {
            return;
        }
        this.f14189r.setVisibility(0);
        this.f14189r.setOnClickListener(new ViewOnClickListenerC47551());
        if (this.f14197z >= this.ranDom) {
            CloseFrameLayout closeFrameLayout = this.f14189r;
            if (closeFrameLayout != null) {
                closeFrameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC47562());
            }
            CloseShadeView closeShadeView = this.f14190s;
            if (closeShadeView != null) {
                closeShadeView.setVisibility(0);
            }
        } else {
            CloseShadeView closeShadeView2 = this.f14190s;
            if (closeShadeView2 != null) {
                closeShadeView2.setVisibility(8);
            }
        }
        this.f14183C = false;
        Timer timer = new Timer();
        this.f14192u = timer;
        timer.schedule(new C47573(), 1000L, 1000L);
        m11108a(this.f14186b);
        this.f14186b -= 1000;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseSplashATView$1 */
    public class ViewOnClickListenerC47551 implements View.OnClickListener {
        public ViewOnClickListenerC47551() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BaseSplashATView.this.f14086f.f13661t.m10769k() == 0 || BaseSplashATView.this.f14183C) {
                BaseSplashATView.this.mo11118g();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11113c() {
        this.f14189r.setVisibility(0);
        this.f14189r.setOnClickListener(new ViewOnClickListenerC47551());
        if (this.f14197z >= this.ranDom) {
            CloseFrameLayout closeFrameLayout = this.f14189r;
            if (closeFrameLayout != null) {
                closeFrameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC47562());
            }
            CloseShadeView closeShadeView = this.f14190s;
            if (closeShadeView != null) {
                closeShadeView.setVisibility(0);
            }
        } else {
            CloseShadeView closeShadeView2 = this.f14190s;
            if (closeShadeView2 != null) {
                closeShadeView2.setVisibility(8);
            }
        }
        this.f14183C = false;
        Timer timer = new Timer();
        this.f14192u = timer;
        timer.schedule(new C47573(), 1000L, 1000L);
        m11108a(this.f14186b);
        this.f14186b -= 1000;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseSplashATView$2 */
    public class ViewTreeObserverOnGlobalLayoutListenerC47562 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC47562() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ViewGroup.LayoutParams layoutParams;
            CloseShadeView closeShadeView = BaseSplashATView.this.f14190s;
            if (closeShadeView != null && (layoutParams = closeShadeView.getLayoutParams()) != null) {
                layoutParams.width = BaseSplashATView.this.f14189r.getWidth();
                layoutParams.height = BaseSplashATView.this.f14189r.getHeight();
                BaseSplashATView.this.f14190s.setLayoutParams(layoutParams);
            }
            BaseSplashATView.this.f14189r.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseSplashATView$3 */
    public class C47573 extends TimerTask {
        public C47573() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            BaseSplashATView baseSplashATView = BaseSplashATView.this;
            if (C5180ak.m14365a(baseSplashATView, baseSplashATView.f14185a)) {
                BaseSplashATView.this.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.BaseSplashATView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (BaseSplashATView.this.f14186b <= 0) {
                            BaseSplashATView.m11114c(BaseSplashATView.this);
                            return;
                        }
                        BaseSplashATView baseSplashATView2 = BaseSplashATView.this;
                        baseSplashATView2.m11108a(baseSplashATView2.f14186b);
                        BaseSplashATView.this.f14186b -= 1000;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m11108a(long j) {
        if (this.f14086f.f13661t.m10769k() == 0) {
            this.f14188q.setText((j / 1000) + "s | " + this.f14191t);
            return;
        }
        this.f14188q.setText((j / 1000) + " s");
    }

    /* JADX INFO: renamed from: f */
    private void m11115f() {
        mo11118g();
        this.f14188q.setText(this.f14191t);
        this.f14183C = true;
    }

    /* JADX INFO: renamed from: g */
    public void mo11118g() {
        m11119h();
        if (this.f14193v) {
            return;
        }
        this.f14193v = true;
        InterfaceC4701a interfaceC4701a = this.f14194w;
        if (interfaceC4701a != null) {
            interfaceC4701a.mo10887b();
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: e */
    public final void mo11050e() {
        this.f14181A = true;
        if (this.f14194w != null) {
            new C4705e();
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11047a(C4705e c4705e) {
        AbstractC4681w abstractC4681w = this.f14087g;
        if (abstractC4681w == null || abstractC4681w.m10490g() == null || !this.f14087g.m10490g().m10637C()) {
            return;
        }
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.inner.ui.BaseSplashATView.4
            @Override // java.lang.Runnable
            public final void run() {
                BaseSplashATView.this.mo11118g();
            }
        });
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        checkSkipViewLocation();
    }

    public void setAdExtraInfoMap(Map<String, Object> map) {
        this.f14187c = map;
    }

    /* JADX INFO: renamed from: h */
    public final void m11119h() {
        Timer timer = this.f14192u;
        if (timer != null) {
            timer.cancel();
        }
        this.f14192u = null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m11114c(BaseSplashATView baseSplashATView) {
        baseSplashATView.mo11118g();
        baseSplashATView.f14188q.setText(baseSplashATView.f14191t);
        baseSplashATView.f14183C = true;
    }
}
