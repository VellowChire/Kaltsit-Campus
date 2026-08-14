package com.byazt.p646sa;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Patterns;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import com.anythink.core.common.res.C5094d;
import com.byazt.bfq.InterfaceC7194mj;
import com.byazt.bfq.InterfaceC7196vf;
import com.byazt.bvr.C7297y;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p468js.C8568fo;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.C9141vf;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9419xj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sa.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.f51877xf1b57e33, 16})
public abstract class AbstractC9884vf {

    /* JADX INFO: renamed from: a */
    public C7088k f44535a;

    /* JADX INFO: renamed from: c */
    public int f44536c;

    /* JADX INFO: renamed from: dt */
    public boolean f44539dt;

    /* JADX INFO: renamed from: fo */
    public String f44541fo;

    /* JADX INFO: renamed from: g */
    public C8568fo f44542g;

    /* JADX INFO: renamed from: jq */
    public AtomicInteger f44545jq;

    /* JADX INFO: renamed from: l */
    public C8574w f44547l;

    /* JADX INFO: renamed from: mj */
    public SSWebView f44549mj;

    /* JADX INFO: renamed from: ot */
    public int f44550ot;

    /* JADX INFO: renamed from: t */
    public String f44553t;

    /* JADX INFO: renamed from: tn */
    public int f44554tn;

    /* JADX INFO: renamed from: vf */
    public TTBaseVideoActivity f44555vf;

    /* JADX INFO: renamed from: y */
    public C9397gn f44557y;

    /* JADX INFO: renamed from: z */
    public C10864dt f44558z;

    /* JADX INFO: renamed from: i */
    public int f44544i = 0;

    /* JADX INFO: renamed from: w */
    public int f44556w = 0;

    /* JADX INFO: renamed from: ju */
    public int f44546ju = 0;

    /* JADX INFO: renamed from: h */
    public String f44543h = "";

    /* JADX INFO: renamed from: lg */
    public boolean f44548lg = false;

    /* JADX INFO: renamed from: qa */
    public boolean f44552qa = false;

    /* JADX INFO: renamed from: cz */
    public final AtomicBoolean f44538cz = new AtomicBoolean(true);

    /* JADX INFO: renamed from: cp */
    public AtomicBoolean f44537cp = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public InterfaceC7196vf f44551p = new InterfaceC7196vf() { // from class: com.byazt.sa.vf.1
        @Override // com.byazt.bfq.InterfaceC7196vf
        /* JADX INFO: renamed from: vf */
        public int mo29489vf() {
            SSWebView sSWebView = AbstractC9884vf.this.f44549mj;
            int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
            C8826qa.m41136vf("TTAndroidObject", "mWebView>>>>height=".concat(String.valueOf(measuredHeight)));
            return measuredHeight <= 0 ? C11112ab.m54244i((Context) AbstractC9884vf.this.f44555vf) : measuredHeight;
        }

        @Override // com.byazt.bfq.InterfaceC7196vf
        /* JADX INFO: renamed from: a */
        public int mo29488a() {
            SSWebView sSWebView = AbstractC9884vf.this.f44549mj;
            int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
            C8826qa.m41136vf("TTAndroidObject", "mWebView>>>>width=".concat(String.valueOf(measuredWidth)));
            return measuredWidth <= 0 ? C11112ab.m54234dt((Context) AbstractC9884vf.this.f44555vf) : measuredWidth;
        }
    };

    /* JADX INFO: renamed from: e */
    public InterfaceC7194mj f44540e = new InterfaceC7194mj() { // from class: com.byazt.sa.vf.2
        @Override // com.byazt.bfq.InterfaceC7194mj
        /* JADX INFO: renamed from: vf */
        public void mo29486vf() {
            SSWebView sSWebView = AbstractC9884vf.this.f44549mj;
            if (sSWebView == null) {
                return;
            }
            sSWebView.onPause();
        }

        @Override // com.byazt.bfq.InterfaceC7194mj
        /* JADX INFO: renamed from: a */
        public void mo29485a() {
            SSWebView sSWebView = AbstractC9884vf.this.f44549mj;
            if (sSWebView == null) {
                return;
            }
            sSWebView.pauseTimers();
        }
    };

