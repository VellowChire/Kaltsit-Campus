package com.byazt.p615qt;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.lrx.SSWebView;
import com.byazt.p395gq.C8046dt;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p395gq.InterfaceC8048vf;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8814h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.InterfaceC10234vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qt.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 16})
public abstract class AbstractC9667vf implements InterfaceC10648dt<SSWebView>, InterfaceC10662z, InterfaceC10234vf, InterfaceC8048vf {

    /* JADX INFO: renamed from: a */
    public boolean f43342a;

    /* JADX INFO: renamed from: fo */
    public boolean f43344fo;

    /* JADX INFO: renamed from: g */
    public volatile InterfaceC10656mj f43345g;

    /* JADX INFO: renamed from: h */
    public int f43346h;

    /* JADX INFO: renamed from: ju */
    public boolean f43348ju;

    /* JADX INFO: renamed from: l */
    public C10653ju f43349l;

    /* JADX INFO: renamed from: mj */
    public String f43351mj;

    /* JADX INFO: renamed from: t */
    public SSWebView f43352t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f43353vf;

    /* JADX INFO: renamed from: w */
    public Context f43354w;

    /* JADX INFO: renamed from: y */
    public String f43355y;

    /* JADX INFO: renamed from: z */
    public InterfaceC10661y f43356z;

    /* JADX INFO: renamed from: dt */
    public int f43343dt = 8;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f43347i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lg */
    public boolean f43350lg = false;

    /* JADX INFO: renamed from: a */
    public abstract void mo34524a(int i);

    /* JADX INFO: renamed from: fo */
    public void mo34637fo() {
    }

