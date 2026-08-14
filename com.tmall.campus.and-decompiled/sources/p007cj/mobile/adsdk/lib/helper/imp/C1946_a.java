package p007cj.mobile.adsdk.lib.helper.imp;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import java.net.URLDecoder;
import java.util.List;
import p007cj.mobile.C1692_s;
import p007cj.mobile._fj;
import p007cj.mobile._p3;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.helper.imp.C1946_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.widget.titlebar.PtgTitleBarWeb;
import p007cj.mobile.p012fw.widget.web.AdvancedWebView;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.helper.imp._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1946_a {

    /* JADX INFO: renamed from: _a */
    public AdvancedWebView f2559_a;

    /* JADX INFO: renamed from: _b */
    public ProgressBar f2560_b;

    /* JADX INFO: renamed from: _c */
    public PtgTitleBarWeb f2561_c;

    /* JADX INFO: renamed from: _d */
    public List<String> f2562_d;

    /* JADX INFO: renamed from: _e */
    public int f2563_e;

    /* JADX INFO: renamed from: _f */
    public C1692_s f2564_f;

    /* JADX INFO: renamed from: _g */
    public final _a f2565_g = new _a();

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.helper.imp._a$_a */
    public class _a implements Runnable {
        public _a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdvancedWebView advancedWebView = C1946_a.this.f2559_a;
            if (advancedWebView == null || advancedWebView.getSettings() == null) {
                return;
            }
            C1946_a.this.f2559_a.getSettings().setJavaScriptEnabled(true);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static String m1191_a(C1946_a c1946_a, String str) {
        String strDecode;
        List<String> list = c1946_a.f2562_d;
        if (list == null || list.isEmpty()) {
            return "";
        }
        try {
            strDecode = URLDecoder.decode(str, "UTF-8");
        } catch (Exception unused) {
            strDecode = "";
        }
        for (String str2 : c1946_a.f2562_d) {
            if (!str.startsWith(str2)) {
                if (TextUtils.isEmpty(strDecode) || !strDecode.contains(str2)) {
                }
            }
            return str2;
        }
        return "";
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1192_a(C1946_a c1946_a) {
        int i = c1946_a.f2563_e;
        if (i <= 0) {
            return false;
        }
        c1946_a.f2563_e = Math.max(500, Math.min(i, 5000));
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1193_a(final Activity activity, PtgTitleBarWeb ptgTitleBarWeb, AdvancedWebView advancedWebView, ProgressBar progressBar, String str) {
        Intent intent;
        if (activity != null && (intent = activity.getIntent()) != null) {
            this.f2564_f = (C1692_s) intent.getSerializableExtra("playerInfo");
        }
        this.f2562_d = PtgAdSdk.getConfig().getQaList();
        this.f2563_e = PtgAdSdk.getConfig().getQaNRTime();
        this.f2559_a = advancedWebView;
        this.f2560_b = progressBar;
        this.f2561_c = ptgTitleBarWeb;
        advancedWebView.loadUrl(str);
        AdvancedWebView advancedWebView2 = this.f2559_a;
        if (advancedWebView2 != null) {
            advancedWebView2.setWebViewClient(new WebViewClient() { // from class: cj.mobile.adsdk.lib.helper.imp.WebManager$1

                /* JADX INFO: renamed from: cj.mobile.adsdk.lib.helper.imp.WebManager$1$_a */
                public class RunnableC1945_a implements Runnable {
                    public RunnableC1945_a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AdvancedWebView advancedWebView = WebManager$1.this.f2557_b.f2559_a;
                        if (advancedWebView != null && advancedWebView.getSettings() != null) {
                            WebManager$1.this.f2557_b.f2559_a.getSettings().setJavaScriptEnabled(false);
                        }
                        C1946_a c1946_a = WebManager$1.this.f2557_b;
                        C1946_a._a _aVar = c1946_a.f2565_g;
                        long j = c1946_a.f2563_e;
                        if (_aVar != null) {
                            C1976_d.f2672_b.postDelayed(new C1976_d._c(_aVar), j);
                        } else {
                            C1976_d._b _bVar = C1976_d.f2671_a;
                        }
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    ProgressBar progressBar2;
                    super.onPageFinished(webView, str2);
                    if (activity.isFinishing() || (progressBar2 = this.f2557_b.f2560_b) == null) {
                        return;
                    }
                    progressBar2.setVisibility(8);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    ProgressBar progressBar2;
                    super.onPageStarted(webView, str2, bitmap);
                    if (activity.isFinishing() || (progressBar2 = this.f2557_b.f2560_b) == null) {
                        return;
                    }
                    progressBar2.setVisibility(0);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                    if (str2.startsWith("https") || str2.startsWith("http")) {
                        webView.loadUrl(str2);
                        return false;
                    }
                    try {
                        if (webView.getContext() != null) {
                            String strM1191_a = C1946_a.m1191_a(this.f2557_b, str2);
                            Logger.m1202d("iqa qa: " + strM1191_a);
                            if (TextUtils.isEmpty(strM1191_a)) {
                                C1692_s c1692_s = this.f2557_b.f2564_f;
                                if (c1692_s != null) {
                                    c1692_s.f2369_c = str2;
                                    new _fj().m674_a(activity, new Intent("android.intent.action.VIEW", Uri.parse(str2)), c1692_s);
                                }
                            } else {
                                boolean zM1192_a = C1946_a.m1192_a(this.f2557_b);
                                Logger.m1202d("iqa ejs: " + zM1192_a + " dy:" + this.f2557_b.f2563_e);
                                if (zM1192_a) {
                                    C1976_d.m1231_c(new RunnableC1945_a());
                                }
                            }
                        }
                        return true;
                    } catch (ActivityNotFoundException | Exception unused) {
                        return true;
                    }
                }
            });
        }
        AdvancedWebView advancedWebView3 = this.f2559_a;
        if (advancedWebView3 == null) {
            return;
        }
        advancedWebView3.setWebChromeClient(new _p3(this, activity));
    }
}