    /* JADX INFO: renamed from: dt */
    public void mo47690dt(boolean z) {
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo47652e();

    /* JADX INFO: renamed from: pw */
    public void mo47698pw() {
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo47657vf(DownloadListener downloadListener, C10008a c10008a);

    /* JADX INFO: renamed from: vf */
    public abstract void mo47659vf(boolean z, Map<String, Object> map, View view);

    public AbstractC9884vf(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, String str, int i, int i2, boolean z) {
        this.f44555vf = tTBaseVideoActivity;
        this.f44535a = c7088k;
        this.f44553t = str;
        this.f44554tn = c7088k.m28362qw();
        if (C9390c.m44357a().m52345oy()) {
            float f = this.f44555vf.getResources().getDisplayMetrics().density;
            float f2 = Resources.getSystem().getDisplayMetrics().density;
            this.f44536c = C11112ab.m54225a(f2, C11112ab.m54262vf(f, i));
            this.f44550ot = C11112ab.m54225a(f2, C11112ab.m54262vf(f, i2));
        } else {
            this.f44536c = i;
            this.f44550ot = i2;
        }
        this.f44539dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m47732vf() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.sa.vf.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    SSWebView sSWebView2 = AbstractC9884vf.this.f44549mj;
                    if (sSWebView2 == null || sSWebView2.getViewTreeObserver() == null) {
                        return;
                    }
                    AbstractC9884vf.this.f44549mj.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = AbstractC9884vf.this.f44549mj.getMeasuredWidth();
                    int measuredHeight = AbstractC9884vf.this.f44549mj.getMeasuredHeight();
                    if (AbstractC9884vf.this.f44549mj.getVisibility() == 0) {
                        AbstractC9884vf.this.m47711a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47711a(int i, int i2) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.f44557y.mo41240a(MUSEvent.ON_RESIZE, jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47738vf(boolean z) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.f44557y.mo41240a("viewableChange", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo47689a(boolean z) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.f44557y.mo41240a("volumeChange", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47740vf(boolean z, boolean z2) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.f44557y.mo41240a("endcard_control_event", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m47729t(boolean z) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            this.f44557y.m44620w(z);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47733vf(int i, int i2) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UpdateKey.MARKET_DLD_STATUS, i);
            jSONObject.put("downloadProcessRate", i2);
            this.f44557y.m44574t("showDownloadStatus", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47734vf(long j, long j2, int i) {
        if (j2 > 0) {
            m47733vf(i, (int) ((j * 100) / j2));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m47716a() {
        return this.f44552qa;
    }

    /* JADX INFO: renamed from: t */
    public boolean m47730t() {
        if (!m47718cp()) {
            return false;
        }
        AtomicInteger atomicInteger = this.f44545jq;
        if (atomicInteger == null || atomicInteger.get() == 0) {
            return this.f44538cz.get();
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m47720dt() {
        return this.f44548lg;
    }

    /* JADX INFO: renamed from: vf */
    public void m47736vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        C10863a.m53018vf(this.f44555vf).m53022vf(false).m53021a(false).m53024vf(sSWebView);
        C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f44535a));
        C11112ab.m54284vf((InterfaceC9139dt) sSWebView);
        sSWebView.setMixedContentMode(0);
        C9141vf.m42910vf(this.f44535a.mo28330ot(), this.f44549mj.getInnerIWebView());
    }

    /* JADX INFO: renamed from: vf */
    public void mo47656vf(int i) {
        C11112ab.m54270vf((View) this.f44549mj, 0);
        if (i == 1) {
            C11112ab.m54269vf((View) this.f44549mj, 0.0f);
        }
        if (i == 2) {
            m47712td();
        }
        C9397gn c9397gn = this.f44557y;
        if (c9397gn != null) {
            c9397gn.m44602vf(this.f44555vf.m35930tn());
            this.f44557y.m44615vf(C11136po.m54545tn(this.f44535a), false);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m47723i() {
        C8574w c8574w = this.f44547l;
        if (c8574w != null) {
            c8574w.m39647vf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: w */
    public void mo47706w() {
        if (this.f44555vf.m35871b() instanceof C7297y) {
            m47715yz();
        } else {
            C11112ab.m54270vf((View) this.f44549mj, 8);
        }
    }

    /* JADX INFO: renamed from: mj */
    public boolean m47725mj() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            return sSWebView.canGoBack();
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public void m47742y() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView == null || !sSWebView.canGoBack()) {
            return;
        }
        this.f44549mj.goBack();
    }

    /* JADX INFO: renamed from: g */
    public void m47722g() {
        this.f44542g = null;
    }

    /* JADX INFO: renamed from: fo */
    public int m47721fo() {
        return this.f44546ju;
    }

    /* JADX INFO: renamed from: z */
    public String m47743z() {
        return this.f44543h;
    }

    /* JADX INFO: renamed from: l */
    public void mo47695l() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        C9397gn c9397gn = this.f44557y;
        if (c9397gn != null) {
            c9397gn.m44556mg();
            SSWebView sSWebView2 = this.f44549mj;
            if (sSWebView2 != null) {
                if (sSWebView2.getVisibility() == 0) {
                    this.f44557y.m44620w(true);
                    m47738vf(true);
                    m47740vf(false, true);
                } else {
                    this.f44557y.m44620w(false);
                    m47738vf(false);
                    m47740vf(true, false);
                }
            }
        }
        C8574w c8574w = this.f44547l;
        if (c8574w != null) {
            c8574w.m39640dt();
        }
        C10864dt c10864dt = this.f44558z;
        if (c10864dt != null) {
            c10864dt.m53029a(false);
        }
    }

    /* JADX INFO: renamed from: ju */
    public void mo47694ju() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        C9397gn c9397gn = this.f44557y;
        if (c9397gn != null) {
            c9397gn.m44541gn();
            this.f44557y.m44620w(false);
            m47738vf(false);
            m47740vf(true, false);
        }
        C10864dt c10864dt = this.f44558z;
        if (c10864dt != null) {
            c10864dt.m53031t();
        }
    }

    /* JADX INFO: renamed from: h */
    public void mo47692h() {
        C8574w c8574w = this.f44547l;
        if (c8574w != null) {
            c8574w.m39641i();
        }
    }

    /* JADX INFO: renamed from: lg */
    public void mo47653lg() {
        C9397gn c9397gn = this.f44557y;
        if (c9397gn != null) {
            c9397gn.m44561n();
        }
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.mo33055vf(true);
            this.f44542g.mo33053qa();
        }
        C8574w c8574w = this.f44547l;
        if (c8574w != null) {
            c8574w.m39656w();
        }
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            C9419xj.m44853vf(this.f44555vf, sSWebView);
            C9419xj.m44854vf(this.f44549mj);
            this.f44549mj.destroy();
        }
        this.f44549mj = null;
    }

    /* JADX INFO: renamed from: qa */
    public void m47728qa() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            sSWebView.onResume();
            this.f44549mj.resumeTimers();
            C11112ab.m54269vf((View) this.f44549mj, 1.0f);
            m47741ww();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void mo47705vf(Map<String, Object> map) {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.m39545fo();
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m47719cz() {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.m39546g();
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m47724jq() {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.m39568z();
        }
    }

    /* JADX INFO: renamed from: tn */
    public void m47731tn() {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.m39551l();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m47717c() {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.mo39554t();
            this.f44542g.m39543dt();
        }
    }

    /* JADX INFO: renamed from: ot */
    public boolean m47726ot() {
        C9397gn c9397gn = this.f44557y;
        if (c9397gn == null) {
            return false;
        }
        return c9397gn.m44563p();
    }

    /* JADX INFO: renamed from: vf */
    public void m47739vf(boolean z, int i, String str) {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo == null) {
            return;
        }
        if (z) {
            c8568fo.mo39537a();
        } else {
            c8568fo.mo39560vf(i, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47714vf(String str) {
        try {
            new URL(str);
            if (URLUtil.isValidUrl(str)) {
                if (Patterns.WEB_URL.matcher(str).matches()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: cp */
    public boolean m47718cp() {
        return m47714vf(this.f44541fo);
    }

    /* JADX INFO: renamed from: p */
    public void m47727p() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null) {
            sSWebView.loadUrl(C5094d.f16966a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47737vf(JSONObject jSONObject) {
        C9397gn c9397gn = this.f44557y;
        if (c9397gn == null) {
            C8826qa.m41125dt("BaseEndCard", "mJsObject is null!");
        } else {
            c9397gn.mo41240a("showPlayAgainEntrance", jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47735vf(C7088k c7088k) {
        this.f44535a = c7088k;
        this.f44548lg = false;
    }

    /* JADX INFO: renamed from: td */
    private void m47712td() {
        if (this.f44537cp.getAndSet(true)) {
            return;
        }
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f44549mj, "translationY", C11112ab.m54244i((Context) this.f44555vf), 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.sa.vf.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AbstractC9884vf.this.f44537cp.set(false);
                }
            });
            objectAnimatorOfFloat.start();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: yz */
    private void m47715yz() {
        if (this.f44537cp.getAndSet(true)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f44549mj, "translationY", 0.0f, C11112ab.m54244i((Context) this.f44555vf));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.sa.vf.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C11112ab.m54270vf((View) AbstractC9884vf.this.f44549mj, 8);
                AbstractC9884vf.this.f44537cp.set(false);
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: ww */
    public void m47741ww() {
        C9397gn c9397gn = this.f44557y;
        if (c9397gn == null) {
            return;
        }
        c9397gn.m44610vf(new SSWebView.InterfaceC8859a() { // from class: com.byazt.sa.vf.6
            @Override // com.byazt.lrx.SSWebView.InterfaceC8859a
            /* JADX INFO: renamed from: vf */
            public void mo34601vf(int i) {
                C9397gn c9397gn2 = AbstractC9884vf.this.f44557y;
                if (c9397gn2 != null) {
                    c9397gn2.m44605vf(i);
                }
            }
        });
    }
}
