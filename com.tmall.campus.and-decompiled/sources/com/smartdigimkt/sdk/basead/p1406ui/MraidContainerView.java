package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.smartdigimkt.p1296b2.C17532a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1365m1.AbstractC18210d;
import com.smartdigimkt.p1365m1.AbstractC18225s;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18648j3;
import com.smartdigimkt.p1396r1.C18696p3;
import com.smartdigimkt.p1396r1.InterfaceC18731u3;
import com.smartdigimkt.p1396r1.RunnableC18640i3;
import com.smartdigimkt.p1396r1.RunnableC18717s3;
import com.smartdigimkt.p1396r1.ViewTreeObserverOnGlobalLayoutListenerC18703q3;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class MraidContainerView extends FrameLayout {
    public static final int ENDCARD_INIT = 1;
    public static final int LOAD_RETRY_CLICK = 3;
    public static final int PRE_LOAD = 5;
    public static final int VISIABLE_CLICK = 4;
    public static final int WINDOW_ATTACH_CHECK = 2;

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f69295a;

    /* JADX INFO: renamed from: b */
    public final C18016a f69296b;

    /* JADX INFO: renamed from: c */
    public final C18491c f69297c;

    /* JADX INFO: renamed from: d */
    public C18648j3 f69298d;

    /* JADX INFO: renamed from: e */
    public ClickToReLoadView f69299e;

    /* JADX INFO: renamed from: f */
    public MraidWebView f69300f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18731u3 f69301g;

    /* JADX INFO: renamed from: h */
    public boolean f69302h;

    /* JADX INFO: renamed from: i */
    public boolean f69303i;

    /* JADX INFO: renamed from: j */
    public boolean f69304j;

    /* JADX INFO: renamed from: k */
    public boolean f69305k;

    /* JADX INFO: renamed from: l */
    public C19178f f69306l;

    /* JADX INFO: renamed from: m */
    public boolean f69307m;

    /* JADX INFO: renamed from: n */
    public boolean f69308n;

    /* JADX INFO: renamed from: o */
    public final boolean f69309o;

    /* JADX INFO: renamed from: p */
    public long f69310p;

    /* JADX INFO: renamed from: q */
    public boolean f69311q;

    public MraidContainerView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m77792a() {
        MraidWebView mraidWebView = (MraidWebView) AbstractC19283s.f71090b.remove(AbstractC19283s.m78382a(2, this.f69296b, this.f69295a));
        this.f69300f = mraidWebView;
        if (mraidWebView != null) {
            ClickToReLoadView clickToReLoadView = this.f69299e;
            if (clickToReLoadView != null) {
                removeView(clickToReLoadView);
            }
            this.f69305k = true;
            if (this.f69303i) {
                this.f69300f.setNeedRegisterVolumeChangeReceiver(true);
            }
            this.f69300f.prepare(getContext(), new C18696p3(this));
            if (this.f69300f.getParent() == null) {
                this.f69300f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                addView(this.f69300f);
            }
            AbstractC18074c abstractC18074c = this.f69295a;
            if (abstractC18074c.f66743E > 0 && abstractC18074c.f66744F > 0) {
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18703q3(this, viewTreeObserver));
            }
            this.f69307m = true;
            if (!this.f69308n && this.f69302h) {
                this.f69308n = true;
                C18491c c18491c = this.f69297c;
                if (c18491c != null && c18491c.m77478a()) {
                    this.f69297c.m77477a(this.f69300f, 201);
                }
            }
            InterfaceC18731u3 interfaceC18731u3 = this.f69301g;
            if (interfaceC18731u3 != null) {
                interfaceC18731u3.mo77551a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f69310p = System.currentTimeMillis();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void fireAudioVolumeChange(boolean z) {
        MraidWebView mraidWebView;
        try {
            if (this.f69305k && (mraidWebView = this.f69300f) != null) {
                if (z) {
                    Locale locale = Locale.US;
                    try {
                        mraidWebView.loadUrl("javascript:window.mraidbridge.audioVolumeChange(0.0);");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } else {
                    Locale locale2 = Locale.US;
                    try {
                        mraidWebView.loadUrl("javascript:window.mraidbridge.audioVolumeChange(1.0);");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void fireMraidIsViewable(boolean z) {
        MraidWebView mraidWebView;
        try {
            if (this.f69305k && (mraidWebView = this.f69300f) != null) {
                if (z) {
                    AbstractC18210d.m77276a(mraidWebView, true);
                } else {
                    AbstractC18210d.m77276a(mraidWebView, false);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void init() {
        C18016a c18016a = this.f69296b;
        AbstractC18074c abstractC18074c = this.f69295a;
        HashMap map = AbstractC19283s.f71089a;
        if (c18016a != null && abstractC18074c != null && AbstractC19283s.f71090b.containsKey(AbstractC19283s.m78382a(2, c18016a, abstractC18074c))) {
            m77792a();
            return;
        }
        C18648j3 c18648j3 = new C18648j3(this);
        this.f69298d = c18648j3;
        c18648j3.f68614c = (int) TypedValue.applyDimension(1, 30, getResources().getDisplayMetrics());
    }

    public void loadMraidWebView(int i) {
        ClickToReLoadView clickToReLoadView = this.f69299e;
        if (clickToReLoadView != null) {
            removeView(clickToReLoadView);
        }
        if (this.f69304j || this.f69305k) {
            return;
        }
        if (!this.f69309o || this.f69302h) {
            this.f69304j = true;
            C18648j3 c18648j3 = this.f69298d;
            if (c18648j3 != null) {
                c18648j3.m77569a();
            }
            String strM77289a = AbstractC18225s.m77289a(this.f69295a, this.f69296b);
            if (!TextUtils.isEmpty(strM77289a)) {
                C19202e.m78157a().m78162a(new RunnableC18717s3(this, AbstractC19283s.m78382a(2, this.f69296b, this.f69295a), strM77289a, i));
                return;
            }
            this.f69304j = false;
            C18648j3 c18648j32 = this.f69298d;
            if (c18648j32 == null || c18648j32.f68613b == null) {
                return;
            }
            c18648j32.f68612a.post(new RunnableC18640i3(c18648j32));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69302h = true;
        if (!this.f69308n && this.f69307m) {
            this.f69308n = true;
            C18491c c18491c = this.f69297c;
            if (c18491c != null && c18491c.m77478a()) {
                this.f69297c.m77477a(this.f69300f, 201);
            }
        }
        C18016a c18016a = this.f69296b;
        AbstractC18074c abstractC18074c = this.f69295a;
        HashMap map = AbstractC19283s.f71089a;
        if (c18016a == null || abstractC18074c == null || !AbstractC19283s.f71090b.containsKey(AbstractC19283s.m78382a(2, c18016a, abstractC18074c))) {
            loadMraidWebView(2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69302h = false;
    }

    public void release() {
        MraidWebView mraidWebView;
        try {
            if (this.f69305k && (mraidWebView = this.f69300f) != null) {
                AbstractC19107d.m78052a(mraidWebView);
                this.f69300f.release();
                C18479n.m77464a().m77467a(this.f69295a, this.f69296b);
            }
            AbstractC19107d.m78052a(this);
        } catch (Throwable unused) {
        }
    }

    public void setNeedRegisterVolumeChangeReceiver(boolean z) {
        this.f69303i = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.f69302h) {
            C18016a c18016a = this.f69296b;
            AbstractC18074c abstractC18074c = this.f69295a;
            HashMap map = AbstractC19283s.f71089a;
            if (c18016a == null || abstractC18074c == null || !AbstractC19283s.f71090b.containsKey(AbstractC19283s.m78382a(2, c18016a, abstractC18074c))) {
                loadMraidWebView(4);
            }
        }
    }

    public MraidContainerView(@NonNull Context context, AbstractC18074c abstractC18074c, C18016a c18016a, C18491c c18491c, InterfaceC18731u3 interfaceC18731u3) {
        super(context);
        this.f69295a = abstractC18074c;
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        this.f69296b = c18016a;
        this.f69297c = c18491c;
        this.f69301g = interfaceC18731u3;
        setBackgroundDrawable(new C17532a());
        this.f69309o = false;
        if (abstractC18075d != null) {
            this.f69309o = abstractC18075d.f66806D1 == 1;
        }
    }
}
