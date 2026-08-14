package com.byazt.lrx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.byazt.p485km.C8660vf;
import com.byazt.p505ln.C8825pw;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p665sw.C10067vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p827zz.BizWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 805, 2464})
public class SSWebView extends BizWebView {

    /* JADX INFO: renamed from: c */
    public InterfaceC8859a f39235c;

    /* JADX INFO: renamed from: cp */
    public AtomicBoolean f39236cp;

    /* JADX INFO: renamed from: cz */
    public float f39237cz;

    /* JADX INFO: renamed from: e */
    public AtomicBoolean f39238e;

    /* JADX INFO: renamed from: fo */
    public float f39239fo;

    /* JADX INFO: renamed from: g */
    public float f39240g;

    /* JADX INFO: renamed from: h */
    public boolean f39241h;

    /* JADX INFO: renamed from: i */
    public C8660vf f39242i;

    /* JADX INFO: renamed from: jq */
    public int f39243jq;

    /* JADX INFO: renamed from: ju */
    public long f39244ju;

    /* JADX INFO: renamed from: l */
    public long f39245l;

    /* JADX INFO: renamed from: lg */
    public float f39246lg;

    /* JADX INFO: renamed from: mg */
    public InterfaceC8860t f39247mg;

    /* JADX INFO: renamed from: mj */
    public JSONObject f39248mj;

    /* JADX INFO: renamed from: ot */
    public C8825pw f39249ot;

    /* JADX INFO: renamed from: p */
    public AtomicBoolean f39250p;

    /* JADX INFO: renamed from: pw */
    public AtomicInteger f39251pw;

    /* JADX INFO: renamed from: qa */
    public float f39252qa;

    /* JADX INFO: renamed from: td */
    public JSONObject f39253td;

    /* JADX INFO: renamed from: tn */
    public int f39254tn;

    /* JADX INFO: renamed from: w */
    public String f39255w;

    /* JADX INFO: renamed from: ww */
    public JSONObject f39256ww;

    /* JADX INFO: renamed from: y */
    public boolean f39257y;

    /* JADX INFO: renamed from: yz */
    public JSONObject f39258yz;

    /* JADX INFO: renamed from: z */
    public long f39259z;

    /* JADX INFO: renamed from: com.byazt.lrx.SSWebView$a */
    public interface InterfaceC8859a {
        /* JADX INFO: renamed from: vf */
        void mo34601vf(int i);
    }

    /* JADX INFO: renamed from: com.byazt.lrx.SSWebView$t */
    public interface InterfaceC8860t {
        /* JADX INFO: renamed from: vf */
        void mo41258vf(MotionEvent motionEvent);

        /* JADX INFO: renamed from: vf */
        void mo41259vf(boolean z);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public C8660vf getMaterialMeta() {
        return this.f39242i;
    }

    public void setMaterialMeta(C8660vf c8660vf) {
        this.f39242i = c8660vf;
    }

    @Override // android.view.View
    public String getTag() {
        return this.f39255w;
    }

    public void setTag(String str) {
        this.f39255w = str;
    }

    public void setLandingPage(boolean z) {
        this.f39257y = z;
    }

    public void setTouchStateListener(InterfaceC8860t interfaceC8860t) {
        this.f39247mg = interfaceC8860t;
    }

    public SSWebView(Context context) {
        super(context);
        this.f39240g = 0.0f;
        this.f39239fo = 0.0f;
        this.f39259z = 0L;
        this.f39245l = 0L;
        this.f39244ju = 0L;
        this.f39241h = false;
        this.f39246lg = 20.0f;
        this.f39237cz = 50.0f;
        this.f39236cp = new AtomicBoolean();
        this.f39250p = new AtomicBoolean();
        this.f39238e = new AtomicBoolean(true);
        this.f39251pw = new AtomicInteger();
    }

    @Override // com.byazt.p827zz.BizWebView, com.byazt.p827zz.MultiWebview
    /* JADX INFO: renamed from: M_ */
    public void mo41252M_() {
        m41251w();
        super.mo41252M_();
    }

    /* JADX INFO: renamed from: w */
    private void m41251w() {
        this.f39249ot = null;
        this.f39235c = null;
        setTouchStateListener(null);
        m41254O_();
        this.f39242i = null;
        this.f39248mj = null;
        this.f39257y = false;
    }

