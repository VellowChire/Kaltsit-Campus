package com.byazt.p703uo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8460w;
import com.byazt.lrx.SSWebView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xyy.C10864dt;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.uo.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 71})
public class AlertDialogC10239dt extends AlertDialog {

    /* JADX INFO: renamed from: w */
    public static volatile AtomicInteger f46275w = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public Context f46276a;

    /* JADX INFO: renamed from: dt */
    public String f46277dt;

    /* JADX INFO: renamed from: i */
    public vf f46278i;

    /* JADX INFO: renamed from: mj */
    public String f46279mj;

    /* JADX INFO: renamed from: t */
    public TextView f46280t;

    /* JADX INFO: renamed from: vf */
    public SSWebView f46281vf;

    /* JADX INFO: renamed from: com.byazt.uo.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo49974vf(Dialog dialog);
    }

    public AlertDialogC10239dt(Context context, String str, String str2) {
        super(context);
        this.f46276a = context;
        this.f46279mj = str2;
        this.f46277dt = str;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        setContentView(C8460w.m38687b(getContext()));
        m49973vf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49973vf() {
        this.f46281vf = (SSWebView) findViewById(2114387839);
        this.f46280t = (TextView) findViewById(2114387912);
        ((TextView) findViewById(2114387696)).setText(this.f46279mj);
        this.f46280t.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.dt.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10239dt.f46275w.set(0);
                AlertDialogC10239dt alertDialogC10239dt = AlertDialogC10239dt.this;
                vf vfVar = alertDialogC10239dt.f46278i;
                if (vfVar != null) {
                    vfVar.mo49974vf(alertDialogC10239dt);
                }
            }
        });
        setCanceledOnTouchOutside(false);
        this.f46281vf.setWebViewClient(new C10864dt(this.f46276a, null, 0 == true ? 1 : 0) { // from class: com.byazt.uo.dt.2
            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.getDefault());
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    return true;
                }
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49959vf(WebView webView, WebResourceRequest webResourceRequest) {
                this.f49439y = AlertDialogC10239dt.f46275w;
                return super.mo49959vf(webView, webResourceRequest);
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49960vf(WebView webView, String str) {
                this.f49439y = AlertDialogC10239dt.f46275w;
                return super.mo49960vf(webView, str);
            }
        });
        this.f46281vf.setJavaScriptEnabled(true);
        this.f46281vf.setDisplayZoomControls(false);
        this.f46281vf.setCacheMode(2);
        this.f46281vf.loadUrl(this.f46277dt);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        f46275w.set(0);
        vf vfVar = this.f46278i;
        if (vfVar != null) {
            vfVar.mo49974vf(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10239dt m49972vf(vf vfVar) {
        this.f46278i = vfVar;
        return this;
    }
}
