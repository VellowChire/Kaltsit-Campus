package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p007cj.mobile.C1522_f;
import p007cj.mobile.C1587_i;
import p007cj.mobile.C1617_k;
import p007cj.mobile.C1692_s;
import p007cj.mobile._fn;
import p007cj.mobile._hh;
import p007cj.mobile._hl;
import p007cj.mobile._la;
import p007cj.mobile._li;
import p007cj.mobile._p2;
import p007cj.mobile.adsdk.lib.helper.imp.C1946_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.widget.titlebar.PtgTitleBarWeb;
import p007cj.mobile.p012fw.widget.web.AdvancedWebView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgWebActivity extends Activity {

    /* JADX INFO: renamed from: _g */
    public static final /* synthetic */ int f2751_g = 0;

    /* JADX INFO: renamed from: _a */
    public PtgTitleBarWeb f2752_a;

    /* JADX INFO: renamed from: _b */
    public AdvancedWebView f2753_b;

    /* JADX INFO: renamed from: _c */
    public ProgressBar f2754_c;

    /* JADX INFO: renamed from: _d */
    public String f2755_d;

    /* JADX INFO: renamed from: _e */
    public _li f2756_e;

    /* JADX INFO: renamed from: _f */
    public _p2 f2757_f;

    /* JADX INFO: renamed from: _a */
    public static void m1244_a(Context context, C1522_f c1522_f) {
        C1587_i c1587_i;
        C1692_s c1692_s = new C1692_s();
        if (c1522_f != null) {
            c1692_s.f2367_a = c1522_f.f900_i;
            c1692_s.f2370_d = "1".equals(c1522_f.f882_N);
            c1692_s.f2372_f = c1522_f.f896_e;
            c1692_s.f2368_b = c1522_f.m652_p();
            c1692_s.f2371_e = c1522_f.f883_O;
            C1587_i c1587_i2 = c1522_f.f910_s;
            c1692_s.f2373_g = c1587_i2 != null ? c1587_i2.f1364_x : null;
            c1692_s.f2374_h = c1522_f.f914_w;
        }
        try {
            Intent intent = new Intent(context, (Class<?>) PtgWebActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("playerInfo", c1692_s);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
        if (c1522_f == null || (c1587_i = c1522_f.f910_s) == null) {
            return;
        }
        c1587_i.f1364_x = null;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        _fn _fnVar = _fn.f1027_b;
        C1617_k c1617_k = new C1617_k();
        c1617_k.f1568_a = 3;
        CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("splashAdDismiss");
        if (TextUtil.isEmpty(copyOnWriteArrayList)) {
            return;
        }
        Iterator<_hl<C1617_k>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().mo754_a(c1617_k);
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        C1946_a c1946_a;
        AdvancedWebView advancedWebView;
        super.onActivityResult(i, i2, intent);
        _li _liVar = this.f2756_e;
        if (_liVar == null || (c1946_a = _liVar.f1792_a) == null || (advancedWebView = c1946_a.f2559_a) == null) {
            return;
        }
        advancedWebView.m1304_a(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (this.f2756_e == null || this.f2753_b.m1308_b()) {
            _p2 _p2Var = this.f2757_f;
            if (_p2Var == null || _p2Var.m1084_a()) {
                super.onBackPressed();
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            getWindow().requestFeature(1);
        } catch (Exception unused) {
        }
        setContentView(C1244R.layout.fw_activity_web);
        try {
            this.f2753_b = new AdvancedWebView(this);
            ((FrameLayout) findViewById(C1244R.id.webContainer)).addView(this.f2753_b, 0);
            _li _liVar = new _li(getIntent());
            this.f2756_e = _liVar;
            this.f2755_d = _liVar.f1794_c;
            this.f2757_f = new _p2(_liVar.f1793_b, _liVar.f1795_d);
            this.f2752_a = (PtgTitleBarWeb) findViewById(C1244R.id.ptgTitleBar);
            this.f2754_c = (ProgressBar) findViewById(C1244R.id.ptgProgressBar);
            this.f2752_a.m1300_d();
            PtgTitleBarWeb ptgTitleBarWeb = this.f2752_a;
            Window window = getWindow();
            _hh _hhVarM738_a = _hh.m738_a();
            Window window2 = getWindow();
            _hhVarM738_a.getClass();
            ptgTitleBarWeb.m859_a(window, _hh.m739_a(window2));
            this.f2752_a.setBackgroundColor(ContextCompat.getColor(this, C1244R.color.fw_white));
            this.f2752_a.setTitleColor(-16777216);
            this.f2752_a.setOnClickListener(new _la(this));
            if (this.f2756_e == null || isFinishing()) {
                return;
            }
            _li _liVar2 = this.f2756_e;
            PtgTitleBarWeb ptgTitleBarWeb2 = this.f2752_a;
            AdvancedWebView advancedWebView = this.f2753_b;
            ProgressBar progressBar = this.f2754_c;
            String str = this.f2755_d;
            _liVar2.getClass();
            if (advancedWebView == null) {
                return;
            }
            C1946_a c1946_a = new C1946_a();
            _liVar2.f1792_a = c1946_a;
            c1946_a.m1193_a(this, ptgTitleBarWeb2, advancedWebView, progressBar, str);
        } catch (Exception unused2) {
            Logger.m1206e("PtgWebActivity", "webView create failed");
            if (isFinishing()) {
                return;
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C1946_a c1946_a;
        super.onDestroy();
        _li _liVar = this.f2756_e;
        if (_liVar != null && (c1946_a = _liVar.f1792_a) != null) {
            try {
                AdvancedWebView advancedWebView = c1946_a.f2559_a;
                if (advancedWebView != null) {
                    advancedWebView.clearCache(true);
                    c1946_a.f2559_a.clearHistory();
                    c1946_a.f2559_a.stopLoading();
                    if (c1946_a.f2559_a.getSettings() != null) {
                        c1946_a.f2559_a.getSettings().setJavaScriptEnabled(false);
                    }
                    c1946_a.f2559_a.setWebViewClient(null);
                    AdvancedWebView advancedWebView2 = c1946_a.f2559_a;
                    advancedWebView2.getClass();
                    try {
                        ((ViewGroup) advancedWebView2.getParent()).removeView(advancedWebView2);
                    } catch (Exception unused) {
                    }
                    try {
                        advancedWebView2.removeAllViews();
                    } catch (Exception unused2) {
                    }
                    advancedWebView2.destroy();
                    c1946_a.f2559_a = null;
                }
                C1976_d.m1229_a(c1946_a.f2565_g);
                c1946_a.f2560_b = null;
                c1946_a.f2561_c = null;
            } catch (Throwable unused3) {
            }
            _liVar.f1792_a = null;
        }
        this.f2757_f = null;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
    }
}