    /* JADX INFO: renamed from: N_ */
    public boolean m41253N_() {
        C8825pw c8825pw = this.f39249ot;
        if (c8825pw == null) {
            return false;
        }
        return c8825pw.m41114vf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p827zz.BizWebView, com.byazt.p542nh.InterfaceC9139dt
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient instanceof InterfaceC8860t) {
            setTouchStateListener((InterfaceC8860t) webViewClient);
        } else {
            setTouchStateListener(null);
        }
        if (webViewClient == 0) {
            webViewClient = new C8861vf();
        }
        super.setWebViewClient(webViewClient);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParentM41255vf;
        try {
            m41250vf(motionEvent);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.f39241h && (viewParentM41255vf = m41255vf((View) this)) != null) {
                viewParentM41255vf.requestDisallowInterceptTouchEvent(true);
            }
            return zOnInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.f39241h = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public ViewParent m41255vf(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (m41248a(view2) || m41249t(view2)) ? parent : m41255vf(view2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m41248a(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m41249t(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            return false;
        }
    }

    @Override // com.byazt.p827zz.BizWebView, com.byazt.p542nh.InterfaceC9139dt
    public void onPause() {
        super.onPause();
        InterfaceC8860t interfaceC8860t = this.f39247mg;
        if (interfaceC8860t != null) {
            interfaceC8860t.mo41259vf(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC8860t interfaceC8860t = this.f39247mg;
        if (interfaceC8860t != null) {
            interfaceC8860t.mo41259vf(true);
            this.f39247mg.mo41258vf(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.byazt.p827zz.BizWebView, com.byazt.p827zz.MultiWebview, com.byazt.p542nh.InterfaceC9139dt
    public void destroy() {
        super.destroy();
        m41251w();
    }

    /* JADX INFO: renamed from: vf */
    public void m41257vf(int i, boolean z) {
        this.f39238e.set(z);
        this.f39251pw.set(i);
        this.f39250p.set(true);
        if (this.f39236cp.get()) {
            m41247a(i, z);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41247a(int i, boolean z) {
        C8825pw c8825pw = this.f39249ot;
        if (c8825pw == null) {
            this.f39249ot = new C8825pw(getContext(), i, z);
        } else {
            c8825pw.m41113vf(z);
        }
        this.f39249ot.m41108vf(this.f39246lg);
        this.f39249ot.m41105t(this.f39252qa);
        this.f39249ot.m41100a(this.f39237cz);
        this.f39249ot.m41112vf(this.f39256ww);
        this.f39249ot.m41107t(this.f39253td);
        this.f39249ot.m41102a(this.f39258yz);
        this.f39249ot.m41104i(this.f39243jq);
        this.f39249ot.m41116w(this.f39254tn);
        this.f39249ot.m41111vf(new C8825pw.vf() { // from class: com.byazt.lrx.SSWebView.1
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i2) {
                if (i2 == 1) {
                    SSWebView.this.m41256vf(1);
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    SSWebView.this.m41256vf(2);
                }
            }
        });
        C8825pw c8825pw2 = this.f39249ot;
        C8660vf c8660vf = this.f39242i;
        c8825pw2.m41106t(c8660vf != null ? c8660vf.m40077vf() : 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m41256vf(int i) {
        InterfaceC8859a interfaceC8859a = this.f39235c;
        if (interfaceC8859a != null) {
            interfaceC8859a.mo34601vf(i);
        }
    }

    /* JADX INFO: renamed from: O_ */
    public void m41254O_() {
        this.f39250p.set(false);
        C8825pw c8825pw = this.f39249ot;
        if (c8825pw != null) {
            C8660vf c8660vf = this.f39242i;
            c8825pw.m41103dt(c8660vf != null ? c8660vf.m40077vf() : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f39236cp.set(true);
        if (this.f39250p.get()) {
            m41247a(this.f39251pw.get(), this.f39238e.get());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f39236cp.set(false);
        C8825pw c8825pw = this.f39249ot;
        if (c8825pw != null) {
            C8660vf c8660vf = this.f39242i;
            c8825pw.m41101a(c8660vf != null ? c8660vf.m40077vf() : 0);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C8825pw c8825pw = this.f39249ot;
        if (c8825pw != null) {
            if (z) {
                C8660vf c8660vf = this.f39242i;
                c8825pw.m41115vf(c8660vf != null ? c8660vf.m40077vf() : 0);
            } else {
                C8660vf c8660vf2 = this.f39242i;
                c8825pw.m41101a(c8660vf2 != null ? c8660vf2.m40077vf() : 0);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41250vf(MotionEvent motionEvent) {
        if (!this.f39257y || this.f39242i == null) {
            return;
        }
        if ((this.f39255w == null && this.f39248mj == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f39240g = motionEvent.getRawX();
                this.f39239fo = motionEvent.getRawY();
                this.f39259z = System.currentTimeMillis();
                this.f39248mj = new JSONObject();
                if (this.f51557a != null) {
                    this.f51557a.setTag(2064056319, Long.valueOf(this.f39259z));
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.f39248mj.put("start_x", String.valueOf(this.f39240g));
                this.f39248mj.put("start_y", String.valueOf(this.f39239fo));
                this.f39248mj.put("offset_x", String.valueOf(motionEvent.getRawX() - this.f39240g));
                this.f39248mj.put("offset_y", String.valueOf(motionEvent.getRawY() - this.f39239fo));
                this.f39248mj.put("url", String.valueOf(getUrl()));
                this.f39248mj.put("tag", "");
                this.f39245l = System.currentTimeMillis();
                if (this.f51557a != null) {
                    this.f51557a.setTag(2064056318, Long.valueOf(this.f39245l));
                }
                this.f39248mj.put("down_time", this.f39259z);
                this.f39248mj.put("up_time", this.f39245l);
                if (C10067vf.m49037vf().m49038a() != null) {
                    long j = this.f39244ju;
                    long j2 = this.f39259z;
                    if (j != j2) {
                        this.f39244ju = j2;
                        C10067vf.m49037vf();
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    public void setShakeValue(float f) {
        this.f39246lg = f;
    }

    public void setDeepShakeValue(float f) {
        this.f39252qa = f;
    }

    public void setWriggleValue(float f) {
        this.f39237cz = f;
    }

    public void setTwistConfig(JSONObject jSONObject) {
        this.f39256ww = jSONObject;
    }

    public void setShakeInteractConf(JSONObject jSONObject) {
        this.f39253td = jSONObject;
    }

    public void setTwistInteractConf(JSONObject jSONObject) {
        this.f39258yz = jSONObject;
    }

    public void setCalculationMethod(int i) {
        this.f39243jq = i;
    }

    public void setCalculationTwistMethod(int i) {
        this.f39254tn = i;
    }

    public InterfaceC9139dt getInnerIWebView() {
        return this.f51557a;
    }

    public void setOnShakeListener(InterfaceC8859a interfaceC8859a) {
        this.f39235c = interfaceC8859a;
    }

    /* JADX INFO: renamed from: com.byazt.lrx.SSWebView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 805, 1349})
    public static class C8861vf extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == null) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
            return true;
        }
    }
}