    /* JADX INFO: renamed from: g */
    public void mo34638g() {
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: t */
    public int mo34644t() {
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void mo34648vf(boolean z, int i) {
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo34649w();

    public AbstractC9667vf(Context context, C10653ju c10653ju, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.f43344fo = false;
        this.f43354w = context;
        this.f43349l = c10653ju;
        this.f43351mj = c10653ju.m52016w();
        themeStatusBroadcastReceiver.m49934vf(this);
        if (C8046dt.m36050vf()) {
            m46204l();
            return;
        }
        SSWebView sSWebViewM46203ju = m46203ju();
        this.f43352t = sSWebViewM46203ju;
        if (sSWebViewM46203ju == null) {
            if (C8046dt.getContext() != null) {
                this.f43352t = new SSWebView(C8046dt.getContext());
                return;
            }
            return;
        }
        this.f43344fo = true;
    }

    /* JADX INFO: renamed from: l */
    private void m46204l() {
        if (this.f43354w == null && C8046dt.getContext() != null) {
            this.f43354w = C8046dt.getContext();
        }
        if (this.f43354w != null) {
            SSWebView sSWebViewM46203ju = m46203ju();
            this.f43352t = sSWebViewM46203ju;
            if (sSWebViewM46203ju == null) {
                this.f43352t = new SSWebView(new MutableContextWrapper(this.f43354w.getApplicationContext()));
            } else {
                this.f43344fo = true;
            }
        }
    }

    /* JADX INFO: renamed from: ju */
    private SSWebView m46203ju() {
        if (this.f43349l.m52009pw()) {
            return C9665i.m46183vf().m46194vf(this.f43354w, this.f43351mj);
        }
        return C9665i.m46183vf().m46185a(this.f43354w, this.f43351mj);
    }

    /* JADX INFO: renamed from: h */
    private void m46202h() {
        if (this.f43349l.m52009pw()) {
            C9665i.m46183vf().m46187a(this.f43352t);
        } else {
            C9665i.m46183vf().m46193t(this.f43352t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46209vf(String str) {
        this.f43355y = str;
    }

    /* JADX INFO: renamed from: vf */
    public SSWebView mo34646vf() {
        return this.f43352t;
    }

    /* JADX INFO: renamed from: vf */
    public void m46208vf(InterfaceC10661y interfaceC10661y) {
        this.f43356z = interfaceC10661y;
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf */
    public void mo34607vf(InterfaceC10656mj interfaceC10656mj) {
        this.f43345g = interfaceC10656mj;
        if (mo34646vf() == null || mo34646vf().getWebView() == null) {
            InterfaceC10656mj interfaceC10656mj2 = this.f43345g;
            StringBuilder sb = new StringBuilder("SSWebview null is ");
            sb.append(mo34646vf() == null);
            sb.append(" or Webview is null");
            interfaceC10656mj2.mo30413vf(102, sb.toString());
            return;
        }
        if (TextUtils.isEmpty(this.f43355y)) {
            this.f43345g.mo30413vf(102, "url is empty");
            return;
        }
        if (!this.f43349l.m52009pw()) {
            if (!this.f43350lg && !C8102a.m36400vf(this.f43353vf)) {
                InterfaceC10656mj interfaceC10656mj3 = this.f43345g;
                StringBuilder sb2 = new StringBuilder("data null is ");
                sb2.append(this.f43353vf == null);
                interfaceC10656mj3.mo30413vf(103, sb2.toString());
                return;
            }
            if (this.f43350lg && !C8102a.m36391t(this.f43353vf)) {
                InterfaceC10656mj interfaceC10656mj4 = this.f43345g;
                StringBuilder sb3 = new StringBuilder("choice ad data null is ");
                sb3.append(this.f43353vf == null);
                interfaceC10656mj4.mo30413vf(103, sb3.toString());
                return;
            }
        } else if (mo34644t() == 9 && !C8102a.m36384a(this.f43353vf)) {
            InterfaceC10656mj interfaceC10656mj5 = this.f43345g;
            StringBuilder sb4 = new StringBuilder("data null is ");
            sb4.append(this.f43353vf == null);
            interfaceC10656mj5.mo30413vf(103, sb4.toString());
            return;
        }
        this.f43349l.m52006mj().mo34477a(this.f43344fo);
        if (this.f43344fo) {
            try {
                this.f43352t.clearView();
                this.f43349l.m52006mj().mo34486mj();
                C8814h.m41002vf(this.f43352t.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                return;
            } catch (Exception e) {
                C9665i.m46183vf().m46191i(this.f43352t);
                this.f43345g.mo30413vf(102, "load exception is " + e.getMessage());
                return;
            }
        }
        SSWebView sSWebViewMo34646vf = mo34646vf();
        sSWebViewMo34646vf.clearView();
        this.f43349l.m52006mj().mo34486mj();
        sSWebViewMo34646vf.loadUrl(this.f43355y);
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SSWebView mo34605mj() {
        return mo34646vf();
    }

    /* JADX INFO: renamed from: dt */
    public void mo34636dt() {
        if (this.f43347i.get()) {
            return;
        }
        this.f43347i.set(true);
        mo34649w();
        if (this.f43352t.getParent() != null) {
            ((ViewGroup) this.f43352t.getParent()).removeView(this.f43352t);
        }
        if (this.f43342a) {
            m46202h();
        } else {
            C9665i.m46183vf().m46191i(this.f43352t);
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo34640i() {
        if (mo34646vf() == null) {
            return;
        }
        try {
            mo34646vf().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46210vf(boolean z) {
        this.f43348ju = z;
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: vf */
    public void mo40382vf(final C10651h c10651h) {
        if (c10651h == null) {
            if (this.f43345g != null) {
                this.f43345g.mo30413vf(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zM51978t = c10651h.m51978t();
        final float fM51964dt = (float) c10651h.m51964dt();
        final float fM51970i = (float) c10651h.m51970i();
        if (mo34644t() == 0 && (fM51964dt <= 0.0f || fM51970i <= 0.0f)) {
            if (this.f43345g != null) {
                this.f43345g.mo30413vf(105, "width is " + fM51964dt + "height is " + fM51970i);
                return;
            }
            return;
        }
        this.f43342a = zM51978t;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m46207vf(c10651h, fM51964dt, fM51970i);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.qt.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9667vf.this.m46207vf(c10651h, fM51964dt, fM51970i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46207vf(C10651h c10651h, float f, float f2) {
        mo34648vf(this.f43342a, c10651h.m51989z());
        boolean z = this.f43342a;
        if (z && !this.f43348ju) {
            mo34647vf(f, f2);
            mo34524a(this.f43343dt);
            if (this.f43345g != null) {
                this.f43345g.mo30414vf(mo34646vf(), c10651h);
                return;
            }
            return;
        }
        if (!z) {
            C9665i.m46183vf().m46191i(this.f43352t);
        }
        m46205vf(c10651h.m51989z(), c10651h.m51967fo());
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: vf */
    public void mo40381vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        InterfaceC10661y interfaceC10661y = this.f43356z;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30416vf(view, i, interfaceC8047t, i2);
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: a */
    public void mo40380a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        InterfaceC10661y interfaceC10661y = this.f43356z;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30415a(view, i, interfaceC8047t, i2);
        }
    }

    @UiThread
    /* JADX INFO: renamed from: vf */
    public void mo34647vf(float f, float f2) {
        this.f43349l.m52006mj().mo34498y();
        if (C8046dt.m36050vf() && mo34644t() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mo34646vf().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            mo34646vf().setLayoutParams(layoutParams);
            return;
        }
        int iM54956vf = (int) C11201y.m54956vf(this.f43354w, f);
        int iM54956vf2 = (int) C11201y.m54956vf(this.f43354w, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mo34646vf().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iM54956vf, iM54956vf2);
        }
        layoutParams2.width = iM54956vf;
        layoutParams2.height = iM54956vf2;
        mo34646vf().setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: vf */
    private void m46205vf(int i, String str) {
        if (this.f43345g != null) {
            this.f43345g.mo30413vf(i, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m46201a(Activity activity) {
        return activity.hashCode();
    }

    /* JADX INFO: renamed from: y */
    public void mo34526y() {
        mo34638g();
        Activity activityM40973vf = C8805a.m40973vf(this.f43352t);
        if (activityM40973vf != null) {
            this.f43346h = m46201a(activityM40973vf);
        }
    }

    @Override // com.byazt.p395gq.InterfaceC8048vf
    /* JADX INFO: renamed from: vf */
    public void mo36051vf(Activity activity) {
        if (this.f43346h == 0 || activity == null || activity.hashCode() != this.f43346h) {
            return;
        }
        mo34636dt();
        mo34637fo();
    }

    /* JADX INFO: renamed from: z */
    public C10653ju m46211z() {
        return this.f43349l;
    }
}
