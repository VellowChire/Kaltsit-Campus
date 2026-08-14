package com.byazt.p703uo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8460w;
import com.byazt.lrx.SSWebView;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xyy.C10864dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.uo.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class AlertDialogC10253z extends AlertDialog {

    /* JADX INFO: renamed from: vf */
    public static volatile AtomicInteger f46468vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public SSWebView f46469a;

    /* JADX INFO: renamed from: dt */
    public TextView f46470dt;

    /* JADX INFO: renamed from: fo */
    public ImageView f46471fo;

    /* JADX INFO: renamed from: g */
    public RelativeLayout f46472g;

    /* JADX INFO: renamed from: i */
    public String f46473i;

    /* JADX INFO: renamed from: mj */
    public String f46474mj;

    /* JADX INFO: renamed from: t */
    public Context f46475t;

    /* JADX INFO: renamed from: w */
    public vf f46476w;

    /* JADX INFO: renamed from: y */
    public RelativeLayout f46477y;

    /* JADX INFO: renamed from: z */
    public ImageView f46478z;

    /* JADX INFO: renamed from: com.byazt.uo.z$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo50137vf(Dialog dialog);
    }

    public AlertDialogC10253z(Context context, String str) {
        super(context);
        this.f46474mj = str;
        this.f46475t = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        setContentView(C8460w.m38697f(this.f46475t));
        m50134a();
        m50136vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m50136vf() {
        String strM52386ta = C9390c.m44357a().m52386ta();
        if (TextUtils.isEmpty(strM52386ta)) {
            this.f46473i = "https://www.pangle.cn/privacy/partner";
        } else {
            this.f46473i = strM52386ta;
        }
        if (TextUtils.isEmpty(this.f46474mj)) {
            return;
        }
        if (this.f46473i.contains("?")) {
            this.f46473i += "&ad_info=" + this.f46474mj;
            return;
        }
        this.f46473i += "?ad_info=" + this.f46474mj;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        f46468vf.set(0);
        vf vfVar = this.f46476w;
        if (vfVar != null) {
            vfVar.mo50137vf(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m50134a() {
        this.f46469a = (SSWebView) findViewById(2114387763);
        TextView textView = (TextView) findViewById(2114387652);
        this.f46470dt = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.z.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10253z.this.f46476w != null) {
                    AlertDialogC10253z.this.f46476w.mo50137vf(AlertDialogC10253z.this);
                }
            }
        });
        setCanceledOnTouchOutside(false);
        this.f46469a.setWebViewClient(new C10864dt(this.f46475t, null, 0 == true ? 1 : 0) { // from class: com.byazt.uo.z.2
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
                    String lowerCase = scheme.toLowerCase(Locale.US);
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49959vf(WebView webView, WebResourceRequest webResourceRequest) {
                this.f49439y = AlertDialogC10253z.f46468vf;
                return super.mo49959vf(webView, webResourceRequest);
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49960vf(WebView webView, String str) {
                this.f49439y = AlertDialogC10253z.f46468vf;
                return super.mo49960vf(webView, str);
            }
        });
        this.f46469a.setJavaScriptEnabled(true);
        this.f46469a.setDisplayZoomControls(false);
        this.f46469a.setCacheMode(2);
        this.f46469a.loadUrl(this.f46473i);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2114387883);
        this.f46477y = relativeLayout;
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2114387894);
        this.f46472g = relativeLayout2;
        relativeLayout2.setVisibility(8);
        this.f46470dt.setVisibility(8);
        this.f46471fo = (ImageView) findViewById(2114387813);
        this.f46478z = (ImageView) findViewById(2114387836);
        this.f46471fo.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.z.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10253z.this.f46476w != null) {
                    AlertDialogC10253z.this.f46476w.mo50137vf(AlertDialogC10253z.this);
                    AlertDialogC10253z.f46468vf.set(0);
                }
            }
        });
        this.f46478z.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.z.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    ((ClipboardManager) AlertDialogC10253z.this.f46475t.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, AlertDialogC10253z.this.f46473i));
                    C8820mg.m41054vf(AlertDialogC10253z.this.f46475t, "链接复制成功", 1);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    C8820mg.m41054vf(AlertDialogC10253z.this.f46475t, "链接复制失败", 1);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10253z m50135vf(vf vfVar) {
        this.f46476w = vfVar;
        return this;
    }
}
