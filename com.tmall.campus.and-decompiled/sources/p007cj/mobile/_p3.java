package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import p007cj.mobile.adsdk.lib.helper.imp.C1946_a;

/* JADX INFO: loaded from: classes.dex */
public final class _p3 extends WebChromeClient {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Activity f2338_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ C1946_a f2339_b;

    public _p3(C1946_a c1946_a, Activity activity) {
        this.f2339_b = c1946_a;
        this.f2338_a = activity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        ProgressBar progressBar;
        super.onProgressChanged(webView, i);
        if (this.f2338_a.isFinishing() || (progressBar = this.f2339_b.f2560_b) == null) {
            return;
        }
        if (i >= 100) {
            progressBar.setVisibility(8);
        } else {
            progressBar.setProgress(i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (this.f2338_a.isFinishing() || this.f2339_b.f2561_c == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f2339_b.f2561_c.setTitle(str);
    }
}
